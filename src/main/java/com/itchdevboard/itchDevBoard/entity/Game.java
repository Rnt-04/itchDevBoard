package com.itchdevboard.itchDevBoard.entity;

public class Game {
    private long id;
    private String title;
    private String short_text;
    private int views_count;
    private int downloads_count;
    private boolean published;
    private User user;

    // Getters and setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getShort_text() { return short_text; }
    public void setShort_text(String short_text) { this.short_text = short_text; }
    public int getViews_count() { return views_count; }
    public void setViews_count(int views_count) { this.views_count = views_count; }
    public int getDownloads_count() { return downloads_count; }
    public void setDownloads_count(int downloads_count) { this.downloads_count = downloads_count; }
    public boolean isPublished() { return published; }
    public void setPublished(boolean published) { this.published = published; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
