package Class02;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ComplexNumberTest {
	@Test
	void test() {
		fail("asd");
	}
	@Test
	void addTwoComplexNumbers() {
		ComplexNumber cn = new ComplexNumber(1, 2.0);
		ComplexNumber cn2 = new ComplexNumber(3, -1.0);
		ComplexNumber r = new ComplexNumber(4, 1);
		assertEquals(r, cn.add(cn2));
	}
	@Test
	void subtractTwoComplexNumbers() {
		ComplexNumber cn = new ComplexNumber(1, 2.0);
		ComplexNumber cn2 = new ComplexNumber(3, -1.0);
		ComplexNumber r = new ComplexNumber(-2, 3);
		assertEquals(r, cn.subtract(cn2));
	}
}
