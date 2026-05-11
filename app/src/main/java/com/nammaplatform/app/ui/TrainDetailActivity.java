package com.nammaplatform.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.nammaplatform.app.R;
import com.nammaplatform.app.data.DataManager;
import com.nammaplatform.app.model.Coach;
import com.nammaplatform.app.model.Station;
import com.nammaplatform.app.model.Train;
import com.nammaplatform.app.utils.TTSHelper;
import java.util.List;

public class TrainDetailActivity extends AppCompatActivity {

    private TTSHelper ttsHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_train_detail);

        String stationId = getIntent().getStringExtra("stationId");
        String trainId = getIntent().getStringExtra("trainId");

        Station station = DataManager.getInstance().getStationById(stationId);
        if (station == null) { finish(); return; }

        Train train = null;
        for (Train t : station.getTrains()) {
            if (t.getId().equals(trainId)) {
                train = t;
                break;
            }
        }
        if (train == null) { finish(); return; }

        final Train finalTrain = train;

        // Bind views
        TextView btnBack = findViewById(R.id.btnBack);
        TextView trainNameKannada = findViewById(R.id.trainNameKannada);
        TextView trainNumberText = findViewById(R.id.trainNumberText);
        TextView platformNumber = findViewById(R.id.platformNumber);
        TextView arrivalTime = findViewById(R.id.arrivalTime);
        TextView destination = findViewById(R.id.destination);
        TextView standNearText = findViewById(R.id.standNearText);
        LinearLayout coachContainer = findViewById(R.id.coachContainer);
        TextView helpMeButton = findViewById(R.id.helpMeButton);

        btnBack.setOnClickListener(v -> finish());

        trainNameKannada.setText(train.getNameKannada());
        trainNumberText.setText("#" + train.getNumber() + "  |  " + train.getNameEnglish());
        platformNumber.setText(String.valueOf(train.getPlatformNumber()));
        arrivalTime.setText(train.getArrivalTime());
        destination.setText(train.getDestinationKannada() + "  /  " + train.getDestinationEnglish());
        standNearText.setText(train.getStandNearKannada() + "\n" + train.getStandNearEnglish());

        // Build coach strip
        buildCoachStrip(coachContainer, train.getCoaches());

        // TTS Init
        ttsHelper = new TTSHelper(this, new TTSHelper.TTSCallback() {
            @Override
            public void onReady() {
                runOnUiThread(() ->
                    helpMeButton.setText("🔊  ಘೋಷಣೆ ಕೇಳಿ  |  Hear Announcement in Kannada"));
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() ->
                    Toast.makeText(TrainDetailActivity.this,
                        "TTS ಲಭ್ಯವಿಲ್ಲ: " + message, Toast.LENGTH_LONG).show());
            }
        });

        helpMeButton.setOnClickListener(v -> {
            if (ttsHelper.isReady()) {
                ttsHelper.speak(finalTrain.getAnnouncementKannada());
            } else {
                Toast.makeText(this, "ದಯವಿಟ್ಟು ನಿರೀಕ್ಷಿಸಿ…", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void buildCoachStrip(LinearLayout container, List<Coach> coaches) {
        container.removeAllViews();
        if (coaches == null) return;

        LayoutInflater inflater = LayoutInflater.from(this);
        for (Coach coach : coaches) {
            View coachView = inflater.inflate(R.layout.item_coach, container, false);
            TextView coachBox = coachView.findViewById(R.id.coachBox);
            TextView coachLabel = coachView.findViewById(R.id.coachLabel);

            coachBox.setText(getCoachShortLabel(coach.getType()));
            coachLabel.setText(coach.getLabel());

            int bgRes = getCoachBackground(coach.getType(), coach.isHighlighted());
            coachBox.setBackgroundResource(bgRes);

            if (coach.isHighlighted()) {
                coachLabel.setTextColor(getResources().getColor(R.color.accent_yellow));
            }

            container.addView(coachView);
        }
    }

    private String getCoachShortLabel(String type) {
        switch (type) {
            case "ENGINE":  return "🚂";
            case "GENERAL": return "GEN";
            case "LADIES":  return "♀ GEN";
            case "SLEEPER": return "SL";
            case "AC":      return "AC";
            case "PANTRY":  return "PAN";
            default: return type;
        }
    }

    private int getCoachBackground(String type, boolean highlighted) {
        if (highlighted) return R.drawable.coach_highlighted_bg;
        switch (type) {
            case "ENGINE":  return R.drawable.coach_engine_bg;
            case "GENERAL": return R.drawable.coach_general_bg;
            case "LADIES":  return R.drawable.coach_ladies_bg;
            case "SLEEPER": return R.drawable.coach_sleeper_bg;
            case "AC":      return R.drawable.coach_ac_bg;
            default:        return R.drawable.coach_general_bg;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (ttsHelper != null) ttsHelper.shutdown();
    }
}
