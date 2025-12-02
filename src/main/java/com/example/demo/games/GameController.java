package com.example.demo.games;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/game")
public class GameController {

    private final GameRepository gameRepository;

    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @GetMapping("/list")
    public String list(Model model){
        List<Game> games = gameRepository.findAll();
        model.addAttribute("games", games);
        return "game/list";
    }

    @GetMapping("/new")
    public String addGame(Model model){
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
