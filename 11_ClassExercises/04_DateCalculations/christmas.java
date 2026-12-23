package C05;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.*;

public class christmas {

	public static void main(String[] args) {
		//System.out.println("I don't like Java!");
		//nonono, i like java, haha...
		LocalDate today = LocalDate.now();
		LocalDate christmas = LocalDate.of(today.getYear(), 12, 25);
		Period period = Period.between(today, christmas);
		System.out.println("Left: " + period.getMonths() + "M " + period.getDays() + "D");
		long days = ChronoUnit.DAYS.between(today, christmas);
		System.out.println(days + " days");
	}

}
