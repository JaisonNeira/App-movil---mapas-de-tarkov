package com.example.parcial2.clases;

import java.io.Serializable;

public class TarkovMap implements Serializable {
    
    private String name;
    private String environment;
    private String imageUrl;
    private String description;
    private String extractionZones;
    private String lootZones;
    private String riskLevel;
    private String recommendations;
    
    public TarkovMap(String name, String environment, String imageUrl, String description,
                     String extractionZones, String lootZones, String riskLevel, String recommendations) {
        this.name = name;
        this.environment = environment;
        this.imageUrl = imageUrl;
        this.description = description;
        this.extractionZones = extractionZones;
        this.lootZones = lootZones;
        this.riskLevel = riskLevel;
        this.recommendations = recommendations;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEnvironment() {
        return environment;
    }
    
    public void setEnvironment(String environment) {
        this.environment = environment;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getExtractionZones() {
        return extractionZones;
    }
    
    public void setExtractionZones(String extractionZones) {
        this.extractionZones = extractionZones;
    }
    
    public String getLootZones() {
        return lootZones;
    }
    
    public void setLootZones(String lootZones) {
        this.lootZones = lootZones;
    }
    
    public String getRiskLevel() {
        return riskLevel;
    }
    
    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
    
    public String getRecommendations() {
        return recommendations;
    }
    
    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }
}
