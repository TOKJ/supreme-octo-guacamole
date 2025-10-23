package Test03;

import java.text.DateFormat;
import java.util.*;

public class Test03Class05 {

    private static Locale locale = new Locale("da", "DK");
    private static Calendar cal = new GregorianCalendar(locale);
    private static DateFormat df = DateFormat.getDateInstance(DateFormat.FULL, locale);

    public static void printCalendarHeader() {
        System.out.println(String.format(
                "%3s %10s %3s %10s %3s %20s %3s %8s %3s %8s %3s %8s %3s %8s %3s %8s %3s %8s %3s %8s %3s %8s %3s %8s %3s",
                "|", center("Dato", 10), "|", center("Ugedag", 10), "|", center("Klokkeslæt", 20), "|", "10:00", "|", "11:00", "|", "12:00", "|", "13:00",
                "|", "14:00", "|", "15:00", "|", "16:00", "|", "17:00", "|", "18:00", "|"));
        System.out.println("--------------------------------------------------------------");

        String optaget = "X";
        String ledig = "0";

    }

    public static void printCalendarBody() {
        cal.setTime(new Date());
        cal.setTimeZone(TimeZone.getTimeZone("Europe/Copenhagen"));
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());

        int dateOfDay = cal.get(Calendar.DAY_OF_MONTH);
        String nameOfDay = cal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.LONG, locale);

        String klokken10 = "";
        String klokken11 = "";
        String klokken12 = "";
        String klokken13 = "";
        String klokken14 = "";



        System.out.println(String.format(
                "%3s %10d %3s %10s %3s %8s %3s %8s %3s %8s %3s %8s %3s %8s",
                "|", dateOfDay, "|", nameOfDay, "|", klokken10, "|", klokken11, "|", "|", "|",  "|",  "|",  "|",  "|",  "|"));

    }

    private static String center(String text, int width) {
        if (text.length() >= width) return text;
        int padding = width - text.length();
        int paddingLeft = padding / 2;
        int paddingRight = padding - paddingLeft;
        return " ".repeat(paddingLeft) + text + " ".repeat(paddingRight);
    }

    public static void main(String[] args) {
        printCalendarHeader();
        printCalendarBody();
    }
}
