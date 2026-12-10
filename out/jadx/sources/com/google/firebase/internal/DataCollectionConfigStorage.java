package com.google.firebase.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.google.firebase.events.Publisher;

/* JADX INFO: loaded from: classes4.dex */
public class DataCollectionConfigStorage {

    /* JADX INFO: renamed from: a */
    private final Context f91105a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f91106b;

    /* JADX INFO: renamed from: c */
    private final Publisher f91107c;

    /* JADX INFO: renamed from: d */
    private boolean f91108d;

    public DataCollectionConfigStorage(Context context, String str, Publisher publisher) {
        Context contextM85220a = m85220a(context);
        this.f91105a = contextM85220a;
        this.f91106b = contextM85220a.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f91107c = publisher;
        this.f91108d = m85221c();
    }

    /* JADX INFO: renamed from: a */
    private static Context m85220a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : ContextCompat.createDeviceProtectedStorageContext(context);
    }

    /* JADX INFO: renamed from: c */
    private boolean m85221c() {
        return this.f91106b.contains("firebase_data_collection_default_enabled") ? this.f91106b.getBoolean("firebase_data_collection_default_enabled", true) : m85222d();
    }

    /* JADX INFO: renamed from: d */
    private boolean m85222d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f91105a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f91105a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m85223b() {
        return this.f91108d;
    }
}
