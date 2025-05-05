package sk.tuke.gamestudio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.game.reversi.core.Game;
import sk.tuke.gamestudio.game.reversi.ui.Console;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.ScoreServiceRestClient;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.CommentServiceJPA;
import sk.tuke.gamestudio.service.RatingServiceJPA;

@SpringBootApplication(
        scanBasePackages = "sk.tuke.gamestudio"
)
@ComponentScan(
        basePackages = "sk.tuke.gamestudio",
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "sk\\.tuke\\.gamestudio\\.server\\..*"
        )
)
public class SpringClient{

    public static void main(String[] args){
        new SpringApplicationBuilder(SpringClient.class)
                .web(org.springframework.boot.WebApplicationType.NONE)
                .run(args);
    }

    @Bean
    public CommandLineRunner runner(Console console){
        return args -> console.start();
    }

    @Bean
    public Game game(){
        return new Game(8);
    }

    @Bean
    public Console console(Game game){
        return new Console(game);
    }

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder){
        return builder.build();
    }

    @Bean
    public ScoreService scoreService(){
        return new ScoreServiceRestClient();
    }

    @Bean
    public CommentService commentService(){
        return new CommentServiceJPA();
    }

    @Bean
    public RatingService ratingService(){
        return new RatingServiceJPA();
    }
}