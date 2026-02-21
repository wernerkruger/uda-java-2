package com.udacity.pricing;

import com.udacity.pricing.domain.price.Price;
import com.udacity.pricing.domain.price.PriceRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class PricingServiceApplicationTests {

	@Autowired
	private PriceRepository priceRepository;

	@Test
	public void contextLoads() {
	}

	@Test
	public void priceRepositorySavesAndFindsByVehicleId() {
		Price price = new Price(99L, "USD", new BigDecimal("25000.00"));
		priceRepository.save(price);

		assertThat(priceRepository.existsById(99L)).isTrue();
		Price found = priceRepository.findById(99L).orElse(null);
		assertThat(found).isNotNull();
		assertThat(found.getCurrency()).isEqualTo("USD");
		assertThat(found.getPrice()).isEqualByComparingTo(new BigDecimal("25000.00"));
		assertThat(found.getVehicleId()).isEqualTo(99L);
	}

}
