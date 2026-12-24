package com.omkar.boot.bookapp.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

public class BookDTO {
	@JsonPropertyOrder(value = "1")
    int bookId;

    @JsonPropertyOrder(value = "2")
    String bookName;

    @JsonPropertyOrder(value = "3")
    String bookAuthor;

    @JsonPropertyOrder(value = "4")
    int bookYearPublication;

    @JsonPropertyOrder(value = "5")
    String bookGenre;

    @JsonPropertyOrder(value = "6")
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
