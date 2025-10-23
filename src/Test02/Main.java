import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Appointment> appointments = new ArrayList<>();
    static int appointmentId = 1;

    public static void main(String[] args) {
        createAppointment();
    }

    public static void createAppointment() {
        Scanner input = new Scanner(System.in);

        // Indlæs kundens oplysninger
        System.out.print("Indtast kundens navn: ");
        String customerName = input.nextLine();

        System.out.print("Indtast kundens telefonnummer: ");
        int customerPhone = input.nextInt();
        input.nextLine(); // for at "cleane" scannerens newline

        // Formatering af dato og tid
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalDate date = null;
        while (date == null) {
            System.out.print("Indtast dato for aftalen (Format for dato: dd/MM/yyyy): ");
            String dateString = input.nextLine();

            try {
                date = LocalDate.parse(dateString, dateFormatter);
                if (date.getDayOfWeek().getValue() >= 6) {
                    System.out.println("Brug kun en dato, på en af ugedagene: mandag - fredag");
                    date = null;
                }
            } catch (Exception e) {
                System.out.println("Fejl: forkert dato format (dd/MM/yyyy)!");
            }
        }

        LocalTime time = null;
        while (time == null) {
            System.out.print("Indtast tidspunkt for aftale (Tidspunkt format: HH:mm): ");
            String timeString = input.nextLine();

            if (timeString.length() != 5) {
                System.out.println("Brug kun formatet: HH:mm !");
                continue;
            }

            try {
                time = LocalTime.parse(timeString, timeFormatter);
                if (time.isBefore(LocalTime.of(10, 0)) || time.isAfter(LocalTime.of(18, 0))) {
                    System.out.println("Ugyldigt tidspunkt: Vær venlig at vælge et tidspunkt mellem 10:00 - 18:00!");
                    time = null;
                }
            } catch (Exception e) {
                System.out.println("Forkert format, vær venlig at bruge HH:mm!");
            }
        }

        // Opret Appointment objekt
        Appointment appointment = new Appointment(appointmentId++, customerName, customerPhone, date, time);
        appointments.add(appointment);
        System.out.println("Ny aftale oprettet: " + appointment);
    }
}

class Appointment {
    private int appointmentId;
    private String customerName;
    private int customerPhone;
    private LocalDate date;
    private LocalTime time;
    private ArrayList<Product> products = new ArrayList<>();
    private double totalPrice;

    public Appointment(int appointmentId, String customerName, int customerPhone, LocalDate date, LocalTime time) {
        this.appointmentId = appointmentId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.date = date;
        this.time = time;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentId=" + appointmentId +
                ", customerName='" + customerName + '\'' +
                ", customerPhone=" + customerPhone +
                ", date=" + date +
                ", time=" + time +
                ", products=" + products +
                ", totalPrice=" + totalPrice +
                '}';
    }
}

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" + "name='" + name + '\'' + ", price=" + price + '}';
    }
}
