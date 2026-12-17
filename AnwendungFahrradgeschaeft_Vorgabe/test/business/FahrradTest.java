package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class FahrradTest {

	@Test
	void testKonstrucktorName() {
		Fahrrad f = new Fahrrad("Puky", "6782", "Laufrad", 'k', new String[] {"M", "L"});
		BooleanSupplier bs = () -> "Puky".equals(f.getName());
		assertTrue(bs);
	}
	
	@Test
	void testKonstruktorThrow() {
		assertThrows(IllegalArgumentException.class, () -> new Fahrrad("Puky", "6782", "Laufrad", 'k', null));
	}

}
