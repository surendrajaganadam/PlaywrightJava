package TestCases;

import utils.PropertyUtils;

public class FinalClass {

    public static void main() throws Exception {
        PropertyUtils pr = new PropertyUtils();
        System.out.println(pr.readProperty("src/test/resources/config.properties", "username"));
        System.out.println(pr.readProperty("src/test/resources/config.properties", "password"));

    }
}
