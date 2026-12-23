package L05;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BirthdayReminder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		LocalDate yourBirthday = null;
		LocalDate friendBirthday = null;

		// you!
		System.out.print("Enter birthday in Month day, year format: ");
		String yourInput = sc.nextLine();
		DateTimeFormatter yourFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");

		// day MON, year
		while (true) {
			try {
				yourBirthday = LocalDate.parse(yourInput, yourFormatter);
				DateTimeFormatter yourOutputFormat = DateTimeFormatter.ofPattern("dMMMyyyy");
				System.out.println("Your birthday is: " + yourBirthday.format(yourOutputFormat));
				break;
			} catch (DateTimeParseException e) {
				System.out.println("Invalid format for your birthday. Please use 'October 21, 1980'. try again.");
				System.out.print("Enter birthday in Month day, year format: ");
				yourInput = sc.nextLine();
			}

		}
		// friend!
		System.out.print("Enter friend's birthday in mm-dd-yyyy format: ");
		String friendInput = sc.nextLine();
		DateTimeFormatter friendFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");

		// yyyy-mm-dd
		while (true) {
			try {
				friendBirthday = LocalDate.parse(friendInput, friendFormatter);
				DateTimeFormatter friendOutputFormat = DateTimeFormatter.ofPattern("yyyyMMdd");
				System.out.println("Your friend's birthday is: " + friendBirthday.format(friendOutputFormat));
				break;
			} catch (DateTimeParseException e) {
				System.out.println("Invalid format for friend's birthday. Please use '12-25-1976'.");
				System.out.print("Enter friend's birthday in mm-dd-yyyy format: ");
				friendInput = sc.nextLine();

			}

		}

		// 你的生日还有多少天
		LocalDate today = LocalDate.now();
		LocalDate nextYourBday = yourBirthday.withYear(today.getYear());
		if (nextYourBday.isBefore(today) || nextYourBday.isEqual(today)) {
			nextYourBday = nextYourBday.plusYears(1);
		}
		long daysToYourBday = ChronoUnit.DAYS.between(today, nextYourBday);
		System.out.println("Your birthday is in " + daysToYourBday + " days.");

		// 朋友生日还有多少天
		LocalDate nextFriendBday = friendBirthday.withYear(today.getYear());
		if (nextFriendBday.isBefore(today) || nextFriendBday.isEqual(today)) {
			nextFriendBday = nextFriendBday.plusYears(1);
		}
		long daysToFriendBday = ChronoUnit.DAYS.between(today, nextFriendBday);
		System.out.println("Your friend's birthday is in " + daysToFriendBday + " days.");

		// 你和朋友生日之间的间隔
		long daysBetweenBirthdays = Math.abs(ChronoUnit.DAYS.between(yourBirthday, friendBirthday));
		System.out.println("There are " + daysBetweenBirthdays + " days between your birthdays.");
	}
}
