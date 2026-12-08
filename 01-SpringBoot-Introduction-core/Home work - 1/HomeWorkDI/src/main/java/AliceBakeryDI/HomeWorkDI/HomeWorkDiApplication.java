package AliceBakeryDI.HomeWorkDI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HomeWorkDiApplication implements CommandLineRunner {

	CakeBaker cakeBaker;

	HomeWorkDiApplication(CakeBaker cakeBaker){
		this.cakeBaker = cakeBaker;
	}


	public static void main(String[] args) {

		SpringApplication.run(HomeWorkDiApplication.class, args);


	}

	public void run(String... args) throws  Exception{

		cakeBaker.bakeCake();
	}



}
