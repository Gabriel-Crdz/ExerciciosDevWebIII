package edu.ifpr.restaurante;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class RestauranteApplicationTests {

	@Test
	void deveExistirClassePrincipal() {
		Assertions.assertThat(RestauranteApplication.class).isNotNull();
	}

}
