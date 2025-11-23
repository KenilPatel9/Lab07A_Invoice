public class CustomerAddress {
    private String name, street, city, state, zip;

    public CustomerAddress(String name, String street, String city, String state, String zip) {
        this.name = name;
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    public String toString() {
        return name + "\n" + street + "\n" + city + ", " + state + " " + zip;
    }
}
