package cl.duoc.ms_reservas_bff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsReservasBffApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsReservasBffApplication.class, args);
	}

}
