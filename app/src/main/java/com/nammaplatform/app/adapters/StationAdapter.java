package com.nammaplatform.app.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.nammaplatform.app.R;
import com.nammaplatform.app.model.Station;
import java.util.List;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.ViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(Station station);
    }

    private List<Station> stations;
    private OnStationClickListener listener;
    private Context context;

    public StationAdapter(Context context, List<Station> stations, OnStationClickListener listener) {
        this.context = context;
        this.stations = stations;
        this.listener = listener;
    }

    public void updateStations(List<Station> newStations) {
        this.stations = newStations;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_station, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Station station = stations.get(position);
        holder.nameKannada.setText(station.getNameKannada());
        holder.nameEnglish.setText(station.getNameEnglish());
        holder.stationCode.setText(station.getCode());
        int count = station.getTrains() != null ? station.getTrains().size() : 0;
        holder.trainCount.setText(count + " ರೈಲು");
        holder.itemView.setOnClickListener(v -> listener.onStationClick(station));
    }

    @Override
    public int getItemCount() {
        return stations != null ? stations.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nameKannada, nameEnglish, stationCode, trainCount;

        ViewHolder(View itemView) {
            super(itemView);
            nameKannada = itemView.findViewById(R.id.stationNameKannada);
            nameEnglish = itemView.findViewById(R.id.stationNameEnglish);
            stationCode = itemView.findViewById(R.id.stationCode);
            trainCount = itemView.findViewById(R.id.trainCount);
        }
    }
}
