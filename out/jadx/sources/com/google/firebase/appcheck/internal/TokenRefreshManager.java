package com.google.firebase.appcheck.internal;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.appcheck.internal.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public final class TokenRefreshManager {

    /* JADX INFO: renamed from: a */
    private final DefaultTokenRefresher f88889a;

    /* JADX INFO: renamed from: b */
    private final Clock f88890b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f88891c;

    /* JADX INFO: renamed from: d */
    private volatile int f88892d;

    /* JADX INFO: renamed from: e */
    private volatile long f88893e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f88894f;

    TokenRefreshManager(Context context, DefaultFirebaseAppCheck defaultFirebaseAppCheck, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this((Context) Preconditions.checkNotNull(context), new DefaultTokenRefresher((DefaultFirebaseAppCheck) Preconditions.checkNotNull(defaultFirebaseAppCheck), executor, scheduledExecutorService), new Clock.DefaultClock());
    }

    TokenRefreshManager(Context context, final DefaultTokenRefresher defaultTokenRefresher, final Clock clock) {
        this.f88889a = defaultTokenRefresher;
        this.f88890b = clock;
        this.f88893e = -1L;
        BackgroundDetector.initialize((Application) context.getApplicationContext());
        BackgroundDetector.getInstance().addListener(new BackgroundDetector.BackgroundStateChangeListener() { // from class: com.google.firebase.appcheck.internal.TokenRefreshManager.1
            @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
            public void onBackgroundStateChanged(boolean z2) {
                TokenRefreshManager.this.f88891c = z2;
                if (z2) {
                    defaultTokenRefresher.m82412c();
                } else if (TokenRefreshManager.this.m82423f()) {
                    defaultTokenRefresher.m82413g(TokenRefreshManager.this.f88893e - clock.currentTimeMillis());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m82423f() {
        return this.f88894f && !this.f88891c && this.f88892d > 0 && this.f88893e != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m82424d(AppCheckToken appCheckToken) {
        DefaultAppCheckToken defaultAppCheckTokenM82381c = appCheckToken instanceof DefaultAppCheckToken ? (DefaultAppCheckToken) appCheckToken : DefaultAppCheckToken.m82381c(appCheckToken.mo82375b());
        this.f88893e = defaultAppCheckTokenM82381c.m82385g() + ((long) (defaultAppCheckTokenM82381c.m82384e() * 0.5d)) + 300000;
        if (this.f88893e > defaultAppCheckTokenM82381c.mo82374a()) {
            this.f88893e = defaultAppCheckTokenM82381c.mo82374a() - ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
        if (m82423f()) {
            this.f88889a.m82413g(this.f88893e - this.f88890b.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: e */
    public void m82425e(int i3) {
        if (this.f88892d == 0 && i3 > 0) {
            this.f88892d = i3;
            if (m82423f()) {
                this.f88889a.m82413g(this.f88893e - this.f88890b.currentTimeMillis());
            }
        } else if (this.f88892d > 0 && i3 == 0) {
            this.f88889a.m82412c();
        }
        this.f88892d = i3;
    }
}
