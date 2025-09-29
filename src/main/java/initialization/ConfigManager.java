package initialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
	private static Properties properties;

	private static final String CONFIG_FILE = "src/main/resources/config.properties";

	static {

		properties = new Properties();

		try {
			FileInputStream input = new FileInputStream(CONFIG_FILE);
			properties.load(input);
			input.close();

		} catch (IOException e) {
			throw new RuntimeException("Failed to load configuration file: " + CONFIG_FILE, e);

		}

	}

	public static String getProperty(String key) {
		return properties.getProperty(key);
	}
	public static String getBaseUrl(){
		return properties.getProperty("base_url");
	}
	public static String getbrowser() {


		return properties.getProperty("browser");

	}

	public static String getTimeout(String timeout) {
		return properties.getProperty("timeout");

	}
	public static String getImplicitwait() {

		return properties.getProperty("implicit.wait");

	}
	public static String getExplicitwait() {
		return properties.getProperty("explicit.wait");

	}



}