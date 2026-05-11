package com.nammaplatform.app.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.nammaplatform.app.R;
import com.nammaplatform.app.model.Coach;
import com.nammaplatform.app.model.Train;
import com.nammaplatform.app.ui.TrainDetailActivity;
import com.nammaplatform.app.utils.TTSHelper;
import java.util.List;

public class TrainAdapter extends RecyclerView.Adapter<TrainAdapter.ViewHolder> {

    private List<Train> trains;
    private Context context;
    private TTSHelper ttsHelper;
    private String stationId;

    public TrainAdapter(Context context, List<Train> trains, TTSHelper ttsHelper, String stationId) {
        this.context = context;
        this.trains = trains;
        this.ttsHelper = ttsHelper;
        this.stationId = stationId;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_train, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Train train = trains.get(position);

        holder.trainName.setText(train.getNameKannada());
        holder.trainNumber.setText("#" + train.getNumber() + "  |  " + train.getNameEnglish());
        holder.destination.setText(train.getDestinationKannada() + "  |  " + train.getDestinationEnglish());
        holder.arrivalTime.setText(train.getArrivalTime());
        holder.platformNumber.setText(String.valueOf(train.getPlatformNumber()));
        holder.standNearText.setText(train.getStandNearKannada() + "\n" + train.getStandNearEnglish());

        // Build coach layout strip
        buildCoachStrip(holder.coachLayout, train.getCoaches());

        // Help Me TTS button
        holder.helpMeButton.setOnClickListener(v -> {
            if (ttsHelper != null) {
                ttsHelper.speak(train.getAnnouncementKannada());
            }
        });

        // Open detail on card click
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, TrainDetailActivity.class);
            intent.putExtra("stationId", stationId);
            intent.putExtra("trainId", train.getId());
            context.startActivity(intent);
        });
    }

    private void buildCoachStrip(LinearLayout container, List<Coach> coaches) {
        container.removeAllViews();
        if (coaches == null) return;

        LayoutInflater inflater = LayoutInflater.from(context);
        for (Coach coach : coaches) {
            View coachView = inflater.inflate(R.layout.item_coach, container, false);
            TextView coachBox = coachView.findViewById(R.id.coachBox);
            TextView coachLabel = coachView.findViewById(R.id.coachLabel);

            coachBox.setText(getCoachShortLabel(coach.getType()));
            coachLabel.setText(coach.getLabel());

            int bgRes = getCoachBackground(coach.getType(), coach.isHighlighted());
            coachBox.setBackgroundResource(bgRes);

            if (coach.isHighlighted()) {
                coachBox.setTextColor(context.getResources().getColor(R.color.primary_blue_dark));
                coachLabel.setTextColor(context.getResources().getColor(R.color.accent_yellow));
            }

            container.addView(coachView);
        }
    }

    private String getCoachShortLabel(String type) {
        switch (type) {
            case "ENGINE": return "🚂";
            case "GENERAL": return "GEN";
            case "LADIES": return "♀ GEN";
            case "SLEEPER": return "SL";
            case "AC": return "AC";
            case "PANTRY": return "PAN";
            default: return type;
        }
    }

    private int getCoachBackground(String type, boolean highlighted) {
        if (highlighted) return R.drawable.coach_highlighted_bg;
        switch (type) {
            case "ENGINE": return R.drawable.coach_engine_bg;
            case "GENERAL": return R.drawable.coach_general_bg;
            case "LADIES": return R.drawable.coach_ladies_bg;
            case "SLEEPER": return R.drawable.coach_sleeper_bg;
            case "AC": return R.drawable.coach_ac_bg;
            default: return R.drawable.coach_general_bg;
        }
    }

    @Override
    public int getItemCount() {
        return trains != null ? trains.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView trainName, trainNumber, destination, arrivalTime,
                platformNumber, standNearText, helpMeButton;
        LinearLayout coachLayout;

        ViewHolder(View itemView) {
            super(itemView);
            trainName = itemView.findViewById(R.id.trainName);
            trainNumber = itemView.findViewById(R.id.trainNumber);
            destination = itemView.findViewById(R.id.destination);
            arrivalTime = itemView.findViewById(R.id.arrivalTime);
            platformNumber = itemView.findViewById(R.id.platformNumber);
            standNearText = itemView.findViewById(R.id.standNearText);
            helpMeButton = itemView.findViewById(R.id.helpMeButton);
            coachLayout = itemView.findViewById(R.id.coachLayout);
        }
    }
}
