package com.google.android.exoplayer2.analytics;

import android.util.Base64;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {

    /* JADX INFO: renamed from: i */
    public static final Supplier f74329i = new Supplier() { // from class: com.google.android.exoplayer2.analytics.n1
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return DefaultPlaybackSessionManager.m68560f();
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Random f74330j = new Random();

    /* JADX INFO: renamed from: a */
    private final Timeline.Window f74331a;

    /* JADX INFO: renamed from: b */
    private final Timeline.Period f74332b;

    /* JADX INFO: renamed from: c */
    private final HashMap f74333c;

    /* JADX INFO: renamed from: d */
    private final Supplier f74334d;

    /* JADX INFO: renamed from: e */
    private PlaybackSessionManager.Listener f74335e;

    /* JADX INFO: renamed from: f */
    private Timeline f74336f;

    /* JADX INFO: renamed from: g */
    private String f74337g;

    /* JADX INFO: renamed from: h */
    private long f74338h;

    private final class SessionDescriptor {

        /* JADX INFO: renamed from: a */
        private final String f74339a;

        /* JADX INFO: renamed from: b */
        private int f74340b;

        /* JADX INFO: renamed from: c */
        private long f74341c;

        /* JADX INFO: renamed from: d */
        private MediaSource.MediaPeriodId f74342d;

        public SessionDescriptor(String str, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f74339a = str;
            this.f74340b = i3;
            this.f74341c = mediaPeriodId == null ? -1L : mediaPeriodId.f77058d;
            if (mediaPeriodId == null || !mediaPeriodId.m70807c()) {
                return;
            }
            this.f74342d = mediaPeriodId;
        }

        /* JADX INFO: renamed from: d */
        public boolean m68569d(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId == null) {
                return i3 == this.f74340b;
            }
            MediaSource.MediaPeriodId mediaPeriodId2 = this.f74342d;
            if (mediaPeriodId2 == null) {
                return !mediaPeriodId.m70807c() && mediaPeriodId.f77058d == this.f74341c;
            }
            return mediaPeriodId.f77058d == mediaPeriodId2.f77058d && mediaPeriodId.f77056b == mediaPeriodId2.f77056b && mediaPeriodId.f77057c == mediaPeriodId2.f77057c;
        }

        /* JADX INFO: renamed from: e */
        public void m68570e(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.f74341c != -1 || i3 != this.f74340b || mediaPeriodId == null || mediaPeriodId.f77058d < DefaultPlaybackSessionManager.this.m68561g()) {
                return;
            }
            this.f74341c = mediaPeriodId.f77058d;
        }
    }

    public DefaultPlaybackSessionManager() {
        this(f74329i);
    }

    public DefaultPlaybackSessionManager(Supplier supplier) {
        this.f74334d = supplier;
        this.f74331a = new Timeline.Window();
        this.f74332b = new Timeline.Period();
        this.f74333c = new HashMap();
        this.f74336f = Timeline.f74221b;
        this.f74338h = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static String m68560f() {
        byte[] bArr = new byte[12];
        f74330j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public long m68561g() {
        SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f74333c.get(this.f74337g);
        return (sessionDescriptor == null || sessionDescriptor.f74341c == -1) ? this.f74338h + 1 : sessionDescriptor.f74341c;
    }

    /* JADX INFO: renamed from: h */
    private SessionDescriptor m68562h(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        SessionDescriptor sessionDescriptor = null;
        long j3 = Long.MAX_VALUE;
        for (SessionDescriptor sessionDescriptor2 : this.f74333c.values()) {
            sessionDescriptor2.m68570e(i3, mediaPeriodId);
            if (sessionDescriptor2.m68569d(i3, mediaPeriodId)) {
                long j4 = sessionDescriptor2.f74341c;
                if (j4 == -1 || j4 < j3) {
                    sessionDescriptor = sessionDescriptor2;
                    j3 = j4;
                } else if (j4 == j3 && ((SessionDescriptor) Util.m74036j(sessionDescriptor)).f74342d != null && sessionDescriptor2.f74342d != null) {
                    sessionDescriptor = sessionDescriptor2;
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = (String) this.f74334d.get();
        SessionDescriptor sessionDescriptor3 = new SessionDescriptor(str, i3, mediaPeriodId);
        this.f74333c.put(str, sessionDescriptor3);
        return sessionDescriptor3;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: a */
    public synchronized String mo68563a() {
        return this.f74337g;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: b */
    public void mo68564b(PlaybackSessionManager.Listener listener) {
        this.f74335e = listener;
    }

    @Override // com.google.android.exoplayer2.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: c */
    public synchronized String mo68565c(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        return m68562h(timeline.mo67160l(mediaPeriodId.f77055a, this.f74332b).f74234d, mediaPeriodId).f74339a;
    }
}
