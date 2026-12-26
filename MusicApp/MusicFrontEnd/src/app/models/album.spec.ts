import { Album } from './album';
import {Artist} from './artist';

describe('Album', () => {
  it('should create an instance', () => {
    expect(new Album()).toBeTruthy();
  });

  it('should initialize default values', (): void => {
    const album = new Album();

    expect(album.albumId).toBe(0);
    expect(album.title).toBe('');
    expect(album.artist.artistId).toBe(0);
    expect(album.artist.name).toBe('');
    expect(album.artist.type).toBe('');
    expect(album.artist.founded).toBe(0);
    expect(album.genre).toBe('');
    expect(album.label).toBe('');
    expect(album.trackCount).toBe(0);
    expect(album.imageUrl).toBe('');
  });

  it('should initialize with provided values', (): void => {
    const album = new Album(
      1,
      'The Best of Linkin Park',
      new Artist(1, 'Linkin Park', 'Rock', 1996),
      'Rock',
      'Linkin Park Label',
      100,
      'https://example.com/image.jpg'
      );

    expect(album.albumId).toBe(1);
    expect(album.title).toBe('The Best of Linkin Park');
    expect(album.artist.artistId).toBe(1);
    expect(album.artist.name).toBe('Linkin Park');
    expect(album.artist.type).toBe('Rock');
    expect(album.artist.founded).toBe(1996);
    expect(album.genre).toBe('Rock');
    expect(album.label).toBe('Linkin Park Label');
    expect(album.trackCount).toBe(100);
    expect(album.imageUrl).toBe('https://example.com/image.jpg');
  });

  it('should create independent default artist object', (): void => {
    const album1 = new Album();
    const album2 = new Album();

    album1.artist.name = 'Linkin Park';

    expect(album2.artist.name).toBe('');
    expect(album1.artist).not.toBe(album2.artist);
  })

});
