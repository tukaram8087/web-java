package dev.pratham.lms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="book")
public class Book {
	
	@Id
    @GeneratedValue(generator = "increment")
    @Column(name = "id")
	int bookId;
	
	@Column(name="bookname")
	String bookName;
	
	@Column(name="bookauthor")
	String bookAuthor;
	
	@Column(name="bookyearpublication" )
	int bookYearPublication;
	
	@Column(name="bookgenre")
	String bookGenre;
	
	@Column(name="bookprice")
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
