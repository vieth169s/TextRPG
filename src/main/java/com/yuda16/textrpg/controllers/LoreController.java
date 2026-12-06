package com.yuda16.textrpg.controllers;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.yuda16.textrpg.entities.Lore;
import com.yuda16.textrpg.services.LoreService;

@RestController
@RequestMapping("lore")
public class LoreController {

	private final Path uploadDir = Paths.get("uploads");
	private static final String STATUS_TXT = "Status";
	private static final String SUCCESS_TXT = "Success";
	private static final String EMPTY_TXT = "Empty";
	private static final String ERROR_TXT = "error";
	private final LoreService loreService;

	public LoreController(LoreService loreService) {
		this.loreService = loreService;
	}

	@GetMapping(value = "readLore")
	public Map<String, Object> readLore(@RequestParam String id) {
		try {
			int loreId = Integer.parseInt(id);
			Map<String, Object> response = new HashMap<>();
			if (loreId == 0) {
				Lore lore = new Lore();
				lore.setCategory(Category.CHARACTER.name());
				response.put("lore", lore);
			} else {
				response.put("lore", loreService.findById(loreId));
			}
			response.put("categories", Category.values());
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			return Collections.emptyMap();
		}
	}

	@PostMapping(value = "updateLore")
	public Map<String, Object> updateLore(@RequestBody LoreDTO data) {
		Map<String, Object> response = new HashMap<>();
		try {
			boolean hasName = data.getName() != null && !data.getName().isEmpty();
			if (data.getId() != null && data.getId() != 0) {
				Lore lore = loreService.findById(data.getId());
				if (lore == null) {
					response.put(STATUS_TXT, ERROR_TXT);
					response.put("message", "Lore not found.");
					return response;
				}
				if (!hasName) {
					lore.setStatus((byte) 0);
				} else {
					lore.setName(data.getName());
					lore.setKeyword(data.getKeyword());
					lore.setCategory(data.getCategory());
					lore.setRole(data.getRole());
					lore.setDescription(data.getDescription());
				}
				lore = loreService.save(lore);
				response.put("lore", lore);
				response.put(STATUS_TXT, SUCCESS_TXT);
			} else {
				if (hasName) {
					Lore lore = new Lore();
					lore.setName(data.getName());
					lore.setKeyword(data.getKeyword());
					lore.setCategory(data.getCategory());
					lore.setRole(data.getRole());
					lore.setDescription(data.getDescription());
					lore = loreService.save(lore);
					response.put("lore", lore);
					response.put(STATUS_TXT, SUCCESS_TXT);
				} else {
					response.put(STATUS_TXT, EMPTY_TXT);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.put(STATUS_TXT, ERROR_TXT);
		}
		return response;
	}

	@PostMapping(value = "updatePortrait")
	public ResponseEntity<Map<String, String>> uploadPortrait(@RequestParam("portrait") MultipartFile file,
			@RequestParam(required = false) Integer loreId) {
		if (file.isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of(ERROR_TXT, "Please select an image file."));
		}
		if (loreId == null || loreId == 0) {
			return ResponseEntity.badRequest().body(Map.of(ERROR_TXT, "Empty lore."));
		}
		Lore lore = loreService.findById(loreId);
		if (lore == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(ERROR_TXT, "Lore not found."));
		}
		try {
			Files.createDirectories(uploadDir);
			String rawFilename = Objects.toString(file.getOriginalFilename(), "portrait.png");
			String originalFilename = StringUtils.cleanPath(rawFilename);
			int dotIndex = originalFilename.lastIndexOf('.');
			String extension = (dotIndex > 0 && dotIndex < originalFilename.length() - 1)
					? originalFilename.substring(dotIndex + 1).toLowerCase()
					: "png";

			String rawName = lore.getName() != null && !lore.getName().isBlank() ? lore.getName() : "lore_" + loreId;
			String safeLoreName = rawName.replaceAll("[^a-zA-Z0-9_-]", "_");
			String basePrefix = safeLoreName + "_portrait.";

			try (var stream = Files.list(uploadDir)) {
				stream.filter(Files::isRegularFile).filter(path -> path.getFileName().toString().startsWith(basePrefix))
						.forEach(path -> {
							try {
								Files.deleteIfExists(path);
							} catch (IOException ex) {
								throw new PortraitDeletionException(
										"Failed to delete old portrait: " + path.getFileName(), ex);
							}
						});
			}

			String portraitName = basePrefix + extension;
			Path targetPath = uploadDir.resolve(portraitName).normalize();
			if (!targetPath.startsWith(uploadDir.normalize())) {
				return ResponseEntity.badRequest().body(Map.of(ERROR_TXT, "Invalid file path."));
			}

			Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
			String portraitUrl = "/uploads/" + portraitName;
			lore.setPortraitPath(portraitUrl);
			loreService.save(lore);

			return ResponseEntity.ok(Map.of("portraitUrl", portraitUrl, "message", "Upload successful"));
		} catch (PortraitDeletionException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(ERROR_TXT, e.getMessage()));
		} catch (IOException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Map.of(ERROR_TXT, "Failed to store file: " + e.getMessage()));
		}
	}
}

class PortraitDeletionException extends UncheckedIOException {

	private static final long serialVersionUID = 1L;

	public PortraitDeletionException(String message, IOException cause) {
		super(message, cause);
	}
}

final class LoreDTO {
	private Integer id;
	private String name;
	private String keyword;
	private String category;
	private String role;
	private String description;
	private String portraitPath;

	public LoreDTO() {
	}

	public LoreDTO(Integer id, String name, String keyword, String category, String role, String description) {
		this.id = id;
		this.name = name;
		this.keyword = keyword;
		this.category = category;
		this.role = role;
		this.description = description;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getKeyword() {
		return keyword;
	}

	public String getCategory() {
		return category;
	}

	public String getRole() {
		return role;
	}

	public String getDescription() {
		return description;
	}

	public String getPortraitPath() {
		return portraitPath;
	}
}

enum Category {
	CHARACTER("Character"), OBJECT_ITEM("Object/Item"), PLACE("Place"), OTHER("Other");

	private final String name;

	Category(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
}