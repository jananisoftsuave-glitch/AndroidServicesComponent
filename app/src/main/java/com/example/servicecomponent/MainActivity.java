package com.example.servicecomponent;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.servicecomponent.R;
import com.example.servicecomponent.MusicViewModel;

public class MainActivity extends AppCompatActivity {

    private MusicViewModel viewModel;
    private Button btnPlayPause;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(MusicViewModel.class);
        btnPlayPause = findViewById(R.id.btnPlayPause);

        btnPlayPause.setOnClickListener(v -> viewModel.togglePlayPause());

        viewModel.isPlaying.observe(this, playing -> {
            if (playing) btnPlayPause.setText("Pause");
            else btnPlayPause.setText("Play");
        });
    }
}
