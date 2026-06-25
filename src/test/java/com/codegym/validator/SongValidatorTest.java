package com.codegym.validator;

import com.codegym.model.Song;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class SongValidatorTest {

    private Validator validator;

    @BeforeEach
    public void setUp() {
        ValidatorFactory factory = Validation.byDefaultProvider()
                .configure()
                .messageInterpolator(new ParameterMessageInterpolator())
                .buildValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testValidSong() {
        Song song = new Song(1, "Chieu Nay Khong Co Mua Bay", "Thai Tuyet Tram", "Pop, Ballad");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testEmptyName() {
        Song song = new Song(1, "", "Thai Tuyet Tram", "Pop, Ballad");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("name")));
    }

    @Test
    public void testSpecialCharInName() {
        Song song = new Song(1, "Chieu Nay @ Mua Bay", "Thai Tuyet Tram", "Pop, Ballad");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("name")));
    }

    @Test
    public void testValidVietnameseDiacriticsInNameAndArtist() {
        Song song = new Song(1, "Chiều Nay Không Có Mưa Bay", "Thái Tuyết Trâm", "Pop, Ballad");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testSpecialCharInArtist() {
        Song song = new Song(1, "Chiều Nay Không Có Mưa Bay", "Thái Tuyết Trâm;", "Pop, Ballad");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("artist")));
    }

    @Test
    public void testGenreWithCommaIsAllowed() {
        Song song = new Song(1, "Chiều Nay Không Có Mưa Bay", "Thái Tuyết Trâm", "Pop, Ballad, Acoustic");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testGenreWithSpecialCharNotAllowed() {
        Song song = new Song(1, "Chiều Nay Không Có Mưa Bay", "Thái Tuyết Trâm", "Pop; Ballad");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("genre")));
    }

    @Test
    public void testNameLengthExceedsLimit() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 801; i++) {
            sb.append("a");
        }
        Song song = new Song(1, sb.toString(), "Thái Tuyết Trâm", "Pop, Ballad");
        Set<ConstraintViolation<Song>> violations = validator.validate(song);
        assertFalse(violations.isEmpty());
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("name")));
    }
}
