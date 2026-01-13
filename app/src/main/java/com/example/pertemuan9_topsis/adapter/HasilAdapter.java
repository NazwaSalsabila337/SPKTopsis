package com.example.pertemuan9_topsis.adapter;

import android.content.Context;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pertemuan9_topsis.R;
import com.example.pertemuan9_topsis.model.Alternatif;

import java.util.ArrayList;
import java.util.HashMap;

public class HasilAdapter  extends RecyclerView.Adapter<HasilAdapter.ViewHolder> {

    private final Context context;
    private final ArrayList<Alternatif> list;
    private final HashMap<Integer, Double> preferensiMap;

    public HasilAdapter(Context context, ArrayList<Alternatif> list,
                        HashMap<Integer, Double> preferensiMap) {
        this.context = context;
        this.list = list;
        this.preferensiMap = preferensiMap;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNama, txtNilai;

        public ViewHolder(View view) {
            super(view);
            txtNama = view.findViewById(R.id.txtNamaHasil);
            txtNilai = view.findViewById(R.id.txtNilaiHasil);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int
            viewType) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.activity_hasil,
                parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Alternatif item = list.get(position);
        double preferensi = preferensiMap.getOrDefault(item.id, 0.0);

        holder.txtNama.setText(item.nama);
        holder.txtNilai.setText(String.format("%.4f", preferensi));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}