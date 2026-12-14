package com.example.IAM_SERVER.Realm.Domain.Port.in;

import com.example.IAM_SERVER.Realm.Domain.Model.Realm;
import com.example.IAM_SERVER.Realm.Dtos.ServiceLayerin.RegisterRealmCommand;

public interface RegisterRealmUseCase {

    Realm execute(RegisterRealmCommand command);
}