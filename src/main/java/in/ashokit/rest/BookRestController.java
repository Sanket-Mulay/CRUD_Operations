package in.ashokit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import in.ashokit.Service.BookService;
import in.ashokit.entity.Book;

@RestController
public class BookRestController {
	@Autowired
	private BookService bookservice;
	
	
@PostMapping("/book")
	public ResponseEntity<String> addBook(@RequestBody Book book){
		String msg=bookservice.upsertBook(book);
		return new ResponseEntity<>(msg,HttpStatus.CREATED);
	}

@GetMapping("/books")
public ResponseEntity<List<Book>> getAllBooks(){
 List<Book> msg=bookservice.getAllBooks();
 return new ResponseEntity<>(msg,HttpStatus.OK);
	
}

@PutMapping("/book")
public ResponseEntity<String> updateBook(@RequestBody Book book){
	String msg =bookservice.upsertBook(book);
return new ResponseEntity<>(msg,HttpStatus.OK);
}

@DeleteMapping("/book/{bookId}")
public ResponseEntity deletereord(@PathVariable("bookId") Integer bookId) {
	String dd=bookservice.deleteBook(bookId);
	return new ResponseEntity<>(dd,HttpStatus.OK);
	
}
	
}
