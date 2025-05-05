package sk.tuke.gamestudio.server.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.web.context.WebApplicationContext;
import sk.tuke.gamestudio.game.reversi.core.Game;

@Configuration
public class ReversiConfig{
    @Bean
    @Scope(WebApplicationContext.SCOPE_SESSION)
    public Game game(){
        return new Game();
    }
}