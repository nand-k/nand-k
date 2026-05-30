package LLD_Practice.AmazonLocker;

import java.util.*;

public class LockerManagementService {
    //zipcode->list of Locker
    Map<Integer, List<Locker>> lockers;
    private static final int MIN = 1000;
    private static final int MAX = 9999;
    private static final Random rand = new Random();

    //Active PIN -> parcelInfo

    private Map<Integer,ParcelLockerInfo> pinParcelLockerInfo= new HashMap<>();


    public LockerManagementService(Map<Integer,List<Locker>>lockers)
    {
        this.lockers=lockers;
    }

    public ParcelLockerInfo findAvailableLocker(int zipcode,Size size)
    {
        List<Locker> lockerList=lockers.get(zipcode);
        for(Locker locker:lockerList)
        {
            int slotId=locker.findAvailableSlot(size);
            if(slotId==-1) continue;
            return new ParcelLockerInfo(locker,slotId,zipcode);
        }
        System.out.println("Locker is not available for zipcode:"+zipcode);
        return null;
    }

    private int generateUniqueFourDigitInt() {
        int pin;
        do{
            pin=rand.nextInt(MAX - MIN + 1) + MIN;
        }
        while(pinParcelLockerInfo.containsKey(pin));

        return pin;
    }

    private void notifyCustomer(int pin,Customer customer,Parcel parcel)
    {
        customer.notify(pin,parcel.getId());
    }

    public void storeParcel(ParcelLockerInfo parcelLockerInfo,Parcel parcel,Customer customer)
    {
        int pin=generateUniqueFourDigitInt();
        parcelLockerInfo.getLocker().PutPackage(parcelLockerInfo.getSlotId(),parcel,pin);
        pinParcelLockerInfo.put(pin,parcelLockerInfo);
        notifyCustomer(pin,customer,parcel);
    }

    public Parcel getParcel(int pin)
    {
        if(!pinParcelLockerInfo.containsKey(pin))
        {
            System.out.println("Invalid pin");
            return null;
        }
        ParcelLockerInfo parcelLockerInfo=pinParcelLockerInfo.get(pin);
        Parcel parcel= parcelLockerInfo.getLocker().getPackage(parcelLockerInfo.getSlotId(),pin);
        System.out.println("Parcel Picked by customer from locker:"+parcelLockerInfo.getLocker().getLockerId()+" slotId:"+parcelLockerInfo.getSlotId());
        pinParcelLockerInfo.remove(pin);
        return parcel;
    }

}
