package io.github.ibolanos10.musicbackend.controllers;

import io.github.ibolanos10.musicbackend.models.Artist;
import io.github.ibolanos10.musicbackend.services.ArtistService;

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
import java.util.NoSuchElementException;

/**
 * This class handles incoming HTTP requests and outgoing
 * HTTP responses for artist-related operations.
 *
 * <p>{@link RestController} combines {@code @Controller}
 * and {@code @ResponseBody}.
 * Return values are written to the HTTP response body,
 * typically serialized into JSON.
 *
 * <p>{@code @RequestMapping("/artist")} defines the base URL
 * for all endpoints within this controller.
 *
 * <p>{@code @CrossOrigin("*")} permits cross-origin browser
 * requests from any origin. It does not provide authentication.
 */

@RestController
@RequestMapping("/artist")
@CrossOrigin("*")
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @GetMapping
    public Iterable<Artist> getAllArtists(@RequestParam(name = "artistSearch", required = false) String artistSearchString) {
        return artistService.getAllArtists(artistSearchString);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artist> getArtistById(@PathVariable int id) {
        return ResponseEntity.of(artistService.getArtistById(id));
    }

    @PostMapping
    public ResponseEntity<Artist> addArtist(@RequestBody Artist artist) {
        Artist savedArtist = artistService.saveArtist(artist);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedArtist);
    }

    @PostMapping("/multiple")
    public ResponseEntity<List<List<Integer>>> addMultipleArtists(@RequestBody Artist[] artists) {
        List<List<Integer>> result = artistService.saveMultipleArtists(artists);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artist> updateArtist(
            @PathVariable int id,
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "type", required = false) String type,
            @RequestParam(name = "founded", required = false) Integer founded) {
        return ResponseEntity.of(artistService.updateArtist(id, name, type, founded));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteArtistById(@PathVariable int id) {

        try {
            artistService.deleteArtistById(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

    }

    @DeleteMapping
    public ResponseEntity<String> deleteArtistByBodyContent(@RequestBody Artist artist) {

        try {
            artistService.deleteArtistByBodyContent(artist);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

    }

}
