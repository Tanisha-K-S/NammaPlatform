package com.nammaplatform.app.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.nammaplatform.app.R;
import com.nammaplatform.app.adapters.TrainAdapter;
import com.nammaplatform.app.data.DataManager;
import com.nammaplatform.app.model.Station;
import com.nammaplatform.app.utils.TTSHelper;

public class StationDetailActivity extends AppCompatActivity {

    private TTSHelper ttsHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_station_detail);

        String stationId = getIntent().getStringExtra("stationId");
        Station station = DataManager.getInstance().getStationById(stationId);

        if (station == null) {
            finish();
            return;
        }

        // Set up header
        TextView nameKannada = findViewById(R.id.stationNameKannada);
        TextView nameEnglish = findViewById(R.id.stationNameEnglish);
        TextView codeBadge = findViewById(R.id.stationCodeBadge);
        TextView btnBack = findViewById(R.id.btnBack);

        nameKannada.setText(station.getNameKannada() + " ನಿಲ್ದಾಣ");
        nameEnglish.setText(station.getNameEnglish() + " Station");
        codeBadge.setText(station.getCode());
        btnBack.setOnClickListener(v -> finish());

        // Initialize TTS
        ttsHelper = new TTSHelper(this, new TTSHelper.TTSCallback() {
            @Override
            public void onReady() {}

            @Override
            public void onError(String message) {}
        });

        // Set up trains RecyclerView
        RecyclerView recyclerView = findViewById(R.id.trainRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        TrainAdapter adapter = new TrainAdapter(this, station.getTrains(), ttsHelper, stationId);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (ttsHelper != null) ttsHelper.shutdown();
    }
}
