import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class TestJamal extends MyData {


   WebDriver driver = new EdgeDriver();

   String TheWebsite = "https://automationteststore.com/";

   String SignUp = "https://automationteststore.com/index.php?rt=account/create";


   @BeforeTest
    public void TheWebsite (){

       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
       driver.get(TheWebsite);

   }


   @Test (priority = 1)
    public void SignupTest () throws InterruptedException {

       driver.navigate().to(SignUp);

       WebElement FirstName = driver.findElement(By.id("AccountFrm_firstname"));
       WebElement LastName = driver.findElement(By.id("AccountFrm_lastname"));
       WebElement Email = driver.findElement(By.id("AccountFrm_email"));
       WebElement Telephone = driver.findElement(By.id("AccountFrm_telephone"));
       WebElement Fax = driver.findElement(By.id("AccountFrm_fax"));
       WebElement AddressOne = driver.findElement(By.id("AccountFrm_address_1"));
       WebElement ZipCode = driver.findElement(By.id("AccountFrm_postcode"));
       WebElement Country = driver.findElement(By.id("AccountFrm_country_id"));
       WebElement State = driver.findElement(By.id("AccountFrm_zone_id"));
       WebElement City = driver.findElement(By.id("AccountFrm_city"));

       Select TheSelectCountry = new Select(Country);
       Select TheSelectState = new Select(State);

       TheSelectCountry.selectByIndex(108);
       Thread.sleep(2000);
       TheSelectState.selectByIndex(StateIndex);

       List <WebElement> AllTheState = State.findElements(By.tagName("option"));

       String TheCity = AllTheState.get(StateIndex).getText();

       //Actions
      FirstName.sendKeys(TheFirstName);
      LastName.sendKeys(TheLastName);
      Email.sendKeys(TheEmail);
      Telephone.sendKeys(TheTelephone);
      Fax.sendKeys(TheFax);
      AddressOne.sendKeys(TheAddress);
      ZipCode.sendKeys(TheZipCode);
      City.sendKeys(TheCity);

      WebElement LoginName = driver.findElement(By.id("AccountFrm_loginname"));
      WebElement Password = driver.findElement(By.id("AccountFrm_password"));
      WebElement ConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));

      LoginName.sendKeys(TheName);
      Password.sendKeys(ThePassword);
      ConfirmPassword.sendKeys(ThePassword);

      WebElement AgreePolicy = driver.findElement(By.id("AccountFrm_agree"));
      AgreePolicy.click();

      WebElement Continue = driver.findElement(By.cssSelector(".btn.btn-orange.pull-right.lock-on-click"));
      Continue.click();

      Thread.sleep(2000);

      String ActualSignUpMassage = driver.findElement(By.className("maintext")).getText();

      Assert.assertEquals(ActualSignUpMassage, ExpectedSignUpMassage);

   }

   @Test (priority = 2)
   public void LogoutTest (){

       WebElement Logout_Button =  driver.findElement(By.linkText("Logoff"));
       Logout_Button.click();

      boolean Actual = driver.getPageSource().contains(ExpectedLogoutMessage);

      Assert.assertEquals(Actual,true);
   }

   @Test(priority = 3)
    public void LoginTest () throws InterruptedException {

       WebElement LoginPage = driver.findElement(By.cssSelector("ul[id='customer_menu_top'] li a"));
       LoginPage.click();

       WebElement LoginName = driver.findElement(By.id("loginFrm_loginname"));
       WebElement Password = driver.findElement(By.cssSelector("#loginFrm_password"));

       LoginName.sendKeys(TheName);
       Password.sendKeys(ThePassword);

       Thread.sleep(2000);

       WebElement LoginButton = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
       LoginButton.click();

       boolean ActualForLogin = driver.getPageSource().contains(ExpectedLoginMessage);
       Assert.assertEquals(ActualForLogin , true);


   }

   @Test (priority = 4)
    public void AddItemsToTheCart (){

       driver.navigate().to("https://automationteststore.com/");

       List <WebElement> Items = driver.findElements(By.className("prdocutname"));
       int itemLength = Items.size();
       int RandomItem = rand.nextInt(itemLength);

       Items.get(RandomItem).click();

       System.out.println(driver.getCurrentUrl());



   }





    }

  





