package Test03;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class Test03Class {

    private Locale locale = new Locale("da", "DK"); // Danish locale
    private Calendar cal = new GregorianCalendar(locale);
    private DateFormat df = DateFormat.getDateInstance(DateFormat.FULL, locale);

    public void getThisWeeksDays() {
        cal.setTime(new Date()); // current date
        cal.setTimeZone(TimeZone.getTimeZone("Europe/Copenhagen")); // set time zone
        cal.setFirstDayOfWeek(Calendar.MONDAY); // Denmark uses Monday as first day of week
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek()); // Slet for ikke at starte første dag som mandag!

        for (int i = 0; i < 7; i++) {
            String nameOfMonth = cal.getDisplayName(Calendar.MONTH, Calendar.LONG, locale);
            String nameOfDay = cal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.LONG, locale);
            int dayOfMonth = cal.get(Calendar.DAY_OF_MONTH);

            System.out.println(nameOfDay + " " + dayOfMonth + " " + nameOfMonth + " "+ cal.get(Calendar.YEAR));

            cal.add(Calendar.DAY_OF_WEEK, 1); // move to next day
        }
    }

    public static void main(String[] args) {
        new Test03Class().getThisWeeksDays();
    }
}
