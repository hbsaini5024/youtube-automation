package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import drivers.BaseTest;
import pages.HomePage;

public class HomeTest extends BaseTest{
	
	protected HomePage home;
	
	@Test(priority=1)
	public void makeInstance() {
		home = new HomePage(driver);
	}
	
	@Test(priority=2)
	public void launchYoutube() {
		
//		HomePage home = new HomePage(driver);
//		home.goToYoutube();
		
	}
	
	@Test(dependsOnMethods = "launchYoutube")
	public void getSubscribers() throws InterruptedException {
		
		home.searchAndClickChannelName("Haste Raho");
		
		Thread.sleep(4000);
		
		String subscribers = home.getChannelSubscribers("Haste Raho");
		System.out.print(subscribers);
		
		home.doChannelSubscribe();
	}
	
	@Test(dependsOnMethods = "launchYoutube",enabled=false)
	public void searchFunctionality() throws InterruptedException {
		
		Assert.assertTrue(home.isSearchBarVisible(), "Search Bar is not Visible");
		home.searchAndClickVideo("Hair Song");
	}
	
	@Test(dependsOnMethods = "searchFunctionality",enabled=false)
	public void playAndPauseVideo() throws InterruptedException {
		
		home.playAndPauseVideo();
		Thread.sleep(5000);
		home.playAndPauseVideo();
	}
	
	
	

}
