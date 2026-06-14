public class Owner {
    private String name;
    private String phone;
    private int id;
    private String address;

    public Owner(String name, String phone, int id, String address) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.address = address;
    }

    public String getName()    { return name; }
    public String getPhone()   { return phone; }
    public int getId()         { return id; }
    public String getAddress() { return address; }

    public void setName(String name)       { this.name = name; }
    public void setPhone(String phone)     { this.phone = phone; }
    public void setId(int id)              { this.id = id; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return "Owner{" +
                "name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", id=" + id +
                ", address='" + address + '\'' +
                '}';
    }
}