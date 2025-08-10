package in.ashokit.Service;

import java.util.List;

import in.ashokit.entity.Book;

public interface BookService {
	//this is method insert and update
	public String upsertBook(Book book);
	//retrive all books
public List<Book> getAllBooks();

//public String updateBook(Book book);
//delete books
public String deleteBook(Integer bookId);

}
