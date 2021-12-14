package com.example.numberbaseball.Recycler;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.numberbaseball.R;

import java.util.ArrayList;

public class Adapter_playRecycler extends RecyclerView.Adapter<Adapter_playRecycler.Holder> {
    private ArrayList<Data_playRecycler> list;

    public Adapter_playRecycler(ArrayList<Data_playRecycler> list) {
        this.list = list;
    }




    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_playrecycler, parent, false);
        Holder holder = new Holder(view);
        return holder;
    }



    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        holder.tv_question.setText(list.get(position).getTv_question());
        holder.tv_result.setText(list.get(position).getTv_result());

    }

    @Override
    public int getItemCount() {
        return (null != list ? list.size() : 0);
    }

    public class Holder extends RecyclerView.ViewHolder {
        protected TextView tv_question;
        protected TextView tv_result;

        public Holder(@NonNull View itemView) {
            super(itemView);
            this.tv_question = itemView.findViewById(R.id.tv_question);
            this.tv_result = itemView.findViewById(R.id.tv_result);
        }
    }
}
