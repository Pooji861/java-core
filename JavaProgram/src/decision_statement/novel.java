package decision_statement;

public class novel {
	String name;
	int bookid;
	String Author;
	String publisher;
	long Code;
	int amount;

	public static void main(String[] args) {
		novel book = new novel();
		book.name="Wings of Fire";
		book.bookid=23;
		book.Author="Harman Singh";
		book.publisher="APJ.Abdul kalam";
		book.Code=234423;
		book.amount=799;
		
		System.out.println("Name of the Book:"+book.name);
		System.out.println("BookID:"+book.bookid);
	    System.out.println("Name of the Author:"+book.Author);
	    System.out.println("Name of the Publisher:"+book.publisher);
	    System.out.println("Book Code:"+book.Code);
	    System.out.println("Amount of the book:"+book.amount);
}
	}