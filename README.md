# HospitalManagementSystem

Console-based Java application developed in IntelliJ IDEA to model hospital entities, billing, appointments, and OOP relationships.

## Project Structure

- `src/Person.java` — base class with `protected id`, private fields, validation, getters/setters, and `displayInfo()`
- `src/Patient.java` — subclass of `Person` implementing `Billable`, with `addCharge`, `payBill`, package-private `formatSummary()`, and `toString()`
- `src/Doctor.java` — subclass of `Person` with specialization, salary, and `displayInfo()`
- `src/Department.java` — aggregates `Doctor` instances
- `src/AppointmentDetails.java` — owned value/details object composed inside `Appointment`
- `src/Appointment.java` — associates `Patient` and `Doctor` and owns `AppointmentDetails`
- `src/Billable.java` — billing interface (`addCharge`, `payBill`)
- `src/Main.java` — demo data, `Person[]` polymorphism check, and `Scanner` console menu
- `docs/` — UML class diagram (`class-diagram.png` or `class-diagram.pdf`)

## OOP & Encapsulation Notes

- Mutable fields are kept `private` (with `protected id` in `Person` for subclasses) and guarded by validation in constructors and setters.
- `Patient` uses a package-private `formatSummary()` helper for internal summary formatting and overrides `toString()`.
- `Person[]` demonstrates runtime polymorphism via `displayInfo()`, while `Billable` separates billing operations from core person data.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Run `Main.java` (or compile all files from `src/` with `javac` and run `Main`).
3. Use the console menu (`0` to exit) and verify invalid/non-numeric inputs do not crash the loop.

## UML Class Diagram

See the diagram in `docs/` (for example, `docs/class-diagram.png`).

## Step 10: Test Scenarios

| Test scenario | Input | Expected result | Actual result |
| --- | --- | --- | --- |
| Create patient and doctor objects | `new Patient()`, `new Patient("Dias Nurlanov", 24, "Bronchitis", 15000.0)`, `new Doctor()`, `new Doctor("Dr. Arman Kenzhe", 42, "Cardiology", 650000.0)` | Unique IDs across both subclasses | Passed; unique IDs assigned across `Patient` and `Doctor` |
| Invalid name, age or salary | Empty/null name, negative age, negative salary in constructors/setters | Safe constructor default or unchanged existing value | Passed; safe defaults or previous value kept |
| Charge 2000 to balance 5000 | Menu `6`, patient ID, `2000.0` (from balance `5000.0`) | Balance becomes `7000` | Passed; `addCharge` returned `true`, balance became `7000.0` |
| Pay 3000 from balance 7000 | Menu `7`, patient ID, `3000.0` (from balance `7000.0`) | Balance becomes `4000` | Passed; `payBill` returned `true`, balance became `4000.0` |
| Pay 5000 from balance 4000 | Menu `7`, patient ID, `5000.0` (from balance `4000.0`) | Rejected; balance unchanged | Passed; `payBill` returned `false`, balance stayed `4000.0` |
| Zero, negative or nonfinite amount | `0`, `-500`, `NaN` / `Infinity` in `addCharge` / `payBill` | Rejected; balance unchanged | Passed; methods returned `false`, balance unchanged |
| Update a doctor specialization | Menu `8`, doctor ID, `"Interventional Cardiology"` | Appointment displays updated value | Passed; `Appointment` referencing that doctor showed updated specialization |
| Display department / appointment | Menu `3` and `4` | Correct linked objects and owned details | Passed; `Department` listed doctors, `Appointment` showed `Patient`, `Doctor`, and `AppointmentDetails` |
| Unknown ID or invalid menu input | `"abc"` at menu prompt; ID `9999` in menu `5`/`6`/`7`/`8` | Error message; menu continues | Passed; error printed without crash, loop continued |
| Select Exit | Menu `0` | Application terminates normally | Passed; `"Exit."` printed, exit code `0` |
