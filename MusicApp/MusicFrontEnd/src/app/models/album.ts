import { Artist} from './artist';

export class Album {

  // properties
  albumId: number;
  title: string;
  artist: Artist;
  genre: string;
  label: string;
  trackCount: number;
  imageUrl: string;

  constructor(albumId: number = 0,
              title: string = '',
              artist: Artist = new Artist(),
              genre: string = '',
              label: string = '',
              trackCount: number = 0,
              imageUrl: string = '') {
    this.albumId = albumId;
    this.title = title;
    this.artist = artist;
    this.genre = genre;
    this.label = label;
    this.trackCount = trackCount;
    this.imageUrl = imageUrl;
  }

  // TypeScript automatically invokes getters and setters

}
