package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.WebApplicationContext;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.game.reversi.core.Game;
import sk.tuke.gamestudio.game.reversi.core.Stone;
import sk.tuke.gamestudio.service.ScoreService;

import java.util.Date;

@Controller
@Scope(WebApplicationContext.SCOPE_SESSION)
public class ReversiController{

    private final Game game = new Game(8);
    @Autowired
    private ScoreService scoreService;
    @GetMapping({"/", "/reversi"})
    public String show(@RequestParam(value = "row", required = false) Integer row,
                       @RequestParam(value = "col", required = false) Integer col,
                       Model model){
        if(!game.isGameOver() && row != null && col != null){
            game.Move(row, col, game.getCurStone());
        }

        model.addAttribute("size", game.getBoard().getSize());
        model.addAttribute("board", game.getBoard().getField());
        model.addAttribute("currentPlayer", game.getCurStone().toString().toLowerCase());
        model.addAttribute("blackCount", game.countStones(Stone.BLACK));
        model.addAttribute("whiteCount", game.countStones(Stone.WHITE));
        boolean over = game.isGameOver();
        model.addAttribute("gameOver", over);
        model.addAttribute("topScores", scoreService.getTopScores("Reversi"));
        return "reversi";
    }

    @PostMapping("/reversi/score")
    public String saveScore(@RequestParam String blackPlayer,
                            @RequestParam String whitePlayer){
        int b = game.countStones(Stone.BLACK);
        int w = game.countStones(Stone.WHITE);
        scoreService.addScore(
                new Score("Reversi", blackPlayer, b, new Date())
        );
        scoreService.addScore(
                new Score("Reversi", whitePlayer, w, new Date())
        );
        return "redirect:/reversi";
    }
}