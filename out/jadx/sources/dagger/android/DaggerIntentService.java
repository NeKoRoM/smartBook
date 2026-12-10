package dagger.android;

import android.app.IntentService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DaggerIntentService extends IntentService {
    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        AndroidInjection.m143711d(this);
        super.onCreate();
    }
}
