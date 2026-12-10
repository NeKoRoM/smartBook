package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC9871f;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class PlayerEmsgHandler implements Handler.Callback {

    /* JADX INFO: renamed from: b */
    private final Allocator f77642b;

    /* JADX INFO: renamed from: c */
    private final PlayerEmsgCallback f77643c;

    /* JADX INFO: renamed from: h */
    private DashManifest f77647h;

    /* JADX INFO: renamed from: i */
    private long f77648i;

    /* JADX INFO: renamed from: j */
    private boolean f77649j;

    /* JADX INFO: renamed from: k */
    private boolean f77650k;

    /* JADX INFO: renamed from: l */
    private boolean f77651l;

    /* JADX INFO: renamed from: g */
    private final TreeMap f77646g = new TreeMap();

    /* JADX INFO: renamed from: f */
    private final Handler f77645f = Util.m74064x(this);

    /* JADX INFO: renamed from: d */
    private final EventMessageDecoder f77644d = new EventMessageDecoder();

    /* JADX INFO: loaded from: classes12.dex */
    private static final class ManifestExpiryEventInfo {

        /* JADX INFO: renamed from: a */
        public final long f77652a;

        /* JADX INFO: renamed from: b */
        public final long f77653b;

        public ManifestExpiryEventInfo(long j3, long j4) {
            this.f77652a = j3;
            this.f77653b = j4;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface PlayerEmsgCallback {
        /* JADX INFO: renamed from: a */
        void mo71308a(long j3);

        /* JADX INFO: renamed from: b */
        void mo71309b();
    }

    /* JADX INFO: loaded from: classes12.dex */
    public final class PlayerTrackEmsgHandler implements TrackOutput {

        /* JADX INFO: renamed from: a */
        private final SampleQueue f77654a;

        /* JADX INFO: renamed from: b */
        private final FormatHolder f77655b = new FormatHolder();

        /* JADX INFO: renamed from: c */
        private final MetadataInputBuffer f77656c = new MetadataInputBuffer();

        /* JADX INFO: renamed from: d */
        private long f77657d = C16907C.TIME_UNSET;

        PlayerTrackEmsgHandler(Allocator allocator) {
            this.f77654a = SampleQueue.m70959l(allocator);
        }

        /* JADX INFO: renamed from: g */
        private MetadataInputBuffer m71380g() {
            this.f77656c.mo69043b();
            if (this.f77654a.m70976S(this.f77655b, this.f77656c, 0, false) != -4) {
                return null;
            }
            this.f77656c.m69063p();
            return this.f77656c;
        }

        /* JADX INFO: renamed from: k */
        private void m71381k(long j3, long j4) {
            PlayerEmsgHandler.this.f77645f.sendMessage(PlayerEmsgHandler.this.f77645f.obtainMessage(1, new ManifestExpiryEventInfo(j3, j4)));
        }

        /* JADX INFO: renamed from: l */
        private void m71382l() {
            while (this.f77654a.m70972K(false)) {
                MetadataInputBuffer metadataInputBufferM71380g = m71380g();
                if (metadataInputBufferM71380g != null) {
                    long j3 = metadataInputBufferM71380g.f75034h;
                    Metadata metadataMo70275a = PlayerEmsgHandler.this.f77644d.mo70275a(metadataInputBufferM71380g);
                    if (metadataMo70275a != null) {
                        EventMessage eventMessage = (EventMessage) metadataMo70275a.m70271d(0);
                        if (PlayerEmsgHandler.m71370h(eventMessage.f76562b, eventMessage.f76563c)) {
                            m71383m(j3, eventMessage);
                        }
                    }
                }
            }
            this.f77654a.m70991s();
        }

        /* JADX INFO: renamed from: m */
        private void m71383m(long j3, EventMessage eventMessage) {
            long jM71368f = PlayerEmsgHandler.m71368f(eventMessage);
            if (jM71368f == C16907C.TIME_UNSET) {
                return;
            }
            m71381k(j3, jM71368f);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: a */
        public int mo69329a(DataReader dataReader, int i3, boolean z2, int i4) {
            return this.f77654a.mo69330b(dataReader, i3, z2);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: b */
        public /* synthetic */ int mo69330b(DataReader dataReader, int i3, boolean z2) {
            return AbstractC9871f.m69459a(this, dataReader, i3, z2);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo69331c(ParsableByteArray parsableByteArray, int i3) {
            AbstractC9871f.m69460b(this, parsableByteArray, i3);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: d */
        public void mo69332d(Format format) {
            this.f77654a.mo69332d(format);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: e */
        public void mo69333e(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
            this.f77654a.mo69333e(j3, i3, i4, i5, cryptoData);
            m71382l();
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* JADX INFO: renamed from: f */
        public void mo69334f(ParsableByteArray parsableByteArray, int i3, int i4) {
            this.f77654a.mo69331c(parsableByteArray, i3);
        }

        /* JADX INFO: renamed from: h */
        public boolean m71384h(long j3) {
            return PlayerEmsgHandler.this.m71374j(j3);
        }

        /* JADX INFO: renamed from: i */
        public void m71385i(Chunk chunk) {
            long j3 = this.f77657d;
            if (j3 == C16907C.TIME_UNSET || chunk.f77446h > j3) {
                this.f77657d = chunk.f77446h;
            }
            PlayerEmsgHandler.this.m71376m(chunk);
        }

        /* JADX INFO: renamed from: j */
        public boolean m71386j(Chunk chunk) {
            long j3 = this.f77657d;
            return PlayerEmsgHandler.this.m71377n(j3 != C16907C.TIME_UNSET && j3 < chunk.f77445g);
        }

        /* JADX INFO: renamed from: n */
        public void m71387n() {
            this.f77654a.m70977T();
        }
    }

    public PlayerEmsgHandler(DashManifest dashManifest, PlayerEmsgCallback playerEmsgCallback, Allocator allocator) {
        this.f77647h = dashManifest;
        this.f77643c = playerEmsgCallback;
        this.f77642b = allocator;
    }

    /* JADX INFO: renamed from: e */
    private Map.Entry m71367e(long j3) {
        return this.f77646g.ceilingEntry(Long.valueOf(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static long m71368f(EventMessage eventMessage) {
        try {
            return Util.m73974I0(Util.m73965E(eventMessage.f76566g));
        } catch (ParserException unused) {
            return C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m71369g(long j3, long j4) {
        Long l2 = (Long) this.f77646g.get(Long.valueOf(j4));
        if (l2 == null) {
            this.f77646g.put(Long.valueOf(j4), Long.valueOf(j3));
        } else if (l2.longValue() > j3) {
            this.f77646g.put(Long.valueOf(j4), Long.valueOf(j3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static boolean m71370h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* JADX INFO: renamed from: i */
    private void m71371i() {
        if (this.f77649j) {
            this.f77650k = true;
            this.f77649j = false;
            this.f77643c.mo71309b();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m71372l() {
        this.f77643c.mo71308a(this.f77648i);
    }

    /* JADX INFO: renamed from: p */
    private void m71373p() {
        Iterator it = this.f77646g.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < this.f77647h.f77684h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f77651l) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        ManifestExpiryEventInfo manifestExpiryEventInfo = (ManifestExpiryEventInfo) message.obj;
        m71369g(manifestExpiryEventInfo.f77652a, manifestExpiryEventInfo.f77653b);
        return true;
    }

    /* JADX INFO: renamed from: j */
    boolean m71374j(long j3) {
        DashManifest dashManifest = this.f77647h;
        boolean z2 = false;
        if (!dashManifest.f77680d) {
            return false;
        }
        if (this.f77650k) {
            return true;
        }
        Map.Entry entryM71367e = m71367e(dashManifest.f77684h);
        if (entryM71367e != null && ((Long) entryM71367e.getValue()).longValue() < j3) {
            this.f77648i = ((Long) entryM71367e.getKey()).longValue();
            m71372l();
            z2 = true;
        }
        if (z2) {
            m71371i();
        }
        return z2;
    }

    /* JADX INFO: renamed from: k */
    public PlayerTrackEmsgHandler m71375k() {
        return new PlayerTrackEmsgHandler(this.f77642b);
    }

    /* JADX INFO: renamed from: m */
    void m71376m(Chunk chunk) {
        this.f77649j = true;
    }

    /* JADX INFO: renamed from: n */
    boolean m71377n(boolean z2) {
        if (!this.f77647h.f77680d) {
            return false;
        }
        if (this.f77650k) {
            return true;
        }
        if (!z2) {
            return false;
        }
        m71371i();
        return true;
    }

    /* JADX INFO: renamed from: o */
    public void m71378o() {
        this.f77651l = true;
        this.f77645f.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: q */
    public void m71379q(DashManifest dashManifest) {
        this.f77650k = false;
        this.f77648i = C16907C.TIME_UNSET;
        this.f77647h = dashManifest;
        m71373p();
    }
}
