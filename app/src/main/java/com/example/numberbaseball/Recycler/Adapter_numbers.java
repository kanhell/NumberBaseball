package com.example.numberbaseball.Recycler;

import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberbaseball.R;

import java.util.ArrayList;

public class Adapter_numbers extends RecyclerView.Adapter<Adapter_numbers.Holder> {

    private ArrayList<String> nlist;
    private nRecyclerViewClickListener nListener;

    public Adapter_numbers(ArrayList<String> nlist) {
        this.nlist = nlist;
    }





    /* 클릭 이벤트 */
    public interface nRecyclerViewClickListener {
        void onNumberClickListener(int position);
    }


    public void setOnClickListener(nRecyclerViewClickListener listener) {
        nListener = listener;
    }





    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_number_card, parent, false);
        Holder holder = new Holder(view);
        return holder;
    }



    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        holder.item_number.setText(nlist.get(position));

        if (nListener != null) {
            final int pos = position;
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    nListener.onNumberClickListener(pos);
                }
            });
        }
    }



    @Override
    public int getItemCount() {
        return (null != nlist ? nlist.size() : 0);
    }



    public class Holder extends RecyclerView.ViewHolder {
        protected TextView item_number;

        public Holder(@NonNull View itemView) {
            super(itemView);
            this.item_number = itemView.findViewById(R.id.item_number);
        }
    }
}
