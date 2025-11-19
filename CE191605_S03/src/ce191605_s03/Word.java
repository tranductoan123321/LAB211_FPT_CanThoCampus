/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s03;

/**
 * S03 - English – English dictionary
 * 
 * @author Tran Duc Toan - CE191605 25/05/2025
 */
public class Word {

    private String word;     // The word itself
    private String meaning;  // The meaning of the word

    /**
     * Default constructor
     */
    public Word() {
    }

    /**
     * Constructor with parameters
     * @param word the word
     * @param meaning the meaning of the word
     */
    public Word(String word, String meaning) {
        this.word = word;
        this.meaning = meaning;
    }

    /**
     * Gets the word
     * @return the word
     */
    public String getWord() {
        return word;
    }

    /**
     * Sets the word
     * @param word the word to set
     */
    public void setWord(String word) {
        this.word = word;
    }

    /**
     * Gets the meaning
     * @return the meaning
     */
    public String getMeaning() {
        return meaning;
    }

    /**
     * Sets the meaning
     * @param meaning the meaning to set
     */
    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }
}
