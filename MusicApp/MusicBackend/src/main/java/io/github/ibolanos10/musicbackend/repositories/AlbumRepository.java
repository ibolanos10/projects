package io.github.ibolanos10.musicbackend.repositories;

import io.github.ibolanos10.musicbackend.models.Album;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/*
* we need this to designate this interface as a Repository
* this allows it to be injected elsewhere
* this repository automatically generates all the CRUD operations
* we'll need for this specific table
*/
@Repository
public interface AlbumRepository extends CrudRepository<Album, Integer> {

    /*
    * you can write your own queries using JPQL - Jakarta Persistence Query Language
    * it's similar to SQL but not quite the same
    * you can use to modify the stock queries going from your repo to your database
    *
    * the Query annotation outlines what query this method sends to the database when it is run
    * the value is the query itself nativeQuery tells us this native SQL query
    * some modifications are necessary for this syntax
    * for instance, we don't need quotes or parentheses around our LIKE value
    * ?1 = the first parameter fed in, ?2 would be a second if we had it
    */
    @Query(value = "SELECT * FROM album WHERE title LIKE %?1%", nativeQuery = true)
    // declare your method, this is an interface so we can't include implementation
    public Iterable<Album> findByAlbumTitle(String searchString);

    @Query(value = "SELECT al.* FROM album al " +
            "INNER JOIN artist ar ON al.artist_id = ar.artist_id " +
            "WHERE ar.name = ?1", nativeQuery = true)
    public Iterable<Album> findByArtistName(String artistName);

    @Query(value = "SELECT * FROM album ORDER BY title ASC", nativeQuery = true)
    public Iterable<Album> findAllOrderByTitleAsc();

}
