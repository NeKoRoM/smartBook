package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes13.dex */
class WithinAppServiceBinder extends Binder {

    /* JADX INFO: renamed from: b */
    private final IntentHandler f91262b;

    /* JADX INFO: loaded from: classes8.dex */
    interface IntentHandler {
        /* JADX INFO: renamed from: a */
        Task mo85271a(Intent intent);
    }

    WithinAppServiceBinder(IntentHandler intentHandler) {
        this.f91262b = intentHandler;
    }

    /* JADX INFO: renamed from: c */
    void m85537c(final WithinAppServiceConnection.BindRequest bindRequest) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f91262b.mo85271a(bindRequest.f91269a).addOnCompleteListener(new ExecutorC3173e(), new OnCompleteListener() { // from class: com.google.firebase.messaging.f0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                bindRequest.m85548d();
            }
        });
    }
}
