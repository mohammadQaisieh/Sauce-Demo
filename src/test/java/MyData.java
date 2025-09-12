import java.util.Random;

public class MyData {

    String [] FName = {"Jamal","Aya","Yousef","Ali","Joud"};

    String [] LName = {"Nail","Ayham","Tareq","Essa","Mohammad"};

    Random rand = new Random();

    int FNameLength = FName.length;
    int LNameLength = LName.length;

    String TheFirstName = FName[rand.nextInt(FNameLength)];
    String TheLastName = LName[rand.nextInt(LNameLength)];

    String Domain ="@gmail.com";

    int RandomNum = rand.nextInt(9632);

    String TheEmail = TheFirstName + TheLastName + RandomNum + Domain ;

    String TheTelephone = "+962792025962";

    String TheFax = "13698" ;

    String TheAddress = "Al Yasmine";

    String TheZipCode = "12345";

    int StateIndex = rand.nextInt(1,10);

    String TheName = TheFirstName + TheLastName + RandomNum ;
    String ThePassword = "P@$$woRd" ;

    String ExpectedSignUpMassage = "YOUR ACCOUNT HAS BEEN CREATED!";

    String ExpectedLogoutMessage = "Account Logout";

    String ExpectedLoginMessage = "My Account";




}
