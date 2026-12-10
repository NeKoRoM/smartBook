package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface PlaybackSessionManager {

    /* JADX INFO: loaded from: classes8.dex */
    public interface Listener {
        /* JADX INFO: renamed from: A0 */
        void mo34369A0(AnalyticsListener.EventTime eventTime, String str);

        /* JADX INFO: renamed from: E */
        void mo34370E(AnalyticsListener.EventTime eventTime, String str, boolean z2);

        /* JADX INFO: renamed from: a */
        void mo34372a(AnalyticsListener.EventTime eventTime, String str, String str2);

        /* JADX INFO: renamed from: y0 */
        void mo34373y0(AnalyticsListener.EventTime eventTime, String str);
    }

    /* JADX INFO: renamed from: a */
    String mo34325a();

    /* JADX INFO: renamed from: b */
    void mo34326b(AnalyticsListener.EventTime eventTime);

    /* JADX INFO: renamed from: c */
    void mo34327c(Listener listener);

    /* JADX INFO: renamed from: d */
    void mo34328d(AnalyticsListener.EventTime eventTime, int i3);

    /* JADX INFO: renamed from: e */
    String mo34329e(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: f */
    boolean mo34330f(AnalyticsListener.EventTime eventTime, String str);

    /* JADX INFO: renamed from: g */
    void mo34331g(AnalyticsListener.EventTime eventTime);

    /* JADX INFO: renamed from: h */
    void mo34332h(AnalyticsListener.EventTime eventTime);
}
