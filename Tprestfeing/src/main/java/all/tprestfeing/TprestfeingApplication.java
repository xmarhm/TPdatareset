package all.tprestfeing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TprestfeingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TprestfeingApplication.class, args);
    }

}
