
public class LinkedList 
{
	public Reading head = null;
	public Reading tail = null;
    int maxYears = 26;

	
	public void add(Reading r)
	{
		if (head == null)
		{
			head = r;
			tail = r;
		}
		else
		{
		tail.next = r;
		tail = tail.next;
		}
	}
	
	public Reading findMaxTemp()
	{
		Reading max = head;
		Reading current = head;
		
		while (current != null)
		{
			if (current.AvgTemp > max.AvgTemp)
			{
				max = current;
			}
			current = current.next;
			
			
		}
		
		
		
		return max;
	}
	
	public Reading findMinTemp()
	{
		Reading min = head;
		Reading current = head;
		
		while (current != null )
		{
			if ((current.AvgTemp < min.AvgTemp) && (current.AvgTemp != -99))
			{
				min = current;
			}
			current = current.next;
			
			
		}
		
		
		
		return min;
	}
	
	public Reading findMaxYear()
	{
		Reading max = head;
		Reading current = head;
		
		while (current != null)
		{
			if (current.Year > max.Year)
			{
				max = current;
			}
			current = current.next;
			
			
		}
		
		
		
		return max;
	}
	

	
	public int countTemp(double t)
	{
		int tCount = 0;
		Reading current = head;
		
		while (current != null )
		{
			if (current.AvgTemp == t)
			{
				tCount++;
			}
			current = current.next;
			
			
		}
		
		
		return tCount;
	}
	
	
	public int delTemp(double t)
	{
	int tCount = 0;
	
	while(head.AvgTemp == t)
	{
	tCount++;
	Reading.count--;
	head = head.next;
	}
	System.out.println(tCount + " bad at head");
	Reading current = head;
	Reading previous = head;
	while(current != null)
	{
	previous = current;
	current = current.next;
	while((current != null) && (current.AvgTemp == t))
	{
	tCount++;
	Reading.count--;
	current = current.next;
	}
	previous.next = current;
	}
	return tCount;
	}
	

	

	 public void WorldAvgByYear()
	    {
	        
	        Reading current = head;
	        double[] totals = new double[maxYears];
	        int[] counts = new int[maxYears];
	        double[] avg = new double[maxYears];
	        int startYear = 1995;
	        
	        while(current != null)
	        {
	        	if(current.Country.equals("US"))
            {
	        	int index = current.Year - startYear;
	        	totals[index] += current.AvgTemp;
	        	counts[index]++;
            }
	        	current = current.next;
	        }
	       for (int i = 0; i < maxYears; i++)
	       {
	    	   avg[i] = totals[i]/counts[i];
	       }

	   
	        System.out.println("\nWorld Temps");
	        System.out.println("Year - Average");
	        System.out.println("**************");
	        for(int x = 0;  x < maxYears; x++)
	        {
	            System.out.println((x + startYear) + " - " + avg[x]);
	        }
	    }
	 
	    public void USAvgByYear()
	    {
	        Reading current = head;
	        double[] totals = new double[maxYears];
	        int[] counts = new int[maxYears];
	        double[] avg = new double[maxYears];
	        int startYear = 1995;
	        
	        
	        while(current != null)
	        { 
	        	{
		        	int index = current.Year - startYear;
		        	totals[index] += current.AvgTemp;
		        	counts[index]++;
		        	
		        }
	        	current = current.next;

		       for (int i = 0; i < maxYears; i++)
		       {
		    	   avg[i] = totals[i]/counts[i];
		       }
	        }
	        
	        System.out.println("\nUS Temps");
	        System.out.println("Year - Average");
	        System.out.println("**************");
	        for(int x = 0;  x < maxYears; x++)
	        {
	            System.out.println((x + startYear) + " - " + avg[x]);
	        }
	        
	    }


}
