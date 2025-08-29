package swaglabs.GenericUtilities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class JavaUtility
{
	/**
	 * This method will generate random number and return it to the caller
	 * @param range
	 * @return
	 */
	public int getRandomNumber(int range)
	{
		Random r = new Random();
		return r.nextInt(range);
	}
	
	
	/**
	 * This method will capture the current system date and returns to the caller
	 * @return
	 */
	public String getSystemDate()
	{
		Date d = new Date();
		SimpleDateFormat s = new SimpleDateFormat("dd-MM-yy_hh-mm-ss");
		String date = s.format(d);
		return date;
	}

}
