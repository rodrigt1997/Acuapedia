package edu.pmdm.fishingplanetwiki;

import java.util.ArrayList;
import java.util.List;

public class Fish {
    private String name;
    private String latinName;
    private String family;
    private String description;
    private String image;

    private List<Bait> preferredBaits;
    private List<Bait> preferredLures;
    private List<Location> locations;

    private FishingMethods fishingMethods;
    private Sizes sizes;
    private Prices prices;
    private String wikiUrl;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLatinName() {
        return latinName;
    }

    public void setLatinName(String latinName) {
        this.latinName = latinName;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<Bait> getPreferredBaits() {
        return preferredBaits;
    }

    public void setPreferredBaits(List<Bait> preferredBaits) {
        this.preferredBaits = preferredBaits;
    }

    public List<Bait> getPreferredLures() {
        return preferredLures;
    }

    public void setPreferredLures(List<Bait> preferredLures) {
        this.preferredLures = preferredLures;
    }

    public List<Location> getLocations() {
        return locations;
    }

    public void setLocations(List<Location> locations) {
        this.locations = locations;
    }

    public FishingMethods getFishingMethods() {
        return fishingMethods;
    }

    public void setFishingMethods(FishingMethods fishingMethods) {
        this.fishingMethods = fishingMethods;
    }

    public Sizes getSizes() {
        return sizes;
    }

    public void setSizes(Sizes sizes) {
        this.sizes = sizes;
    }

    public Prices getPrices() {
        return prices;
    }

    public void setPrices(Prices prices) {
        this.prices = prices;
    }

    public String getWikiUrl() {
        return wikiUrl;
    }

    public void setWikiUrl(String wikiUrl) {
        this.wikiUrl = wikiUrl;
    }


}
