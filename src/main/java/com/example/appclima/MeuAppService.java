package com.example.appclima;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.car.app.CarAppService;
import androidx.car.app.Screen;
import androidx.car.app.Session;
import androidx.car.app.validation.HostValidator;

public class MeuAppService extends CarAppService {
    @NonNull
    @Override
    //Validação dos hosts
    //Erro aqui host validator n eh objeto - remover new
    public HostValidator createHostValidator(){
        return HostValidator.ALLOW_ALL_HOSTS_VALIDATOR;
    }

    //Criação da Sessão
    @NonNull
    @Override
    public Session onCreateSession() {
        return new Session() {
            @NonNull
            @Override
            public Screen onCreateScreen(@NonNull Intent intent) {
                return new TelaDeClima(getCarContext());
            }
        };
    }
    }




