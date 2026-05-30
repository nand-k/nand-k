package LLD_Practice.AmazonLocker;

public class Customer {
    private int id;
    private int zipcode;
    private Integer pin=null;

    public Customer(int id,int zipcode)
    {
        this.id=id;
        this.zipcode=zipcode;
    }
    public Parcel orderParcel(int parcelId, Size size)
    {
        return new Parcel(parcelId,size,this.zipcode,this.id);
    }

    public void notify(int pin,int parcelId)
    {
        this.pin=pin;
        System.out.println("Pin received to userId:"+id+" for parcelId:"+parcelId);
    }

    public int getPin()
    {
        return pin;

    }

}
