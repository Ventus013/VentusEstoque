package estoque.ventus.VentusEstoque;

import org.springframework.boot.SpringApplication;

public class TestVentusEstoqueApplication {

	public static void main(String[] args) {
		SpringApplication.from(VentusEstoqueApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
