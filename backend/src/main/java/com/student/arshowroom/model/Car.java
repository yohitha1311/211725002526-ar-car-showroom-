package com.student.arshowroom.model;

public class Car {
    private String id;
    private String name;
    private String category;
    private String modelFile;
    private String description;

    public Car() {}

    public Car(String id, String name, String category, String modelFile, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.modelFile = modelFile;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getModelFile() { return modelFile; }
    public void setModelFile(String modelFile) { this.modelFile = modelFile; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
