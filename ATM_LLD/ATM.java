package LLD_Practice.ATM_LLD;

import jdk.jfr.Timestamp;

import java.util.*;

class ATM {
     Integer atmId;
     Address address;
     CashHandler cashHandler;
     Display display;
     KeyPad keyPad;
     BankService bankService;
     CardInfo cardInfo;
     CardScanner cardScanner;


     Float checkBalance()
     {
         int pin=keyPad.userInput();
         cardInfo=cardScanner.scanCard();
         bankService=BankServiceFactory.getBankService(cardInfo.BankName);
         return bankService.checkBalance(pin,cardInfo);
     }

     void withDrawBalance(int amount)
     {
         int pin=keyPad.userInput();
         Float availableBal= checkBalance();
         if(availableBal<amount)
         {
             display.display("low Balance");
         }

         Transaction transaction=new Transaction();
         transaction.amount=amount;
         transaction.timestamp=System.currentTimeMillis();

         if(bankService.completeTransaction(transaction,cardInfo))
         {
             cashHandler.withDrawCash(amount);
             display.display("Collect your cash");
         }
         else{
             display.display("Try again");
         }
     }

     void depositMoney()
     {
         int pin=keyPad.userInput();
         cardInfo=cardScanner.scanCard();
         if(bankService.verifyAuthenticationOfUser(pin,cardInfo))
         {
             cashHandler.addCash();
         }
     }
}

class CardScanner{
    CardInfo scanCard()
    {
        //scan the card and then return info of card
        return new CardInfo();
    }
}

class Address
{
    String place_name;
    Integer zipcode;
    String city;
}

class CashHandler
{
    Map<CashType,List<Cash>> cashCollection;
    void withDrawCash(int amount)
    {
        //with draw logic
        //remove totalSum of cash equal to amount from cashCollection based on any particular strategy
    }
    List<Cash> scanCash()
    {
        //scan physical cash and get info
        return new ArrayList<>();
    }
    void addCash()
    {
        List<Cash> cash=scanCash();
        //add these cash into cashCollection


    }
}
enum CashType
{
    HUNDRED,TWO_HUNDRED,FIVE_HUNDRED
}

class Cash{
    CashType cashType;
    Integer serialNumber;
}

class Display
{
    void display(String message)
    {
        //display this message
    }
}

class KeyPad
{
    Integer userInput()
    {
        Integer input=0;
        //take input from user
        return input;
    }
}

interface BankService
{
    public boolean verifyAuthenticationOfUser(int pin,CardInfo cardInfo);
    public boolean completeTransaction(Transaction transaction,CardInfo cardInfo);
    public Float checkBalance(int pin,CardInfo cardInfo);

}

class BankServiceA implements BankService{
    public boolean verifyAuthenticationOfUser(int pin,CardInfo cardInfo)
    {
        //verify card and pin
        return true;
    }

    public boolean completeTransaction(Transaction transaction,CardInfo cardInfo)
    {
        //update the balance in the user account based on card info
        return true;
    }
    public Float checkBalance(int pin,CardInfo cardInfo)
    {
        //check the balance
        return 0.0F;
    }
}
class BankServiceB implements BankService{
    public boolean verifyAuthenticationOfUser(int pin,CardInfo cardInfo)
    {
        //verify card and pin
        return true;
    }

    public boolean completeTransaction(Transaction transaction,CardInfo cardInfo)
    {
        //update the balance in the user account based on card info
        return true;
    }
    public Float checkBalance(int pin,CardInfo cardInfo)
    {
        //check the balance
        return 0.0F;
    }
}


class BankServiceFactory
{
    static BankService getBankService(String bankName)
    {
        BankService bankService=null;
        switch (bankName)
        {
            case "A":
                bankService= new BankServiceA();
                break;

            case "B":
                bankService= new BankServiceB();
                break;
            default:
                System.out.println("Bank"+bankName+" is not Supported");

        }
        return bankService;
    }
}

class CardInfo
{
    int cardNumber;
    int cvv;
    String nameOnCard;
    String ExpirationDateAndMonth;
    CardType cardType;
    String BankName;
}

enum CardType
{
    DEBIT,CREDIT
}

class Transaction
{
    int amount;
    long timestamp;
}
class DepositTransaction extends Transaction
{
    int toAccount;
}