package practice_properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakingDataFromJson {

	public static void main(String[] args) throws IOException {
		File ff=new File("./src/test/resources/CommonData.json");
	    FileInputStream fis=new FileInputStream(ff);
	    int i; String content;
	    while((i=fis.read())!=-1){
	    	   
	    }
		JSONObject jof=new JSONObject();
		
		
	}
}
