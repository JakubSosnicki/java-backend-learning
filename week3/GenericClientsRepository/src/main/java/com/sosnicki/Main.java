import com.sosnicki.Customer;
import com.sosnicki.InMemoryRepository;
import com.sosnicki.Supplier;

void main() {
    Customer customer1 = new Customer(1, "Anna", "anna@example.com");
    Customer customer2 = new Customer(2, "Jan", "naj@example.com");
    Customer customer3 = new Customer(3, "Maria", "riama@example.com");

    InMemoryRepository<Customer> customersRepository = new InMemoryRepository<>();
    customersRepository.save(customer1);
    customersRepository.save(customer2);
    customersRepository.save(customer3);

    if (customersRepository.findById(2).isEmpty()) {
        System.out.println("Customer not found");
    } else {
        System.out.println("Customer found");
    }

    if(customersRepository.deleteById(3)){
        System.out.println("Customer deleted");
    } else {
        System.out.println("Customer doesn't exist");
    }

    System.out.println(customersRepository.findAll().toString());



    Supplier supplier1 = new Supplier(1,"FLIX");
    Supplier supplier2 = new Supplier(2,"Commerce");

    InMemoryRepository<Supplier> supplierRepository = new InMemoryRepository<>();

    supplierRepository.save(supplier1);
    supplierRepository.save(supplier2);

    if (supplierRepository.findById(2).isEmpty()) {
        System.out.println("Supplier not found");
    } else {
        System.out.println("Supplier found");
    }

    if(supplierRepository.deleteById(2)){
        System.out.println("Supplier deleted");
    } else {
        System.out.println("Supplier doesn't exist");
    }

    System.out.println(supplierRepository.findAll().toString());
}
