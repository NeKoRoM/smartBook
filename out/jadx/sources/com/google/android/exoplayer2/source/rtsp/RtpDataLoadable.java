package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class RtpDataLoadable implements Loader.Loadable {

    /* JADX INFO: renamed from: a */
    public final int f78262a;

    /* JADX INFO: renamed from: b */
    public final RtspMediaTrack f78263b;

    /* JADX INFO: renamed from: c */
    private final EventListener f78264c;

    /* JADX INFO: renamed from: d */
    private final ExtractorOutput f78265d;

    /* JADX INFO: renamed from: f */
    private final RtpDataChannel.Factory f78267f;

    /* JADX INFO: renamed from: g */
    private RtpDataChannel f78268g;

    /* JADX INFO: renamed from: h */
    private RtpExtractor f78269h;

    /* JADX INFO: renamed from: i */
    private DefaultExtractorInput f78270i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f78271j;

    /* JADX INFO: renamed from: l */
    private volatile long f78273l;

    /* JADX INFO: renamed from: e */
    private final Handler f78266e = Util.m74062w();

    /* JADX INFO: renamed from: k */
    private volatile long f78272k = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes4.dex */
    public interface EventListener {
        /* JADX INFO: renamed from: a */
        void mo71833a(String str, RtpDataChannel rtpDataChannel);
    }

    public RtpDataLoadable(int i3, RtspMediaTrack rtspMediaTrack, EventListener eventListener, ExtractorOutput extractorOutput, RtpDataChannel.Factory factory) {
        this.f78262a = i3;
        this.f78263b = rtspMediaTrack;
        this.f78264c = eventListener;
        this.f78265d = extractorOutput;
        this.f78267f = factory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m71828b(String str, RtpDataChannel rtpDataChannel) {
        this.f78264c.mo71833a(str, rtpDataChannel);
    }

    /* JADX INFO: renamed from: c */
    public void m71829c() {
        ((RtpExtractor) Assertions.m73586e(this.f78269h)).m71836f();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
        this.f78271j = true;
    }

    /* JADX INFO: renamed from: d */
    public void m71830d(long j3, long j4) {
        this.f78272k = j3;
        this.f78273l = j4;
    }

    /* JADX INFO: renamed from: e */
    public void m71831e(int i3) {
        if (((RtpExtractor) Assertions.m73586e(this.f78269h)).m71835b()) {
            return;
        }
        this.f78269h.m71837g(i3);
    }

    /* JADX INFO: renamed from: f */
    public void m71832f(long j3) {
        if (j3 == C16907C.TIME_UNSET || ((RtpExtractor) Assertions.m73586e(this.f78269h)).m71835b()) {
            return;
        }
        this.f78269h.m71838h(j3);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() {
        if (this.f78271j) {
            this.f78271j = false;
        }
        try {
            if (this.f78268g == null) {
                RtpDataChannel rtpDataChannelMo71826b = this.f78267f.mo71826b(this.f78262a);
                this.f78268g = rtpDataChannelMo71826b;
                final String strMo71822e = rtpDataChannelMo71826b.mo71822e();
                final RtpDataChannel rtpDataChannel = this.f78268g;
                this.f78266e.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78498b.m71828b(strMo71822e, rtpDataChannel);
                    }
                });
                this.f78270i = new DefaultExtractorInput((DataReader) Assertions.m73586e(this.f78268g), 0L, -1L);
                RtpExtractor rtpExtractor = new RtpExtractor(this.f78263b.f78408a, this.f78262a);
                this.f78269h = rtpExtractor;
                rtpExtractor.mo69335c(this.f78265d);
            }
            while (!this.f78271j) {
                if (this.f78272k != C16907C.TIME_UNSET) {
                    ((RtpExtractor) Assertions.m73586e(this.f78269h)).seek(this.f78273l, this.f78272k);
                    this.f78272k = C16907C.TIME_UNSET;
                }
                if (((RtpExtractor) Assertions.m73586e(this.f78269h)).mo69337e((ExtractorInput) Assertions.m73586e(this.f78270i), new PositionHolder()) == -1) {
                    break;
                }
            }
            this.f78271j = false;
        } finally {
            if (((RtpDataChannel) Assertions.m73586e(this.f78268g)).mo71823f()) {
                DataSourceUtil.m73287a(this.f78268g);
                this.f78268g = null;
            }
        }
    }
}
