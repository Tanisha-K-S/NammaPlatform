package com.nammaplatform.app.model;

import java.util.List;

public class Train {
    private String id;
    private String number;
    private String nameKannada;
    private String nameEnglish;
    private String destinationKannada;
    private String destinationEnglish;
    private String arrivalTime;
    private int platformNumber;
    private String standNearKannada;
    private String standNearEnglish;
    private List<Coach> coaches;
    private String announcementKannada;

    public Train() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public String getNameKannada() { return nameKannada; }
    public void setNameKannada(String nameKannada) { this.nameKannada = nameKannada; }

    public String getNameEnglish() { return nameEnglish; }
    public void setNameEnglish(String nameEnglish) { this.nameEnglish = nameEnglish; }

    public String getDestinationKannada() { return destinationKannada; }
    public void setDestinationKannada(String destinationKannada) { this.destinationKannada = destinationKannada; }

    public String getDestinationEnglish() { return destinationEnglish; }
    public void setDestinationEnglish(String destinationEnglish) { this.destinationEnglish = destinationEnglish; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }

    public int getPlatformNumber() { return platformNumber; }
    public void setPlatformNumber(int platformNumber) { this.platformNumber = platformNumber; }

    public String getStandNearKannada() { return standNearKannada; }
    public void setStandNearKannada(String standNearKannada) { this.standNearKannada = standNearKannada; }

    public String getStandNearEnglish() { return standNearEnglish; }
    public void setStandNearEnglish(String standNearEnglish) { this.standNearEnglish = standNearEnglish; }

    public List<Coach> getCoaches() { return coaches; }
    public void setCoaches(List<Coach> coaches) { this.coaches = coaches; }

    public String getAnnouncementKannada() { return announcementKannada; }
    public void setAnnouncementKannada(String announcementKannada) { this.announcementKannada = announcementKannada; }
}
