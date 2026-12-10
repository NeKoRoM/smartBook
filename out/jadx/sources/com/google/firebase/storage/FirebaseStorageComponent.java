package com.google.firebase.storage;

import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
class FirebaseStorageComponent {

    /* JADX INFO: renamed from: a */
    private final Map f92389a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final FirebaseApp f92390b;

    /* JADX INFO: renamed from: c */
    private final Provider f92391c;

    /* JADX INFO: renamed from: d */
    private final Provider f92392d;

    FirebaseStorageComponent(FirebaseApp firebaseApp, Provider provider, Provider provider2, Executor executor, Executor executor2) {
        this.f92390b = firebaseApp;
        this.f92391c = provider;
        this.f92392d = provider2;
        StorageTaskScheduler.m86964c(executor, executor2);
    }
}
