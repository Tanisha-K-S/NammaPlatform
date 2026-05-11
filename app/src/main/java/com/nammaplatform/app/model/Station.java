package com.nammaplatform.app.model;

import java.util.List;

public class Station {
    private String id;
    private String nameKannada;
    private String nameEnglish;
    private String code;
    private List<Train> trains;

    public Station() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNameKannada() { return nameKannada; }
    public void setNameKannada(String nameKannada) { this.nameKannada = nameKannada; }

    public String getNameEnglish() { return nameEnglish; }
    public void setNameEnglish(String nameEnglish) { this.nameEnglish = nameEnglish; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public List<Train> getTrains() { return trains; }
    public void setTrains(List<Train> trains) { this.trains = trains; }
}
