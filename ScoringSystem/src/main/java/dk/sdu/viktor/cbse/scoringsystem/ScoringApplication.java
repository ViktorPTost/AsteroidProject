package dk.sdu.viktor.cbse.scoringsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ScoringApplication {

    private long score = 0;

    public static void main(String[] args) {
        SpringApplication.run(ScoringApplication.class, args);
    }

    @GetMapping("/score")
    public long addScore(@RequestParam(value = "point", defaultValue = "0") long point) {
        score += point;
        return score;
    }

    @GetMapping("/score/current")
    public long getScore() {
        return score;
    }
}
