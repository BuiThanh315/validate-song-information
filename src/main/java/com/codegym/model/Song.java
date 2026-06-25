package com.codegym.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Song {
    private int id;

    @NotBlank(message = "Tên bài hát không được phép để trống")
    @Size(max = 800, message = "Tên bài hát không được vượt quá 800 ký tự")
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s]+$", message = "Tên bài hát không chứa các kí tự đặc biệt như @ ; , . = - + , ...")
    private String name;

    @NotBlank(message = "Nghệ sĩ thể hiện không được phép để trống")
    @Size(max = 300, message = "Nghệ sĩ thể hiện không quá 300 ký tự")
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s]+$", message = "Nghệ sĩ thể hiện không chứa các kí tự đặc biệt như @ ; , . = - + , ...")
    private String artist;

    @NotBlank(message = "Thể loại nhạc không được phép để trống")
    @Size(max = 1000, message = "Thể loại nhạc không được vượt quá 1000 ký tự")
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s,]+$", message = "Ngoại trừ dấu phẩy \",\", các ký tự đặc biệt còn lại không được phép lưu")
    private String genre;

    public Song() {
    }

    public Song(int id, String name, String artist, String genre) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
