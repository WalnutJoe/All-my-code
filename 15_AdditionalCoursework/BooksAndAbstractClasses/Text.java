package day1;

public abstract class Text {
	protected int pages;
	
	public Text(int pages) {
		this.pages = pages;
	}
	public int getNumPages() {
		return pages;
	}
	public abstract String getPage(int pageNumber);
	
}
