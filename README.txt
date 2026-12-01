
SET 3 - HOSPITAL BILLING MODEL

Task 1:
Created VisitType enum with three visit types:
Outpatient, Inpatient and Emergency.
Created an abstract Visit class with an abstract
calculateBill() method.

Task 2:
Implemented OutpatientVisit, InpatientVisit and
EmergencyVisit using inheritance.
Each child class overrides calculateBill()
to perform its own billing calculation.

Task 3:
Created Patient and Doctor classes.
Used composition to associate Patient and Doctor
objects with the Visit class.
Implemented method overloading using
different calculateBill() parameters.

Task 4:
Stored different visits in a Visit array.
Used runtime polymorphism to calculate bills
through a single loop.
Used a two-dimensional array to display
department-wise monthly totals.

Task 5:
Composition is suitable because a Visit has a
Patient and a Doctor. Inheritance is suitable
because OutpatientVisit, InpatientVisit and
EmergencyVisit are types of Visit.
This makes the program reusable and maintainable.
