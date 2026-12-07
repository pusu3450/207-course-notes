# Course notes self-checks

## Chapter 3 · Class relationships

**1. Account hierarchy.** Both account types inherit the balance and deposit operation. A savings account also implements the interface for paying interest. The declarations below include example method bodies. Here a rate of 0.02 means 2% per interest payment, and the overdraft limit is a nonnegative amount.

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

**2. Vehicle hierarchy.** The solid generalization arrows go from ElectricCar to Car and from Car to Vehicle. The dashed realization arrow goes from ElectricCar to Chargeable. The field `make` is inherited, so it appears once, in Vehicle. [Class diagram](../plantuml/exercises/vehicles-uml-starter.puml)

## Chapter 8 · Program specification

**1. Library model.** The candidate classes are Library, Catalogue, Item, ReferenceItem, LendingItem, Member, Librarian, Loan and Hold. A Loan records who has a copy and when it is due. A Hold records who is waiting and when they joined the queue. [Class diagram](../plantuml/exercises/library-uml-starter.puml)

| Noun or phrase | Design choice |
| --- | --- |
| Title, catalogue number, member number | Attributes. The two numbers identify an item and a member respectively. |
| Book, DVD, three weeks, one week | A lending copy stores its loan period in days. A book gets 21 and a DVD gets 7. No operation otherwise differs by format. |
| Reference-only item | A separate Item subtype. The base Item exposes catalogue information, and only LendingItem offers borrowing and holds. |
| Late fee | A money value on Member. A separate Fee object would be useful if individual charges had to be tracked. |

Library finds a registered Member by number at login. Catalogue finds items by number and enforces uniqueness when adding them. LendingItem starts a Loan, calculates its due date, and keeps the current loan and hold queue. Librarian asks Catalogue to add an item and Member to clear a fee. Member and Librarian have different specified roles. The specification gives them no shared operation that requires a common interface. A Borrowable interface would be useful if another independent type needed to support borrowing through the same API.

**2. Place a hold.** Suppose member M17 has signed in and wants item B42.

1. Library supplies the signed-in Member. Catalogue looks up B42. An unknown number or a reference-only item ends the request without a hold.
2. The request reaches the selected LendingItem with M17. The item checks its current Loan. If the loan has already ended, it declines the hold.
3. While the loan is current, LendingItem creates a Hold for M17 and appends it to its queue. Checking and appending happen together so a return cannot intervene.
4. The caller receives the Hold as confirmation. Looking up B42 again reaches the same queue.

LendingItem knows whether its copy is on loan by checking its current Loan. This keeps checking availability and accepting a hold together. A second design could give a loan register responsibility for all active loans indexed by catalogue number. That simplifies library-wide queries but makes each hold request coordinate with the register. Keeping the current state in one place avoids conflicting answers.

**3. Reserve a study room.**

| Part | Answer |
| --- | --- |
| Primary actor | Student |
| Preconditions | The student is signed in and has selected a room, date and time interval. |
| Trigger | The student requests a reservation for that selection. |
| Success | One reservation exists for that student, room and interval. The student sees a confirmation identifying all three. |

1. The student submits the selected room and interval.
2. The system checks that no reservation overlaps the interval and reserves it for the student as one operation.
3. The system displays the room, date and time as confirmation.

**2a.** Another student has already reserved an overlapping interval. The system tells the student the room is unavailable and lets them choose another time. The existing reservation stands.

**2b.** The room has closed for maintenance. The system tells the student the room is closed and offers a different room. No reservation is created.

## Chapter 9 · SOLID

Calling the superclass constructor lets a subclass establish the parent's invariants. This supports the Liskov substitution principle, although the subclass must also honor the parent's method contracts. A generic algorithm such as sorting a list of Comparable elements can support a new comparable type without changing the sorting code, an example of the open–closed principle. A private field lets the owning class protect its representation. Privacy alone does not guarantee a single responsibility. Depending on a small interface lets a caller use different implementations and keeps unrelated operations out of the caller's contract, illustrating dependency inversion and interface segregation.

The Report example has three reasons to change: report content, file storage and email delivery. Give the report responsibility for the content, give a file writer responsibility for storage, and give a mailer responsibility for delivery. A change to email authentication then affects only the mailer.

## Chapters 10–11 · Architecture thought questions

A borrowing rule such as “a reference copy cannot be checked out” is a policy. It can live in the domain model, so changing the catalogue screen or database does not change the rule. Layers are useful when each one can rely on a stable interface below or across a boundary. Replacing how files are stored does not require redesigning every use case.

The use case owns the output boundary and data-access interface. The presenter and the database adapter implement those interfaces, which lets the interactor call outward at runtime while its source dependencies point inward. In the diagram's flow, the input-boundary operation can return `void` because the result reaches the view through the presenter and view model.

The application's main method can create a view model, a presenter using it, a data-access adapter, an interactor using the presenter and adapter, and finally a controller using the interactor. For a test, the same interactor can be constructed with an in-memory adapter.

Responsibilities are distinct (SRP): the presenter formats output while the interactor applies a use case. A new adapter can be added without editing the interactor (OCP). It must preserve the contract, including the behaviour for missing records (LSP). A lookup-only use case needs only lookup operations (ISP). The use case depends on an interface it owns and the adapter implements it (DIP).
