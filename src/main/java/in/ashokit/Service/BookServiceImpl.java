package in.ashokit.Service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Book;
import in.ashokit.repo.BookRepository;


@Service
public class BookServiceImpl implements BookService {
@Autowired       //he is a not recommned 
	private BookRepository repository;


	 //he is a recomanted 
	public BookServiceImpl(BookRepository repository) {
this.repository=repository;
}

	@Override
	public String upsertBook(Book book) {
	Integer bookid=book.getBookid();
		Book save=repository.save(book);
	    if (bookid == null) {
	        return "Record Inserted";
	    } else {
	        return "Record Updated";
	    }
	}
	
	
	@Override
	public List<Book> getAllBooks() {
		return repository.findAll();
	}

	@Override
	public String deleteBook(Integer bookId) {
 repository.deleteById(bookId);
	return "Book Deleted";	
	}

}
