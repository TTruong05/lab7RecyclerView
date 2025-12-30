package com.example.lab6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private Context context;
    private List<Student> studentList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEdit(Student student);
        void onDelete(Student student);
    }

    public StudentAdapter(Context context, List<Student> studentList, OnItemClickListener listener){
        this.context = context;
        this.studentList = studentList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student,parent,false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student s = studentList.get(position);
        holder.tvName.setText(s.getName());
        holder.tvEmail.setText(s.getEmail());
        holder.ivAvatar.setImageResource(R.drawable.ic_avatar_default);

        holder.ivEdit.setOnClickListener(v -> { if(listener != null) listener.onEdit(s); });
        holder.ivDelete.setOnClickListener(v -> { if(listener != null) listener.onDelete(s); });
    }

    @Override
    public int getItemCount() { return studentList.size(); }

    public static class StudentViewHolder extends RecyclerView.ViewHolder{
        ImageView ivAvatar, ivEdit, ivDelete;
        TextView tvName, tvEmail;

        public StudentViewHolder(@NonNull View itemView){
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.ivAvatar);
            ivEdit = itemView.findViewById(R.id.ivEdit);
            ivDelete = itemView.findViewById(R.id.ivDelete);
            tvName = itemView.findViewById(R.id.tvName);
            tvEmail = itemView.findViewById(R.id.tvEmail);
        }
    }
}
