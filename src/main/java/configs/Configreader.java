package configs;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configreader {

  private static Properties prop = new Properties();

  static{
      try {
          FileInputStream fis = new FileInputStream("src/test/Resources/env/env.properties");
          prop.load(fis);
      } catch (IOException e) {
          System.out.println("File not found");
          throw new RuntimeException(e);

      }
  }

  public static String getProperty(String key){
      return prop.getProperty(key);

    }

}
