package Utility;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyFileReader {

	public static String properties(String Key) {
		String property = null;
		try {
			FileInputStream fileInputStream = new FileInputStream("src/test/resources/config.properties");
			Properties properties = new Properties();
			properties.load(fileInputStream);
			property = properties.getProperty(Key);
			return property;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return property;
	}
}
