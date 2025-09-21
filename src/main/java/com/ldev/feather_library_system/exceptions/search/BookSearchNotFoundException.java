package com.ldev.feather_library_system.exceptions.search;

public class BookSearchNotFoundException extends RuntimeException{
    public BookSearchNotFoundException(){super("Not found any book on system!");}

}
