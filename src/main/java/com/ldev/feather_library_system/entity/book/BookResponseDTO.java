package com.ldev.feather_library_system.entity.book;

import java.time.LocalDate;

public record BookResponseDTO (String id, String title, String authorId, int volume, LocalDate publishDate, String publisher){}
