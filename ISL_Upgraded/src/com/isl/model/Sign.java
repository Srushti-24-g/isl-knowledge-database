package com.isl.model;

public class Sign {
    private int signId;
    private String signWord;
    private String description;
    private int categoryId;
    private String categoryName;
    private String mediaPath;
    private String mediaType;

    public Sign() {}

    public Sign(int signId, String signWord, String description,
                int categoryId, String categoryName,
                String mediaPath, String mediaType) {
        this.signId       = signId;
        this.signWord     = signWord;
        this.description  = description;
        this.categoryId   = categoryId;
        this.categoryName = categoryName;
        this.mediaPath    = mediaPath;
        this.mediaType    = mediaType;
    }

    public int    getSignId()       { return signId; }
    public String getSignWord()     { return signWord; }
    public String getDescription()  { return description; }
    public int    getCategoryId()   { return categoryId; }
    public String getCategoryName() { return categoryName; }
    public String getMediaPath()    { return mediaPath; }
    public String getMediaType()    { return mediaType; }

    public void setSignId(int v)        { this.signId = v; }
    public void setSignWord(String v)   { this.signWord = v; }
    public void setDescription(String v){ this.description = v; }
    public void setCategoryId(int v)    { this.categoryId = v; }
    public void setCategoryName(String v){ this.categoryName = v; }
    public void setMediaPath(String v)  { this.mediaPath = v; }
    public void setMediaType(String v)  { this.mediaType = v; }

    @Override
    public String toString() { return signWord; }
}
