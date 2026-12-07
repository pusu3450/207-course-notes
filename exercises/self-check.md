# Exercises

## 3. Classes

**1. Accounts**

```java
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance, double overdraftLimit) {
        super(balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount < 0 || amount > balance + overdraftLimit) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance, double rate) {
        super(balance);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount < 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public void addInterest() {
        balance += balance * rate;
    }
}
```

**2. Vehicles** — [UML diagram](../plantuml/exercises/vehicles-uml-starter.puml)

## 8. Library

**1. [Library diagram](../plantuml/exercises/library-uml-starter.puml)**

| Class | Job |
| --- | --- |
| Library | Log in a member by number. |
| Catalogue | Add items and look them up by catalogue number. |
| Item | Store title and catalogue number. |
| LendingItem | Start loans and queue holds. |
| ReferenceItem | Catalogue lookup only. |
| Loan | Track borrower and due date. |
| Hold | Track the waiting member. |
| Member | Keep the late fee balance. |
| Librarian | Add items and waive fees. |

Title, ID numbers and late fee are fields. Books and DVDs use the same operations; only the loan period differs (21 or 7 days). Both item types inherit from Item. Only LendingItem needs borrowing methods. Member and Librarian share no required operations, so they need no common interface.

**2. Place a hold**

1. A signed-in member selects a copy from the Catalogue.
2. LendingItem checks its current Loan. Without a loan, it declines the hold.
3. LendingItem adds a Hold for that member to its queue and confirms it.

Keeping the loan on the item makes this check local. A central loan register makes library-wide searches easier but adds a lookup for every hold.

**3. Reserve a room**

Actor: student. Already signed in, with a room, date and time selected.

1. The student requests the booking.
2. The system reserves the slot if it is still free.
3. The student sees the confirmed room, date and time.

- 2a. Slot already booked. Show “Time unavailable” and keep the existing booking.
- 2b. Room closed for maintenance. Show “Room closed” and create no booking.

## 9. SOLID

A superclass constructor sets up inherited state (LSP). Generic sorting accepts new comparable types (OCP). Private fields protect invariants. A small interface lets callers depend on just the operations they use (ISP, DIP).

Report breaks SRP. Keep formatting in Report, file writes in a writer and email in a mailer.

## 10–11. Architecture

- Policy: a reference item cannot be borrowed. The same rule applies at the desk and online.
- Layers: changing storage affects the adapter. Callers keep using the same interface.
- Boundaries: the use case defines the output and data-access interfaces. The presenter and storage adapter implement them.
- Output: the controller method can call a `void` input-boundary method. The presenter sends results to the view model.
- Setup: pass the view model to the presenter, the presenter and storage adapter to the interactor, and the interactor to the controller.
- SOLID: keep presentation separate (SRP), allow new adapters (OCP), preserve their contracts (LSP), expose only needed methods (ISP), and depend on interfaces (DIP).
