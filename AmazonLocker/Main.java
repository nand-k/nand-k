package LLD_Practice.AmazonLocker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    private static Map<Integer, Slot> createSlots() {
        Map<Integer, Slot> map = new HashMap<>();
        map.put(1, new Slot(1, Size.SMALL));
        map.put(2, new Slot(2, Size.MEDIUM));
        map.put(3, new Slot(3, Size.LARGE));
        return map;
    }

    private static List<Locker> getLockerList()
    {
        List<Locker> lockerList= new ArrayList<>();
        lockerList.add(new Locker(1,createSlots()));
        lockerList.add(new Locker(2,createSlots()));
        return lockerList;
    }
    public static void main(String[] args) {


        String s1="vi";
        //locker available at each zipcode;
        Map<Integer,List<Locker>> lockers= new HashMap<>();
        lockers.put(201301,getLockerList());
        lockers.put(201302,getLockerList());
        lockers.put(201303,getLockerList());

        LockerManagementService service= new LockerManagementService(lockers);

        Customer customer1=new Customer(1,201301);
        Customer customer2=new Customer(2,201301);

//        DeliveryAgent deliveryAgent1=new DeliveryAgent(1,201301);

        //order placed
        Parcel parcel1=customer1.orderParcel(12,Size.MEDIUM);
        Parcel parcel2=customer1.orderParcel(10,Size.SMALL);

        //find locker
        ParcelLockerInfo parcelLockerInfo1=service.findAvailableLocker(parcel1.getZipcode(),parcel1.getSize());
        service.storeParcel(parcelLockerInfo1,parcel1,customer1);
        service.getParcel(870);
        service.getParcel(customer1.getPin());
        service.getParcel(customer1.getPin());



    }
}
