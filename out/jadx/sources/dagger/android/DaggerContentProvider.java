package dagger.android;

import android.content.ContentProvider;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DaggerContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AndroidInjection.m143713f(this);
        return true;
    }
}
