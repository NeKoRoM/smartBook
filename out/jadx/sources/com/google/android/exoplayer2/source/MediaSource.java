package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface MediaSource {

    /* JADX INFO: loaded from: classes6.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        Factory mo70753a(CmcdConfiguration.Factory factory);

        /* JADX INFO: renamed from: b */
        Factory mo70754b(DrmSessionManagerProvider drmSessionManagerProvider);

        /* JADX INFO: renamed from: c */
        Factory mo70755c(LoadErrorHandlingPolicy loadErrorHandlingPolicy);

        /* JADX INFO: renamed from: d */
        MediaSource mo70756d(MediaItem mediaItem);

        int[] getSupportedTypes();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class MediaPeriodId extends com.google.android.exoplayer2.source.MediaPeriodId {
        public MediaPeriodId(com.google.android.exoplayer2.source.MediaPeriodId mediaPeriodId) {
            super(mediaPeriodId);
        }

        public MediaPeriodId(Object obj) {
            super(obj);
        }

        public MediaPeriodId(Object obj, int i3, int i4, long j3) {
            super(obj, i3, i4, j3);
        }

        public MediaPeriodId(Object obj, long j3) {
            super(obj, j3);
        }

        public MediaPeriodId(Object obj, long j3, int i3) {
            super(obj, j3, i3);
        }

        /* JADX INFO: renamed from: d */
        public MediaPeriodId m70808d(Object obj) {
            return new MediaPeriodId(super.m70805a(obj));
        }

        /* JADX INFO: renamed from: e */
        public MediaPeriodId m70809e(long j3) {
            return new MediaPeriodId(super.m70806b(j3));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface MediaSourceCaller {
        /* JADX INFO: renamed from: y */
        void mo67964y(MediaSource mediaSource, Timeline timeline);
    }

    /* JADX INFO: renamed from: E */
    MediaPeriod mo70684E(MediaPeriodId mediaPeriodId, Allocator allocator, long j3);

    /* JADX INFO: renamed from: J */
    void mo70647J(Handler handler, MediaSourceEventListener mediaSourceEventListener);

    /* JADX INFO: renamed from: K */
    void mo70648K(MediaSourceCaller mediaSourceCaller, TransferListener transferListener, PlayerId playerId);

    /* JADX INFO: renamed from: N */
    void mo70685N(MediaPeriod mediaPeriod);

    /* JADX INFO: renamed from: O */
    void mo70649O(MediaSourceCaller mediaSourceCaller);

    /* JADX INFO: renamed from: S */
    void mo70650S(MediaSourceCaller mediaSourceCaller);

    /* JADX INFO: renamed from: T */
    void mo70651T(Handler handler, DrmSessionEventListener drmSessionEventListener);

    /* JADX INFO: renamed from: U */
    void mo70652U(DrmSessionEventListener drmSessionEventListener);

    MediaItem getMediaItem();

    /* JADX INFO: renamed from: l */
    Timeline mo70664l();

    void maybeThrowSourceInfoRefreshError();

    /* JADX INFO: renamed from: s */
    boolean mo70665s();

    /* JADX INFO: renamed from: u */
    void mo70666u(MediaSourceCaller mediaSourceCaller);

    /* JADX INFO: renamed from: v */
    void mo70667v(MediaSourceEventListener mediaSourceEventListener);
}
