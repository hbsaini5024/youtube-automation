package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		
		this.driver = driver;
	}
	
	By searchBox = By.xpath("//input[@name='search_query']");
	By playPauseButton = By.xpath("//div[@class='ytp-left-controls']/child::button");
	By channelSubscribers = By.xpath("//div[@id='page-header']/descendant::yt-content-metadata-view-model/div[2]/span[1]");
	By channelSubscriberButton = By.xpath("//div[text()='Subscribe']/parent::button");
	
	
	public void goToYoutube() {
		
		driver.get("https://www.youtube.com/");
		
	}
	
	public Boolean isSearchBarVisible() {
		
		return driver.findElement(searchBox).isDisplayed();
		
	}
	
	public void searchAndClickChannelName(String channel) {
		WebElement search = driver.findElement(searchBox);
		search.sendKeys(channel);
		
		search.sendKeys(Keys.ENTER);
	}
	
	
	
	public void searchAndClickVideo(String title) throws InterruptedException {
		
		WebElement search = driver.findElement(searchBox);
		search.sendKeys(title);
		
		search.sendKeys(Keys.ENTER);
		
		Thread.sleep(3000);
		
		List<WebElement> elements = driver.findElements(By.xpath("//a[@id='video-title']/child::yt-formatted-string"));
		
		for(WebElement element : elements) {
			
			if(element.getText().contains("Hair (Full Video)  Karan Aujla | Deep Jandu I Latest Punjabi Songs 2019")) {
				element.click();
				break;
			}
		}
		
		
	}
	
	public void playAndPauseVideo() {
		
		driver.findElement(playPauseButton).click();
	}

	public String getChannelSubscribers(String channelName) throws InterruptedException {
		
		System.out.println(channelName);
		
		String xpath1 = "//yt-formatted-string[@id=\"text\" and text()="+channelName+"]";
		String xpath2 = "//yt-formatted-string[@id=\"text\" and text()="+channelName+"]/ancestor::div[@id='info-section']/preceding-sibling::div";
		String xpath3 = "(//div[@id='avatar-section'])[1]";
		
		driver.findElement(By.xpath(xpath3)).click();
		Thread.sleep(3000);
		
		String subscribers = driver.findElement(channelSubscribers).getText();
		
		return subscribers;
		
	}
	
    public void doChannelSubscribe() throws InterruptedException {

		driver.findElement(channelSubscriberButton).click();
	}
	
}
