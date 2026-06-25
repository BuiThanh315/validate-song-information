package com.codegym.service.impl;

import com.codegym.model.Song;
import com.codegym.service.SongService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SongServiceImpl implements SongService {
    private static final Map<Integer, Song> songs = new HashMap<>();
    private static int idCounter = 1;

    static {
        songs.put(idCounter, new Song(idCounter++, "Chieu Nay Khong Co Mua Bay", "Thai Tuyet Tram", "Pop, Ballad"));
        songs.put(idCounter, new Song(idCounter++, "Mot Cu Lua", "Bich Phuong", "Pop, Dance"));
        songs.put(idCounter, new Song(idCounter++, "Con Mua Ngang Qua", "Son Tung MTP", "Pop, R and B"));
    }

    @Override
    public List<Song> findAll() {
        return new ArrayList<>(songs.values());
    }

    @Override
    public Song findById(int id) {
        return songs.get(id);
    }

    @Override
    public void save(Song song) {
        song.setId(idCounter);
        songs.put(idCounter++, song);
    }

    @Override
    public void update(int id, Song song) {
        if (songs.containsKey(id)) {
            song.setId(id);
            songs.put(id, song);
        }
    }
}
