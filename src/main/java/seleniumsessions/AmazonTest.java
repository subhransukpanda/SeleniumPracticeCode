package seleniumsessions;

public class AmazonTest {

	public static void main(String[] args) {

		String browserName = "chrome";

		BrowserUtil brUtil = new BrowserUtil();
		brUtil.launchBrowser(browserName);
		brUtil.enterUrl("https://www.amazon.com");
		String actTitle = brUtil.getPageTitle();
		System.out.println("Act title is: "+actTitle);
		if(actTitle.contains("Amazon")) {
			System.out.println("Correct title");
		}else {
			System.out.println("Incorrect title");
		}
		String actUrl = brUtil.getPageUrl();
		System.out.println("Actual url is : "+actUrl);
		if(actUrl.contains("amazon")) {
			System.out.println("Correct URL");
		}else {
			System.out.println("Incorrect URL");
		}
		brUtil.quitBrowser();

	}

}
