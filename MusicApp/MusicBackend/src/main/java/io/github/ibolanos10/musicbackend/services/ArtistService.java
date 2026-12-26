package io.github.ibolanos10.musicbackend.services;

import io.github.ibolanos10.musicbackend.models.Artist;
import io.github.ibolanos10.musicbackend.repositories.ArtistRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.NoSuchElementException;

/*
 * Service layer responsible for handling artist business logic,
 * validating data, and coordinating database operations
 * through the ArtistRepository
 */
@Service
public class ArtistService {

    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public Iterable<Artist> getAllArtists(String nameSearch) {

        if (!isBlank(nameSearch)) {
            return artistRepository.findByArtistName(nameSearch);
        }

        return artistRepository.findAllByOrderByNameAsc();
    }

    public Optional<Artist> getArtistById(int artistId) {
        return artistRepository.findById(artistId);
    }

    public Artist saveArtist(Artist artist) {

        if (artist == null) {
            throw new IllegalArgumentException("Artist cannot be null");
        }

        if (artist.getArtistId() != 0) {
            throw new IllegalArgumentException("Artist id cannot be set");
        }

        validateFoundedYear(artist.getFounded());
        return artistRepository.save(artist);
    }

    public List<List<Integer>> saveMultipleArtists(Artist[] artists) {
        List<Integer> savedIds = new ArrayList<>();
        List<Integer> rejectedIds = new ArrayList<>();

        if (isNullOrEmpty(artists)) {
            throw new IllegalArgumentException("No artists provided");
        }

        for (Artist artist : artists) {
            if (artist == null) {
                throw new IllegalArgumentException("Artist cannot be null");
            }

            if (artist.getArtistId() != 0) {
                rejectedIds.add(artist.getArtistId());
            } else {
                Artist savedArtist = saveArtist(artist);
                savedIds.add(savedArtist.getArtistId());
            }
        }
        return List.of(savedIds, rejectedIds);
    }

    public Optional<Artist> updateArtist(int artistId, String name, String type, Integer founded) {
        Optional<Artist> result = getArtistById(artistId);

        if (result.isPresent()) {
            Artist existingArtist = result.get();

            if (name != null) {
                existingArtist.setName(name);
            }

            if (type != null) {
                existingArtist.setType(type);
            }

            if (founded != null) {
                validateFoundedYear(founded);
                existingArtist.setFounded(founded);
            }

            return Optional.of(artistRepository.save(existingArtist));
        }
        return Optional.empty();
    }

    public void deleteArtistById(int artistId) {

        if (!artistExists(artistId)) {
            throw new NoSuchElementException(
                    "Artist with id " + artistId + " does not exist"
            );
        }

        if (hasAlbums(artistId)) {
            throw new IllegalStateException(
                    "Cannot delete artist with ID " + artistId
                    + " because they have associated records"
            );
        }

        artistRepository.deleteById(artistId);
    }

    public void deleteArtistByBodyContent(Artist artist) {

        if (artist == null) {
            throw new IllegalArgumentException("Artist cannot be null");
        }

        Optional<Artist> result = getArtistById(artist.getArtistId());

        if (result.isEmpty()) {
            throw new NoSuchElementException(
                    "Artist with ID " + artist.getArtistId() + " does not exist"
            );
        }

        if (!artist.equals(result.get())) {
            throw new IllegalStateException(
                    "Artist information does not match the existing record"
            );
        }

        if (hasAlbums(artist.getArtistId())) {
            throw new IllegalStateException(
                    "Cannot delete artist because they have associated albums"
            );
        }

        artistRepository.delete(result.get());
    }

    private boolean artistExists(int artistId) {
        return artistRepository.existsById(artistId);
    }

    private boolean hasAlbums(int artistId) {
        return artistRepository.countAlbumsByArtistId(artistId) > 0;
    }

    private void validateFoundedYear(int founded) {
        if (founded <= 0) {
            throw new IllegalArgumentException(
                    "Founded year must be greater than zero");
        }
    }

    private boolean isNullOrEmpty(Object[] obj) {
        return obj == null || obj.length == 0;
    }

    private boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

}
