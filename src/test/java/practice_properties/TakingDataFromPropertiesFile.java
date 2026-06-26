package practice_properties;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TakingDataFromPropertiesFile {

   public static void main(String[] args) throws IOException {
	
	   File cdp=new File("./src/test/resources/CommonData.properties");
       FileInputStream  fis=new FileInputStream(cdp); 
	   
	   Properties pf=new Properties();
       pf.load(fis);
       
       
         String i=pf.getProperty("id");
           
        System.out.println(i);
   
   }
}
