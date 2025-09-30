package com.example.servicecomponent;

import android.app.Application;
import android.content.Context;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.servicecomponent.MusicService;
import com.example.servicecomponent.Constants;

public class MusicViewModel extends AndroidViewModel {

    public MutableLiveData<Boolean> isPlaying = new MutableLiveData<>(false);
    private Context context;

    public MusicViewModel(@NonNull Application application) {
        super(application);
        context = application.getApplicationContext();
    }

    public void togglePlayPause() {
        Boolean playing = isPlaying.getValue();
        Intent serviceIntent = new Intent(context, MusicService.class);

        if (playing != null && playing) {
            serviceIntent.setAction(Constants.ACTION_PAUSE);
            context.startService(serviceIntent);
            isPlaying.setValue(false);
        } else {
            serviceIntent.setAction(Constants.ACTION_PLAY);
            context.startService(serviceIntent);
            isPlaying.setValue(true);
        }
    }
}
