package com.example.lab6;

import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private DatabaseHelper db;
    private List<Student> studentList;
    private ImageView ivAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        // Thêm 10 sinh viên demo nếu rỗng
        if(db.getAllStudents().isEmpty()){
            for(int i=1;i<=10;i++){
                db.addStudent(new Student("Student " + i, "student"+i+"@mail.com"));
            }
        }

        studentList = db.getAllStudents();
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ivAdd = findViewById(R.id.ivAdd);
        ivAdd.setOnClickListener(v -> showAddDialog());

        setupAdapter();
    }

    private void setupAdapter(){
        adapter = new StudentAdapter(this, studentList, new StudentAdapter.OnItemClickListener() {
            @Override
            public void onEdit(Student student) {
                showEditDialog(student);
            }

            @Override
            public void onDelete(Student student) {
                db.deleteStudent(student.getId());
                studentList.remove(student);
                adapter.notifyDataSetChanged();
                Toast.makeText(MainActivity.this,"Deleted: "+student.getName(),Toast.LENGTH_SHORT).show();
            }
        });
        recyclerView.setAdapter(adapter);
    }

    private void showAddDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Student");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        final EditText etName = new EditText(this);
        etName.setHint("Name");
        layout.addView(etName);

        final EditText etEmail = new EditText(this);
        etEmail.setHint("Email");
        etEmail.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        layout.addView(etEmail);

        builder.setView(layout);

        builder.setPositiveButton("Add",(dialog, which)->{
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            if(!name.isEmpty() && !email.isEmpty()){
                db.addStudent(new Student(name,email));
                studentList.clear();
                studentList.addAll(db.getAllStudents());
                adapter.notifyDataSetChanged();
            }
        });

        builder.setNegativeButton("Cancel",null);
        builder.show();
    }

    private void showEditDialog(Student student){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Student");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        final EditText etName = new EditText(this);
        etName.setText(student.getName());
        layout.addView(etName);

        final EditText etEmail = new EditText(this);
        etEmail.setText(student.getEmail());
        etEmail.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        layout.addView(etEmail);

        builder.setView(layout);

        builder.setPositiveButton("Update",(dialog, which)->{
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            if(!name.isEmpty() && !email.isEmpty()){
                student.setName(name);
                student.setEmail(email);
                db.updateStudent(student);
                studentList.clear();
                studentList.addAll(db.getAllStudents());
                adapter.notifyDataSetChanged();
            }
        });

        builder.setNegativeButton("Cancel",null);
        builder.show();
    }
}
