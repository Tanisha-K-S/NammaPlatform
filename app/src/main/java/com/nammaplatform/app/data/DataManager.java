package com.nammaplatform.app.data;

import android.content.Context;
import com.google.gson.Gson;
import com.nammaplatform.app.model.Station;
import com.nammaplatform.app.model.StationData;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private static DataManager instance;
    private List<Station> stations;

    private DataManager() {
        stations = new ArrayList<>();
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    public void loadData(Context context) {
        try {
            InputStream is = context.getAssets().open("stations.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            Gson gson = new Gson();
            StationData data = gson.fromJson(json, StationData.class);
            if (data != null && data.getStations() != null) {
                stations = data.getStations();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Station> getAllStations() {
        return stations;
    }

    public List<Station> searchStations(String query) {
        List<Station> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase().trim();
        for (Station s : stations) {
            if (s.getNameEnglish().toLowerCase().contains(lowerQuery)
                    || s.getNameKannada().contains(query)
                    || s.getCode().toLowerCase().contains(lowerQuery)) {
                results.add(s);
            }
        }
        return results;
    }

    public Station getStationById(String id) {
        for (Station s : stations) {
            if (s.getId().equals(id)) return s;
        }
        return null;
    }
}
