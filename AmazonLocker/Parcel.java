package LLD_Practice.AmazonLocker;

public class Parcel {
    private int id;
    private Size size;
    private int zipcode;
    private int customerId;

    public Parcel(int id, Size size, int zipcode,int customerId)
    {
        this.id=id;
        this.size=size;
        this.zipcode=zipcode;
        this.customerId=customerId;
    }

    public int getId() {
        return id;
    }

    public Size getSize() {
        return size;
    }

    public int getZipcode() {
        return zipcode;
    }
    public int getCustomerId()
    {
        return customerId;
    }
}
