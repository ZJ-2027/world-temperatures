import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class WorldTemps 
{
	public static void main(String[] args) 
	{
		LinkedList ll = new LinkedList();
		String filename = "city_temperature.csv";
		init(filename, ll);
		
		System.out.println("Deleted " + ll.delTemp(-99.0) + " Readings\n");
		
		System.out.println("Total Readings: " + Reading.count);
		
		Reading max = ll.findMaxTemp();
		
		System.out.printf("Max temp: %1.1f\n%s: %s - %s\n%d/%d/%d\n\n", max.AvgTemp, max.Country, max.State, max.City,max.Month,max.Day, max.Year);

		Reading min = ll.findMinTemp();
		System.out.printf("Min temp: %1.1f\n%s: %s - %s\n%d/%d/%d\n\n", min.AvgTemp, min.Country, min.State, min.City,min.Month,min.Day, min.Year);
		
		int tCount = ll.countTemp(-99.0);
		System.out.println("Bad data: " + tCount);
		
		//max == ll.findMaxYear();
		//System.out.printf("");
		
		ll.WorldAvgByYear();
		ll.USAvgByYear();

		
	}

	public static void init(String filename, LinkedList ll)
	{
				String line = "";
				String splitBy = ",";
				try
			{
				FileReader fr = new FileReader(filename);
				BufferedReader br = new BufferedReader(fr);
				
				while(((line = br.readLine()) != null))
			{
					
				String[] data = line.split(splitBy);

				Reading r = new Reading();
				r.Region = data[0];
				r.Country = data[1];
				r.State = data[2];
				r.City = data[3];
				r.Month = Integer.parseInt(data[4]);
				r.Day = Integer.parseInt(data[5]);
				r.Year = Integer.parseInt(data[6]);
				r.AvgTemp = Double.parseDouble(data[7]);
				
				ll.add(r);

			}
				br.close();
			}
				catch(IOException e)
			{
				System.out.println("File Error: " + filename);
			}
		}
	
	
	
	
	
}
