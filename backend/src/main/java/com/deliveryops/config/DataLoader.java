package com.deliveryops.config;

import com.deliveryops.entity.*;
import com.deliveryops.enums.*;
import com.deliveryops.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;
    private final StoreRepository storeRepository;
    private final CustomerRepository customerRepository;
    private final DeliveryRepository deliveryRepository;
    private final OperationalTaskRepository taskRepository;
    private final DeliveryNoteRepository noteRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (roleRepository.count() > 0) {
            return; // data already loaded
        }

        // roles
        Role adminRole = createRole(RoleName.ADMIN);
        Role dispatcherRole = createRole(RoleName.DISPATCHER);
        Role driverRole = createRole(RoleName.DRIVER);

        // users
        User admin = createUser("admin@deliveryops.com", "Admin", "User", Set.of(adminRole));
        User dispatcher = createUser("dispatcher@deliveryops.com", "Maria", "Rossi", Set.of(dispatcherRole));
        User driverUser1 = createUser("driver@deliveryops.com", "Luca", "Bianchi", Set.of(driverRole));
        User driverUser2 = createUser("driver2@deliveryops.com", "Anna", "Verdi", Set.of(driverRole));

        // drivers
        Driver driver1 = createDriver(driverUser1, "+39 333 1111111", "DRV-001");
        Driver driver2 = createDriver(driverUser2, "+39 333 2222222", "DRV-002");

        // vehicles
        Vehicle van1 = createVehicle("AB123CD", "Fiat Ducato", 1200.0, VehicleStatus.IN_USE);
        Vehicle van2 = createVehicle("EF456GH", "Ford Transit", 1500.0, VehicleStatus.AVAILABLE);

        // stores
        Store store1 = createStore("Centro Roma", "Via del Corso 10", "Roma");
        Store store2 = createStore("Nord Milano", "Via Garibaldi 25", "Milano");

        // customers
        Customer c1 = createCustomer("Mario Rossi", "mario@email.com", "+39 340 1111111", "Via Roma 5", "Roma");
        Customer c2 = createCustomer("Giulia Neri", "giulia@email.com", "+39 340 2222222", "Via Milano 12", "Milano");
        Customer c3 = createCustomer("Paolo Blu", "paolo@email.com", "+39 340 3333333", "Via Napoli 8", "Napoli");

        // deliveries
        Delivery d1 = createDelivery(c1, store1, driver1, van1, "Via Roma 5", "Roma",
                DeliveryStatus.IN_PROGRESS, LocalDate.now(), 41.9028, 12.4964);
        Delivery d2 = createDelivery(c2, store2, driver2, null, "Via Milano 12", "Milano",
                DeliveryStatus.ASSIGNED, LocalDate.now().plusDays(1), 45.4642, 9.1900);
        Delivery d3 = createDelivery(c3, store1, null, null, "Via Napoli 8", "Napoli",
                DeliveryStatus.CREATED, LocalDate.now().plusDays(2), 40.8518, 14.2681);

        // tasks
        PickupTask pickup = new PickupTask();
        pickup.setTitle("Pickup from store");
        pickup.setDescription("Collect packages from store");
        pickup.setStatus(TaskStatus.IN_PROGRESS);
        pickup.setPriority(TaskPriority.HIGH);
        pickup.setPickupLocation(store1.getAddress());
        pickup.setDelivery(d1);
        taskRepository.save(pickup);

        DeliveryTask deliveryTask = new DeliveryTask();
        deliveryTask.setTitle("Deliver to customer");
        deliveryTask.setDescription("Hand over packages");
        deliveryTask.setStatus(TaskStatus.TODO);
        deliveryTask.setPriority(TaskPriority.MEDIUM);
        deliveryTask.setDeliveryWindow("09:00-12:00");
        deliveryTask.setDelivery(d1);
        taskRepository.save(deliveryTask);

        MaintenanceTask maintenance = new MaintenanceTask();
        maintenance.setTitle("Vehicle check");
        maintenance.setDescription("Quick vehicle inspection");
        maintenance.setStatus(TaskStatus.TODO);
        maintenance.setPriority(TaskPriority.LOW);
        maintenance.setMaintenanceType("OIL_CHECK");
        maintenance.setDelivery(d2);
        taskRepository.save(maintenance);

        // notes
        DeliveryNote note = new DeliveryNote();
        note.setContent("Customer prefers morning delivery");
        note.setDelivery(d1);
        noteRepository.save(note);
    }

    private Role createRole(RoleName name) {
        Role role = new Role();
        role.setName(name);
        return roleRepository.save(role);
    }

    private User createUser(String email, String firstName, String lastName, Set<Role> roles) {
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode("password123"));
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setRoles(roles);
        return userRepository.save(user);
    }

    private Driver createDriver(User user, String phone, String license) {
        Driver driver = new Driver();
        driver.setUser(user);
        driver.setPhone(phone);
        driver.setLicenseNumber(license);
        return driverRepository.save(driver);
    }

    private Vehicle createVehicle(String plate, String model, double capacity, VehicleStatus status) {
        Vehicle vehicle = new Vehicle();
        vehicle.setPlateNumber(plate);
        vehicle.setModel(model);
        vehicle.setCapacityKg(capacity);
        vehicle.setStatus(status);
        return vehicleRepository.save(vehicle);
    }

    private Store createStore(String name, String address, String city) {
        Store store = new Store();
        store.setName(name);
        store.setAddress(address);
        store.setCity(city);
        return storeRepository.save(store);
    }

    private Customer createCustomer(String name, String email, String phone, String address, String city) {
        Customer customer = new Customer();
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
        customer.setCity(city);
        return customerRepository.save(customer);
    }

    private Delivery createDelivery(Customer customer, Store store, Driver driver, Vehicle vehicle,
                                    String address, String city, DeliveryStatus status, LocalDate date,
                                    double latitude, double longitude) {
        Delivery delivery = new Delivery();
        delivery.setCustomer(customer);
        delivery.setStore(store);
        delivery.setDriver(driver);
        delivery.setVehicle(vehicle);
        delivery.setAddress(address);
        delivery.setCity(city);
        delivery.setStatus(status);
        delivery.setScheduledDate(date);
        delivery.setLatitude(latitude);
        delivery.setLongitude(longitude);
        return deliveryRepository.save(delivery);
    }
}
