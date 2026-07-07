import static org.junit.jupiter.api.Assertions.assertEquals;


import com.example.ShiftCipher;
import org.junit.jupiter.api.Test;

class MyFirstJUnitJupiterTests {

	private final ShiftCipher shiftCipher = new ShiftCipher();

	//TC01: firstNumber = 1, secondNumber = 1, expected result = 2

	@Test
	void TC01() {
		assertEquals("zvmadhyl", shiftCipher.shift("software", 3));
	}

}