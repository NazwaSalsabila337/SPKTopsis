package com.example.pertemuan9_topsis;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pertemuan9_topsis.R;
import com.example.pertemuan9_topsis.model.Kriteria;
import java.util.List;

public class KriteriaAdapter extends RecyclerView.Adapter<KriteriaAdapter.ViewHolder> {

    private final Context context;
    private final List<Kriteria> list;
    private final OnKriteriaListener editListener, deleteListener;

    public interface OnKriteriaListener {
        void onClick(Kriteria kriteria);
    }

    public KriteriaAdapter(Context context, List<Kriteria> list, OnKriteriaListener
            editListener, OnKriteriaListener deleteListener) {
        this.context = context;
        this.list = list;
        this.editListener = editListener;
        this.deleteListener = deleteListener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNama, txtBobot;
        ImageButton btnEdit, btnDelete;
        public ViewHolder(View view) {
            super(view);
            txtNama = view.findViewById(R.id.txtNamaKriteria);
            txtBobot = view.findViewById(R.id.txtBobotKriteria);
            btnEdit = view.findViewById(R.id.btnEdit);
            btnDelete = view.findViewById(R.id.btnDelete);
        }
    }

    @NonNull
    @Override
    public KriteriaAdapter.ViewHolder onCreateViewHolder(@NonNull
                                                         ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_kriteria,
                parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Kriteria item = list.get(position);
        holder.txtNama.setText(item.nama + " (" + item.tipe + ")");
        holder.txtBobot.setText("Bobot: " + item.bobot);
        holder.btnEdit.setOnClickListener(v -> editListener.onClick(item));
        holder.btnDelete.setOnClickListener(v -> deleteListener.onClick(item));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

}
