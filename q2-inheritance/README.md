## Question 2: Inheritance
### Output
RegGR-1234-24| Capacity: 15| Route: Madina - Legon
Fare for 20km: GHS 19.00
RegGT-5678-23| Capacity: 4| A/C: Yes
Fare for 20km: GHS 42.00
RegAS-9012-22| Capacity: 50| Company: STC
Fare for 20km: GHS 50.00
RegGW-3456-25| Capacity: 35| Company: VIP Jeoun| Wi-FiYes
Fare for 20km: GHS 75.00
### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

```
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

getRegistrationNumber() is declared final in Vehicle, so a subclass is not allowed to override it. The compiler rejects the code before the program can run. This makes sure every vehicle returns its registration number in the same way.
