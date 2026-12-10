package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;

/* JADX INFO: loaded from: classes6.dex */
public class DataCollectionArbiter {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f89242a;

    /* JADX INFO: renamed from: b */
    private final FirebaseApp f89243b;

    /* JADX INFO: renamed from: c */
    private final Object f89244c;

    /* JADX INFO: renamed from: d */
    TaskCompletionSource f89245d;

    /* JADX INFO: renamed from: e */
    boolean f89246e;

    /* JADX INFO: renamed from: f */
    private boolean f89247f;

    /* JADX INFO: renamed from: g */
    private Boolean f89248g;

    /* JADX INFO: renamed from: h */
    private final TaskCompletionSource f89249h;

    public DataCollectionArbiter(FirebaseApp firebaseApp) {
        Object obj = new Object();
        this.f89244c = obj;
        this.f89245d = new TaskCompletionSource();
        this.f89246e = false;
        this.f89247f = false;
        this.f89249h = new TaskCompletionSource();
        Context contextM82279k = firebaseApp.m82279k();
        this.f89243b = firebaseApp;
        this.f89242a = CommonUtils.m82768q(contextM82279k);
        Boolean boolM82916b = m82916b();
        this.f89248g = boolM82916b == null ? m82915a(contextM82279k) : boolM82916b;
        synchronized (obj) {
            try {
                if (m82922d()) {
                    this.f89245d.trySetResult(null);
                    this.f89246e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Boolean m82915a(Context context) {
        Boolean boolM82919g = m82919g(context);
        if (boolM82919g == null) {
            this.f89247f = false;
            return null;
        }
        this.f89247f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolM82919g));
    }

    /* JADX INFO: renamed from: b */
    private Boolean m82916b() {
        if (!this.f89242a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f89247f = false;
        return Boolean.valueOf(this.f89242a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    /* JADX INFO: renamed from: e */
    private boolean m82917e() {
        try {
            return this.f89243b.m82283t();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m82918f(boolean z2) {
        String str;
        String str2 = z2 ? "ENABLED" : "DISABLED";
        if (this.f89248g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f89247f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        Logger.m82701f().m82702b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    /* JADX INFO: renamed from: g */
    private static Boolean m82919g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e3) {
            Logger.m82701f().m82705e("Could not read data collection permission from manifest", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m82920i(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c */
    public void m82921c(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f89249h.trySetResult(null);
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m82922d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f89248g;
            zBooleanValue = bool != null ? bool.booleanValue() : m82917e();
            m82918f(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m82923h(Boolean bool) {
        if (bool != null) {
            try {
                this.f89247f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f89248g = bool != null ? bool : m82915a(this.f89243b.m82279k());
        m82920i(this.f89242a, bool);
        synchronized (this.f89244c) {
            try {
                if (m82922d()) {
                    if (!this.f89246e) {
                        this.f89245d.trySetResult(null);
                        this.f89246e = true;
                    }
                } else if (this.f89246e) {
                    this.f89245d = new TaskCompletionSource();
                    this.f89246e = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public Task m82924j() {
        Task task;
        synchronized (this.f89244c) {
            task = this.f89245d.getTask();
        }
        return task;
    }

    /* JADX INFO: renamed from: k */
    public Task m82925k() {
        return CrashlyticsTasks.m83000c(this.f89249h.getTask(), m82924j());
    }
}
