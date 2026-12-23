package day1;


public class Book {
	public static void main(String[] args) {
		Book test = new Book("Lord of the Rings", "JRR Tolkien");
		Book test2 = new Book("Exodus", "Peter F. Hamilton");
		Book test3 = new Book("", "");
		System.out.println(test);
		System.out.println(test2);
	}
	private String title;
	private String auther;
	
	public Book (String title, String auther) {
		this.title = title;
		this.auther = auther;
	}
	
	public String toString() {
		return title + "\n" + auther;
	}

}
