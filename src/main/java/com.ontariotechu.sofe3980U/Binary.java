package com.ontariotechu.sofe3980U;

/**
 * Unsigned integer Binary variable
 *
 */
public class Binary
{
	private String number="0";  // string containing the binary value '0' or '1'
	/**
	* A constructor that generates a binary object.
	*
	* @param number a String of the binary values. It should contain only zeros or ones with any length and order. otherwise, the value of "0" will be stored.   Trailing zeros will be excluded and empty string will be considered as zero.
	*/
	public Binary(String number) {
		if (number == null || number.isEmpty()) {
			this.number = "0"; // Default to "0" for null or empty input
			return;
		}
	
		// Validate the binary string (only '0' or '1' allowed)
		for (int i = 0; i < number.length(); i++) {
			char ch = number.charAt(i);
			if (ch != '0' && ch != '1') {
				this.number = "0"; // Default to "0" for invalid input
				return;
			}
		}
	
		// Remove leading zeros
		int beg;
		for (beg = 0; beg < number.length(); beg++) {
			if (number.charAt(beg) != '0') {
				break;
			}
		}
	
		// If all digits are '0', ensure number is "0"
		this.number = (beg == number.length()) ? "0" : number.substring(beg);
	
		// Ensure empty strings are replaced with "0"
		if (this.number.isEmpty()) {
			this.number = "0";
		}
	}
	/**
	* Return the binary value of the variable
	*
	* @return the binary value in a string format.
	*/
	public String getValue()
	{
		return this.number;
	}
	/**
	* Adding two binary variables. For more information, visit <a href="https://www.wikihow.com/Add-Binary-Numbers"> Add-Binary-Numbers </a>.
	*
	* @param num1 The first addend object
	* @param num2 The second addend object
	* @return A binary variable with a value of <i>num1+num2</i>.
	*/
	public static Binary add(Binary num1,Binary num2)
	{
		// the index of the first digit of each number
		int ind1=num1.number.length()-1;
		int ind2=num2.number.length()-1;
		//initial variable
		int carry=0;
		String num3="";  // the binary value of the sum
		while(ind1>=0 ||  ind2>=0 || carry!=0) // loop until all digits are processed
		{
			int sum=carry; // previous carry
			if(ind1>=0){ // if num1 has a digit to add
				sum += (num1.number.charAt(ind1)=='1')? 1:0; // convert the digit to int and add it to sum
				ind1--; // update ind1
			}
			if(ind2>=0){ // if num2 has a digit to add
				sum += (num2.number.charAt(ind2)=='1')? 1:0; // convert the digit to int and add it to sum
				ind2--; //update ind2
			}
			carry=sum/2; // the new carry
			sum=sum%2;  // the resultant digit
			num3 =( (sum==0)? "0":"1")+num3; //convert sum to string and append it to num3
		}
		Binary result=new Binary(num3);  // create a binary object with the calculated value.
		return result;
		
	}
	
	/**
	* Multiplying two binary variables.
	*
	* @param num1 The first multiplicand object
	* @param num2 The second multiplicand object
	* @return A binary variable with a value of <i>num1*num2</i>.
	*/
	public static Binary multiply(Binary num1, Binary num2)
	{
		// If either operand is zero, result is zero
		if (num1.number.equals("0") || num2.number.equals("0")) {
			return new Binary("0");
		}
		
		Binary result = new Binary("0");
		Binary temp = new Binary(num1.number);
		
		// Multiply using shift-and-add method
		for (int i = num2.number.length() - 1; i >= 0; i--) {
			if (num2.number.charAt(i) == '1') {
				result = add(result, temp);
			}
			// Shift left (equivalent to multiplying by 2)
			temp = add(temp, temp);
		}
		
		return result;
	}
	
	/**
	* Bitwise AND operation on two binary variables.
	*
	* @param num1 The first operand object
	* @param num2 The second operand object
	* @return A binary variable with a value of <i>num1 & num2</i> (bitwise AND).
	*/
	public static Binary and(Binary num1, Binary num2)
	{
		// Pad the shorter number with leading zeros to match lengths
		int maxLen = Math.max(num1.number.length(), num2.number.length());
		String padded1 = padLeft(num1.number, maxLen);
		String padded2 = padLeft(num2.number, maxLen);
		
		String result = "";
		for (int i = 0; i < maxLen; i++) {
			char bit1 = padded1.charAt(i);
			char bit2 = padded2.charAt(i);
			result += (bit1 == '1' && bit2 == '1') ? "1" : "0";
		}
		
		return new Binary(result);
	}
	
	/**
	* Bitwise OR operation on two binary variables.
	*
	* @param num1 The first operand object
	* @param num2 The second operand object
	* @return A binary variable with a value of <i>num1 | num2</i> (bitwise OR).
	*/
	public static Binary or(Binary num1, Binary num2)
	{
		// Pad the shorter number with leading zeros to match lengths
		int maxLen = Math.max(num1.number.length(), num2.number.length());
		String padded1 = padLeft(num1.number, maxLen);
		String padded2 = padLeft(num2.number, maxLen);
		
		String result = "";
		for (int i = 0; i < maxLen; i++) {
			char bit1 = padded1.charAt(i);
			char bit2 = padded2.charAt(i);
			result += (bit1 == '1' || bit2 == '1') ? "1" : "0";
		}
		
		return new Binary(result);
	}
	
	/**
	* Helper method to pad a binary string with leading zeros to a specified length.
	*
	* @param binary The binary string to pad
	* @param length The target length
	* @return The padded binary string
	*/
	private static String padLeft(String binary, int length)
	{
		if (binary.length() >= length) {
			return binary;
		}
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < length - binary.length(); i++) {
			sb.append("0");
		}
		sb.append(binary);
		return sb.toString();
	}
}	
