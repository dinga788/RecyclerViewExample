package com.example.recyclerviewexample;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<State> states = new ArrayList<State>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setInitialData();

        RecyclerView recyclerView = findViewById(R.id.list);
        StateAdapter adapter = new StateAdapter(this, states);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(new StateAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                State state = states.get(position);
                Toast.makeText(MainActivity.this,
                        state.getName() + " — столица: " + state.getCapital(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setInitialData() {
        states.add(new State("Россия", "Москва", R.drawable.russia));
        states.add(new State("США", "Вашингтон", R.drawable.usa));
        states.add(new State("Китай", "Пекин", R.drawable.china));
        states.add(new State("Япония", "Токио", R.drawable.japan));
        states.add(new State("Германия", "Берлин", R.drawable.germany));
        states.add(new State("Индия", "Нью-Дели", R.drawable.india));
        states.add(new State("Франция", "Париж", R.drawable.france));
        states.add(new State("Великобритания", "Лондон", R.drawable.uk));
        states.add(new State("Бразилия", "Бразилиа", R.drawable.brazil));
        states.add(new State("Канада", "Оттава", R.drawable.canada));
    }
}