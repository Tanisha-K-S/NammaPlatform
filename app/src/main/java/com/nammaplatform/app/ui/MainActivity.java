package com.nammaplatform.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.nammaplatform.app.R;
import com.nammaplatform.app.adapters.StationAdapter;
import com.nammaplatform.app.data.DataManager;
import com.nammaplatform.app.model.Station;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private StationAdapter adapter;
    private EditText searchEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ensure data is loaded
        if (DataManager.getInstance().getAllStations().isEmpty()) {
            DataManager.getInstance().loadData(this);
        }

        List<Station> allStations = DataManager.getInstance().getAllStations();

        RecyclerView recyclerView = findViewById(R.id.stationRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new StationAdapter(this, allStations, station -> {
            Intent intent = new Intent(this, StationDetailActivity.class);
            intent.putExtra("stationId", station.getId());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        searchEditText = findViewById(R.id.searchEditText);
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().trim();
                if (query.isEmpty()) {
                    adapter.updateStations(DataManager.getInstance().getAllStations());
                } else {
                    adapter.updateStations(DataManager.getInstance().searchStations(query));
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}
