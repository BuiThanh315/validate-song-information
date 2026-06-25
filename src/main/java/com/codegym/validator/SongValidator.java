package com.codegym.validator;

import com.codegym.model.Song;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

@Component
public class SongValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Song.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Song song = (Song) target;

        // Validate name
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", "name.empty", "Tên bài hát không được phép để trống");
        if (song.getName() != null && !song.getName().trim().isEmpty()) {
            if (song.getName().length() > 800) {
                errors.rejectValue("name", "name.length", "Tên bài hát không được vượt quá 800 ký tự");
            }
            if (!song.getName().matches("^[\\p{L}\\p{N}\\s]+$")) {
                errors.rejectValue("name", "name.special", "Tên bài hát không chứa các kí tự đặc biệt như @ ; , . = - + , ...");
            }
        }

        // Validate artist
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "artist", "artist.empty", "Nghệ sĩ thể hiện không được phép để trống");
        if (song.getArtist() != null && !song.getArtist().trim().isEmpty()) {
            if (song.getArtist().length() > 300) {
                errors.rejectValue("artist", "artist.length", "Nghệ sĩ thể hiện không quá 300 ký tự");
            }
            if (!song.getArtist().matches("^[\\p{L}\\p{N}\\s]+$")) {
                errors.rejectValue("artist", "artist.special", "Nghệ sĩ thể hiện không chứa các kí tự đặc biệt như @ ; , . = - + , ...");
            }
        }

        // Validate genre
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "genre", "genre.empty", "Thể loại nhạc không được phép để trống");
        if (song.getGenre() != null && !song.getGenre().trim().isEmpty()) {
            if (song.getGenre().length() > 1000) {
                errors.rejectValue("genre", "genre.length", "Thể loại nhạc không được vượt quá 1000 ký tự");
            }
            if (!song.getGenre().matches("^[\\p{L}\\p{N}\\s,]+$")) {
                errors.rejectValue("genre", "genre.special", "Ngoại trừ dấu phẩy \",\", các ký tự đặc biệt còn lại không được phép lưu");
            }
        }
    }
}
