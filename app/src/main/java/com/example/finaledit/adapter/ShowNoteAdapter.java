package com.example.finaledit.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finaledit.R;
import com.example.finaledit.database.AppDatabase;
import com.example.finaledit.model.Note;
import com.example.finaledit.ui.activity.UpdateNoteActivity;

import java.util.List;

public class ShowNoteAdapter extends RecyclerView.Adapter<ShowNoteAdapter.showVH> {

    List<Note> noteList;
    Context context;
    AppDatabase appDatabase;

    public ShowNoteAdapter(List<Note> noteList,Context context){

        this.noteList=noteList;
        this.context=context;
        appDatabase=AppDatabase.getInstance(context);

    }

    @NonNull
    @Override
    public showVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.row_note,null);

        return new showVH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull showVH holder, @SuppressLint("RecyclerView") int position) {

        Note note = noteList.get(position);

        holder.text_title.setText(note.getTitle());

        holder.image_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                appDatabase.noteDao().delete(note);
                refresh(position);

            }
        });


        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(context, UpdateNoteActivity.class);
                intent.putExtra("id",note.getId());
                intent.putExtra("title",note.getTitle());
                intent.putExtra("description",note.getDescription());
                intent.putExtra("time",note.getTime());
                intent.putExtra("date",note.getDate());
                context.startActivity(intent);
            }
        });

    }

    public void refresh(int position){

        noteList.remove(position);
        notifyItemChanged(position,noteList.size());
        notifyItemRemoved(position);
        notifyDataSetChanged();

    }


    @Override
    public int getItemCount() {
        return noteList.size();
    }

    public class showVH extends RecyclerView.ViewHolder {
        TextView text_title;
        AppCompatImageView image_delete;
        CardView cardView;




        public showVH(@NonNull View itemView) {
            super(itemView);

            text_title = itemView.findViewById(R.id.text_title);
            image_delete = itemView.findViewById(R.id.image_delete);
            cardView = itemView.findViewById(R.id.cardView);


        }
    }
}
