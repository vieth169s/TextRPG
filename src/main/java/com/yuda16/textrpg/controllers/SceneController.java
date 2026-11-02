package com.yuda16.textrpg.controllers;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.yuda16.textrpg.entities.Book;
import com.yuda16.textrpg.entities.Lore;
import com.yuda16.textrpg.entities.Scene;
import com.yuda16.textrpg.services.BookService;
import com.yuda16.textrpg.services.LoreService;
import com.yuda16.textrpg.services.SceneService;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Controller
@RequestMapping("scenes")
public class SceneController {
	private static final String TEMPLATE_TXT = "scene_template";
	private static final String STATUS_TXT = "status";
	private final SceneService sceneService;
	private final LoreService loreService;
	private final BookService bookService;
	@Enumerated(EnumType.STRING)
	private Category category;

	public SceneController(SceneService sceneService, LoreService loreService, BookService bookService) {
		this.sceneService = sceneService;
		this.loreService = loreService;
		this.bookService = bookService;
	}

	@GetMapping(value = "scenesByBook")
	public String scenesByStory(@RequestParam int bookId) {
		List<Scene> scenes = sceneService.findAllByBookId(bookId);
		List<Lore> lores = loreService.findAll();

		return TEMPLATE_TXT;
	}

	@GetMapping(value = "latestSceneByBook")
	public String latestSceneByBook(@RequestParam int bookId, ModelMap modelMap) {
		try {
			Book book = bookService.findById(bookId);
			modelMap.addAttribute("book", book);
			Scene scene = sceneService.findLatestSceneByBookId(book.getId());
			List<Lore> lores = loreService.findAll();
			modelMap.addAttribute("scene", scene);
			modelMap.addAttribute("lores", lores);
			modelMap.addAttribute("lore", new Lore());
			modelMap.addAttribute("categories", Category.values());
			List<String> roles = Arrays.asList("Protagonist", "Main Character", "Side Character", "Antagonist");
			modelMap.addAttribute("roles", roles);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return TEMPLATE_TXT;
	}

	@GetMapping(value = "readLoreById")
	@ResponseBody
	public Map<String, Object> readLoreById(@RequestParam String id) {
		try {
			Map<String, Object> response = new HashMap<>();
			if (Integer.parseInt(id) == 0) {
				response.put("lore", new Lore());
			} else {
				response.put("lore", loreService.findById(Integer.parseInt(id)));
			}
			response.put("categories", Category.values());
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			return Collections.emptyMap();
		}
	}

	@PostMapping(value = "updateLore")
	@ResponseBody
	public Map<String, String> updateLore(@RequestBody Lore lore) {
		Map<String, String> response = new HashMap<>();
		try {
			loreService.save(lore);
			response.put(STATUS_TXT, "Success");
		} catch (Exception e) {
			e.printStackTrace();
			response.put(STATUS_TXT, "Error");
		}
		return response;
	}

	@PostMapping(value = "updatePlot")
	@ResponseBody
	public Map<String, String> updatePlot(@RequestBody Scene scene) {
		Map<String, String> response = new HashMap<>();
		try {
			// Whitelist basic formatting tags (p, b, i, u, s, ul, ol, li, blockquote, br...)
			scene.setPlot(Jsoup.clean(scene.getPlot(), Safelist.relaxed()));
			sceneService.save(scene);
			response.put(STATUS_TXT, "Success");
		} catch (Exception e) {
			e.printStackTrace();
			response.put(STATUS_TXT, "Error");
		}
		return response;
	}

	@PostMapping(value = "updateMap")
	@ResponseBody
	public Map<String, String> updateMap(@RequestBody MapDTO mapDTO) {
		Map<String, String> response = new HashMap<>();
		try {
			Scene scene = sceneService.findById(mapDTO.getSceneId());
			scene.setPlot(mapDTO.getScenePlot());

			sceneService.save(scene);
			response.put(STATUS_TXT, "Success");
		} catch (Exception e) {
			e.printStackTrace();
			response.put(STATUS_TXT, "Error");
		}
		return response;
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

final class MapDTO {
	private String position;
	private Integer sceneId;
	private String scenePlot;

	public MapDTO() {
	}

	public MapDTO(String position, Integer sceneId, String scenePlot) {
		this.position = position;
		this.sceneId = sceneId;
		this.scenePlot = scenePlot;
	}

	public String getPosition() {
		return this.position;
	}

	public Integer getSceneId() {
		return this.sceneId;
	}

	public String getScenePlot() {
		return this.scenePlot;
	}
}