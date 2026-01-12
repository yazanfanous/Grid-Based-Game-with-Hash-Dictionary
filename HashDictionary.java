// Yazan Fanous
// Assignment 2
// October 13, 2025
// Implements the hash table for storing and retrieving board layouts

import java.util.LinkedList;

public class HashDictionary implements DictionaryADT {

    private int size;
    private LinkedList<Layout>[] table;

    // Creates a hash dictionary with a given table size
    public HashDictionary(int size){
        this.size = size;
        table = new LinkedList[size];
    }

    // Computes a hash index based on the board layout key
    private int hash(String key){
        int hashValue = 0;
        int base = 37;

        for (int i = 0; i < key.length(); i++){
            hashValue = (hashValue * base + key.charAt(i)) % size;
        }

        if (hashValue < 0){
            hashValue += size;
        }

        return hashValue;
    }

    // Inserts a new layout into the dictionary, throws exception if duplicate
    public int put(Layout data) throws DictionaryException{
        String key = data.getBoardLayout();
        int index = hash(key);

        if (table[index] == null){
            table[index] = new LinkedList<Layout>();
        } 
        else {
            for (int i = 0; i < table[index].size(); i++){
                if (table[index].get(i).getBoardLayout().equals(key)){
                    throw new DictionaryException("Duplicate layout found");
                }
            }
        }

        int collision = 0;
        if (table[index].size() > 0){
            collision = 1;
        }

        table[index].add(data);
        return collision;
    }

    // Removes a layout from the dictionary, throws exception if not found
    public void remove(String boardLayout) throws DictionaryException{
        int index = hash(boardLayout);

        if (table[index] == null || table[index].size() == 0){
            throw new DictionaryException("Layout not found in dictionary");
        }

        for (int i = 0; i < table[index].size(); i++){
            if (table[index].get(i).getBoardLayout().equals(boardLayout)){
                table[index].remove(i);
                return;
            }
        }

        throw new DictionaryException("Layout not found in dictionary");
    }

    // Retrieves the score of a layout from the dictionary
    public int get(String boardLayout){
        int index = hash(boardLayout);

        if (table[index] == null){
            return -1;
        } 
        else {
            for (int i = 0; i < table[index].size(); i++){
                Layout entry = table[index].get(i);
                if (entry.getBoardLayout().equals(boardLayout)){
                    return entry.getScore();
                }
            }
            return -1;
        }
    }
}
