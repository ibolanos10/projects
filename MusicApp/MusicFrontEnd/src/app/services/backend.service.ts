import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams, HttpResponse} from '@angular/common/http';
import { BehaviorSubject, Observable} from 'rxjs';

// importing the environment object for use here
import { environment } from '../../environments/environment';

// Importing our data models
import { Album } from '../models/album';
import { Artist } from '../models/artist';

// to create a service, use -- ng g service <serviceName>

// a service in Angular provides centralized functionality
// we're using it for all our backend calls
// services can also hold and share data between components

// The @Injectable decorator enables dependency injection,
// much like beans in Spring Boot
@Injectable({
  providedIn: 'root',
})
export class BackendService {
  // a BehaviorSubject stores the current value
  // and notifies subscribers when it emits a new value
  private rawUser = new BehaviorSubject<string>('Genevieve McDaniels');

  // expose the BehaviorSubject as an Observable
  // so components can subscribe to it
  user = this.rawUser.asObservable();

  // update the current value and notify subscribers
  changeUser(name: string): void {
    this.rawUser.next(name);
  }

  // taking the URL out of the environment and putting it into a variable
  private readonly url: string = environment.backendUrl;

  // this injects the HttpClient functionality wherever we need it
  constructor(private http: HttpClient) { }

  // This function makes a GET request for all albums.
  // It returns an Observable of the full HttpResponse.
  // An Observable emits values to its subscribers.
  // The HTTP request is executed when we subscribe.
  getAllAlbums(): Observable<HttpResponse<any>> {
    return this.http.get<any>(this.url + "album", { observe: 'response' });
  }

  // getting a single album via ID
  // http://localhost:8080/album/id is the endpoint
  getAlbumById(albumId: number): Observable<HttpResponse<any>> {
    return this.http.get<any>(this.url + "album/" + albumId, { observe: 'response'} );
  }

  // searching albums by title or artist name
  // the ? indicates that the parameter is optional
  searchAlbums(titleSearch?: string, artistSearch?: string): Observable<HttpResponse<any>> {
    // creating an object to hold our HTTP request parameters
    let parameters = new HttpParams();

    if (titleSearch) {
      parameters = parameters.set('titleSearch', titleSearch);
    }

    if (artistSearch) {
      parameters = parameters.set('artistSearch', artistSearch);
    }

    return this.http.get<any>(this.url + "album", { observe: 'response', params: parameters } );
  }

  // deleting an album using its ID
  deleteAlbumById(album: Album): Observable<HttpResponse<any>> {
    return this.http.delete<any>(`${this.url}album/${album.albumId}`, { observe: 'response' });
  }

  // deleting an album in the request body
  deleteAlbumInBody(album: Album): Observable<HttpResponse<any>> {
    return this.http.delete<any>(this.url + "album", { observe: 'response', body: album } );
  }

  // posting a new album
  addAlbumInBody(album: Album): Observable<HttpResponse<any>> {
    return this.http.post<any>(this.url + 'album', album, { observe: 'response' } );
  }

  // posting multiple albums in the request body
  addMultipleAlbumsInBody(albums: Album[]): Observable<HttpResponse<any>> {
    return this.http.post<any>(this.url + 'album/multiple', albums, { observe: 'response' } );
  }

  updateAlbumWithParams(album: Album): Observable<HttpResponse<any>> {
    // creating an object to hold our HTTP request parameters
    let parameters = new HttpParams().set('title', album.title)
                                          .set('artistId', album.artist.artistId)
                                          .set('genre', album.genre)
                                          .set('label', album.label)
                                          .set('trackCount', album.trackCount)
                                          .set('imageUrl', album.imageUrl);

    return this.http.put<any>(this.url + 'album/' + album.albumId, {}, { observe: 'response', params: parameters } );
  }

  // Artists methods

  // getting all artists
  getAllArtists(): Observable<HttpResponse<any>> {
    return this.http.get<any>(this.url + "artist", { observe: 'response' });
  }

  // getting a single artist via ID
  getArtistById(artistId: number): Observable<HttpResponse<any>> {
    return this.http.get<any>(this.url + "artist/" + artistId, { observe: 'response' } );
  }

  // searching artists by name
  searchArtists(artistSearch?: string): Observable<HttpResponse<any>> {
    // creating an object to hold our HTTP request parameters
    let parameters = new HttpParams();

    if (artistSearch) {
      parameters = parameters.set('artistSearch', artistSearch);
    }

    return this.http.get<any>(this.url + "artist", { observe: 'response', params: parameters } );
  }

  // adding an artist
  addNewArtist(artist: Artist): Observable<HttpResponse<any>> {
    // three args = URL, body, options
    return this.http.post<any>(this.url + 'artist', artist, { observe: 'response' } );
  }

  addMultipleArtists(artists: Artist[]): Observable<HttpResponse<any>> {
    return this.http.post<any>(this.url + 'artist/multiple', artists, { observe: 'response' } );
  }

  // delete an artist by ID
  deleteArtistById(artist: Artist): Observable<HttpResponse<any>> {
    return this.http.delete<any>(`${this.url}artist/${artist.artistId}`, { observe: 'response' } );
  }

  // deleting an artist in the request body
  deleteArtistInBody(artist: Artist): Observable<HttpResponse<any>> {
    return this.http.delete<any>(this.url + 'artist', { observe: 'response', body: artist } );
  }

  // update an artist using request parameters
  updateArtistWithParams(artist: Artist): Observable<HttpResponse<any>> {
    // creating an object to hold our HTTP request parameters
    let parameters = new HttpParams().set('name', artist.name)
                                                .set('type', artist.type)
                                                .set('founded', artist.founded);
    return this.http.put<any>(this.url + 'artist/' + artist.artistId, {}, { observe: 'response', params: parameters } );
  }

}
