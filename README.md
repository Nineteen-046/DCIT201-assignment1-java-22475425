## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
SMS to 0241234567: Lectures start on Monday. (cost GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (cost GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to ama@st.ug.edu.gh: Your results are now available... (cost GHS 0.00)
Push to tok_abc12345: New notice from the faculty. (cost GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 08:00

Notification object

```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

Notification is abstract, so no object can be created from it directly. It has methods with no body (getChannel(), isValidRecipient() and getCost()), and only a subclass can say how they work.

Notification is an abstract class because all the notification types share fields, a constructor, getters and the send() method. Schedulable is an interface because it only describes an ability that some types have. SMS and email can be scheduled but push cannot. A class can extend only one class but can also implement interfaces.
