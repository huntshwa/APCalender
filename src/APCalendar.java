public class APCalendar {
    /** Returns true if year is a leap year and false otherwise. */
    private static boolean isLeapYear(int year) {
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
    /** Returns the number of leap years between year1 and year2, inclusive.
     * Precondition: 0 <= year1 <= year2
     */
    public static int numberOfLeapYears(int year1, int year2) {
        int leapYears = 0;

        for (int i = year1; i <= year2; i++) {
            if (isLeapYear(i)) {
                leapYears++;
            }
        }
        return leapYears;
    }
    /** Returns the value representing the day of the week for the first day of year,
     * where 0 denotes Sunday, 1 denotes Monday, ..., and 6 denotes Saturday.
     */
    private static int firstDayOfYear(int year) {
        int day = 0;
        int baseYear = 2023;

        if (baseYear < year) {
            for (int i = baseYear + 1; i <= year; i++) {
                if (isLeapYear(i - 1)) {
                    day += 1;
                }
                day += 1;
            }
        }

        if (baseYear > year) {
            for (int i = baseYear - 1; i >= year; i--) {
                if (isLeapYear(i + 1)) {
                    day -= 1;
                }
                day -= 1;
            }
        }

        return ((day % 7) + 7) % 7;
    }
    /** Returns n, where month, day, and year specify the nth day of the year.
     * Returns 1 for January 1 (month = 1, day = 1) of any year.
     * Precondition: The date represented by month, day, year is a valid date.
     */
    private static int dayOfYear(int month, int day, int year) {
        int totalDays = 0;
        int[] daysOfMonths = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (isLeapYear(year)) {
            daysOfMonths[1] += 1;
        }

        for (int i = 0; i < month - 1; i++) {
            totalDays += daysOfMonths[i];
        }

        totalDays += day;

        return totalDays;
    }
    /** Returns the value representing the day of the week for the given date
     * (month, day, year), where 0 denotes Sunday, 1 denotes Monday, ...,
     * and 6 denotes Saturday.
     * Precondition: The date represented by month, day, year is a valid date.
     */
    public static int dayOfWeek(int month, int day, int year) {
        int weekDay;

        weekDay = ((dayOfYear(month, day, year) - 1) % 7) + firstDayOfYear(year);

        return weekDay % 7;
    }

    //There may be instance variables, constructors, and other methods not shown.
}
