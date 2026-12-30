
public class Reading 
{
	public static int count;
	
	public String Region;
	public String Country;
	public String State;
	public String City;
	public int Month;
	public int Day;
	public int Year;
	public double AvgTemp;
	public Reading next = null;
	
	public Reading()
	{
		count++;
	}
	
	public Reading(String Re, String Ct, String St, String Ci,int m,int d,int y,double t)
	{
		Region = Re;
		Country = Ct;
		State = St;
		City = Ci;
		Month = m;
		Day = d;
		Year = y;
		AvgTemp = t;
		count++;
	}

	
}

