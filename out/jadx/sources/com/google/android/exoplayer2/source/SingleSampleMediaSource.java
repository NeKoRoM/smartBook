package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class SingleSampleMediaSource extends BaseMediaSource {

    /* JADX INFO: renamed from: j */
    private final DataSpec f77276j;

    /* JADX INFO: renamed from: k */
    private final DataSource.Factory f77277k;

    /* JADX INFO: renamed from: l */
    private final Format f77278l;

    /* JADX INFO: renamed from: m */
    private final long f77279m;

    /* JADX INFO: renamed from: n */
    private final LoadErrorHandlingPolicy f77280n;

    /* JADX INFO: renamed from: o */
    private final boolean f77281o;

    /* JADX INFO: renamed from: p */
    private final Timeline f77282p;

    /* JADX INFO: renamed from: q */
    private final MediaItem f77283q;

    /* JADX INFO: renamed from: r */
    private TransferListener f77284r;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f77285a;

        /* JADX INFO: renamed from: b */
        private LoadErrorHandlingPolicy f77286b = new DefaultLoadErrorHandlingPolicy();

        /* JADX INFO: renamed from: c */
        private boolean f77287c = true;

        /* JADX INFO: renamed from: d */
        private Object f77288d;

        /* JADX INFO: renamed from: e */
        private String f77289e;

        public Factory(DataSource.Factory factory) {
            this.f77285a = (DataSource.Factory) Assertions.m73586e(factory);
        }

        /* JADX INFO: renamed from: a */
        public SingleSampleMediaSource m71016a(MediaItem.SubtitleConfiguration subtitleConfiguration, long j3) {
            return new SingleSampleMediaSource(this.f77289e, subtitleConfiguration, this.f77285a, j3, this.f77286b, this.f77287c, this.f77288d);
        }

        /* JADX INFO: renamed from: b */
        public Factory m71017b(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            if (loadErrorHandlingPolicy == null) {
                loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
            }
            this.f77286b = loadErrorHandlingPolicy;
            return this;
        }
    }

    private SingleSampleMediaSource(String str, MediaItem.SubtitleConfiguration subtitleConfiguration, DataSource.Factory factory, long j3, LoadErrorHandlingPolicy loadErrorHandlingPolicy, boolean z2, Object obj) {
        this.f77277k = factory;
        this.f77279m = j3;
        this.f77280n = loadErrorHandlingPolicy;
        this.f77281o = z2;
        MediaItem mediaItemM67655a = new MediaItem.Builder().m67664j(Uri.EMPTY).m67659e(subtitleConfiguration.f73786b.toString()).m67662h(ImmutableList.m80194A(subtitleConfiguration)).m67663i(obj).m67655a();
        this.f77283q = mediaItemM67655a;
        Format.Builder builderM67624W = new Format.Builder().m67634g0((String) MoreObjects.m79257a(subtitleConfiguration.f73787c, "text/x-unknown")).m67625X(subtitleConfiguration.f73788d).m67636i0(subtitleConfiguration.f73789f).m67632e0(subtitleConfiguration.f73790g).m67624W(subtitleConfiguration.f73791h);
        String str2 = subtitleConfiguration.f73792i;
        this.f77278l = builderM67624W.m67622U(str2 == null ? str : str2).m67608G();
        this.f77276j = new DataSpec.Builder().m73302i(subtitleConfiguration.f73786b).m73295b(1).m73294a();
        this.f77282p = new SinglePeriodTimeline(j3, true, false, false, null, mediaItemM67655a);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return new SingleSampleMediaPeriod(this.f77276j, this.f77277k, this.f77284r, this.f77278l, this.f77279m, this.f77280n, m70656a0(mediaPeriodId), this.f77281o);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        ((SingleSampleMediaPeriod) mediaPeriod).m71011h();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        this.f77284r = transferListener;
        m70662g0(this.f77282p);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77283q;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }
}
