package io.github.ibolanos10.musicbackend.controllers;

import io.github.ibolanos10.musicbackend.models.Album;
import io.github.ibolanos10.musicbackend.services.AlbumService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * This class handles incoming HTTP requests and outgoing
 * HTTP responses for album-related operations.
 *
 * <p>{@link RestController} combines {@code @Controller}
 * and {@code @ResponseBody}.
 * Return values are written to the HTTP response body,
 * typically serialized into JSON.
 *
 * <p>{@code @RequestMapping("/album")} defines the base URL
 * for all endpoints within this controller.
 *
 * <p>{@code @CrossOrigin("*")} permits cross-origin browser
 * requests from any origin. It does not provide authentication.
 */

@RestController
@RequestMapping("/album")
@CrossOrigin("*")
public class AlbumController {

    /*
    * Constructor injection allows Spring to provide
    * the AlbumService dependency to this controller.
    */
    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    /*
    * this says if I receive a GET request with no additional suffix, use this method
    * this is an endpoint for GET requests to, in our case: http://localhost:8080/album
    */
    @GetMapping
    public Iterable<Album> getAllAlbums(@RequestParam(name = "titleSearch", required = false) String titleSearchString,
                                        @RequestParam(name = "artistSearch", required = false) String artistSearchString) {
        return albumService.getAllAlbums(titleSearchString, artistSearchString);
    }

    /**
     * Retrieves an album using its unique ID.
     *
     * @param id the unique album ID
     * @return 200 OK with the album, or 404 Not Found
     *         if the album does not exist
     */

    @GetMapping("/{id}")
    public ResponseEntity<Album> getAlbumById(@PathVariable int id) {
        return ResponseEntity.of(albumService.getAlbumById(id));
    }

    /*
    * this method sends back an HTTPResponse, the body of which is JSON = JavaScript Object Notation
    *
    * A JS Object looks like this { }
    * If the Object has contents, it looks like this
    *
    * {
    *   "name": "Douglas Fairbanks"
    *   "age": 99
    *   "children": [ "Meg", "Doug Jr", "Xybot" ]
    * }
    *
    * A JS Array looks like this [ ]
    * If the array has contents, it looks like [ 1, 3, 5, 8 ]
    *
    * Arrays can contain objects, and vice versa, and arrays contents don't have to be the same type
    */

    /*
    * this is an endpoint for POST request to, in our case, http://localhost:8080/album
    * @PostMapping
    * you can add HTTP status codes to inform your user what happened
    * https://developer.mozilla.org/en-US/docs/Web/HTTP/Status
    */
    @PostMapping
    public ResponseEntity<Album> addAlbum(@RequestBody Album album) {
        Album savedAlbum = albumService.saveAlbum(album);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAlbum);
    }

    /*
    * Accepts an array of albums in the request body.
    * Returns two lists containing saved and rejected album IDs.
    */
    @PostMapping("/multiple")
    public ResponseEntity<List<List<Integer>>> addMultipleAlbums(@RequestBody Album[] albums) {
        List<List<Integer>> result = albumService.saveMultipleAlbums(albums);
        return ResponseEntity.ok(result);
    }

    /*
    * this is an endpoint for updating an existing record
    */
    @PutMapping("/{id}")
    public ResponseEntity<Album> updateAlbum(
            @PathVariable int id,
            @RequestParam(name = "title", required = false) String title,
            @RequestParam(name = "artistId", required = false) Integer artistId,
            @RequestParam(name = "genre", required = false) String genre,
            @RequestParam(name = "label", required = false) String label,
            @RequestParam(name = "trackCount", required = false) Integer trackCount,
            @RequestParam(name = "imageUrl", required = false) String imageUrl) {

        return ResponseEntity.of(
                albumService.updateAlbum(
                        id, title, artistId, genre, label, trackCount, imageUrl
                )
        );
    }

    /*
    * Deletes an album using its unique ID.
    * The service returns a boolean indicating success or failure.
    *
    * Returns 204 No Content if successfully deleted,
    * or 404 Not Found if the album does not exist.
    */
    @DeleteMapping("/{id}")
    /*
    * a ResponseEntity is a way to build an HttpResponse
    * where we can assign different statuses and content for different results
    * the type of the RE is whatever we want to put in the body
    */
    public ResponseEntity<Void> deleteAlbumById(@PathVariable int id) {

        if (albumService.deleteAlbumById(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /*
    * this deletes an Object sent in the request body
    * ResponseEntity<Void> means the HTTP response does not contain a body
    */
    @DeleteMapping
    public ResponseEntity<Void> deleteAlbumByBodyContent(@RequestBody Album album) {

        if (albumService.deleteAlbumByBodyContent(album)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.badRequest().build();
    }

}
