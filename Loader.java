import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Loader {

	public static void main(String[] args) {
		String infile = "city_temperature.csv";
		String outfile = "temps.sql";
		String splitBy = ",";
		
		
		try 
		{
			FileReader fr = new FileReader(infile);
			BufferedReader br = new BufferedReader(fr);
			FileWriter fw = new FileWriter(outfile);
			
			String line = br.readLine();
			while (line != null)
			{
				String[] data = line.split(splitBy);
				String outline = String.format("insert into temps values (\"%s\",\"%s\",\"%s\",\"%s\",%d,%d,%d,%1.1f);\n", data[0],data[1],data[2],data[3],Integer.parseInt(data[4]),Integer.parseInt(data[5]),Integer.parseInt(data[6]),Float.parseFloat(data[7]));
				fw.write(outline);
				line = br.readLine();
			}
			
			br.close();
			fw.close();
		}
		catch (IOException e)
		{
			System.out.println("File Error: \n" + e.toString());
		}

	}

}
