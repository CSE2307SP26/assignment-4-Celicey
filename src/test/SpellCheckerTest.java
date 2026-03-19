package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;



//Step 1: Construct Objects
//Step 2: Call the method being tested
//Step 3: Use assertions to verify the results


class SpellCheckerTest {

	@Test
	//A spellchecker should be able to tell us how many words it currently knows about
	void test() {
		SpellChecker checker = new SpellChecker();
		
		int words = checker.getNumberOfWords();

		assertEquals(0, words);
	}

	@Test
	//The number of words a spellchecker knows about should go up by one whenever a new word is added
	void test() {
		SpellChecker checker = new SpellChecker();
				
		int words = checker.getNumberOfWords("Words");

		assertEquals(1, words);
	}

	@Test
	//If a word is added that is already contained in the spellchecker, then the number of words contained in the spellchecker should not change
	void test() {
		SpellChecker checker = new SpellChecker();

		int words = checker.getNumberOfWords("Words are Words that are Words");

		assertEquals(3, checker);
	}

	@Test
	//A spellchecker should be able to accept a properly spelled word and return an indication that it is properly spelled
	void test() {
		SpellChecker checker = new SpellChecker();

		int[] incorrectWords = checker.getWrongWords("This is properly spelled.");

		assertEquals(0, incorrectWords.length());
	}

	@Test
	//A spellchecker should be able to accept an improperly spelled word and return an indication that it is improperly spelled
	void test() {
			SpellChecker checker = new SpellChecker();

			int[] incorrectWords = checker.getWrongWords("This is sjflproperly spidlled.");

			assertEquals(2, incorrectWords.length);
		}

	@Test
	//A spellchecker should ignore case when checking how words are spelled (i.e. "cat" and "CaT" are both properly spelled as long 
	//as "cat" (or "Cat" or "caT", etc.) appears in our spellchecker.
	void test() {
		SpellChecker checker = new SpellChecker();

		int[] incorrectWords = checker.getWrongWords("Cat cat CaT CAT cAt cAT");

		assertEquals(0, incorrectWords.length);
	}

	@Test
	//A spellchecker should be able to recommend a properly spelled word for any String that it is given. In other words, 
	// if I were to input the String "bamk", the spell checker could suggest that the word "bank" is properly spelled, meaning 
	// that the word "bank" is the alphabetically closest word in the spellchecker to the given String "bamk"
	void test() {
		SpellChecker checker = new SpellChecker();

		String[] corrections = checker.getCorrectedWords("bamk");

		assertEquals("bank", corrections[0]);
	}

	@Test
	//If we ask the spellchecker to suggest a properly spelled word for a String that is already properly 
	//spelled, it should simply return the original word.
	void test() {
		SpellChecker checker = new SpellChecker();

		String[] corrections = checker.getCorrectedWords("bamk");

		assertEquals(0, corrections.length);
	}

	@Test
	//Additional test 1: Test to see if it returns a completely corrected sentence
	void test() {
		SpellChecker checker = new SpellChecker();

		String correctedSentence = checker.correctSentence("Tha brnk is vury fur awuy");

		assertEquals("The bank is very far away", correctedSentence);
	}	

	@Test
	//Additional test 2: Test to see if the spell checker is properly handling similar word corrections and not just
	//ncorrect word corrections
	void test() {
		SpellChecker checker = new SpellChecker();

		String correctedSentence = checker.correctSentence("Da brk is vry fr awy");

		assertEquals("The bank is very far away", correctedSentence);
	}
}
