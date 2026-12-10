package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class RtspMediaPeriod implements MediaPeriod {

    /* JADX INFO: renamed from: b */
    private final Allocator f78356b;

    /* JADX INFO: renamed from: c */
    private final Handler f78357c = Util.m74062w();

    /* JADX INFO: renamed from: d */
    private final InternalListener f78358d;

    /* JADX INFO: renamed from: f */
    private final RtspClient f78359f;

    /* JADX INFO: renamed from: g */
    private final List f78360g;

    /* JADX INFO: renamed from: h */
    private final List f78361h;

    /* JADX INFO: renamed from: i */
    private final Listener f78362i;

    /* JADX INFO: renamed from: j */
    private final RtpDataChannel.Factory f78363j;

    /* JADX INFO: renamed from: k */
    private MediaPeriod.Callback f78364k;

    /* JADX INFO: renamed from: l */
    private ImmutableList f78365l;

    /* JADX INFO: renamed from: m */
    private IOException f78366m;

    /* JADX INFO: renamed from: n */
    private RtspMediaSource.RtspPlaybackException f78367n;

    /* JADX INFO: renamed from: o */
    private long f78368o;

    /* JADX INFO: renamed from: p */
    private long f78369p;

    /* JADX INFO: renamed from: q */
    private long f78370q;

    /* JADX INFO: renamed from: r */
    private boolean f78371r;

    /* JADX INFO: renamed from: s */
    private boolean f78372s;

    /* JADX INFO: renamed from: t */
    private boolean f78373t;

    /* JADX INFO: renamed from: u */
    private boolean f78374u;

    /* JADX INFO: renamed from: v */
    private boolean f78375v;

    /* JADX INFO: renamed from: w */
    private int f78376w;

    /* JADX INFO: renamed from: x */
    private boolean f78377x;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    final class InternalListener implements ExtractorOutput, Loader.Callback<RtpDataLoadable>, SampleQueue.UpstreamFormatChangedListener, RtspClient.SessionInfoListener, RtspClient.PlaybackEventListener {
        private InternalListener() {
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
        /* JADX INFO: renamed from: a */
        public void mo70905a(Format format) {
            Handler handler = RtspMediaPeriod.this.f78357c;
            final RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.f
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMediaPeriod.m71987t(rtspMediaPeriod);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.SessionInfoListener
        /* JADX INFO: renamed from: b */
        public void mo71945b(String str, Throwable th) {
            RtspMediaPeriod.this.f78366m = th == null ? new IOException(str) : new IOException(str, th);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        /* JADX INFO: renamed from: c */
        public void mo71942c() {
            long jM74032h1;
            if (RtspMediaPeriod.this.f78369p != C16907C.TIME_UNSET) {
                jM74032h1 = Util.m74032h1(RtspMediaPeriod.this.f78369p);
            } else {
                jM74032h1 = RtspMediaPeriod.this.f78370q != C16907C.TIME_UNSET ? Util.m74032h1(RtspMediaPeriod.this.f78370q) : 0L;
            }
            RtspMediaPeriod.this.f78359f.m71912G0(jM74032h1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        /* JADX INFO: renamed from: d */
        public void mo71943d(long j3, ImmutableList immutableList) {
            ArrayList arrayList = new ArrayList(immutableList.size());
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                arrayList.add((String) Assertions.m73586e(((RtspTrackTiming) immutableList.get(i3)).f78462c.getPath()));
            }
            for (int i4 = 0; i4 < RtspMediaPeriod.this.f78361h.size(); i4++) {
                if (!arrayList.contains(((RtpLoadInfo) RtspMediaPeriod.this.f78361h.get(i4)).m72010c().getPath())) {
                    RtspMediaPeriod.this.f78362i.mo72005a();
                    if (RtspMediaPeriod.this.m71964I()) {
                        RtspMediaPeriod.this.f78372s = true;
                        RtspMediaPeriod.this.f78369p = C16907C.TIME_UNSET;
                        RtspMediaPeriod.this.f78368o = C16907C.TIME_UNSET;
                        RtspMediaPeriod.this.f78370q = C16907C.TIME_UNSET;
                    }
                }
            }
            for (int i5 = 0; i5 < immutableList.size(); i5++) {
                RtspTrackTiming rtspTrackTiming = (RtspTrackTiming) immutableList.get(i5);
                RtpDataLoadable rtpDataLoadableM71963G = RtspMediaPeriod.this.m71963G(rtspTrackTiming.f78462c);
                if (rtpDataLoadableM71963G != null) {
                    rtpDataLoadableM71963G.m71832f(rtspTrackTiming.f78460a);
                    rtpDataLoadableM71963G.m71831e(rtspTrackTiming.f78461b);
                    if (RtspMediaPeriod.this.m71964I() && RtspMediaPeriod.this.f78369p == RtspMediaPeriod.this.f78368o) {
                        rtpDataLoadableM71963G.m71830d(j3, rtspTrackTiming.f78460a);
                    }
                }
            }
            if (!RtspMediaPeriod.this.m71964I()) {
                if (RtspMediaPeriod.this.f78370q == C16907C.TIME_UNSET || !RtspMediaPeriod.this.f78377x) {
                    return;
                }
                RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
                rtspMediaPeriod.seekToUs(rtspMediaPeriod.f78370q);
                RtspMediaPeriod.this.f78370q = C16907C.TIME_UNSET;
                return;
            }
            if (RtspMediaPeriod.this.f78369p == RtspMediaPeriod.this.f78368o) {
                RtspMediaPeriod.this.f78369p = C16907C.TIME_UNSET;
                RtspMediaPeriod.this.f78368o = C16907C.TIME_UNSET;
            } else {
                RtspMediaPeriod.this.f78369p = C16907C.TIME_UNSET;
                RtspMediaPeriod rtspMediaPeriod2 = RtspMediaPeriod.this;
                rtspMediaPeriod2.seekToUs(rtspMediaPeriod2.f78368o);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* JADX INFO: renamed from: e */
        public void mo69328e(SeekMap seekMap) {
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public void endTracks() {
            Handler handler = RtspMediaPeriod.this.f78357c;
            final RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.e
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMediaPeriod.m71987t(rtspMediaPeriod);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        /* JADX INFO: renamed from: f */
        public void mo71944f(RtspMediaSource.RtspPlaybackException rtspPlaybackException) {
            if (!(rtspPlaybackException instanceof RtspMediaSource.RtspUdpUnsupportedTransportException) || RtspMediaPeriod.this.f78377x) {
                RtspMediaPeriod.this.f78367n = rtspPlaybackException;
            } else {
                RtspMediaPeriod.this.m71967N();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.SessionInfoListener
        /* JADX INFO: renamed from: g */
        public void mo71946g(RtspSessionTiming rtspSessionTiming, ImmutableList immutableList) {
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                RtspMediaTrack rtspMediaTrack = (RtspMediaTrack) immutableList.get(i3);
                RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
                RtspLoaderWrapper rtspLoaderWrapper = rtspMediaPeriod.new RtspLoaderWrapper(rtspMediaTrack, i3, rtspMediaPeriod.f78363j);
                RtspMediaPeriod.this.f78360g.add(rtspLoaderWrapper);
                rtspLoaderWrapper.m72023k();
            }
            RtspMediaPeriod.this.f78362i.mo72006b(rtspSessionTiming);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo70894F(RtpDataLoadable rtpDataLoadable, long j3, long j4, boolean z2) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo70895I(RtpDataLoadable rtpDataLoadable, long j3, long j4) {
            if (RtspMediaPeriod.this.getBufferedPositionUs() == 0) {
                if (RtspMediaPeriod.this.f78377x) {
                    return;
                }
                RtspMediaPeriod.this.m71967N();
                return;
            }
            for (int i3 = 0; i3 < RtspMediaPeriod.this.f78360g.size(); i3++) {
                RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) RtspMediaPeriod.this.f78360g.get(i3);
                if (rtspLoaderWrapper.f78383a.f78380b == rtpDataLoadable) {
                    rtspLoaderWrapper.m72015c();
                    break;
                }
            }
            RtspMediaPeriod.this.f78359f.m71910D0();
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction mo70901P(RtpDataLoadable rtpDataLoadable, long j3, long j4, IOException iOException, int i3) {
            if (!RtspMediaPeriod.this.f78374u) {
                RtspMediaPeriod.this.f78366m = iOException;
            } else if (!(iOException.getCause() instanceof BindException)) {
                RtspMediaPeriod.this.f78367n = new RtspMediaSource.RtspPlaybackException(rtpDataLoadable.f78263b.f78409b.toString(), iOException);
            } else if (RtspMediaPeriod.m71972c(RtspMediaPeriod.this) < 3) {
                return Loader.f80148d;
            }
            return Loader.f80150f;
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        public TrackOutput track(int i3, int i4) {
            return ((RtspLoaderWrapper) Assertions.m73586e((RtspLoaderWrapper) RtspMediaPeriod.this.f78360g.get(i3))).f78385c;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    interface Listener {
        /* JADX INFO: renamed from: a */
        void mo72005a();

        /* JADX INFO: renamed from: b */
        void mo72006b(RtspSessionTiming rtspSessionTiming);
    }

    /* JADX INFO: loaded from: classes.dex */
    final class RtpLoadInfo {

        /* JADX INFO: renamed from: a */
        public final RtspMediaTrack f78379a;

        /* JADX INFO: renamed from: b */
        private final RtpDataLoadable f78380b;

        /* JADX INFO: renamed from: c */
        private String f78381c;

        public RtpLoadInfo(RtspMediaTrack rtspMediaTrack, int i3, RtpDataChannel.Factory factory) {
            this.f78379a = rtspMediaTrack;
            this.f78380b = new RtpDataLoadable(i3, rtspMediaTrack, new RtpDataLoadable.EventListener() { // from class: com.google.android.exoplayer2.source.rtsp.g
                @Override // com.google.android.exoplayer2.source.rtsp.RtpDataLoadable.EventListener
                /* JADX INFO: renamed from: a */
                public final void mo71833a(String str, RtpDataChannel rtpDataChannel) {
                    this.f78505a.m72009f(str, rtpDataChannel);
                }
            }, RtspMediaPeriod.this.f78358d, factory);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void m72009f(String str, RtpDataChannel rtpDataChannel) {
            this.f78381c = str;
            RtspMessageChannel.InterleavedBinaryDataListener interleavedBinaryDataListenerMo71824h = rtpDataChannel.mo71824h();
            if (interleavedBinaryDataListenerMo71824h != null) {
                RtspMediaPeriod.this.f78359f.m71914s0(rtpDataChannel.mo71821c(), interleavedBinaryDataListenerMo71824h);
                RtspMediaPeriod.this.f78377x = true;
            }
            RtspMediaPeriod.this.m71966K();
        }

        /* JADX INFO: renamed from: c */
        public Uri m72010c() {
            return this.f78380b.f78263b.f78409b;
        }

        /* JADX INFO: renamed from: d */
        public String m72011d() {
            Assertions.m73590i(this.f78381c);
            return this.f78381c;
        }

        /* JADX INFO: renamed from: e */
        public boolean m72012e() {
            return this.f78381c != null;
        }
    }

    private final class RtspLoaderWrapper {

        /* JADX INFO: renamed from: a */
        public final RtpLoadInfo f78383a;

        /* JADX INFO: renamed from: b */
        private final Loader f78384b;

        /* JADX INFO: renamed from: c */
        private final SampleQueue f78385c;

        /* JADX INFO: renamed from: d */
        private boolean f78386d;

        /* JADX INFO: renamed from: e */
        private boolean f78387e;

        public RtspLoaderWrapper(RtspMediaTrack rtspMediaTrack, int i3, RtpDataChannel.Factory factory) {
            this.f78383a = RtspMediaPeriod.this.new RtpLoadInfo(rtspMediaTrack, i3, factory);
            this.f78384b = new Loader("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper " + i3);
            SampleQueue sampleQueueM70959l = SampleQueue.m70959l(RtspMediaPeriod.this.f78356b);
            this.f78385c = sampleQueueM70959l;
            sampleQueueM70959l.m70984d0(RtspMediaPeriod.this.f78358d);
        }

        /* JADX INFO: renamed from: c */
        public void m72015c() {
            if (this.f78386d) {
                return;
            }
            this.f78383a.f78380b.cancelLoad();
            this.f78386d = true;
            RtspMediaPeriod.this.m71970R();
        }

        /* JADX INFO: renamed from: d */
        public long m72016d() {
            return this.f78385c.m70996z();
        }

        /* JADX INFO: renamed from: e */
        public boolean m72017e() {
            return this.f78385c.m70972K(this.f78386d);
        }

        /* JADX INFO: renamed from: f */
        public int m72018f(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            return this.f78385c.m70976S(formatHolder, decoderInputBuffer, i3, this.f78386d);
        }

        /* JADX INFO: renamed from: g */
        public void m72019g() {
            if (this.f78387e) {
                return;
            }
            this.f78384b.m73368k();
            this.f78385c.m70977T();
            this.f78387e = true;
        }

        /* JADX INFO: renamed from: h */
        public void m72020h() {
            Assertions.m73588g(this.f78386d);
            this.f78386d = false;
            RtspMediaPeriod.this.m71970R();
            m72023k();
        }

        /* JADX INFO: renamed from: i */
        public void m72021i(long j3) {
            if (this.f78386d) {
                return;
            }
            this.f78383a.f78380b.m71829c();
            this.f78385c.m70978V();
            this.f78385c.m70983b0(j3);
        }

        /* JADX INFO: renamed from: j */
        public int m72022j(long j3) {
            int iM70967E = this.f78385c.m70967E(j3, this.f78386d);
            this.f78385c.m70985e0(iM70967E);
            return iM70967E;
        }

        /* JADX INFO: renamed from: k */
        public void m72023k() {
            this.f78384b.m73370m(this.f78383a.f78380b, RtspMediaPeriod.this.f78358d, 0);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: b */
        private final int f78389b;

        public SampleStreamImpl(int i3) {
            this.f78389b = i3;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* JADX INFO: renamed from: a */
        public int mo70681a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i3) {
            return RtspMediaPeriod.this.m71995L(this.f78389b, formatHolder, decoderInputBuffer, i3);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public boolean isReady() {
            return RtspMediaPeriod.this.m71994H(this.f78389b);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public void maybeThrowError() throws RtspMediaSource.RtspPlaybackException {
            if (RtspMediaPeriod.this.f78367n != null) {
                throw RtspMediaPeriod.this.f78367n;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        public int skipData(long j3) {
            return RtspMediaPeriod.this.m71997P(this.f78389b, j3);
        }
    }

    public RtspMediaPeriod(Allocator allocator, RtpDataChannel.Factory factory, Uri uri, Listener listener, String str, SocketFactory socketFactory, boolean z2) {
        this.f78356b = allocator;
        this.f78363j = factory;
        this.f78362i = listener;
        InternalListener internalListener = new InternalListener();
        this.f78358d = internalListener;
        this.f78359f = new RtspClient(internalListener, internalListener, str, uri, socketFactory, z2);
        this.f78360g = new ArrayList();
        this.f78361h = new ArrayList();
        this.f78369p = C16907C.TIME_UNSET;
        this.f78368o = C16907C.TIME_UNSET;
        this.f78370q = C16907C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    private static ImmutableList m71962F(ImmutableList immutableList) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i3 = 0; i3 < immutableList.size(); i3++) {
            builder.mo80186a(new TrackGroup(Integer.toString(i3), (Format) Assertions.m73586e(((RtspLoaderWrapper) immutableList.get(i3)).f78385c.m70968F())));
        }
        return builder.m80218m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public RtpDataLoadable m71963G(Uri uri) {
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            if (!((RtspLoaderWrapper) this.f78360g.get(i3)).f78386d) {
                RtpLoadInfo rtpLoadInfo = ((RtspLoaderWrapper) this.f78360g.get(i3)).f78383a;
                if (rtpLoadInfo.m72010c().equals(uri)) {
                    return rtpLoadInfo.f78380b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public boolean m71964I() {
        return this.f78369p != C16907C.TIME_UNSET;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m71965J() {
        if (this.f78373t || this.f78374u) {
            return;
        }
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            if (((RtspLoaderWrapper) this.f78360g.get(i3)).f78385c.m70968F() == null) {
                return;
            }
        }
        this.f78374u = true;
        this.f78365l = m71962F(ImmutableList.m80205u(this.f78360g));
        ((MediaPeriod.Callback) Assertions.m73586e(this.f78364k)).mo67545g(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public void m71966K() {
        boolean zM72012e = true;
        for (int i3 = 0; i3 < this.f78361h.size(); i3++) {
            zM72012e &= ((RtpLoadInfo) this.f78361h.get(i3)).m72012e();
        }
        if (zM72012e && this.f78375v) {
            this.f78359f.m71909B0(this.f78361h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public void m71967N() {
        this.f78377x = true;
        this.f78359f.m71915w0();
        RtpDataChannel.Factory factoryMo71825a = this.f78363j.mo71825a();
        if (factoryMo71825a == null) {
            this.f78367n = new RtspMediaSource.RtspPlaybackException("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = new ArrayList(this.f78360g.size());
        ArrayList arrayList2 = new ArrayList(this.f78361h.size());
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) this.f78360g.get(i3);
            if (rtspLoaderWrapper.f78386d) {
                arrayList.add(rtspLoaderWrapper);
            } else {
                RtspLoaderWrapper rtspLoaderWrapper2 = new RtspLoaderWrapper(rtspLoaderWrapper.f78383a.f78379a, i3, factoryMo71825a);
                arrayList.add(rtspLoaderWrapper2);
                rtspLoaderWrapper2.m72023k();
                if (this.f78361h.contains(rtspLoaderWrapper.f78383a)) {
                    arrayList2.add(rtspLoaderWrapper2.f78383a);
                }
            }
        }
        ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f78360g);
        this.f78360g.clear();
        this.f78360g.addAll(arrayList);
        this.f78361h.clear();
        this.f78361h.addAll(arrayList2);
        for (int i4 = 0; i4 < immutableListM80205u.size(); i4++) {
            ((RtspLoaderWrapper) immutableListM80205u.get(i4)).m72015c();
        }
    }

    /* JADX INFO: renamed from: O */
    private boolean m71968O(long j3) {
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            if (!((RtspLoaderWrapper) this.f78360g.get(i3)).f78385c.m70981Z(j3, false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    private boolean m71969Q() {
        return this.f78372s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m71970R() {
        this.f78371r = true;
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            this.f78371r &= ((RtspLoaderWrapper) this.f78360g.get(i3)).f78386d;
        }
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m71972c(RtspMediaPeriod rtspMediaPeriod) {
        int i3 = rtspMediaPeriod.f78376w;
        rtspMediaPeriod.f78376w = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m71987t(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod.m71965J();
    }

    /* JADX INFO: renamed from: H */
    boolean m71994H(int i3) {
        return !m71969Q() && ((RtspLoaderWrapper) this.f78360g.get(i3)).m72017e();
    }

    /* JADX INFO: renamed from: L */
    int m71995L(int i3, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i4) {
        if (m71969Q()) {
            return -3;
        }
        return ((RtspLoaderWrapper) this.f78360g.get(i3)).m72018f(formatHolder, decoderInputBuffer, i4);
    }

    /* JADX INFO: renamed from: M */
    public void m71996M() {
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            ((RtspLoaderWrapper) this.f78360g.get(i3)).m72019g();
        }
        Util.m74044n(this.f78359f);
        this.f78373t = true;
    }

    /* JADX INFO: renamed from: P */
    int m71997P(int i3, long j3) {
        if (m71969Q()) {
            return -3;
        }
        return ((RtspLoaderWrapper) this.f78360g.get(i3)).m72022j(j3);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: b */
    public long mo70674b(long j3, SeekParameters seekParameters) {
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long j3) {
        return isLoading();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: d */
    public long mo70675d(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j3) {
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            if (sampleStreamArr[i3] != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                sampleStreamArr[i3] = null;
            }
        }
        this.f78361h.clear();
        for (int i4 = 0; i4 < exoTrackSelectionArr.length; i4++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i4];
            if (exoTrackSelection != null) {
                TrackGroup trackGroup = exoTrackSelection.getTrackGroup();
                int iIndexOf = ((ImmutableList) Assertions.m73586e(this.f78365l)).indexOf(trackGroup);
                this.f78361h.add(((RtspLoaderWrapper) Assertions.m73586e((RtspLoaderWrapper) this.f78360g.get(iIndexOf))).f78383a);
                if (this.f78365l.contains(trackGroup) && sampleStreamArr[i4] == null) {
                    sampleStreamArr[i4] = new SampleStreamImpl(iIndexOf);
                    zArr2[i4] = true;
                }
            }
        }
        for (int i5 = 0; i5 < this.f78360g.size(); i5++) {
            RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) this.f78360g.get(i5);
            if (!this.f78361h.contains(rtspLoaderWrapper.f78383a)) {
                rtspLoaderWrapper.m72015c();
            }
        }
        this.f78375v = true;
        if (j3 != 0) {
            this.f78368o = j3;
            this.f78369p = j3;
            this.f78370q = j3;
        }
        m71966K();
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long j3, boolean z2) {
        if (m71964I()) {
            return;
        }
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) this.f78360g.get(i3);
            if (!rtspLoaderWrapper.f78386d) {
                rtspLoaderWrapper.f78385c.m70989q(j3, z2, true);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* JADX INFO: renamed from: f */
    public void mo70676f(MediaPeriod.Callback callback, long j3) {
        this.f78364k = callback;
        try {
            this.f78359f.m71911F0();
        } catch (IOException e3) {
            this.f78366m = e3;
            Util.m74044n(this.f78359f);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        if (this.f78371r || this.f78360g.isEmpty()) {
            return Long.MIN_VALUE;
        }
        long j3 = this.f78368o;
        if (j3 != C16907C.TIME_UNSET) {
            return j3;
        }
        boolean z2 = true;
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
            RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) this.f78360g.get(i3);
            if (!rtspLoaderWrapper.f78386d) {
                jMin = Math.min(jMin, rtspLoaderWrapper.m72016d());
                z2 = false;
            }
        }
        if (z2 || jMin == Long.MIN_VALUE) {
            return 0L;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        Assertions.m73588g(this.f78374u);
        return new TrackGroupArray((TrackGroup[]) ((ImmutableList) Assertions.m73586e(this.f78365l)).toArray(new TrackGroup[0]));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return !this.f78371r;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        IOException iOException = this.f78366m;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        if (!this.f78372s) {
            return C16907C.TIME_UNSET;
        }
        this.f78372s = false;
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long j3) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long j3) {
        if (getBufferedPositionUs() == 0 && !this.f78377x) {
            this.f78370q = j3;
            return j3;
        }
        discardBuffer(j3, false);
        this.f78368o = j3;
        if (m71964I()) {
            int iM71913l0 = this.f78359f.m71913l0();
            if (iM71913l0 == 1) {
                return j3;
            }
            if (iM71913l0 != 2) {
                throw new IllegalStateException();
            }
            this.f78369p = j3;
            this.f78359f.m71916y0(j3);
            return j3;
        }
        if (m71968O(j3)) {
            return j3;
        }
        this.f78369p = j3;
        if (this.f78371r) {
            for (int i3 = 0; i3 < this.f78360g.size(); i3++) {
                ((RtspLoaderWrapper) this.f78360g.get(i3)).m72020h();
            }
            if (this.f78377x) {
                this.f78359f.m71912G0(Util.m74032h1(j3));
            } else {
                this.f78359f.m71916y0(j3);
            }
        } else {
            this.f78359f.m71916y0(j3);
        }
        for (int i4 = 0; i4 < this.f78360g.size(); i4++) {
            ((RtspLoaderWrapper) this.f78360g.get(i4)).m72021i(j3);
        }
        return j3;
    }
}
