package com.example.pertemuan9_topsis.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pertemuan9_topsis.R;
import com.example.pertemuan9_topsis.model.Alternatif;

import java.util.List;

public class AlternatifAdapter  extends RecyclerView.Adapter<AlternatifAdapter.ViewHolder> {

    private final Context context;
    private final List<Alternatif> list;
    private final OnAlternatifListener editListener;
    private final OnAlternatifListener deleteListener;

    public interface OnAlternatifListener {
        void onClick(Alternatif alternatif);
    }

    public AlternatifAdapter(Context context, List<Alternatif> list,
                             OnAlternatifListener editListener,
                             OnAlternatifListener deleteListener) {
        this.context = context;
        this.list = list;
        this.editListener = editListener;
        this.deleteListener = deleteListener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNama;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(View view) {
            super(view);
            txtNama = view.findViewById(R.id.txtNamaAlternatif);
            btnEdit = view.findViewById(R.id.btnEditAlternatif);
            btnDelete = view.findViewById(R.id.btnDeleteAlternatif);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int
            viewType) {
        View itemView =
                LayoutInflater.from(context).inflate(R.layout.item_alternatif, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Alternatif item = list.get(position);
        holder.txtNama.setText(item.nama);

        holder.btnEdit.setOnClickListener(v -> editListener.onClick(item));
        holder.btnDelete.setOnClickListener(v -> deleteListener.onClick(item));
    }
    @Override
    public int getItemCount() {
        return list.size();
    }
}
