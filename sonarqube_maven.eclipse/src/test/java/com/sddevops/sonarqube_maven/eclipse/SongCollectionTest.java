package com.sddevops.sonarqube_maven.eclipse;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.time.LocalDateTime;
import java.time.Month;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.MockedStatic;

class SongCollectionTest {

	private SongCollection sc;
	private Song s1;
	private Song s2;
	private Song s3;
	private Song s4;
	private final int songCollectionSize = 4;
	private SongCollection scWithSize1;

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() {
		sc = new SongCollection();
		s1 = new Song("001", "good 4 u", "Olivia Rodrigo", 3.59);
		s2 = new Song("002", "Peaches", "Justin Bieber", 3.18);
		s3 = new Song("003", "MONTERO", "Lil Nas", 2.3);
		s4 = new Song("004", "bad guy", "billie eilish", 3.14);
		sc.addSong(s1);
		sc.addSong(s2);
		sc.addSong(s3);
		sc.addSong(s4);
		scWithSize1 = new SongCollection(1);
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() {
		sc = null;
		scWithSize1 = null;
	}

	/**
	 * Test method for
	 * {@link com.sddevops.sonarqube_maven.eclipse.eclipse.SongCollection#getSongs()}.
	 */
	@Test
	void testGetSongs() {
		List<Song> testSc = sc.getSongs();
		assertEquals(songCollectionSize, testSc.size());
	}

	/**
	 * Test method for
	 * {@link com.sddevops.sonarqube_maven.eclipse.eclipse.SongCollection#addSong(com.sddevops.sonarqube_maven.eclipse.eclipse.Song)}.
	 */
	@Test
	void testAddSong() {
		List<Song> testSc = sc.getSongs();
		// Assert that Song Collection is equals to Song Collection Size : 4
		assertEquals(songCollectionSize, testSc.size());
		// Act
		sc.addSong(s1);
		// Assert that Song Collection is equals to Song Collection Size + 1 : 5
		assertEquals(songCollectionSize + 1, testSc.size());

		scWithSize1.addSong(s1);
		scWithSize1.addSong(s2);
		scWithSize1.addSong(s3);
		assertEquals(1, scWithSize1.getSongs().size());

	}

	/**
	 * Test method for
	 * {@link com.sddevops.sonarqube_maven.eclipse.eclipse.SongCollection#sortSongsByTitle()}.
	 */
	@Test
	void testSortSongsByTitle() {
		List<Song> sortedSongList = sc.sortSongsByTitle();
		assertEquals("MONTERO", sortedSongList.get(0).getTitle());
		assertEquals("Peaches", sortedSongList.get(1).getTitle());
		assertEquals("bad guy", sortedSongList.get(2).getTitle());
		assertEquals("good 4 u", sortedSongList.get(3).getTitle());

	}

	/**
	 * Test method for
	 * {@link com.sddevops.sonarqube_maven.eclipse.eclipse.SongCollection#sortSongsBySongLength()}.
	 */
	@Test
	void testSortSongsBySongLength() {
		List<Song> sortedSongByLengthList = sc.sortSongsBySongLength();
		assertEquals(3.59, sortedSongByLengthList.get(0).getSongLength());
		assertEquals(3.18, sortedSongByLengthList.get(1).getSongLength());
		assertEquals(3.14, sortedSongByLengthList.get(2).getSongLength());
		assertEquals(2.3, sortedSongByLengthList.get(3).getSongLength());

	}

	/**
	 * Test method for
	 * {@link com.sddevops.sonarqube_maven.eclipse.eclipse.SongCollection#findSongsById(java.lang.String)}.
	 */
	@Test
	void testFindSongsById() {
		Song song = sc.findSongsById("004");
		assertEquals("billie eilish", song.getArtiste());
		assertNull(sc.findSongsById("doesnt exist"));

	}

	/**
	 * Test method for
	 * {@link com.sddevops.sonarqube_maven.eclipse.eclipse.SongCollection#findSongByTitle(java.lang.String)}.
	 */
	@Test
	void testFindSongByTitle() {
		Song song = sc.findSongByTitle("MONTERO");
		assertEquals("Lil Nas", song.getArtiste());
		assertNull(sc.findSongByTitle("doesnt exist"));

	}
	@Test
	void testFetchSongOfTheDay() {
		/*
		 * We will first mock the expected Song of the Day
		 * This will act as a pre-determined result regardless of the actual Song of the day
		 */
		String mockJson = """
			{
					"id": "001",
					"title": "Mock Song",
					"artiste": "Mock Artist",
					"songLength": 4.25
			}
		""";
	
	/*.
	 * This means that we are trying to mock the fetchSongJson method within the SongCollection class. Once the fetchSongJson method is called, it will return the mockJson JSON object.
	 * 
	 */
	
	SongCollection collection = spy(new SongCollection());
	doReturn(mockJson).when(collection).fetchSongJson();
	
	 //Now we can call the actual function to test it
	Song result = collection.fetchSongOfTheDay();
	
	assertNotNull(result);
	// The mock response is returned instead of the actual song of the day
	assertEquals("001", result.getId());
	assertEquals("Mock Song", result.getTitle());
	assertEquals("Mock Artist", result.getArtiste());
	assertEquals(4.25, result.getSongLength());
	}
	
	@Test
	void testInvalidFetchSongOfTheDay() {
		
		SongCollection collection = spy(new SongCollection());
		doReturn(null).when(collection).fetchSongJson();
		
		//Now we can call the actual function to test it
		Song result = collection.fetchSongOfTheDay();
		
		assertNull(result);
	}
	
	@Test
	void testExceptionHandlingInFetchSongOfTheDay() {
		SongCollection collection = spy(new SongCollection());
		doThrow(new RuntimeException("API failed")).when(collection).fetchSongJson();
		
		//Now we can call the actual function to test it
		Song result = collection.fetchSongOfTheDay();
		
		assertNull(result);
		assertEquals(0, collection.getSongs().size());
	}
	
	@Test
	void testFetchSongOfTheDay_TaylorSwift_SetsInitialsAndAddsSong() {
	    String mockJson = """
	        {
	                "id": "010",
	                "title": "Cardigan",
	                "artiste": "Taylor Swift",
	                "songLength": 3.59
	        }
	    """;

	    SongCollection collection = spy(new SongCollection());
	    doReturn(mockJson).when(collection).fetchSongJson();

	    Song result = collection.fetchSongOfTheDay();

	    assertNotNull(result);
	    assertEquals("TS", result.getArtiste());
	    assertEquals("Cardigan", result.getTitle());
	    // Song should be added to the collection
	    assertEquals(1, collection.getSongs().size());
	    assertEquals("TS", collection.getSongs().get(0).getArtiste());
	}

	@Test
	void testFetchSongOfTheDay_BrunoMars_SetsInitialsAndAddsSong() {
	    String mockJson = """
	        {
	                "id": "020",
	                "title": "Uptown Funk",
	                "artiste": "Bruno Mars",
	                "songLength": 4.30
	        }
	    """;

	    SongCollection collection = spy(new SongCollection());
	    doReturn(mockJson).when(collection).fetchSongJson();

	    Song result = collection.fetchSongOfTheDay();

	    assertNotNull(result);
	    assertEquals("BM", result.getArtiste());
	    assertEquals("Uptown Funk", result.getTitle());
	    assertEquals(1, collection.getSongs().size());
	    assertEquals("BM", collection.getSongs().get(0).getArtiste());
	}

	@Test
	void testFetchSongOfTheDay_OtherArtiste_NotAddedToCollection() {
	    String mockJson = """
	        {
	                "id": "030",
	                "title": "Random Song",
	                "artiste": "Random Artiste",
	                "songLength": 2.50
	        }
	    """;

	    SongCollection collection = spy(new SongCollection());
	    doReturn(mockJson).when(collection).fetchSongJson();

	    Song result = collection.fetchSongOfTheDay();

	    assertNotNull(result);
	    // Artiste name should remain unchanged
	    assertEquals("Random Artiste", result.getArtiste());
	    // Song should NOT be added to the collection
	    assertEquals(0, collection.getSongs().size());
	}
	
	@Test
	void testGetYearofSongCollection() {
		//Creating a pre-determind value in June 2024
		LocalDateTime mockDate = LocalDateTime.of(2024, Month.JUNE, 18, 16, 30);
		
		//LocalDateTime is a static class, hence we need to use mockStatic here
		try (MockedStatic<LocalDateTime> mocked = mockStatic(LocalDateTime.class)) {
			
			//I want to mock the now() function of the LocalDateTime class
			//This means that later, when my program tries to run LocalDaterTime.now(),
			//it will always give the mock date instead of today's actual date
			mocked.when(LocalDateTime::now).thenReturn(mockDate);
			
			Song song = new Song("1", "Eric", "Test Song", 3.45);
			SongCollection collection = new SongCollection();
			collection.addSong(song);
			
			assertEquals("2024", collection.getYearCreated());
		}
	}
	
	@Test
	void testGetFullDateCreated() {
		LocalDateTime mockDate = LocalDateTime.of(2025, Month.DECEMBER, 14, 16, 25);
		try (MockedStatic<LocalDateTime> mocked = mockStatic(LocalDateTime.class)) {
			mocked.when(LocalDateTime::now).thenReturn(mockDate);
			
			SongCollection collection = new SongCollection();
			assertEquals("14/12/2025", collection.getFullDateCreated());
		}
	}
	
	@Test
	void testSameDateCreatedComparison() {
		LocalDateTime mockDate = LocalDateTime.of(2025, Month.DECEMBER, 14, 16, 25);
		LocalDateTime otherMockDate = LocalDateTime.of(2025, Month.DECEMBER, 14, 16, 25);
		
		try (MockedStatic<LocalDateTime> mocked = mockStatic(LocalDateTime.class)) {
			mocked.when(LocalDateTime::now).thenReturn(mockDate);
			SongCollection firstCollection = new SongCollection();
			
			mocked.when(LocalDateTime::now).thenReturn(otherMockDate);
			SongCollection secondCollection = new SongCollection();
			
			String result = "My collection was created at the same time!";
			assertEquals(result, firstCollection.compareCollection(secondCollection));
		}
	}
	
	@Test
	void testBeforeDateCreatedComparison() {
	    LocalDateTime mockDate = LocalDateTime.of(2025, Month.DECEMBER, 12, 20, 30);
	    LocalDateTime otherMockDate = LocalDateTime.of(2025, Month.DECEMBER, 14, 16, 25);

	    try (MockedStatic<LocalDateTime> mocked = mockStatic(LocalDateTime.class)) {
	        mocked.when(LocalDateTime::now).thenReturn(mockDate);
	        SongCollection firstCollection = new SongCollection();

	        mocked.when(LocalDateTime::now).thenReturn(otherMockDate);
	        SongCollection secondCollection = new SongCollection();

	        String result = "My collection is older!";
	        assertEquals(result, firstCollection.compareCollection(secondCollection));
	    }
	}
}