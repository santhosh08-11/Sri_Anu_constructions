package Rohil.Sri_Anu_Constructions;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * 
 */
public class locators {
	@FindBy(xpath = "//a[@aria-label='Facebook']")
	public WebElement hface;
	@FindBy(xpath ="//a[@aria-label='Instagram']" )
	public WebElement hinsta;
	@FindBy(xpath ="//a[@aria-label='LinkedIn']")
	public WebElement hlinked;
	@FindBy(xpath ="//a[@aria-label='whatsApp']")
	public WebElement hwhats;
	@FindBy(xpath = "//a[@href='tel:+91']")
	public WebElement phnno;
	@FindBy(linkText = "Home")
	public WebElement home;
	@FindBy(linkText = "Services")
	public WebElement services;
	@FindBy(linkText = "Gallery")
	public WebElement gallery;
	@FindBy(linkText = "Need To Know")
	public WebElement need;
	@FindBy(linkText = "Contact")
	public WebElement contact;
	@FindBy(linkText = "Get Started")
	public WebElement getstarted;
	//h3[text()='COMMERCIAL WORKS']/following :: p/ following :: ul/ following :: div /child::a[text()='VIEW MORE']
	//@FindBy(xpath = "//a[text()='VIEW MORE'] / parent :: div /preceding-sibling ::ul/preceding-sibling :: p/ preceding-sibling :: h3[text()='COMMERCIAL WORKS']")
	@FindBy(xpath = "/html/body/section[3]/div/div[1]/div[2]/a")
	public WebElement cwviewmore;
	//@FindBy(xpath = "//a[text()='VIEW MORE'] / parent :: div /preceding-sibling ::ul/preceding-sibling :: p/ preceding-sibling :: h3[text()='RESIDENTIAL BUILDINGS']")
	@FindBy(xpath = "/html/body/section[3]/div/div[2]/div[2]/a")
	public WebElement rbviewmore;
	//@FindBy(xpath = "//a[text()='VIEW MORE'] / parent :: div /preceding-sibling ::ul/preceding-sibling :: p/ preceding-sibling :: h3[text()='PRE-ENGINEERED BUILDINGS']")
	@FindBy(xpath = "/html/body/section[3]/div/div[3]/div[2]/a")
	public WebElement pebviewmore;
	@FindBy(xpath = "//a[text()='VIEW MORE ']")
	public WebElement viewmore;
	@FindBy(xpath = "//h4[text()='Contact Us']")
	public WebElement contactus;
	@FindBy(xpath = "//h4[text()='Mail Us']")
	public WebElement mailus;
	@FindBy(xpath = "//h4[text()='Reach Us']")
	public WebElement reachus;
	@FindBy(xpath = "//i[@class='fa-brands fa-facebook-f']/parent :: a/parent :: div[@class='footer-social']")
	public WebElement ffacebook;
	@FindBy(xpath = "//i[@class='fa-brands fa-instagram']/parent :: a/parent :: div[@class='footer-social']")
	public WebElement finsta;
	@FindBy(xpath = "//i[@class='fa-brands fa-x-twitter']/parent :: a/parent :: div[@class='footer-social']")
	public WebElement fx;
	@FindBy(xpath = "//i[@class='fa-brands fa-linkedin-in']/parent :: a/parent :: div[@class='footer-social']")
	public WebElement flinkedin;
	@FindBy(xpath = "//i[@class='fa-brands fa-medium']/parent :: a/parent :: div[@class='footer-social']")
	public WebElement fmedium;
	@FindBy(xpath = "//i[@class='fa-brands fa-quora']/parent :: a/parent :: div[@class='footer-social']")
	public WebElement fquora;
	//div[@class='footer-social']/child:: div / child :: a /i[@class='fa-brands fa-quora']
	@FindBy(xpath = "/html/body/section[5]/div/div[2]/div[2]/div[3]/button")
	public WebElement marriageviewmore;
	@FindBy(xpath = "/html/body/section[5]/div/div[2]/div[2]/div[3]/button")	
	public WebElement hospital_viewmore;
	@FindBy(xpath = "/html/body/section[5]/div/div[2]/div[3]/div[3]/button")
	public WebElement hotelsviewmore;
	@FindBy(xpath = "/html/body/section[6]/div/div[2]/div[1]/div[3]/button")
	public WebElement warehouseviewmore;
	@FindBy(xpath = "/html/body/section[6]/div/div[2]/div[2]/div[3]/button")
	public WebElement workshopviewmore;
	@FindBy(xpath = "/html/body/section[6]/div/div[2]/div[3]/div[3]/button")
	public WebElement poultryviewmore;
	@FindBy(xpath = "/html/body/section[7]/div/div[2]/div[1]/div[3]/button")
	public WebElement individualvillasviewmore;
	@FindBy(xpath = "/html/body/section[7]/div/div[2]/div[2]/div[3]/button")
	public WebElement apartmentviewmore;
	@FindBy(xpath = "/html/body/section[7]/div/div[2]/div[3]/div[3]/button")
	public WebElement bunglowviewmore;
	@FindBy(xpath = "/html/body/section[8]/div/div[2]/div[1]/div[3]/button")
	public WebElement flooringviewmore;
	@FindBy(xpath = "/html/body/section[8]/div/div[2]/div[2]/div[3]/button")
	public WebElement paintingviewmore;
	@FindBy(xpath = "/html/body/section[8]/div/div[2]/div[3]/div[3]/button")
	public WebElement maintenanceviewmore;
	@FindBy (xpath = "//*[text()='OTHER SERVICES »']")
	public WebElement gotherservice;
	@FindBy(xpath = "//*[text()='COMMERCIAL WORKS »']")
	public WebElement gcommercialworks;
	@FindBy(xpath = "//*[text()='RESIDENTIAL BUILDINGS »']")
	public WebElement gresidentalbuildings;
	@FindBy(xpath = "//*[text()='PRE-ENGINEERED BUILDINGS »']")
	public WebElement gpreengineered;
	@FindBy(xpath = "//input[@placeholder='Name']")
	public WebElement name;
	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement email;
	@FindBy(xpath = "//input[@placeholder='Phone']")
	public WebElement phone;
	@FindBy(xpath = "//textarea[@placeholder=\"Message\"]")
	public WebElement message;
	@FindBy(xpath = "//button[text()='SEND NOW']")
	public WebElement sendnow;
	@FindBy(xpath = "/html/body/section[7]/div/div[2]/div/span[2]")
	public WebElement dot1;
	@FindBy(xpath = "/html/body/section[7]/div/div[2]/div/span[3]")
	public WebElement dot2;
}	


