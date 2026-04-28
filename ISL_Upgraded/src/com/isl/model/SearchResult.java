package com.isl.model;

public class SearchResult {
    private String searchWord;
    private int    count;

    public SearchResult(String searchWord, int count) {
        this.searchWord = searchWord;
        this.count      = count;
    }

    public String getSearchWord() { return searchWord; }
    public int    getCount()      { return count; }
}
