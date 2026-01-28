package FrameWork;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private static Properties properties;
	static {
		try {
			FileReader filereader = new FileReader("src/test/resources/config.properties");
			properties = new Properties();
			properties.load(filereader);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static String getUrl() {
		return properties.getProperty("url");
	}
}
