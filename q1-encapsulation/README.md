## Question 1: Encapsulation
### output

Valid deposit of 7000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Transfer 300 to Delali: true
Transfer to null: false
Transfer to same wallet: false
Delali withdraws more than balance: false
Withdraw 4800 (breaks daily limit): false
Change PIN to 12 (too short): false
Change PIN with wrong old PIN: false
Change PIN to 4321: true
Withdraw with old PIN: false
Caught: Invalid phone number
Joseph's transactions: 2
Delali's transactions:  1
Joseph Ayitey(024****567): GHS6700.00
Delali Boateng(024****245): GHS300.00

There is no setBalance() because the balance should only change through deposit(), withdraw() and transfer(), which check the rules first. A setter would let other code set any amount and skip those checks.

There is no getPin() because the PIN is a secret. The class only needs to check whether a PIN that is given to it is correct, so it never has to hand the PIN out.

If balance were public, any code could write something like wallet.balance = 1000000 or make it negative. That would skip the amount check, the PIN, the daily limit and the transaction count.
