package com.nammaplatform.app.model;

public class Coach {
    // Types: ENGINE, GENERAL, LADIES, SLEEPER, AC, PANTRY
    private String type;
    private String label;
    private boolean isHighlighted;

    public Coach() {}

    public Coach(String type, String label, boolean isHighlighted) {
        this.type = type;
        this.label = label;
        this.isHighlighted = isHighlighted;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public boolean isHighlighted() { return isHighlighted; }
    public void setHighlighted(boolean highlighted) { isHighlighted = highlighted; }
}
