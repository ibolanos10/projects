package io.github.ibolanos10.musicbackend.services;

import io.github.ibolanos10.musicbackend.models.Album;
import io.github.ibolanos10.musicbackend.models.Artist;
import io.github.ibolanos10.musicbackend.repositories.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * Service layer responsible for handling album business logic,
 * validating data, and coordinating database operations
 * through the repositories.
 *
 * The @Service annotation allows Spring to manage this
 * class as a bean for dependency injection.
 */
@Service
public class AlbumService {

    private final AlbumRepository albumRepository;

    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    public Iterable<Album> getAllAlbums(String titleSearchString, String artistSearchString) {

        if (!isBlank(titleSearchString)) {
            return albumRepository.findByAlbumTitle(titleSearchString);
        } else if (!isBlank(artistSearchString)) {
            return albumRepository.findByArtistName(artistSearchString);
        } else {
            return albumRepository.findAllOrderByTitleAsc();
        }
    }

    public Optional<Album> getAlbumById(int albumId) {
        return albumRepository.findById(albumId);
    }

    public Album saveAlbum(Album album) {

        if (album == null) {
            throw new IllegalArgumentException("Album cannot be null");
        }

        if (album.getAlbumId() != 0) {
            throw new IllegalArgumentException("Album id cannot be set");
        }

        return albumRepository.save(album);
    }

    public List<List<Integer>> saveMultipleAlbums(Album[] albums) {
        List<Integer> savedIds = new ArrayList<>();
        List<Integer> rejectedIds = new ArrayList<>();

        if (isNullOrEmpty(albums)) {
            throw new IllegalArgumentException("No albums provided");
        }

        for (Album album : albums) {
            if (album == null) {
                throw new IllegalArgumentException("Album cannot be null");
            }

            if (album.getAlbumId() != 0) {
                rejectedIds.add(album.getAlbumId());
            } else {
                Album savedAlbum = saveAlbum(album);
                savedIds.add(savedAlbum.getAlbumId());
            }
        }

        return List.of(savedIds, rejectedIds);
    }

    public Optional<Album> updateAlbum(int albumId,
                                             String title,
                                             Integer artistId,
                                             String genre,
                                             String label,
                                             Integer trackCount,
                                             String imageUrl) {

        Optional<Album> result = getAlbumById(albumId);

        if (result.isPresent()) {

            // Retrieve the existing album from the Optional
            Album existingAlbum = result.get();

            // Update only the fields that were provided
            if (title != null) {
                existingAlbum.setTitle(title);
            }

            if (artistId != null) {
                Artist tempArtist = new Artist();
                tempArtist.setArtistId(artistId);
                existingAlbum.setArtist(tempArtist);
            }

            if (genre != null) {
                existingAlbum.setGenre(genre);
            }

            if (label != null) {
                existingAlbum.setLabel(label);
            }

            if (trackCount != null) {
                existingAlbum.setTrackCount(trackCount);
            }

            if (imageUrl != null) {
                existingAlbum.setImageUrl(imageUrl);
            }

            return Optional.of(albumRepository.save(existingAlbum));
        }

        return Optional.empty();
    }

    public boolean deleteAlbumById(int albumId) {
        // checking if the record exists with the given id exists in the database
        if (albumExists(albumId)) {
            // if so, delete the record
            albumRepository.deleteById(albumId);
            return true;
        }
        return false;
    }

    public boolean deleteAlbumByBodyContent(Album album) {
        /*
        * checking that the record with the given id exists
        * AND that it's fully equal to the sent album
        * .equals() method overridden in the Album model
        */

        if (album == null) {
            return false;
        }

        Optional<Album> result = getAlbumById(album.getAlbumId());

        if (result.isPresent() && album.equals(result.get())) {
            albumRepository.delete(result.get());
            return true;
        }
        return false;
    }

    private boolean albumExists(int albumId) {
        return albumRepository.existsById(albumId);
    }

    private boolean isNullOrEmpty(Object[] obj) {
        return obj == null || obj.length == 0;
    }

    private boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
}
