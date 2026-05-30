package LLD_Practice.AmazonLocker;

import java.util.Map;

public class Locker {
    private final int lockerId;
    private  Map<Integer,Slot> slots;
    public Locker(int lockerId,Map<Integer,Slot> slots)
    {
        this.lockerId=lockerId;
        this.slots=slots;

    }

    public boolean PutPackage(int slotId,Parcel parcel,int pin)
    {
        slots.get(slotId).occupySlot(parcel,pin);
        System.out.println("Package placed in lockerId:"+this.lockerId +"slotId:"+slotId);
        return true;
    }

    public Parcel getPackage(int slotId,int pin)
    {
        if(slots.get(slotId).getPin()!=pin)
        {
            System.out.println("Wrong Pin..");
            return null;
        }

        System.out.println("package taken successfully");
        Parcel storedParcel=slots.get(slotId).getParcel();
        slots.get(slotId).freeSlot();
        return storedParcel;
    }

    public int getLockerId()
    {
        return this.lockerId;
    }

    public int findAvailableSlot(Size size)
    {
        for (Map.Entry<Integer, Slot> entry : slots.entrySet()) {
            Slot slot = entry.getValue();
            if (slot.getSize() == size && slot.isEmpty()) {
                return entry.getKey();
            }
        }
        return -1;
    }

}
