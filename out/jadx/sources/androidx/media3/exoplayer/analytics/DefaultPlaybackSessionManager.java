package androidx.media3.exoplayer.analytics;

import android.util.Base64;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {

    /* JADX INFO: renamed from: i */
    public static final Supplier f40866i = new Supplier() { // from class: androidx.media3.exoplayer.analytics.t1
        @Override // com.google.common.base.Supplier
        public final Object get() {
            return DefaultPlaybackSessionManager.m34321n();
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Random f40867j = new Random();

    /* JADX INFO: renamed from: a */
    private final Timeline.Window f40868a;

    /* JADX INFO: renamed from: b */
    private final Timeline.Period f40869b;

    /* JADX INFO: renamed from: c */
    private final HashMap f40870c;

    /* JADX INFO: renamed from: d */
    private final Supplier f40871d;

    /* JADX INFO: renamed from: e */
    private PlaybackSessionManager.Listener f40872e;

    /* JADX INFO: renamed from: f */
    private Timeline f40873f;

    /* JADX INFO: renamed from: g */
    private String f40874g;

    /* JADX INFO: renamed from: h */
    private long f40875h;

    /* JADX INFO: loaded from: classes9.dex */
    private final class SessionDescriptor {

        /* JADX INFO: renamed from: a */
        private final String f40876a;

        /* JADX INFO: renamed from: b */
        private int f40877b;

        /* JADX INFO: renamed from: c */
        private long f40878c;

        /* JADX INFO: renamed from: d */
        private MediaSource.MediaPeriodId f40879d;

        /* JADX INFO: renamed from: e */
        private boolean f40880e;

        /* JADX INFO: renamed from: f */
        private boolean f40881f;

        public SessionDescriptor(String str, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f40876a = str;
            this.f40877b = i3;
            this.f40878c = mediaPeriodId == null ? -1L : mediaPeriodId.f42657d;
            if (mediaPeriodId == null || !mediaPeriodId.m36008c()) {
                return;
            }
            this.f40879d = mediaPeriodId;
        }

        /* JADX INFO: renamed from: l */
        private int m34341l(Timeline timeline, Timeline timeline2, int i3) {
            if (i3 >= timeline.mo32290t()) {
                if (i3 < timeline2.mo32290t()) {
                    return i3;
                }
                return -1;
            }
            timeline.m32361r(i3, DefaultPlaybackSessionManager.this.f40868a);
            for (int i4 = DefaultPlaybackSessionManager.this.f40868a.f39517q; i4 <= DefaultPlaybackSessionManager.this.f40868a.f39518r; i4++) {
                int iMo32281f = timeline2.mo32281f(timeline.mo32288q(i4));
                if (iMo32281f != -1) {
                    return timeline2.m32358j(iMo32281f, DefaultPlaybackSessionManager.this.f40869b).f39477d;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: i */
        public boolean m34342i(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId == null) {
                return i3 == this.f40877b;
            }
            MediaSource.MediaPeriodId mediaPeriodId2 = this.f40879d;
            if (mediaPeriodId2 == null) {
                return !mediaPeriodId.m36008c() && mediaPeriodId.f42657d == this.f40878c;
            }
            return mediaPeriodId.f42657d == mediaPeriodId2.f42657d && mediaPeriodId.f42655b == mediaPeriodId2.f42655b && mediaPeriodId.f42656c == mediaPeriodId2.f42656c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m34343j(AnalyticsListener.EventTime eventTime) {
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.f40842d;
            if (mediaPeriodId == null) {
                return this.f40877b != eventTime.f40841c;
            }
            long j3 = this.f40878c;
            if (j3 == -1) {
                return false;
            }
            if (mediaPeriodId.f42657d > j3) {
                return true;
            }
            if (this.f40879d == null) {
                return false;
            }
            int iMo32281f = eventTime.f40840b.mo32281f(mediaPeriodId.f42654a);
            int iMo32281f2 = eventTime.f40840b.mo32281f(this.f40879d.f42654a);
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f40842d;
            if (mediaPeriodId2.f42657d < this.f40879d.f42657d || iMo32281f < iMo32281f2) {
                return false;
            }
            if (iMo32281f > iMo32281f2) {
                return true;
            }
            if (!mediaPeriodId2.m36008c()) {
                int i3 = eventTime.f40842d.f42658e;
                return i3 == -1 || i3 > this.f40879d.f42655b;
            }
            MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.f40842d;
            int i4 = mediaPeriodId3.f42655b;
            int i5 = mediaPeriodId3.f42656c;
            MediaSource.MediaPeriodId mediaPeriodId4 = this.f40879d;
            int i6 = mediaPeriodId4.f42655b;
            if (i4 <= i6) {
                return i4 == i6 && i5 > mediaPeriodId4.f42656c;
            }
            return true;
        }

        /* JADX INFO: renamed from: k */
        public void m34344k(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.f40878c != -1 || i3 != this.f40877b || mediaPeriodId == null || mediaPeriodId.f42657d < DefaultPlaybackSessionManager.this.m34322o()) {
                return;
            }
            this.f40878c = mediaPeriodId.f42657d;
        }

        /* JADX INFO: renamed from: m */
        public boolean m34345m(Timeline timeline, Timeline timeline2) {
            int iM34341l = m34341l(timeline, timeline2, this.f40877b);
            this.f40877b = iM34341l;
            if (iM34341l == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = this.f40879d;
            return mediaPeriodId == null || timeline2.mo32281f(mediaPeriodId.f42654a) != -1;
        }
    }

    public DefaultPlaybackSessionManager() {
        this(f40866i);
    }

    public DefaultPlaybackSessionManager(Supplier supplier) {
        this.f40871d = supplier;
        this.f40868a = new Timeline.Window();
        this.f40869b = new Timeline.Period();
        this.f40870c = new HashMap();
        this.f40873f = Timeline.f39464b;
        this.f40875h = -1L;
    }

    /* JADX INFO: renamed from: m */
    private void m34320m(SessionDescriptor sessionDescriptor) {
        if (sessionDescriptor.f40878c != -1) {
            this.f40875h = sessionDescriptor.f40878c;
        }
        this.f40874g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static String m34321n() {
        byte[] bArr = new byte[12];
        f40867j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public long m34322o() {
        SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f40870c.get(this.f40874g);
        return (sessionDescriptor == null || sessionDescriptor.f40878c == -1) ? this.f40875h + 1 : sessionDescriptor.f40878c;
    }

    /* JADX INFO: renamed from: p */
    private SessionDescriptor m34323p(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
        SessionDescriptor sessionDescriptor = null;
        long j3 = Long.MAX_VALUE;
        for (SessionDescriptor sessionDescriptor2 : this.f40870c.values()) {
            sessionDescriptor2.m34344k(i3, mediaPeriodId);
            if (sessionDescriptor2.m34342i(i3, mediaPeriodId)) {
                long j4 = sessionDescriptor2.f40878c;
                if (j4 == -1 || j4 < j3) {
                    sessionDescriptor = sessionDescriptor2;
                    j3 = j4;
                } else if (j4 == j3 && ((SessionDescriptor) Util.m32999i(sessionDescriptor)).f40879d != null && sessionDescriptor2.f40879d != null) {
                    sessionDescriptor = sessionDescriptor2;
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = (String) this.f40871d.get();
        SessionDescriptor sessionDescriptor3 = new SessionDescriptor(str, i3, mediaPeriodId);
        this.f40870c.put(str, sessionDescriptor3);
        return sessionDescriptor3;
    }

    /* JADX INFO: renamed from: q */
    private void m34324q(AnalyticsListener.EventTime eventTime) {
        if (eventTime.f40840b.m32362u()) {
            String str = this.f40874g;
            if (str != null) {
                m34320m((SessionDescriptor) Assertions.m32644e((SessionDescriptor) this.f40870c.get(str)));
                return;
            }
            return;
        }
        SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f40870c.get(this.f40874g);
        SessionDescriptor sessionDescriptorM34323p = m34323p(eventTime.f40841c, eventTime.f40842d);
        this.f40874g = sessionDescriptorM34323p.f40876a;
        mo34326b(eventTime);
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f40842d;
        if (mediaPeriodId == null || !mediaPeriodId.m36008c()) {
            return;
        }
        if (sessionDescriptor != null && sessionDescriptor.f40878c == eventTime.f40842d.f42657d && sessionDescriptor.f40879d != null && sessionDescriptor.f40879d.f42655b == eventTime.f40842d.f42655b && sessionDescriptor.f40879d.f42656c == eventTime.f40842d.f42656c) {
            return;
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f40842d;
        this.f40872e.mo34372a(eventTime, m34323p(eventTime.f40841c, new MediaSource.MediaPeriodId(mediaPeriodId2.f42654a, mediaPeriodId2.f42657d)).f40876a, sessionDescriptorM34323p.f40876a);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: a */
    public synchronized String mo34325a() {
        return this.f40874g;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: b */
    public synchronized void mo34326b(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.EventTime eventTime2;
        SessionDescriptor sessionDescriptor;
        Assertions.m32644e(this.f40872e);
        if (eventTime.f40840b.m32362u()) {
            return;
        }
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f40842d;
        if (mediaPeriodId != null) {
            if (mediaPeriodId.f42657d < m34322o()) {
                return;
            }
            SessionDescriptor sessionDescriptor2 = (SessionDescriptor) this.f40870c.get(this.f40874g);
            if (sessionDescriptor2 != null && sessionDescriptor2.f40878c == -1 && sessionDescriptor2.f40877b != eventTime.f40841c) {
                return;
            }
        }
        SessionDescriptor sessionDescriptorM34323p = m34323p(eventTime.f40841c, eventTime.f40842d);
        if (this.f40874g == null) {
            this.f40874g = sessionDescriptorM34323p.f40876a;
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f40842d;
        if (mediaPeriodId2 != null && mediaPeriodId2.m36008c()) {
            MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.f40842d;
            MediaSource.MediaPeriodId mediaPeriodId4 = new MediaSource.MediaPeriodId(mediaPeriodId3.f42654a, mediaPeriodId3.f42657d, mediaPeriodId3.f42655b);
            SessionDescriptor sessionDescriptorM34323p2 = m34323p(eventTime.f40841c, mediaPeriodId4);
            if (!sessionDescriptorM34323p2.f40880e) {
                sessionDescriptorM34323p2.f40880e = true;
                eventTime.f40840b.mo32285l(eventTime.f40842d.f42654a, this.f40869b);
                this.f40872e.mo34373y0(new AnalyticsListener.EventTime(eventTime.f40839a, eventTime.f40840b, eventTime.f40841c, mediaPeriodId4, Math.max(0L, Util.m33016n1(this.f40869b.m32372i(eventTime.f40842d.f42655b)) + this.f40869b.m32380q()), eventTime.f40844f, eventTime.f40845g, eventTime.f40846h, eventTime.f40847i, eventTime.f40848j), sessionDescriptorM34323p2.f40876a);
            }
        }
        if (sessionDescriptorM34323p.f40880e) {
            eventTime2 = eventTime;
            sessionDescriptor = sessionDescriptorM34323p;
        } else {
            sessionDescriptor = sessionDescriptorM34323p;
            sessionDescriptor.f40880e = true;
            eventTime2 = eventTime;
            this.f40872e.mo34373y0(eventTime2, sessionDescriptor.f40876a);
        }
        if (sessionDescriptor.f40876a.equals(this.f40874g) && !sessionDescriptor.f40881f) {
            sessionDescriptor.f40881f = true;
            this.f40872e.mo34369A0(eventTime2, sessionDescriptor.f40876a);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: c */
    public void mo34327c(PlaybackSessionManager.Listener listener) {
        this.f40872e = listener;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: d */
    public synchronized void mo34328d(AnalyticsListener.EventTime eventTime, int i3) {
        try {
            Assertions.m32644e(this.f40872e);
            boolean z2 = i3 == 0;
            Iterator it = this.f40870c.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) it.next();
                if (sessionDescriptor.m34343j(eventTime)) {
                    it.remove();
                    if (sessionDescriptor.f40880e) {
                        boolean zEquals = sessionDescriptor.f40876a.equals(this.f40874g);
                        boolean z3 = z2 && zEquals && sessionDescriptor.f40881f;
                        if (zEquals) {
                            m34320m(sessionDescriptor);
                        }
                        this.f40872e.mo34370E(eventTime, sessionDescriptor.f40876a, z3);
                    }
                }
            }
            m34324q(eventTime);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: e */
    public synchronized String mo34329e(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        return m34323p(timeline.mo32285l(mediaPeriodId.f42654a, this.f40869b).f39477d, mediaPeriodId).f40876a;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: f */
    public synchronized boolean mo34330f(AnalyticsListener.EventTime eventTime, String str) {
        SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f40870c.get(str);
        if (sessionDescriptor == null) {
            return false;
        }
        sessionDescriptor.m34344k(eventTime.f40841c, eventTime.f40842d);
        return sessionDescriptor.m34342i(eventTime.f40841c, eventTime.f40842d);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: g */
    public synchronized void mo34331g(AnalyticsListener.EventTime eventTime) {
        try {
            Assertions.m32644e(this.f40872e);
            Timeline timeline = this.f40873f;
            this.f40873f = eventTime.f40840b;
            Iterator it = this.f40870c.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) it.next();
                if (!sessionDescriptor.m34345m(timeline, this.f40873f) || sessionDescriptor.m34343j(eventTime)) {
                    it.remove();
                    if (sessionDescriptor.f40880e) {
                        if (sessionDescriptor.f40876a.equals(this.f40874g)) {
                            m34320m(sessionDescriptor);
                        }
                        this.f40872e.mo34370E(eventTime, sessionDescriptor.f40876a, false);
                    }
                }
            }
            m34324q(eventTime);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: h */
    public synchronized void mo34332h(AnalyticsListener.EventTime eventTime) {
        PlaybackSessionManager.Listener listener;
        try {
            String str = this.f40874g;
            if (str != null) {
                m34320m((SessionDescriptor) Assertions.m32644e((SessionDescriptor) this.f40870c.get(str)));
            }
            Iterator it = this.f40870c.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) it.next();
                it.remove();
                if (sessionDescriptor.f40880e && (listener = this.f40872e) != null) {
                    listener.mo34370E(eventTime, sessionDescriptor.f40876a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
