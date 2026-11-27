package com.yuda16.textrpg.controllers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
@RequestMapping("scene")
public class SceneController {
	/* PLOT_SAFELIST: relaxed formatting tags + "class" on <p>, so map-movement lines keep their styling */
	private static final Safelist PLOT_SAFELIST = Safelist.relaxed().addAttributes("p", "class");
	private static final String TEMPLATE_TXT = "scene_template";
	private static final String STATUS_TXT = "Status";
	private static final String SUCCESS_TXT = "Success";
	private static final String ERROR_TXT = "error";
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
			Map<Category, List<Lore>> loresByCategory = new LinkedHashMap<>();
			for (Category categoryValue : Category.values()) {
				List<Lore> matching = lores.stream().filter(l -> categoryValue.name().equalsIgnoreCase(l.getCategory())
						|| categoryValue.getName().equalsIgnoreCase(l.getCategory())).toList();
				if (!matching.isEmpty()) {
					loresByCategory.put(categoryValue, matching);
				}
			}
			modelMap.addAttribute("loresByCategory", loresByCategory);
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

	@PostMapping(value = "updatePlot")
	@ResponseBody
	public Map<String, String> updatePlot(@RequestBody Scene data) {
		Map<String, String> response = new HashMap<>();
		try {
			// Load the persisted scene so untouched columns keep their values
			Scene scene = sceneService.findById(data.getId());
			// Update only the fields sent by the client; whitelist basic formatting tags
			scene.setPlot(Jsoup.clean(data.getPlot(), PLOT_SAFELIST));
			scene.setSummary(data.getSummary());
			sceneService.save(scene);
			response.put(STATUS_TXT, SUCCESS_TXT);
		} catch (Exception e) {
			e.printStackTrace();
			response.put(STATUS_TXT, ERROR_TXT);
		}
		return response;
	}

	@PostMapping(value = "updateMap")
	@ResponseBody
	public Map<String, String> updateMap(@RequestBody MapDTO mapDTO) {
		Map<String, String> response = new HashMap<>();
		try {
			Scene scene = sceneService.findById(mapDTO.getSceneId());
			// Sanitize like updatePlot, since the plot is rendered with th:utext
			scene.setPlot(Jsoup.clean(mapDTO.getScenePlot(), PLOT_SAFELIST));
			sceneService.save(scene);
			response.put(STATUS_TXT, SUCCESS_TXT);
		} catch (Exception e) {
			e.printStackTrace();
			response.put(STATUS_TXT, ERROR_TXT);
		}
		return response;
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