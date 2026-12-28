import java.util.Scanner;
public class Main {
        public static void main(String[] args) {
            Patient p1 = new Patient();
            Patient p2 = new Patient("Dias Nurlanov", 24, "Bronchitis", 15000.0);
            Patient p3 = new Patient("Amina Serik", 31, "Gastritis", 8000.0);
            Patient[] patients = {p1, p2, p3};

            Doctor d1 = new Doctor();
            Doctor d2 = new Doctor("Dr. Arman Kenzhe", 42, "Cardiology", 650000.0);
            Doctor d3 = new Doctor("Dr. Dana Tolegen", 36, "Therapy", 520000.0);
            Doctor[] doctors = {d1, d2, d3};

            Department cardiology = new Department("Cardiology", new Doctor[]{d2, d1});
            Department therapy = new Department("Therapy", new Doctor[]{d3, d2});
            Department[] departments = {cardiology, therapy};

            Appointment a1 = new Appointment(p2, d2, "2026-12-30", "10:00", "Room 204");
            Appointment a2 = new Appointment(p3, d3, "2026-12-30", "11:30", "Room 108");
            Appointment a3 = new Appointment(p1, d2, "2026-12-31", "09:15", "Room 204");
            Appointment[] appointments = {a1, a2, a3};
            Person[] people = {
                    patients[0], doctors[0],
                    patients[1], doctors[1],
                    patients[2], doctors[2]
            };

            System.out.println("--- Polymorphism: Person[] ---");
            for (Person person : people) {
                if (person != null) {
                    person.displayInfo();
                }
            }

            Billable billablePatient = patients[1];
            billablePatient.addCharge(2000.0);

            p2.addCharge(5000.0);
            p2.payBill(10000.0);

            for (Department dept : departments) {
                dept.displayInfo();
            }

            System.out.println("--- Before specialization change ---");
            a1.displayInfo();
            a3.displayInfo();

            d2.setSpecialization("Interventional Cardiology");

            System.out.println("--- After specialization change ---");
            a1.displayInfo();
            a3.displayInfo();

            System.out.println("--- Patients ---");
            for (Patient p : patients) {
                System.out.println(p.formatSummary());
                System.out.println(p.toString());
            }

            System.out.println("--- Appointments count: " + appointments.length + " ---");


            Scanner scanner = new Scanner(System.in);
            int choice = -1;

            while (choice != 0) {
                System.out.println("\n1 - Patients | 2 - Doctors | 3 - Departments | 4 - Appointments");
                System.out.println("5 - Find by ID | 6 - Add charge | 7 - Pay bill | 8 - Specialization | 0 - Exit");
                System.out.print("Choice: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Error: enter an integer.");
                    scanner.next();
                    continue;
                }
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        for (Patient p : patients) {
                            p.displayInfo();
                        }
                        break;
                    case 2:
                        for (Doctor d : doctors) {
                            d.displayInfo();
                        }
                        break;
                    case 3:
                        for (Department dept : departments) {
                            dept.displayInfo();
                        }
                        break;
                    case 4:
                        for (Appointment a : appointments) {
                            a.displayInfo();
                        }
                        break;
                    case 5: {
                        int id = readInt(scanner, "Person ID: ");
                        Person found = findPerson(patients, doctors, id);
                        if (found == null) {
                            System.out.println("Error: person not found.");
                        } else {
                            found.displayInfo();
                        }
                        break;
                    }
                    case 6: {
                        int id = readInt(scanner, "Patient ID: ");
                        Patient p = findPatient(patients, id);
                        if (p == null) {
                            System.out.println("Error: patient not found.");
                            break;
                        }
                        double amount = readDouble(scanner, "Amount: ");
                        System.out.println(p.addCharge(amount) ? "Charge added." : "Error: invalid amount.");
                        break;
                    }
                    case 7: {
                        int id = readInt(scanner, "Patient ID: ");
                        Patient p = findPatient(patients, id);
                        if (p == null) {
                            System.out.println("Error: patient not found.");
                            break;
                        }
                        double amount = readDouble(scanner, "Amount: ");
                        System.out.println(p.payBill(amount) ? "Bill paid." : "Error: invalid payment.");
                        break;
                    }
                    case 8: {
                        int id = readInt(scanner, "Doctor ID: ");
                        Doctor d = findDoctor(doctors, id);
                        if (d == null) {
                            System.out.println("Error: doctor not found.");
                            break;
                        }
                        scanner.nextLine();
                        System.out.print("New specialization: ");
                        String spec = scanner.nextLine();
                        String before = d.getSpecialization();
                        d.setSpecialization(spec);
                        System.out.println(!d.getSpecialization().equals(before)
                                ? "Specialization updated."
                                : "Error: invalid specialization.");
                        break;
                    }
                    case 0:
                        System.out.println("Exit.");
                        break;
                    default:
                        System.out.println("Error: unknown menu option.");
                        break;
                }


            }

        }private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("Error: enter an integer.");
            scanner.next();
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            }
            System.out.println("Error: enter a number.");
            scanner.next();
        }
    }

    private static Patient findPatient(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctor(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d != null && d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    private static Person findPerson(Patient[] patients, Doctor[] doctors, int id) {
        Patient p = findPatient(patients, id);
        if (p != null) {
            return p;
        }
        return findDoctor(doctors, id);
    }
}

