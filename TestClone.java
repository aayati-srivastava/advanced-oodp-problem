class Address implements Cloneable {
    String city;

    public Address(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Address [city=" + city + "]";
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class Person implements Cloneable {
    String name;
    Address address;

    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Shallow clone
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // shallow copy
    }

    // Deep clone
    public Person deepClone() throws CloneNotSupportedException {
        Person cloned = (Person) super.clone();
        cloned.address = (Address) address.clone(); // deep copy of Address
        return cloned;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", " + address + "]";
    }
}

public class TestClone {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address addr = new Address("Delhi");
        Person p1 = new Person("Alice", addr);

        // Shallow copy
        Person p2 = (Person) p1.clone();
        // Deep copy
        Person p3 = p1.deepClone();

        // Modifying address
        p2.address.city = "Mumbai";

        System.out.println("Original: " + p1);      // address changed for shallow copy
        System.out.println("Shallow Clone: " + p2); // address changed for shallow clone
        System.out.println("Deep Clone: " + p3);    // address remains 'Delhi' in deep clone
    }
}
