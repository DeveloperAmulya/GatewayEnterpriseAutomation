package com.gatewayenterprise.constants;

public final class FrameworkConstants {

    //this is a constructor 
    private FrameworkConstants(){
        //it is private because it prevent object creation 
    }

    //project path 
    public static final String PROJECT_PATH = System.getProperty("user.dir");

    public static final String CONFIG_FILE_PATH = PROJECT_PATH + "/src/test/resources/config/config.properties";

    public static final String TESTDATA_PATH = PROJECT_PATH + "/src/test/resources/testdata/";

    public static final String REPORT_PATH = PROJECT_PATH + "/reports/";

    public static final String SCREENSHOT_PATH = PROJECT_PATH + "/screenshots/";

    public static final String DOWNLOAD_PATH = PROJECT_PATH + "/downloads/";

    public static final String ALLURE_RESULTS_PATH = PROJECT_PATH + "/allure-results/";

    public static final String ALLURE_REPORT_PATH  = PROJECT_PATH + "/allure-report/";
/* 
    //waits commenting this becz adding same in config.properties

    public static final int IMPLICIT_WAIT = 10;

    public static final int EXPLICIT_WAIT = 20 ;

    public static final int PAGE_LOAD_TIMEOUT = 30;

    //retry count 

    public static final int RETRY_COUNT = 3;

*/
    //browsers

    public static final String CHROME = "chrome";

    public static final String FIREFOX = "firefox";

    public static final String EDGE = "edge";


}
