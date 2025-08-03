package devcargacia.mcsvauth.com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class McsvauthoApplication {

	public static void main(String[] args) {
		SpringApplication.run(McsvauthoApplication.class, args);
	}

}
