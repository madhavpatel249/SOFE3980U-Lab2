package com.ontariotechu.sofe3980U;

import org.junit.Test;
import static org.junit.Assert.*;

public class BinaryTest {
	
	// ========== Multiply Operation Tests ==========
	
	@Test
	public void testMultiplyBasic() {
		Binary num1 = new Binary("101");
		Binary num2 = new Binary("11");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("1111", result.getValue()); // 5 * 3 = 15 = 1111
	}
	
	@Test
	public void testMultiplyByZero() {
		Binary num1 = new Binary("101");
		Binary num2 = new Binary("0");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testMultiplyZeroByNumber() {
		Binary num1 = new Binary("0");
		Binary num2 = new Binary("101");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testMultiplyZeroByZero() {
		Binary num1 = new Binary("0");
		Binary num2 = new Binary("0");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testMultiplyByOne() {
		Binary num1 = new Binary("101");
		Binary num2 = new Binary("1");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("101", result.getValue());
	}
	
	@Test
	public void testMultiplyOneByNumber() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("101");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("101", result.getValue());
	}
	
	@Test
	public void testMultiplyLargeNumbers() {
		Binary num1 = new Binary("1111");
		Binary num2 = new Binary("1111");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("11100001", result.getValue()); // 15 * 15 = 225 = 11100001
	}
	
	@Test
	public void testMultiplySingleDigits() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("1");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("1", result.getValue());
	}
	
	@Test
	public void testMultiplyWithLeadingZeros() {
		Binary num1 = new Binary("000101");
		Binary num2 = new Binary("0011");
		Binary result = Binary.multiply(num1, num2);
		assertEquals("1111", result.getValue());
	}
	
	@Test
	public void testMultiplyDifferentLengths() {
		Binary num1 = new Binary("10");
		Binary num2 = new Binary("111");
		Binary result = Binary.multiply(num2, num1);
		assertEquals("1110", result.getValue()); // 7 * 2 = 14 = 1110
	}
	
	// ========== AND Operation Tests ==========
	
	@Test
	public void testAndBasic() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("1100");
		Binary result = Binary.and(num1, num2);
		assertEquals("1000", result.getValue()); // 1010 & 1100 = 1000
	}
	
	@Test
	public void testAndWithZero() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("0");
		Binary result = Binary.and(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testAndZeroWithNumber() {
		Binary num1 = new Binary("0");
		Binary num2 = new Binary("1010");
		Binary result = Binary.and(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testAndZeroWithZero() {
		Binary num1 = new Binary("0");
		Binary num2 = new Binary("0");
		Binary result = Binary.and(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testAndWithOnes() {
		Binary num1 = new Binary("1111");
		Binary num2 = new Binary("1111");
		Binary result = Binary.and(num1, num2);
		assertEquals("1111", result.getValue());
	}
	
	@Test
	public void testAndDifferentLengths() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("1010");
		Binary result = Binary.and(num1, num2);
		assertEquals("0", result.getValue()); // 0001 & 1010 = 0000
	}
	
	@Test
	public void testAndDifferentLengthsReverse() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("1");
		Binary result = Binary.and(num1, num2);
		assertEquals("0", result.getValue()); // 1010 & 0001 = 0000
	}
	
	@Test
	public void testAndPartialMatch() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("0101");
		Binary result = Binary.and(num1, num2);
		assertEquals("0", result.getValue()); // 1010 & 0101 = 0000
	}
	
	@Test
	public void testAndWithLeadingZeros() {
		Binary num1 = new Binary("0001010");
		Binary num2 = new Binary("001100");
		Binary result = Binary.and(num1, num2);
		assertEquals("1000", result.getValue()); // After padding: 1010 & 1100 = 1000
	}
	
	@Test
	public void testAndSingleDigits() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("1");
		Binary result = Binary.and(num1, num2);
		assertEquals("1", result.getValue());
	}
	
	@Test
	public void testAndSingleDigitsZero() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("0");
		Binary result = Binary.and(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testAndLargeNumbers() {
		Binary num1 = new Binary("11110000");
		Binary num2 = new Binary("10101010");
		Binary result = Binary.and(num1, num2);
		assertEquals("10100000", result.getValue());
	}
	
	// ========== OR Operation Tests ==========
	
	@Test
	public void testOrBasic() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("1100");
		Binary result = Binary.or(num1, num2);
		assertEquals("1110", result.getValue()); // 1010 | 1100 = 1110
	}
	
	@Test
	public void testOrWithZero() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("0");
		Binary result = Binary.or(num1, num2);
		assertEquals("1010", result.getValue());
	}
	
	@Test
	public void testOrZeroWithNumber() {
		Binary num1 = new Binary("0");
		Binary num2 = new Binary("1010");
		Binary result = Binary.or(num1, num2);
		assertEquals("1010", result.getValue());
	}
	
	@Test
	public void testOrZeroWithZero() {
		Binary num1 = new Binary("0");
		Binary num2 = new Binary("0");
		Binary result = Binary.or(num1, num2);
		assertEquals("0", result.getValue());
	}
	
	@Test
	public void testOrWithOnes() {
		Binary num1 = new Binary("1111");
		Binary num2 = new Binary("1111");
		Binary result = Binary.or(num1, num2);
		assertEquals("1111", result.getValue());
	}
	
	@Test
	public void testOrDifferentLengths() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("1010");
		Binary result = Binary.or(num1, num2);
		assertEquals("1011", result.getValue()); // 0001 | 1010 = 1011
	}
	
	@Test
	public void testOrDifferentLengthsReverse() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("1");
		Binary result = Binary.or(num1, num2);
		assertEquals("1011", result.getValue()); // 1010 | 0001 = 1011
	}
	
	@Test
	public void testOrComplementary() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("0101");
		Binary result = Binary.or(num1, num2);
		assertEquals("1111", result.getValue()); // 1010 | 0101 = 1111
	}
	
	@Test
	public void testOrWithLeadingZeros() {
		Binary num1 = new Binary("0001010");
		Binary num2 = new Binary("001100");
		Binary result = Binary.or(num1, num2);
		assertEquals("1110", result.getValue()); // After padding: 1010 | 1100 = 1110
	}
	
	@Test
	public void testOrSingleDigits() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("1");
		Binary result = Binary.or(num1, num2);
		assertEquals("1", result.getValue());
	}
	
	@Test
	public void testOrSingleDigitsZero() {
		Binary num1 = new Binary("1");
		Binary num2 = new Binary("0");
		Binary result = Binary.or(num1, num2);
		assertEquals("1", result.getValue());
	}
	
	@Test
	public void testOrLargeNumbers() {
		Binary num1 = new Binary("11110000");
		Binary num2 = new Binary("10101010");
		Binary result = Binary.or(num1, num2);
		assertEquals("11111010", result.getValue());
	}
	
	@Test
	public void testOrNoOverlap() {
		Binary num1 = new Binary("1000");
		Binary num2 = new Binary("0100");
		Binary result = Binary.or(num1, num2);
		assertEquals("1100", result.getValue());
	}
	
	@Test
	public void testOrCompleteOverlap() {
		Binary num1 = new Binary("1010");
		Binary num2 = new Binary("1010");
		Binary result = Binary.or(num1, num2);
		assertEquals("1010", result.getValue());
	}
}
