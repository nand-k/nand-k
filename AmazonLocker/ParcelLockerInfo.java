package LLD_Practice.AmazonLocker;

public class ParcelLockerInfo {
    private final int slotId;
    private final int zipcode;
    private Locker locker;
    public ParcelLockerInfo(Locker locker,int slotId,int zipcode)
    {
        this.locker=locker;
        this.slotId=slotId;
        this.zipcode=zipcode;
    }

    public int getSlotId() {
        return slotId;
    }

    public int getZipcode() {
        return zipcode;
    }

    public Locker getLocker() {
        return locker;
    }
}
