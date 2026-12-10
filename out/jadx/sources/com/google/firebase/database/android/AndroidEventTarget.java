package com.google.firebase.database.android;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.database.core.EventTarget;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidEventTarget implements EventTarget {

    /* JADX INFO: renamed from: a */
    private final Handler f90035a = new Handler(Looper.getMainLooper());

    @Override // com.google.firebase.database.core.EventTarget
    /* JADX INFO: renamed from: a */
    public void mo83770a() {
    }

    @Override // com.google.firebase.database.core.EventTarget
    /* JADX INFO: renamed from: b */
    public void mo83771b(Runnable runnable) {
        this.f90035a.post(runnable);
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void shutdown() {
    }
}
