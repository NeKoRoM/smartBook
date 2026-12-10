package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
class TopicsSyncTask implements Runnable {

    /* JADX INFO: renamed from: h */
    private static final Object f91249h = new Object();

    /* JADX INFO: renamed from: i */
    private static Boolean f91250i;

    /* JADX INFO: renamed from: j */
    private static Boolean f91251j;

    /* JADX INFO: renamed from: b */
    private final Context f91252b;

    /* JADX INFO: renamed from: c */
    private final Metadata f91253c;

    /* JADX INFO: renamed from: d */
    private final PowerManager.WakeLock f91254d;

    /* JADX INFO: renamed from: f */
    private final TopicsSubscriber f91255f;

    /* JADX INFO: renamed from: g */
    private final long f91256g;

    @VisibleForTesting
    class ConnectivityChangeReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private TopicsSyncTask f91257a;

        public ConnectivityChangeReceiver(TopicsSyncTask topicsSyncTask) {
            this.f91257a = topicsSyncTask;
        }

        /* JADX INFO: renamed from: a */
        public void m85526a() {
            if (TopicsSyncTask.m85525j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            TopicsSyncTask.this.f91252b.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                TopicsSyncTask topicsSyncTask = this.f91257a;
                if (topicsSyncTask == null) {
                    return;
                }
                if (topicsSyncTask.m85524i()) {
                    if (TopicsSyncTask.m85525j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f91257a.f91255f.m85511l(this.f91257a, 0L);
                    context.unregisterReceiver(this);
                    this.f91257a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    TopicsSyncTask(TopicsSubscriber topicsSubscriber, Context context, Metadata metadata, long j3) {
        this.f91255f = topicsSubscriber;
        this.f91252b = context;
        this.f91256g = j3;
        this.f91253c = metadata;
        this.f91254d = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* JADX INFO: renamed from: e */
    private static String m85520e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    /* JADX INFO: renamed from: f */
    private static boolean m85521f(Context context) {
        boolean zBooleanValue;
        synchronized (f91249h) {
            try {
                Boolean bool = f91251j;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m85522g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f91251j = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m85522g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z2 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z2 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", m85520e(str));
        }
        return z2;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m85523h(Context context) {
        boolean zBooleanValue;
        synchronized (f91249h) {
            try {
                Boolean bool = f91250i;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m85522g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f91250i = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public synchronized boolean m85524i() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f91252b.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static boolean m85525j() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    @Override // java.lang.Runnable
    public void run() {
        PowerManager.WakeLock wakeLock;
        if (m85523h(this.f91252b)) {
            this.f91254d.acquire(Constants.f91153a);
        }
        try {
            try {
                try {
                    this.f91255f.m85512m(true);
                    if (!this.f91253c.m85408g()) {
                        this.f91255f.m85512m(false);
                        if (m85523h(this.f91252b)) {
                            try {
                                this.f91254d.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (m85521f(this.f91252b) && !m85524i()) {
                        new ConnectivityChangeReceiver(this).m85526a();
                        if (m85523h(this.f91252b)) {
                            try {
                                this.f91254d.release();
                                return;
                            } catch (RuntimeException unused2) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (this.f91255f.m85514p()) {
                        this.f91255f.m85512m(false);
                    } else {
                        this.f91255f.m85515q(this.f91256g);
                    }
                    if (m85523h(this.f91252b)) {
                        wakeLock = this.f91254d;
                        wakeLock.release();
                    }
                } catch (Throwable th) {
                    if (m85523h(this.f91252b)) {
                        try {
                            this.f91254d.release();
                        } catch (RuntimeException unused3) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e3.getMessage());
                this.f91255f.m85512m(false);
                if (!m85523h(this.f91252b)) {
                } else {
                    wakeLock = this.f91254d;
                }
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
