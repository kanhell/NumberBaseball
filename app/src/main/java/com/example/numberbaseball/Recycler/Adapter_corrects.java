package com.example.numberbaseball.Recycler;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberbaseball.R;

import java.util.ArrayList;

public class Adapter_corrects extends RecyclerView.Adapter<Adapter_corrects.Holder> {

    private ArrayList<Data_corrects> cList;
    private cRecyclerViewClickListener cListener;

    public Adapter_corrects(ArrayList<Data_corrects> cList) {
        this.cList = cList;
    }





    /* 클릭 이벤트 */
    public interface cRecyclerViewClickListener {
        void onCorrectClickListener(int position);
    }


    public void setOnClickListener(cRecyclerViewClickListener listener) {
        cListener = listener;
    }





    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_corrects, parent, false);
        Holder holder = new Holder(view);
        return holder;
    }



    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        holder.item_correct.setText(cList.get(position).getItem_correct());

        if (cListener != null) {
            final int pos = position;
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cListener.onCorrectClickListener(pos);
                }
            });
        }
    }



    @Override
    public int getItemCount() {
        return (null != cList ? cList.size() : 0);
    }



    public class Holder extends RecyclerView.ViewHolder {
        protected TextView item_correct;

        public Holder(@NonNull View itemView) {
            super(itemView);
            this.item_correct = itemView.findViewById(R.id.item_correct);
        }
    }
}
