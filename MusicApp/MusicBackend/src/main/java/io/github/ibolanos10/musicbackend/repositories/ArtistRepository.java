package io.github.ibolanos10.musicbackend.repositories;

import io.github.ibolanos10.musicbackend.models.Artist;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtistRepository extends CrudRepository<Artist, Integer> {

    @Query(value = "SELECT * FROM artist WHERE name LIKE %?1%", nativeQuery = true)
    public Iterable<Artist> findByArtistName(String searchString);

    @Query(value = "SELECT * FROM artist ORDER BY name ASC", nativeQuery = true)
    public Iterable<Artist> findAllByOrderByNameAsc();

    @Query(value = "SELECT COUNT(*) FROM album WHERE artist_id = ?1", nativeQuery = true)
    public long countAlbumsByArtistId(int artistId);

}
