package com.tarea.productos2.ui.GestionarUsuarios;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class GestionarUsuariosViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public GestionarUsuariosViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is home fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}