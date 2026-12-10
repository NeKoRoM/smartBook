package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.source.AbstractC10084l;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class RtspMediaSource extends BaseMediaSource {

    /* JADX INFO: renamed from: j */
    private final MediaItem f78391j;

    /* JADX INFO: renamed from: k */
    private final RtpDataChannel.Factory f78392k;

    /* JADX INFO: renamed from: l */
    private final String f78393l;

    /* JADX INFO: renamed from: m */
    private final Uri f78394m;

    /* JADX INFO: renamed from: n */
    private final SocketFactory f78395n;

    /* JADX INFO: renamed from: o */
    private final boolean f78396o;

    /* JADX INFO: renamed from: q */
    private boolean f78398q;

    /* JADX INFO: renamed from: r */
    private boolean f78399r;

    /* JADX INFO: renamed from: p */
    private long f78397p = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: s */
    private boolean f78400s = true;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: a */
        private long f78403a = 8000;

        /* JADX INFO: renamed from: b */
        private String f78404b = "ExoPlayerLib/2.19.1";

        /* JADX INFO: renamed from: c */
        private SocketFactory f78405c = SocketFactory.getDefault();

        /* JADX INFO: renamed from: d */
        private boolean f78406d;

        /* JADX INFO: renamed from: e */
        private boolean f78407e;

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ MediaSource.Factory mo70753a(CmcdConfiguration.Factory factory) {
            return AbstractC10084l.m71774a(this, factory);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public RtspMediaSource mo70756d(MediaItem mediaItem) {
            Assertions.m73586e(mediaItem.f73661c);
            return new RtspMediaSource(mediaItem, this.f78406d ? new TransferRtpDataChannelFactory(this.f78403a) : new UdpDataSourceRtpDataChannelFactory(this.f78403a), this.f78404b, this.f78405c, this.f78407e);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory mo70754b(DrmSessionManagerProvider drmSessionManagerProvider) {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory mo70755c(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        public int[] getSupportedTypes() {
            return new int[]{3};
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class RtspPlaybackException extends IOException {
        public RtspPlaybackException(String str) {
            super(str);
        }

        public RtspPlaybackException(String str, Throwable th) {
            super(str, th);
        }

        public RtspPlaybackException(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class RtspUdpUnsupportedTransportException extends RtspPlaybackException {
        public RtspUdpUnsupportedTransportException(String str) {
            super(str);
        }
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.rtsp");
    }

    RtspMediaSource(MediaItem mediaItem, RtpDataChannel.Factory factory, String str, SocketFactory socketFactory, boolean z2) {
        this.f78391j = mediaItem;
        this.f78392k = factory;
        this.f78393l = str;
        this.f78394m = ((MediaItem.LocalConfiguration) Assertions.m73586e(mediaItem.f73661c)).f73758b;
        this.f78395n = socketFactory;
        this.f78396o = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public void m72029n0() {
        Timeline singlePeriodTimeline = new SinglePeriodTimeline(this.f78397p, this.f78398q, false, this.f78399r, null, this.f78391j);
        if (this.f78400s) {
            singlePeriodTimeline = new ForwardingTimeline(singlePeriodTimeline) { // from class: com.google.android.exoplayer2.source.rtsp.RtspMediaSource.2
                @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
                /* JADX INFO: renamed from: k */
                public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
                    super.mo67159k(i3, period, z2);
                    period.f74237h = true;
                    return period;
                }

                @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
                /* JADX INFO: renamed from: s */
                public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
                    super.mo67163s(i3, window, j3);
                    window.f74271n = true;
                    return window;
                }
            };
        }
        m70662g0(singlePeriodTimeline);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        return new RtspMediaPeriod(allocator, this.f78392k, this.f78394m, new RtspMediaPeriod.Listener() { // from class: com.google.android.exoplayer2.source.rtsp.RtspMediaSource.1
            @Override // com.google.android.exoplayer2.source.rtsp.RtspMediaPeriod.Listener
            /* JADX INFO: renamed from: a */
            public void mo72005a() {
                RtspMediaSource.this.f78398q = false;
                RtspMediaSource.this.m72029n0();
            }

            @Override // com.google.android.exoplayer2.source.rtsp.RtspMediaPeriod.Listener
            /* JADX INFO: renamed from: b */
            public void mo72006b(RtspSessionTiming rtspSessionTiming) {
                RtspMediaSource.this.f78397p = Util.m73960B0(rtspSessionTiming.m72084a());
                RtspMediaSource.this.f78398q = !rtspSessionTiming.m72085c();
                RtspMediaSource.this.f78399r = rtspSessionTiming.m72085c();
                RtspMediaSource.this.f78400s = false;
                RtspMediaSource.this.m72029n0();
            }
        }, this.f78393l, this.f78395n, this.f78396o);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        ((RtspMediaPeriod) mediaPeriod).m71996M();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        m72029n0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f78391j;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }
}
