package dev.pratham.lms.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({"bookId", "bookName", "bookAuthor", "bookYearPublication", "bookGenre", "bookPrice"})
public class BookDTO {

	int bookId;
	
	String bookName;
	
	String bookAuthor;
	
	int bookYearPublication;
	
	String bookGenre;
	
	float bookPrice;

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getBookAuthor() {
		return bookAuthor;
	}

	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}

	public int getBookYearPublication() {
		return bookYearPublication;
	}

	public void setBookYearPublication(int bookYearPublication) {
		this.bookYearPublication = bookYearPublication;
	}

	public String getBookGenre() {
		return bookGenre;
	}

	public void setBookGenre(String bookGenre) {
		this.bookGenre = bookGenre;
	}

	public float getBookPrice() {
		return bookPrice;
	}

	public void setBookPrice(float bookPrice) {
		this.bookPrice = bookPrice;
	}

	
	
}
