package com.google.firebase.storage.internal;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.storage.network.NetworkRequest;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Random;

/* JADX INFO: loaded from: classes9.dex */
public class ExponentialBackoffSender {

    /* JADX INFO: renamed from: f */
    private static final Random f92541f = new Random();

    /* JADX INFO: renamed from: g */
    static Sleeper f92542g = new SleeperImpl();

    /* JADX INFO: renamed from: h */
    static Clock f92543h = DefaultClock.getInstance();

    /* JADX INFO: renamed from: a */
    private final Context f92544a;

    /* JADX INFO: renamed from: b */
    private final InternalAuthProvider f92545b;

    /* JADX INFO: renamed from: c */
    private final InteropAppCheckTokenProvider f92546c;

    /* JADX INFO: renamed from: d */
    private long f92547d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f92548e;

    public ExponentialBackoffSender(Context context, InternalAuthProvider internalAuthProvider, InteropAppCheckTokenProvider interopAppCheckTokenProvider, long j3) {
        this.f92544a = context;
        this.f92545b = internalAuthProvider;
        this.f92546c = interopAppCheckTokenProvider;
        this.f92547d = j3;
    }

    /* JADX INFO: renamed from: a */
    public void m87002a() {
        this.f92548e = true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m87003b(int i3) {
        return (i3 >= 500 && i3 < 600) || i3 == -2 || i3 == 429 || i3 == 408;
    }

    /* JADX INFO: renamed from: c */
    public void m87004c() {
        this.f92548e = false;
    }

    /* JADX INFO: renamed from: d */
    public void m87005d(NetworkRequest networkRequest) {
        m87006e(networkRequest, true);
    }

    /* JADX INFO: renamed from: e */
    public void m87006e(NetworkRequest networkRequest, boolean z2) {
        Preconditions.checkNotNull(networkRequest);
        long jElapsedRealtime = f92543h.elapsedRealtime() + this.f92547d;
        if (z2) {
            networkRequest.m87030B(Util.m87016b(this.f92545b), Util.m87015a(this.f92546c), this.f92544a);
        } else {
            networkRequest.m87032D(Util.m87016b(this.f92545b), Util.m87015a(this.f92546c));
        }
        int i3 = 1000;
        while (f92543h.elapsedRealtime() + ((long) i3) <= jElapsedRealtime && !networkRequest.m87049v() && m87003b(networkRequest.m87043o())) {
            try {
                f92542g.mo87010a(f92541f.nextInt(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED) + i3);
                if (i3 < 30000) {
                    if (networkRequest.m87043o() != -2) {
                        i3 *= 2;
                        Log.w("ExponenentialBackoff", "network error occurred, backing off/sleeping.");
                    } else {
                        Log.w("ExponenentialBackoff", "network unavailable, sleeping.");
                        i3 = 1000;
                    }
                }
                if (this.f92548e) {
                    return;
                }
                networkRequest.m87033F();
                if (z2) {
                    networkRequest.m87030B(Util.m87016b(this.f92545b), Util.m87015a(this.f92546c), this.f92544a);
                } else {
                    networkRequest.m87032D(Util.m87016b(this.f92545b), Util.m87015a(this.f92546c));
                }
            } catch (InterruptedException unused) {
                Log.w("ExponenentialBackoff", "thread interrupted during exponential backoff.");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
