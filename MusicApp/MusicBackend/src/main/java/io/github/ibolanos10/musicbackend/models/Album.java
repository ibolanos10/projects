package io.github.ibolanos10.musicbackend.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.Objects;

/*
* we need properties for each field in the database table
* regular Java naming conventions
* we need a no-args constructor AND an argument constructor
* we need getters, setters, full encapsulation, etc.
* toString() optional, useful for debugging
*
* this annotation states that this class corresponds to a database table record = @Entity
* this one tells it which table it corresponds to = @Table(name = "album")
*/
@Entity
@Table(name = "album")
public class Album {
    /*
    * Id tells us this is a primary key
    * GeneratedValue tells us the database must generate this and how
    * Column tells us which database column this variable goes with
    * order does not matter
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "album_id")
    private int albumId;

    @Column(name = "title")
    private String title;

    /*
     * Establishes a many-to-one relationship between Album and Artist.
     *
     * Multiple albums can belong to the same artist.
     * Each album must belong to an artist.
     *
     * JoinColumn specifies the foreign key column in the album table.
     * No cascading operations are enabled by default.
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "artist_id", nullable = false)
    private Artist artist;

    @Column(name = "genre")
    private String genre;

    @Column(name = "label")
    private String label;

    @Column(name = "track_count")
    private int trackCount;

    @Column(name = "image_url")
    private String imageUrl;

    public Album() {}

    public Album(String title, Artist artist, String genre, String label, int trackCount, String imageUrl) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.label = label;
        this.trackCount = trackCount;
        this.imageUrl = imageUrl;
    }

    public int getAlbumId() {
        return albumId;
    }

    public void setAlbumId(int albumId) {
        this.albumId = albumId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getTrackCount() {
        return trackCount;
    }

    public void setTrackCount(int trackCount) {
        this.trackCount = trackCount;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "Album [albumId=" + this.albumId
                + ", title=" + this.title
                + ", artist=" + this.artist
                + ", genre=" + this.genre
                + ", label=" + this.label
                + ", trackCount=" + this.trackCount
                + ", imageUrl=" + this.imageUrl
                + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (this == obj) {
            return true;
        }

        if (this.getClass() != obj.getClass()) {
            return false;
        }

        final Album other = (Album) obj;

        return this.albumId == other.albumId
                && Objects.equals(this.artist, other.artist)
                && Objects.equals(this.genre, other.genre)
                && Objects.equals(this.label, other.label)
                && Objects.equals(this.title, other.title)
                && this.trackCount == other.trackCount
                && Objects.equals(this.imageUrl, other.imageUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.albumId,
                this.title,
                this.artist,
                this.genre,
                this.label,
                this.trackCount,
                this.imageUrl
        );
    }

}
