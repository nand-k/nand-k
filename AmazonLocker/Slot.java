package LLD_Practice.AmazonLocker;

public class Slot {
    private Integer slotId;
    private Size size;
    private boolean isEmpty;
    private Integer pin=null;
    private Parcel parcel;

    public Slot(int slotId,Size size)
    {
        this.slotId=slotId;
        this.size=size;
        this.isEmpty=true;
    }

    public int getSlotId() {
        return slotId;
    }

    public Size getSize() {
        return size;
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public int getPin() {
        return this.pin;
    }

    protected void freeSlot()
    {
        this.parcel=null;
        this.isEmpty=true;
        this.pin=null;
    }

    protected void occupySlot(Parcel parcel,int pin)
    {
        this.parcel=parcel;
        this.pin=pin;
        this.isEmpty=false;
    }

    protected Parcel getParcel(){
        return this.parcel;
    }

}
