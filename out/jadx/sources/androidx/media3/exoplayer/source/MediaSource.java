package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes11.dex */
public interface MediaSource {

    public interface Factory {
        /* JADX INFO: renamed from: a */
        Factory mo35151a(DrmSessionManagerProvider drmSessionManagerProvider);

        /* JADX INFO: renamed from: b */
        Factory mo35152b(LoadErrorHandlingPolicy loadErrorHandlingPolicy);

        /* JADX INFO: renamed from: c */
        Factory mo35153c(CmcdConfiguration.Factory factory);

        /* JADX INFO: renamed from: d */
        MediaSource mo35154d(MediaItem mediaItem);

        int[] getSupportedTypes();
    }

    /* JADX INFO: loaded from: classes5.dex */
    @UnstableApi
    public static final class MediaPeriodId {

        /* JADX INFO: renamed from: a */
        public final Object f42654a;

        /* JADX INFO: renamed from: b */
        public final int f42655b;

        /* JADX INFO: renamed from: c */
        public final int f42656c;

        /* JADX INFO: renamed from: d */
        public final long f42657d;

        /* JADX INFO: renamed from: e */
        public final int f42658e;

        public MediaPeriodId(Object obj) {
            this(obj, -1L);
        }

        public MediaPeriodId(Object obj, int i3, int i4, long j3) {
            this(obj, i3, i4, j3, -1);
        }

        private MediaPeriodId(Object obj, int i3, int i4, long j3, int i5) {
            this.f42654a = obj;
            this.f42655b = i3;
            this.f42656c = i4;
            this.f42657d = j3;
            this.f42658e = i5;
        }

        public MediaPeriodId(Object obj, long j3) {
            this(obj, -1, -1, j3, -1);
        }

        public MediaPeriodId(Object obj, long j3, int i3) {
            this(obj, -1, -1, j3, i3);
        }

        /* JADX INFO: renamed from: a */
        public MediaPeriodId m36006a(Object obj) {
            return this.f42654a.equals(obj) ? this : new MediaPeriodId(obj, this.f42655b, this.f42656c, this.f42657d, this.f42658e);
        }

        /* JADX INFO: renamed from: b */
        public MediaPeriodId m36007b(long j3) {
            return this.f42657d == j3 ? this : new MediaPeriodId(this.f42654a, this.f42655b, this.f42656c, j3, this.f42658e);
        }

        /* JADX INFO: renamed from: c */
        public boolean m36008c() {
            return this.f42655b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaPeriodId)) {
                return false;
            }
            MediaPeriodId mediaPeriodId = (MediaPeriodId) obj;
            return this.f42654a.equals(mediaPeriodId.f42654a) && this.f42655b == mediaPeriodId.f42655b && this.f42656c == mediaPeriodId.f42656c && this.f42657d == mediaPeriodId.f42657d && this.f42658e == mediaPeriodId.f42658e;
        }

        public int hashCode() {
            return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f42654a.hashCode()) * 31) + this.f42655b) * 31) + this.f42656c) * 31) + ((int) this.f42657d)) * 31) + this.f42658e;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @UnstableApi
    public interface MediaSourceCaller {
        /* JADX INFO: renamed from: P */
        void mo33985P(MediaSource mediaSource, Timeline timeline);
    }

    /* JADX INFO: renamed from: A */
    void mo35145A(MediaPeriod mediaPeriod);

    /* JADX INFO: renamed from: E */
    void mo35854E(MediaSourceCaller mediaSourceCaller);

    /* JADX INFO: renamed from: I */
    void mo35855I(MediaSourceEventListener mediaSourceEventListener);

    /* JADX INFO: renamed from: L */
    MediaPeriod mo35147L(MediaPeriodId mediaPeriodId, Allocator allocator, long j3);

    /* JADX INFO: renamed from: O */
    void mo35856O(DrmSessionEventListener drmSessionEventListener);

    /* JADX INFO: renamed from: S */
    void mo35857S(MediaSourceCaller mediaSourceCaller, TransferListener transferListener, PlayerId playerId);

    /* JADX INFO: renamed from: T */
    void mo35858T(MediaSourceCaller mediaSourceCaller);

    /* JADX INFO: renamed from: U */
    void mo35148U(MediaItem mediaItem);

    /* JADX INFO: renamed from: X */
    void mo35859X(MediaSourceCaller mediaSourceCaller);

    MediaItem getMediaItem();

    /* JADX INFO: renamed from: l */
    Timeline mo35869l();

    void maybeThrowSourceInfoRefreshError();

    /* JADX INFO: renamed from: s */
    boolean mo35870s();

    /* JADX INFO: renamed from: t */
    void mo35871t(Handler handler, MediaSourceEventListener mediaSourceEventListener);

    /* JADX INFO: renamed from: y */
    void mo35872y(Handler handler, DrmSessionEventListener drmSessionEventListener);
}
