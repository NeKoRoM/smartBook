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
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
class SyncTask implements Runnable {

    /* JADX INFO: renamed from: b */
    private final long f91227b;

    /* JADX INFO: renamed from: c */
    private final PowerManager.WakeLock f91228c;

    /* JADX INFO: renamed from: d */
    private final FirebaseMessaging f91229d;

    /* JADX INFO: renamed from: f */
    ExecutorService f91230f = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"));

    /* JADX INFO: loaded from: classes13.dex */
    @VisibleForTesting
    static class ConnectivityChangeReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private SyncTask f91231a;

        public ConnectivityChangeReceiver(SyncTask syncTask) {
            this.f91231a = syncTask;
        }

        /* JADX INFO: renamed from: a */
        public void m85489a() {
            if (SyncTask.m85485c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.f91231a.m85486b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SyncTask syncTask = this.f91231a;
            if (syncTask != null && syncTask.m85487d()) {
                if (SyncTask.m85485c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f91231a.f91229d.m85326l(this.f91231a, 0L);
                this.f91231a.m85486b().unregisterReceiver(this);
                this.f91231a = null;
            }
        }
    }

    public SyncTask(FirebaseMessaging firebaseMessaging, long j3) {
        this.f91229d = firebaseMessaging;
        this.f91227b = j3;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) m85486b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f91228c = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* JADX INFO: renamed from: c */
    static boolean m85485c() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    /* JADX INFO: renamed from: b */
    Context m85486b() {
        return this.f91229d.m85327m();
    }

    /* JADX INFO: renamed from: d */
    boolean m85487d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) m85486b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: e */
    boolean m85488e() throws IOException {
        try {
            if (this.f91229d.m85325k() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e3) {
            if (!GmsRpc.m85354h(e3.getMessage())) {
                if (e3.getMessage() != null) {
                    throw e3;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e3.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ServiceStarter.m85460b().m85464e(m85486b())) {
            this.f91228c.acquire();
        }
        try {
            this.f91229d.m85322G(true);
            if (!this.f91229d.m85331x()) {
                this.f91229d.m85322G(false);
            } else if (ServiceStarter.m85460b().m85463d(m85486b()) && !m85487d()) {
                new ConnectivityChangeReceiver(this).m85489a();
            } else {
                if (m85488e()) {
                    this.f91229d.m85322G(false);
                } else {
                    this.f91229d.m85323K(this.f91227b);
                }
            }
        } catch (IOException e3) {
            Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e3.getMessage() + ". Won't retry the operation.");
            this.f91229d.m85322G(false);
        } finally {
            if (ServiceStarter.m85460b().m85464e(m85486b())) {
                this.f91228c.release();
            }
        }
    }
}
