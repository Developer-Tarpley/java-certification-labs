/*
java.time.temporal.ChronoUnit is an enum in Java. Enum is a special type of class that represents a fixed set of constants. ChronoUnit is an enum that represents different units of time. It is used to measure the amount of time between two temporal objects (objects that represent various aspects of time), such as LocalDate, LocalTime, or ZonedDateTime.

Here are the different units of time represented by ChronoUnit:

NANOS: Represents a nanosecond (one billionth of a second).
MICROS: Represents a microsecond (one millionth of a second).
MILLIS: Represents a millisecond (one thousandth of a second).
SECONDS: Represents a second.
MINUTES: Represents a minute.
HOURS: Represents an hour.
HALF_DAYS: Represents half a day (12 hours).
DAYS: Represents a day.
WEEKS: Represents a week.
MONTHS: Represents a month.
YEARS: Represents a year.
DECADES: Represents a decade (10 years).
CENTURIES: Represents a century (100 years).
MILLENNIA: Represents a millennium (1000 years).
ERAS: Represents an era (for example, BCE/CE).
You can use ChronoUnit to perform various temporal calculations, such as:

Calculating the difference between two dates or times.
Adding or subtracting a specified amount of time from a date or time.
Determining whether a date or time is before or after another.
*/

// Import necessary classes
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.format.DateTimeParseException;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class DateDiffCalculator {

    public static void main(String s[]) {
        // Create a scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the date format
        System.out.println("Enter the format in which you want to feed the dates in");
        String dateFormatStr = scanner.nextLine();

        // Create a DateTimeFormatter with the specified format
        DateTimeFormatter dateformat = DateTimeFormatter.ofPattern(dateFormatStr);

        try {
            // Prompt the user for the first date
            System.out.println("Input the date in " + dateFormatStr + " format");
            String rawDate1 = scanner.nextLine();

            // Parse the first date
            ZonedDateTime givenDate1 = ZonedDateTime.parse(rawDate1, dateformat);

            // Prompt the user for the second date
            System.out.println("Input the another date in " + dateFormatStr + " format");
            String rawDate2 = scanner.nextLine();

            // Parse the second date
            ZonedDateTime givenDate2 = ZonedDateTime.parse(rawDate2, dateformat);

            // Print the parsed dates
            System.out.println("\nThe given date is " + givenDate1.format(dateformat));
            System.out.println("\nThe other given date is " + givenDate2.format(dateformat));

            // Check if the dates are equal
            if (givenDate1.isEqual(givenDate2)) {
                System.out.println("Both dates are the same");
            } else {
				System.out.println("The diff is " +
					ChronoUnit.DAYS.between(givenDate1, givenDate2)+" day(s)");
            }
        } catch (DateTimeParseException dte) {
            // Handle invalid date input
            System.out.println("Invalid input. Please try again!");
        }
    }
}


// // Import necessary classes for date manipulation, formatting, and user input
// import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;
// import java.util.Scanner;
// import java.time.format.DateTimeParseException;
// import java.time.Period;

// // Define a class named DateDiffCalculator
// public class DateDiffCalculator {

//     // Method to calculate and return the difference between two dates as a string
//     public static String getDiff(LocalDate d1, LocalDate d2) {
//         // Calculate the period (difference) between the two dates
//         Period period = d1.until(d2);

//         // Initialize the result string
//         String diffStr = "The difference is ";

//         // Add years to the result string if the difference in years is not zero
//         if (period.getYears() != 0) {
//             diffStr = diffStr + period.getYears() + " years, ";
//         }

//         // Add months to the result string if the difference in months is not zero
//         if (period.getMonths() != 0) {
//             diffStr = diffStr + period.getMonths() + " months, ";
//         }

//         // Add days to the result string if the difference in days is not zero
//         if (period.getDays() != 0) {
//             diffStr = diffStr + period.getDays() + " day(s)";
//         }

//         // Return the formatted difference string
//         return diffStr;
//     }

//     // Main method, the entry point of the program
//     public static void main(String s[]) {
//         // Create a Scanner object to read user input
//         Scanner scanner = new Scanner(System.in);

//         // Prompt the user to enter the date format they want to use (e.g., dd/MM/yyyy)
//         System.out.println("Enter the format in which you want to feed the dates in:");
//         String dateFormatStr = scanner.nextLine();

//         // Create a DateTimeFormatter object using the user-provided format
//         DateTimeFormatter dateformat = DateTimeFormatter.ofPattern(dateFormatStr);

//         // Try to parse the user input into LocalDate objects
//         try {
//             // Prompt the user to input the first date in the specified format
//             System.out.println("Input the date in " + dateFormatStr + " format:");
//             String rawDate1 = scanner.nextLine();
//             // Parse the input into a LocalDate object
//             LocalDate givenDate1 = LocalDate.parse(rawDate1, dateformat);

//             // Prompt the user to input the second date in the specified format
//             System.out.println("Input another date in " + dateFormatStr + " format:");
//             String rawDate2 = scanner.nextLine();
//             // Parse the input into a LocalDate object
//             LocalDate givenDate2 = LocalDate.parse(rawDate2, dateformat);

//             // Print the first date in the specified format
//             System.out.println("\nThe given date is " + givenDate1.format(dateformat));

//             // Print the second date in the specified format
//             System.out.println("\nThe other given date is " + givenDate2.format(dateformat));

//             // Check if the two dates are the same
//             if (givenDate1.isEqual(givenDate2)) {
//                 System.out.println("Both dates are the same");
//             } else {
//                 // If the first date is before the second date, calculate the difference
//                 if (givenDate1.isBefore(givenDate2)) {
//                     System.out.println(getDiff(givenDate1, givenDate2));
//                 } else {
//                     // If the first date is after the second date, calculate the difference
//                     System.out.println(getDiff(givenDate2, givenDate1));
//                 }
//             }
//         } catch (DateTimeParseException dte) {
//             // Handle invalid date format input
//             System.out.println("Invalid input. Please try again!");
//         } catch (Exception e) {
// 			//Handle any other exception such as unknown formats
//             System.out.println("Invalid input. Please try again!");
// 		}
//     }
// }


// // Import necessary classes for date manipulation, formatting, and user input
// import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;
// import java.util.Scanner;
// import java.time.format.DateTimeParseException;
// import java.time.Period;

// // Define a class named DateDiffCalculator
// public class DateDiffCalculator {

//     // Method to calculate and return the difference between two dates as a string
//     public static String getDiff(LocalDate d1, LocalDate d2) {
//         // Calculate the period (difference) between the two dates
//         Period period = d1.until(d2);

//         // Initialize the result string
//         String diffStr = "The difference is ";

//         // Add years to the result string if the difference in years is not zero
//         if (period.getYears() != 0) {
//             diffStr = diffStr + period.getYears() + " years, ";
//         }

//         // Add months to the result string if the difference in months is not zero
//         if (period.getMonths() != 0) {
//             diffStr = diffStr + period.getMonths() + " months, ";
//         }

//         // Add days to the result string if the difference in days is not zero
//         if (period.getDays() != 0) {
//             diffStr = diffStr + period.getDays() + " day(s)";
//         }

//         // Return the formatted difference string
//         return diffStr;
//     }

//     // Main method, the entry point of the program
//     public static void main(String s[]) {
//         // Get the current date
//         LocalDate todayDate = LocalDate.now();

//         // Define a date formatter for the "dd/MM/yyyy" format
//         DateTimeFormatter dateformat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

//         // Print the current date in the specified format
//         System.out.println("\nThe date is " + todayDate.format(dateformat));

//         // Create a Scanner object to read user input
//         Scanner scanner = new Scanner(System.in);

//         // Prompt the user to input a date in the "dd/MM/yyyy" format
//         System.out.println("Input the date in dd/MM/yyyy format");
//         String rawDate = scanner.nextLine();

//         // Try to parse the user input into a LocalDate object
//         try {
//             LocalDate givenDate = LocalDate.parse(rawDate, dateformat);

//             // Print the given date in the specified format
//             System.out.println("\nThe given date is " + givenDate.format(dateformat));

//             // Check if the given date is the same as the current date
//             if (givenDate.isEqual(todayDate)) {
//                 System.out.println("Both dates are the same");
//             } else {
//                 // If the given date is before the current date, calculate the difference
//                 if (givenDate.isBefore(todayDate)) {
//                     System.out.println(getDiff(givenDate, todayDate));
//                 } else {
//                     // If the given date is after the current date, calculate the difference
//                     System.out.println(getDiff(todayDate, givenDate));
//                 }
//             }
//         } catch (DateTimeParseException dte) {
//             // Handle invalid date format input
//             System.out.println("Invalid input. Please try again!");
//         }
//     }
// }
