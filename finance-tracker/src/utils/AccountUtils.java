package utils;

public class AccountUtils {
    private static int accountNumberProvider;

    public static int generateAccountNumber(){
        return accountNumberProvider += 1;
    }
}
