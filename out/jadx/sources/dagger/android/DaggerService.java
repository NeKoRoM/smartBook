package dagger.android;

import android.app.Service;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        AndroidInjection.m143711d(this);
        super.onCreate();
    }
}
