package com.example.demo.games;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/game")
public class GameController {

    private final GameRepository gameRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    public GameController(GameRepository gameRepository, CategoryRepository categoryRepository, TagRepository tagRepository) {
        this.gameRepository = gameRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;

    }

    @GetMapping("/list")
    public String list(Model model){
        List<Game> games = gameRepository.findAll();
        model.addAttribute("games", games);
        return "game/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable Long id){
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("appTags", tagRepository.findAll());
        model.addAttribute("game", gameRepository.findById(id));
        return "game/edit";
    }

    @PostMapping("/update")
    public String updateGame(Model model,  Game game){
        gameRepository.save(game);
        return "redirect:/game/list";
    }

    @GetMapping("/new")
    public String addGame(Model model){
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("appTags", tagRepository.findAll());
        model.addAttribute("game", new Game());
        return "game/add";
    }

    @PostMapping("/new")
    public String saveGame(Model model,  Game game){
        gameRepository.save(game);
        return "redirect:/game/list";
    }
    @GetMapping("/delete/{id}")
    public String deleteGame(@PathVariable long id){
        gameRepository.deleteById(id);
        return "redirect:/game/list";
    }
}
