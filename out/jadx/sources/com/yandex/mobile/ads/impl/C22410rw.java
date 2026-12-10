package com.yandex.mobile.ads.impl;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.AbstractC2740n0;
import androidx.media3.exoplayer.audio.AbstractC2759x;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import com.google.android.gms.games.GamesStatusCodes;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw */
/* JADX INFO: loaded from: classes8.dex */
public final class C22410rw implements InterfaceC22887zf {

    /* JADX INFO: renamed from: A */
    private int f158018A;

    /* JADX INFO: renamed from: B */
    private long f158019B;

    /* JADX INFO: renamed from: C */
    private long f158020C;

    /* JADX INFO: renamed from: D */
    private long f158021D;

    /* JADX INFO: renamed from: E */
    private long f158022E;

    /* JADX INFO: renamed from: F */
    private int f158023F;

    /* JADX INFO: renamed from: G */
    private boolean f158024G;

    /* JADX INFO: renamed from: H */
    private boolean f158025H;

    /* JADX INFO: renamed from: I */
    private long f158026I;

    /* JADX INFO: renamed from: J */
    private float f158027J;

    /* JADX INFO: renamed from: K */
    private InterfaceC22755xf[] f158028K;

    /* JADX INFO: renamed from: L */
    private ByteBuffer[] f158029L;

    /* JADX INFO: renamed from: M */
    @Nullable
    private ByteBuffer f158030M;

    /* JADX INFO: renamed from: N */
    private int f158031N;

    /* JADX INFO: renamed from: O */
    @Nullable
    private ByteBuffer f158032O;

    /* JADX INFO: renamed from: P */
    private byte[] f158033P;

    /* JADX INFO: renamed from: Q */
    private int f158034Q;

    /* JADX INFO: renamed from: R */
    private int f158035R;

    /* JADX INFO: renamed from: S */
    private boolean f158036S;

    /* JADX INFO: renamed from: T */
    private boolean f158037T;

    /* JADX INFO: renamed from: U */
    private boolean f158038U;

    /* JADX INFO: renamed from: V */
    private boolean f158039V;

    /* JADX INFO: renamed from: W */
    private int f158040W;

    /* JADX INFO: renamed from: X */
    private C22068mg f158041X;

    /* JADX INFO: renamed from: Y */
    private boolean f158042Y;

    /* JADX INFO: renamed from: Z */
    private long f158043Z;

    /* JADX INFO: renamed from: a */
    private final C22557uf f158044a;

    /* JADX INFO: renamed from: a0 */
    private boolean f158045a0;

    /* JADX INFO: renamed from: b */
    private final c f158046b;

    /* JADX INFO: renamed from: b0 */
    private boolean f158047b0;

    /* JADX INFO: renamed from: c */
    private final boolean f158048c;

    /* JADX INFO: renamed from: d */
    private final C21416cm f158049d;

    /* JADX INFO: renamed from: e */
    private final yz1 f158050e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC22755xf[] f158051f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC22755xf[] f158052g;

    /* JADX INFO: renamed from: h */
    private final C22850yo f158053h;

    /* JADX INFO: renamed from: i */
    private final C21407cg f158054i;

    /* JADX INFO: renamed from: j */
    private final ArrayDeque<i> f158055j;

    /* JADX INFO: renamed from: k */
    private final boolean f158056k;

    /* JADX INFO: renamed from: l */
    private final int f158057l;

    /* JADX INFO: renamed from: m */
    private l f158058m;

    /* JADX INFO: renamed from: n */
    private final j<InterfaceC22887zf.b> f158059n;

    /* JADX INFO: renamed from: o */
    private final j<InterfaceC22887zf.e> f158060o;

    /* JADX INFO: renamed from: p */
    private final C22467sw f158061p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private lc1 f158062q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private InterfaceC22887zf.c f158063r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private f f158064s;

    /* JADX INFO: renamed from: t */
    private f f158065t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private AudioTrack f158066u;

    /* JADX INFO: renamed from: v */
    private C22443sf f158067v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private i f158068w;

    /* JADX INFO: renamed from: x */
    private i f158069x;

    /* JADX INFO: renamed from: y */
    private ac1 f158070y;

    /* JADX INFO: renamed from: z */
    @Nullable
    private ByteBuffer f158071z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$a */
    /* JADX INFO: loaded from: classes12.dex */
    final class a extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AudioTrack f158072b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AudioTrack audioTrack) {
            super("ExoPlayer:AudioTrackReleaseThread");
            this.f158072b = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                this.f158072b.flush();
                this.f158072b.release();
            } finally {
                C22410rw.this.f158053h.m143287e();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$b */
    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static final class b {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m140552a(AudioTrack audioTrack, lc1 lc1Var) {
            LogSessionId logSessionIdM138513a = lc1Var.m138513a();
            if (logSessionIdM138513a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM138513a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$c */
    /* JADX INFO: loaded from: classes11.dex */
    public interface c {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$d */
    /* JADX INFO: loaded from: classes11.dex */
    interface d {

        /* JADX INFO: renamed from: a */
        public static final C22467sw f158074a = new C22467sw(new C22467sw.a());
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$e */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class e {

        /* JADX INFO: renamed from: b */
        @Nullable
        private g f158076b;

        /* JADX INFO: renamed from: c */
        private boolean f158077c;

        /* JADX INFO: renamed from: d */
        private boolean f158078d;

        /* JADX INFO: renamed from: a */
        private C22557uf f158075a = C22557uf.f159195d;

        /* JADX INFO: renamed from: e */
        private int f158079e = 0;

        /* JADX INFO: renamed from: f */
        C22467sw f158080f = d.f158074a;

        /* JADX INFO: renamed from: a */
        public final e m140558a(C22557uf c22557uf) {
            c22557uf.getClass();
            this.f158075a = c22557uf;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C22410rw m140559a() {
            if (this.f158076b == null) {
                this.f158076b = new g(new InterfaceC22755xf[0], new pr1(0), new ru1());
            }
            return new C22410rw(this);
        }

        /* JADX INFO: renamed from: b */
        public final e m140560b() {
            this.f158078d = false;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final e m140561c() {
            this.f158077c = false;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final e m140562d() {
            this.f158079e = 0;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$f */
    private static final class f {

        /* JADX INFO: renamed from: a */
        public final k80 f158081a;

        /* JADX INFO: renamed from: b */
        public final int f158082b;

        /* JADX INFO: renamed from: c */
        public final int f158083c;

        /* JADX INFO: renamed from: d */
        public final int f158084d;

        /* JADX INFO: renamed from: e */
        public final int f158085e;

        /* JADX INFO: renamed from: f */
        public final int f158086f;

        /* JADX INFO: renamed from: g */
        public final int f158087g;

        /* JADX INFO: renamed from: h */
        public final int f158088h;

        /* JADX INFO: renamed from: i */
        public final InterfaceC22755xf[] f158089i;

        public f(k80 k80Var, int i3, int i4, int i5, int i6, int i7, int i8, int i9, InterfaceC22755xf[] interfaceC22755xfArr) {
            this.f158081a = k80Var;
            this.f158082b = i3;
            this.f158083c = i4;
            this.f158084d = i5;
            this.f158085e = i6;
            this.f158086f = i7;
            this.f158087g = i8;
            this.f158088h = i9;
            this.f158089i = interfaceC22755xfArr;
        }

        /* JADX INFO: renamed from: b */
        private AudioTrack m140563b(boolean z2, C22443sf c22443sf, int i3) {
            int i4 = u12.f159069a;
            if (i4 >= 29) {
                return AbstractC2740n0.m34850a().setAudioAttributes(z2 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c22443sf.m140710a().f158340a).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.f158085e).setChannelMask(this.f158086f).setEncoding(this.f158087g).build()).setTransferMode(1).setBufferSizeInBytes(this.f158088h).setSessionId(i3).setOffloadedPlayback(this.f158083c == 1).build();
            }
            if (i4 < 21) {
                int iM141315c = u12.m141315c(c22443sf.f158336d);
                return i3 == 0 ? new AudioTrack(iM141315c, this.f158085e, this.f158086f, this.f158087g, this.f158088h, 1) : new AudioTrack(iM141315c, this.f158085e, this.f158086f, this.f158087g, this.f158088h, 1, i3);
            }
            return new AudioTrack(z2 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c22443sf.m140710a().f158340a, new AudioFormat.Builder().setSampleRate(this.f158085e).setChannelMask(this.f158086f).setEncoding(this.f158087g).build(), this.f158088h, 1, i3);
        }

        /* JADX INFO: renamed from: a */
        public final AudioTrack m140564a(boolean z2, C22443sf c22443sf, int i3) throws InterfaceC22887zf.b {
            try {
                AudioTrack audioTrackM140563b = m140563b(z2, c22443sf, i3);
                int state = audioTrackM140563b.getState();
                if (state == 1) {
                    return audioTrackM140563b;
                }
                try {
                    audioTrackM140563b.release();
                } catch (Exception unused) {
                }
                throw new InterfaceC22887zf.b(state, this.f158085e, this.f158086f, this.f158088h, this.f158081a, this.f158083c == 1, null);
            } catch (IllegalArgumentException | UnsupportedOperationException e3) {
                throw new InterfaceC22887zf.b(0, this.f158085e, this.f158086f, this.f158088h, this.f158081a, this.f158083c == 1, e3);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$g */
    /* JADX INFO: loaded from: classes4.dex */
    public static class g implements c {

        /* JADX INFO: renamed from: a */
        private final InterfaceC22755xf[] f158090a;

        /* JADX INFO: renamed from: b */
        private final pr1 f158091b;

        /* JADX INFO: renamed from: c */
        private final ru1 f158092c;

        public g(InterfaceC22755xf[] interfaceC22755xfArr, pr1 pr1Var, ru1 ru1Var) {
            InterfaceC22755xf[] interfaceC22755xfArr2 = new InterfaceC22755xf[interfaceC22755xfArr.length + 2];
            this.f158090a = interfaceC22755xfArr2;
            System.arraycopy(interfaceC22755xfArr, 0, interfaceC22755xfArr2, 0, interfaceC22755xfArr.length);
            this.f158091b = pr1Var;
            this.f158092c = ru1Var;
            interfaceC22755xfArr2[interfaceC22755xfArr.length] = pr1Var;
            interfaceC22755xfArr2[interfaceC22755xfArr.length + 1] = ru1Var;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC22755xf[] m140567a() {
            return this.f158090a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$h */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class h extends RuntimeException {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$i */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class i {

        /* JADX INFO: renamed from: a */
        public final ac1 f158093a;

        /* JADX INFO: renamed from: b */
        public final boolean f158094b;

        /* JADX INFO: renamed from: c */
        public final long f158095c;

        /* JADX INFO: renamed from: d */
        public final long f158096d;

        private i(ac1 ac1Var, boolean z2, long j3, long j4) {
            this.f158093a = ac1Var;
            this.f158094b = z2;
            this.f158095c = j3;
            this.f158096d = j4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$j */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class j<T extends Exception> {

        /* JADX INFO: renamed from: a */
        @Nullable
        private T f158097a;

        /* JADX INFO: renamed from: b */
        private long f158098b;
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$k */
    /* JADX INFO: loaded from: classes7.dex */
    private final class k implements C21407cg.a {
        private k() {
        }

        @Override // com.yandex.mobile.ads.impl.C21407cg.a
        /* JADX INFO: renamed from: a */
        public final void mo134914a(int i3, long j3) {
            if (C22410rw.this.f158063r != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C22410rw c22410rw = C22410rw.this;
                ((qq0.C22336a) c22410rw.f158063r).m140129a(i3, j3, jElapsedRealtime - c22410rw.f158043Z);
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21407cg.a
        /* JADX INFO: renamed from: a */
        public final void mo134915a(long j3) {
            InterfaceC22887zf.c cVar = C22410rw.this.f158063r;
            if (cVar != null) {
                ((qq0.C22336a) cVar).m140130a(j3);
            }
        }

        @Override // com.yandex.mobile.ads.impl.C21407cg.a
        /* JADX INFO: renamed from: a */
        public final void mo134916a(long j3, long j4, long j5, long j6) {
            StringBuilder sb = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(", ");
            sb.append(j5);
            sb.append(", ");
            sb.append(j6);
            sb.append(", ");
            C22410rw c22410rw = C22410rw.this;
            f fVar = c22410rw.f158065t;
            sb.append(fVar.f158083c == 0 ? c22410rw.f158019B / ((long) fVar.f158082b) : c22410rw.f158020C);
            sb.append(", ");
            sb.append(C22410rw.this.m140529j());
            oo0.m139506d("DefaultAudioSink", sb.toString());
        }

        @Override // com.yandex.mobile.ads.impl.C21407cg.a
        /* JADX INFO: renamed from: b */
        public final void mo134917b(long j3) {
            oo0.m139506d("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j3);
        }

        @Override // com.yandex.mobile.ads.impl.C21407cg.a
        /* JADX INFO: renamed from: b */
        public final void mo134918b(long j3, long j4, long j5, long j6) {
            StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(", ");
            sb.append(j5);
            sb.append(", ");
            sb.append(j6);
            sb.append(", ");
            C22410rw c22410rw = C22410rw.this;
            f fVar = c22410rw.f158065t;
            sb.append(fVar.f158083c == 0 ? c22410rw.f158019B / ((long) fVar.f158082b) : c22410rw.f158020C);
            sb.append(", ");
            sb.append(C22410rw.this.m140529j());
            oo0.m139506d("DefaultAudioSink", sb.toString());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$l */
    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private final class l {

        /* JADX INFO: renamed from: a */
        private final Handler f158100a = new Handler();

        /* JADX INFO: renamed from: b */
        private final AudioTrack.StreamEventCallback f158101b = new a();

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rw$l$a */
        /* JADX INFO: loaded from: classes3.dex */
        final class a extends AudioTrack.StreamEventCallback {
            a() {
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onDataRequest(AudioTrack audioTrack, int i3) {
                C22410rw c22410rw = C22410rw.this;
                if (audioTrack != c22410rw.f158066u) {
                    throw new IllegalStateException();
                }
                InterfaceC22887zf.c cVar = c22410rw.f158063r;
                if (cVar == null || !c22410rw.f158038U) {
                    return;
                }
                ((qq0.C22336a) cVar).m140128a();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onTearDown(AudioTrack audioTrack) {
                C22410rw c22410rw = C22410rw.this;
                if (audioTrack != c22410rw.f158066u) {
                    throw new IllegalStateException();
                }
                InterfaceC22887zf.c cVar = c22410rw.f158063r;
                if (cVar == null || !c22410rw.f158038U) {
                    return;
                }
                ((qq0.C22336a) cVar).m140128a();
            }
        }

        public l() {
        }

        /* JADX INFO: renamed from: a */
        public final void m140572a(AudioTrack audioTrack) {
            Handler handler = this.f158100a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC2760x0(handler), this.f158101b);
        }

        /* JADX INFO: renamed from: b */
        public final void m140573b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f158101b);
            this.f158100a.removeCallbacksAndMessages(null);
        }
    }

    @RequiresNonNull
    private C22410rw(e eVar) {
        this.f158044a = eVar.f158075a;
        g gVar = eVar.f158076b;
        this.f158046b = gVar;
        int i3 = u12.f159069a;
        this.f158048c = i3 >= 21 && eVar.f158077c;
        this.f158056k = i3 >= 23 && eVar.f158078d;
        this.f158057l = i3 >= 29 ? eVar.f158079e : 0;
        this.f158061p = eVar.f158080f;
        C22850yo c22850yo = new C22850yo(0);
        this.f158053h = c22850yo;
        c22850yo.m143287e();
        this.f158054i = new C21407cg(new k());
        C21416cm c21416cm = new C21416cm();
        this.f158049d = c21416cm;
        yz1 yz1Var = new yz1();
        this.f158050e = yz1Var;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new gk1(), c21416cm, yz1Var);
        Collections.addAll(arrayList, gVar.m140567a());
        this.f158051f = (InterfaceC22755xf[]) arrayList.toArray(new InterfaceC22755xf[0]);
        this.f158052g = new InterfaceC22755xf[]{new d80()};
        this.f158027J = 1.0f;
        this.f158067v = C22443sf.f158333h;
        this.f158040W = 0;
        this.f158041X = new C22068mg();
        ac1 ac1Var = ac1.f149883e;
        this.f158069x = new i(ac1Var, false, 0L, 0L);
        this.f158070y = ac1Var;
        this.f158035R = -1;
        this.f158028K = new InterfaceC22755xf[0];
        this.f158029L = new ByteBuffer[0];
        this.f158055j = new ArrayDeque<>();
        this.f158059n = new j<>();
        this.f158060o = new j<>();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX INFO: renamed from: a */
    private void m140513a(long j3) {
        ac1 ac1Var;
        boolean z2;
        if (this.f158042Y || !MimeTypes.AUDIO_RAW.equals(this.f158065t.f158081a.f154455m)) {
            ac1Var = ac1.f149883e;
        } else {
            int i3 = this.f158065t.f158081a.f154438B;
            if (this.f158048c) {
                int i4 = u12.f159069a;
                if (i3 == 536870912 || i3 == 805306368 || i3 == 4) {
                    ac1Var = ac1.f149883e;
                }
            }
            c cVar = this.f158046b;
            ac1Var = m140528i().f158093a;
            g gVar = (g) cVar;
            gVar.f158092c.m140504b(ac1Var.f149884b);
            gVar.f158092c.m140503a(ac1Var.f149885c);
        }
        ac1 ac1Var2 = ac1Var;
        int i5 = 0;
        if (this.f158042Y || !MimeTypes.AUDIO_RAW.equals(this.f158065t.f158081a.f154455m)) {
            z2 = false;
        } else {
            int i6 = this.f158065t.f158081a.f154438B;
            if (this.f158048c) {
                int i7 = u12.f159069a;
                if (i6 == 536870912 || i6 == 805306368 || i6 == 4) {
                    z2 = false;
                }
            }
            c cVar2 = this.f158046b;
            z2 = m140528i().f158094b;
            ((g) cVar2).f158091b.m139858a(z2);
        }
        this.f158055j.add(new i(ac1Var2, z2, Math.max(0L, j3), (m140529j() * 1000000) / ((long) this.f158065t.f158085e)));
        InterfaceC22755xf[] interfaceC22755xfArr = this.f158065t.f158089i;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC22755xf interfaceC22755xf : interfaceC22755xfArr) {
            if (interfaceC22755xf.isActive()) {
                arrayList.add(interfaceC22755xf);
            } else {
                interfaceC22755xf.flush();
            }
        }
        int size = arrayList.size();
        this.f158028K = (InterfaceC22755xf[]) arrayList.toArray(new InterfaceC22755xf[size]);
        this.f158029L = new ByteBuffer[size];
        while (true) {
            InterfaceC22755xf[] interfaceC22755xfArr2 = this.f158028K;
            if (i5 >= interfaceC22755xfArr2.length) {
                break;
            }
            InterfaceC22755xf interfaceC22755xf2 = interfaceC22755xfArr2[i5];
            interfaceC22755xf2.flush();
            this.f158029L[i5] = interfaceC22755xf2.mo136707c();
            i5++;
        }
        InterfaceC22887zf.c cVar3 = this.f158063r;
        if (cVar3 != null) {
            ((qq0.C22336a) cVar3).m140132a(z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX INFO: renamed from: a */
    private void m140514a(ByteBuffer byteBuffer, long j3) throws Exception {
        int iWrite;
        InterfaceC22887zf.c cVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f158032O;
            if (byteBuffer2 == null) {
                this.f158032O = byteBuffer;
                if (u12.f159069a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f158033P;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f158033P = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f158033P, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f158034Q = 0;
                }
            } else if (byteBuffer2 != byteBuffer) {
                throw new IllegalArgumentException();
            }
            int iRemaining2 = byteBuffer.remaining();
            int i3 = u12.f159069a;
            if (i3 < 21) {
                int iM134905b = this.f158054i.m134905b(this.f158021D);
                if (iM134905b > 0) {
                    iWrite = this.f158066u.write(this.f158033P, this.f158034Q, Math.min(iRemaining2, iM134905b));
                    if (iWrite > 0) {
                        this.f158034Q += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
            } else if (!this.f158042Y) {
                iWrite = this.f158066u.write(byteBuffer, iRemaining2, 1);
            } else {
                if (j3 == C16907C.TIME_UNSET) {
                    throw new IllegalStateException();
                }
                AudioTrack audioTrack = this.f158066u;
                if (i3 >= 26) {
                    iWrite = audioTrack.write(byteBuffer, iRemaining2, 1, j3 * 1000);
                } else {
                    if (this.f158071z == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.f158071z = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.f158071z.putInt(1431633921);
                    }
                    if (this.f158018A == 0) {
                        this.f158071z.putInt(4, iRemaining2);
                        this.f158071z.putLong(8, j3 * 1000);
                        this.f158071z.position(0);
                        this.f158018A = iRemaining2;
                    }
                    int iRemaining3 = this.f158071z.remaining();
                    if (iRemaining3 <= 0) {
                        iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                        if (iWrite < 0) {
                            this.f158018A = 0;
                        } else {
                            this.f158018A -= iWrite;
                        }
                    } else {
                        int iWrite2 = audioTrack.write(this.f158071z, iRemaining3, 1);
                        if (iWrite2 < 0) {
                            this.f158018A = 0;
                            iWrite = iWrite2;
                        } else if (iWrite2 < iRemaining3) {
                            iWrite = 0;
                        } else {
                            iWrite = audioTrack.write(byteBuffer, iRemaining2, 1);
                            if (iWrite < 0) {
                                this.f158018A = 0;
                            } else {
                                this.f158018A -= iWrite;
                            }
                        }
                    }
                }
            }
            this.f158043Z = SystemClock.elapsedRealtime();
            if (iWrite >= 0) {
                ((j) this.f158060o).f158097a = null;
                if (m140515a(this.f158066u)) {
                    if (this.f158022E > 0) {
                        this.f158047b0 = false;
                    }
                    if (this.f158038U && (cVar = this.f158063r) != null && iWrite < iRemaining2 && !this.f158047b0) {
                        ((qq0.C22336a) cVar).m140133b();
                    }
                }
                int i4 = this.f158065t.f158083c;
                if (i4 == 0) {
                    this.f158021D += (long) iWrite;
                }
                if (iWrite == iRemaining2) {
                    if (i4 != 0) {
                        if (byteBuffer != this.f158030M) {
                            throw new IllegalStateException();
                        }
                        this.f158022E = (((long) this.f158023F) * ((long) this.f158031N)) + this.f158022E;
                    }
                    this.f158032O = null;
                    return;
                }
                return;
            }
            boolean z2 = (i3 >= 24 && iWrite == -6) || iWrite == -32;
            if (z2 && this.f158065t.f158083c == 1) {
                this.f158045a0 = true;
            }
            InterfaceC22887zf.e eVar = new InterfaceC22887zf.e(iWrite, this.f158065t.f158081a, z2);
            InterfaceC22887zf.c cVar2 = this.f158063r;
            if (cVar2 != null) {
                ((qq0.C22336a) cVar2).m140131a(eVar);
            }
            if (eVar.f161877c) {
                throw eVar;
            }
            j<InterfaceC22887zf.e> jVar = this.f158060o;
            jVar.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (((j) jVar).f158097a == null) {
                ((j) jVar).f158097a = eVar;
                ((j) jVar).f158098b = 100 + jElapsedRealtime;
            }
            if (jElapsedRealtime >= ((j) jVar).f158098b) {
                Exception exc = ((j) jVar).f158097a;
                if (exc != eVar) {
                    exc.addSuppressed(eVar);
                }
                Exception exc2 = ((j) jVar).f158097a;
                ((j) jVar).f158097a = null;
                throw exc2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m140515a(AudioTrack audioTrack) {
        return u12.f159069a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: renamed from: a */
    private boolean m140516a(k80 k80Var, C22443sf c22443sf) {
        int iM141275a;
        int playbackOffloadSupport;
        int i3 = u12.f159069a;
        if (i3 < 29 || this.f158057l == 0) {
            return false;
        }
        String str = k80Var.f154455m;
        str.getClass();
        int iM142841b = xv0.m142841b(str, k80Var.f154452j);
        if (iM142841b == 0 || (iM141275a = u12.m141275a(k80Var.f154468z)) == 0) {
            return false;
        }
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(k80Var.f154437A).setChannelMask(iM141275a).setEncoding(iM142841b).build();
        AudioAttributes audioAttributes = c22443sf.m140710a().f158340a;
        if (i3 >= 31) {
            playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, audioAttributes);
        } else if (AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, audioAttributes)) {
            playbackOffloadSupport = (i3 == 30 && u12.f159072d.startsWith("Pixel")) ? 2 : 1;
        } else {
            playbackOffloadSupport = 0;
        }
        if (playbackOffloadSupport == 0) {
            return false;
        }
        if (playbackOffloadSupport == 1) {
            return ((k80Var.f154439C != 0 || k80Var.f154440D != 0) && (this.f158057l == 1)) ? false : true;
        }
        if (playbackOffloadSupport == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: b */
    private void m140518b(long j3) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.f158028K.length;
        int i3 = length;
        while (i3 >= 0) {
            if (i3 > 0) {
                byteBuffer = this.f158029L[i3 - 1];
            } else {
                byteBuffer = this.f158030M;
                if (byteBuffer == null) {
                    byteBuffer = InterfaceC22755xf.f160874a;
                }
            }
            if (i3 == length) {
                m140514a(byteBuffer, j3);
            } else {
                InterfaceC22755xf interfaceC22755xf = this.f158028K[i3];
                if (i3 > this.f158035R) {
                    interfaceC22755xf.mo134966a(byteBuffer);
                }
                ByteBuffer byteBufferMo136707c = interfaceC22755xf.mo136707c();
                this.f158029L[i3] = byteBufferMo136707c;
                if (byteBufferMo136707c.hasRemaining()) {
                    i3++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i3--;
            }
        }
    }

    @RequiresApi
    /* JADX INFO: renamed from: b */
    private void m140519b(ac1 ac1Var) {
        if (m140531l()) {
            try {
                this.f158066u.setPlaybackParams(AbstractC2759x.m34871a().allowDefaults().setSpeed(ac1Var.f149884b).setPitch(ac1Var.f149885c).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e3) {
                oo0.m139504b("DefaultAudioSink", "Failed to set playback params", e3);
            }
            ac1Var = new ac1(this.f158066u.getPlaybackParams().getSpeed(), this.f158066u.getPlaybackParams().getPitch());
            this.f158054i.m134903a(ac1Var.f149884b);
        }
        this.f158070y = ac1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    private boolean m140526h() throws com.yandex.mobile.ads.impl.InterfaceC22887zf.e {
        /*
            r9 = this;
            int r0 = r9.f158035R
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.f158035R = r2
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.f158035R
            com.yandex.mobile.ads.impl.xf[] r5 = r9.f158028K
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.mo136708d()
        L1f:
            r9.m140518b(r7)
            boolean r0 = r4.mo136705a()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.f158035R
            int r0 = r0 + r1
            r9.f158035R = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f158032O
            if (r0 == 0) goto L3b
            r9.m140514a(r0, r7)
            java.nio.ByteBuffer r0 = r9.f158032O
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.f158035R = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.C22410rw.m140526h():boolean");
    }

    /* JADX INFO: renamed from: i */
    private i m140528i() {
        i iVar = this.f158068w;
        if (iVar != null) {
            return iVar;
        }
        return !this.f158055j.isEmpty() ? this.f158055j.getLast() : this.f158069x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public long m140529j() {
        f fVar = this.f158065t;
        return fVar.f158083c == 0 ? this.f158021D / ((long) fVar.f158084d) : this.f158022E;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    private boolean m140530k() throws InterfaceC22887zf.b {
        AudioTrack audioTrackM140564a;
        lc1 lc1Var;
        if (!this.f158053h.m143286d()) {
            return false;
        }
        try {
            f fVar = this.f158065t;
            fVar.getClass();
            try {
                audioTrackM140564a = fVar.m140564a(this.f158042Y, this.f158067v, this.f158040W);
                this.f158066u = audioTrackM140564a;
                if (m140515a(audioTrackM140564a)) {
                    AudioTrack audioTrack = this.f158066u;
                    if (this.f158058m == null) {
                        this.f158058m = new l();
                    }
                    this.f158058m.m140572a(audioTrack);
                    if (this.f158057l != 3) {
                        AudioTrack audioTrack2 = this.f158066u;
                        k80 k80Var = this.f158065t.f158081a;
                        audioTrack2.setOffloadDelayPadding(k80Var.f154439C, k80Var.f154440D);
                    }
                }
                int i3 = u12.f159069a;
                if (i3 >= 31 && (lc1Var = this.f158062q) != null) {
                    b.m140552a(this.f158066u, lc1Var);
                }
                this.f158040W = this.f158066u.getAudioSessionId();
                C21407cg c21407cg = this.f158054i;
                AudioTrack audioTrack3 = this.f158066u;
                f fVar2 = this.f158065t;
                c21407cg.m134904a(audioTrack3, fVar2.f158083c == 2, fVar2.f158087g, fVar2.f158084d, fVar2.f158088h);
                if (m140531l()) {
                    if (i3 >= 21) {
                        this.f158066u.setVolume(this.f158027J);
                    } else {
                        AudioTrack audioTrack4 = this.f158066u;
                        float f3 = this.f158027J;
                        audioTrack4.setStereoVolume(f3, f3);
                    }
                }
                int i4 = this.f158041X.f155513a;
                if (i4 != 0) {
                    this.f158066u.attachAuxEffect(i4);
                    this.f158066u.setAuxEffectSendLevel(this.f158041X.f155514b);
                }
                this.f158025H = true;
                return true;
            } catch (InterfaceC22887zf.b e3) {
                InterfaceC22887zf.c cVar = this.f158063r;
                if (cVar != null) {
                    ((qq0.C22336a) cVar).m140131a(e3);
                }
                throw e3;
            }
        } catch (InterfaceC22887zf.b e4) {
            f fVar3 = this.f158065t;
            if (fVar3.f158088h > 1000000) {
                f fVar4 = new f(fVar3.f158081a, fVar3.f158082b, fVar3.f158083c, fVar3.f158084d, fVar3.f158085e, fVar3.f158086f, fVar3.f158087g, 1000000, fVar3.f158089i);
                try {
                    try {
                        audioTrackM140564a = fVar4.m140564a(this.f158042Y, this.f158067v, this.f158040W);
                        this.f158065t = fVar4;
                    } catch (InterfaceC22887zf.b e5) {
                        e4.addSuppressed(e5);
                        if (this.f158065t.f158083c == 1) {
                            throw e4;
                        }
                        this.f158045a0 = true;
                        throw e4;
                    }
                } catch (InterfaceC22887zf.b e6) {
                    InterfaceC22887zf.c cVar2 = this.f158063r;
                    if (cVar2 != null) {
                        ((qq0.C22336a) cVar2).m140131a(e6);
                    }
                    throw e6;
                }
            }
            if (this.f158065t.f158083c == 1) {
                throw e4;
            }
            this.f158045a0 = true;
            throw e4;
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m140531l() {
        return this.f158066u != null;
    }

    /* JADX INFO: renamed from: m */
    private void m140532m() {
        this.f158019B = 0L;
        this.f158020C = 0L;
        this.f158021D = 0L;
        this.f158022E = 0L;
        int i3 = 0;
        this.f158047b0 = false;
        this.f158023F = 0;
        this.f158069x = new i(m140528i().f158093a, m140528i().f158094b, 0L, 0L);
        this.f158026I = 0L;
        this.f158068w = null;
        this.f158055j.clear();
        this.f158030M = null;
        this.f158031N = 0;
        this.f158032O = null;
        this.f158037T = false;
        this.f158036S = false;
        this.f158035R = -1;
        this.f158071z = null;
        this.f158018A = 0;
        this.f158050e.m143462j();
        while (true) {
            InterfaceC22755xf[] interfaceC22755xfArr = this.f158028K;
            if (i3 >= interfaceC22755xfArr.length) {
                return;
            }
            InterfaceC22755xf interfaceC22755xf = interfaceC22755xfArr[i3];
            interfaceC22755xf.flush();
            this.f158029L[i3] = interfaceC22755xf.mo136707c();
            i3++;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final long mo140533a(boolean z2) {
        long jM140502a;
        if (!m140531l() || this.f158025H) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.f158054i.m134902a(z2), (m140529j() * 1000000) / ((long) this.f158065t.f158085e));
        while (!this.f158055j.isEmpty() && jMin >= this.f158055j.getFirst().f158096d) {
            this.f158069x = this.f158055j.remove();
        }
        i iVar = this.f158069x;
        long j3 = jMin - iVar.f158096d;
        if (iVar.f158093a.equals(ac1.f149883e)) {
            jM140502a = this.f158069x.f158095c + j3;
        } else if (this.f158055j.isEmpty()) {
            jM140502a = ((g) this.f158046b).f158092c.m140502a(j3) + this.f158069x.f158095c;
        } else {
            i first = this.f158055j.getFirst();
            long jRound = first.f158096d - jMin;
            float f3 = this.f158069x.f158093a.f149884b;
            int i3 = u12.f159069a;
            if (f3 != 1.0f) {
                jRound = Math.round(jRound * ((double) f3));
            }
            jM140502a = first.f158095c - jRound;
        }
        return ((((g) this.f158046b).f158091b.m139859i() * 1000000) / ((long) this.f158065t.f158085e)) + jM140502a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final void mo140534a(int i3) {
        if (this.f158040W != i3) {
            this.f158040W = i3;
            this.f158039V = i3 != 0;
            flush();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final void mo140535a(ac1 ac1Var) {
        float f3 = ac1Var.f149884b;
        int i3 = u12.f159069a;
        ac1 ac1Var2 = new ac1(Math.max(0.1f, Math.min(f3, 8.0f)), Math.max(0.1f, Math.min(ac1Var.f149885c, 8.0f)));
        if (this.f158056k && u12.f159069a >= 23) {
            m140519b(ac1Var2);
            return;
        }
        boolean z2 = m140528i().f158094b;
        i iVarM140528i = m140528i();
        if (ac1Var2.equals(iVarM140528i.f158093a) && z2 == iVarM140528i.f158094b) {
            return;
        }
        i iVar = new i(ac1Var2, z2, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        if (m140531l()) {
            this.f158068w = iVar;
        } else {
            this.f158069x = iVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final void mo140536a(k80 k80Var, @Nullable int[] iArr) throws InterfaceC22887zf.a {
        int i3;
        InterfaceC22755xf[] interfaceC22755xfArr;
        int iIntValue;
        int iM142841b;
        int iM141307b;
        int i4;
        int i5;
        int iMax;
        int[] iArr2;
        if (!MimeTypes.AUDIO_RAW.equals(k80Var.f154455m)) {
            InterfaceC22755xf[] interfaceC22755xfArr2 = new InterfaceC22755xf[0];
            int i6 = k80Var.f154437A;
            i3 = -1;
            if (m140516a(k80Var, this.f158067v)) {
                String str = k80Var.f154455m;
                str.getClass();
                interfaceC22755xfArr = interfaceC22755xfArr2;
                iM142841b = xv0.m142841b(str, k80Var.f154452j);
                iIntValue = u12.m141275a(k80Var.f154468z);
                iM141307b = -1;
                i4 = i6;
                i5 = 1;
            } else {
                Pair<Integer, Integer> pairM141405a = this.f158044a.m141405a(k80Var);
                if (pairM141405a == null) {
                    throw new InterfaceC22887zf.a("Unable to configure passthrough for: " + k80Var, k80Var);
                }
                int iIntValue2 = ((Integer) pairM141405a.first).intValue();
                interfaceC22755xfArr = interfaceC22755xfArr2;
                iIntValue = ((Integer) pairM141405a.second).intValue();
                iM142841b = iIntValue2;
                iM141307b = -1;
                i4 = i6;
                i5 = 2;
            }
        } else {
            if (!u12.m141324e(k80Var.f154438B)) {
                throw new IllegalArgumentException();
            }
            int iM141307b2 = u12.m141307b(k80Var.f154438B, k80Var.f154468z);
            int i7 = k80Var.f154438B;
            InterfaceC22755xf[] interfaceC22755xfArr3 = (this.f158048c && (i7 == 536870912 || i7 == 805306368 || i7 == 4)) ? this.f158052g : this.f158051f;
            this.f158050e.m143460a(k80Var.f154439C, k80Var.f154440D);
            if (u12.f159069a < 21 && k80Var.f154468z == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i8 = 0; i8 < 6; i8++) {
                    iArr2[i8] = i8;
                }
            } else {
                iArr2 = iArr;
            }
            this.f158049d.m134967a(iArr2);
            InterfaceC22755xf.a aVar = new InterfaceC22755xf.a(k80Var.f154437A, k80Var.f154468z, k80Var.f154438B);
            for (InterfaceC22755xf interfaceC22755xf : interfaceC22755xfArr3) {
                try {
                    InterfaceC22755xf.a aVarMo136703a = interfaceC22755xf.mo136703a(aVar);
                    if (interfaceC22755xf.isActive()) {
                        aVar = aVarMo136703a;
                    }
                } catch (InterfaceC22755xf.b e3) {
                    throw new InterfaceC22887zf.a(e3, k80Var);
                }
            }
            int i9 = aVar.f160878c;
            i4 = aVar.f160876a;
            iIntValue = u12.m141275a(aVar.f160877b);
            iM141307b = u12.m141307b(i9, aVar.f160877b);
            interfaceC22755xfArr = interfaceC22755xfArr3;
            iM142841b = i9;
            i5 = 0;
            i3 = iM141307b2;
        }
        C22467sw c22467sw = this.f158061p;
        int minBufferSize = AudioTrack.getMinBufferSize(i4, iIntValue, iM142841b);
        if (minBufferSize == -2) {
            throw new IllegalStateException();
        }
        double d3 = this.f158056k ? 8.0d : 1.0d;
        c22467sw.getClass();
        if (i5 != 0) {
            int i10 = 80000;
            if (i5 == 1) {
                i5 = i5;
                switch (iM142841b) {
                    case 5:
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 6:
                    case 18:
                        i10 = 768000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 7:
                        i10 = 192000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 8:
                        i10 = 2250000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 9:
                        i10 = 40000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 10:
                        i10 = DefaultOggSeeker.MATCH_BYTE_RANGE;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 11:
                        i10 = 16000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 12:
                        i10 = GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 13:
                    default:
                        throw new IllegalArgumentException();
                    case 14:
                        i10 = 3062500;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 15:
                        i10 = 8000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 16:
                        i10 = 256000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                    case 17:
                        i10 = 336000;
                        iMax = sl0.m140780a((((long) 50000000) * ((long) i10)) / 1000000);
                        break;
                }
            } else {
                if (i5 != 2) {
                    throw new IllegalArgumentException();
                }
                int i11 = iM142841b == 5 ? 500000 : 250000;
                switch (iM142841b) {
                    case 5:
                        break;
                    case 6:
                    case 18:
                        i10 = 768000;
                        break;
                    case 7:
                        i10 = 192000;
                        break;
                    case 8:
                        i10 = 2250000;
                        break;
                    case 9:
                        i10 = 40000;
                        break;
                    case 10:
                        i10 = DefaultOggSeeker.MATCH_BYTE_RANGE;
                        break;
                    case 11:
                        i10 = 16000;
                        break;
                    case 12:
                        i10 = GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED;
                        break;
                    case 13:
                    default:
                        throw new IllegalArgumentException();
                    case 14:
                        i10 = 3062500;
                        break;
                    case 15:
                        i10 = 8000;
                        break;
                    case 16:
                        i10 = 256000;
                        break;
                    case 17:
                        i10 = 336000;
                        break;
                }
                iMax = sl0.m140780a((((long) i11) * ((long) i10)) / 1000000);
            }
        } else {
            i5 = i5;
            long j3 = i4;
            long j4 = iM141307b;
            int iM140780a = sl0.m140780a(((((long) 250000) * j3) * j4) / 1000000);
            int iM140780a2 = sl0.m140780a(((((long) 750000) * j3) * j4) / 1000000);
            int i12 = u12.f159069a;
            iMax = Math.max(iM140780a, Math.min(minBufferSize * 4, iM140780a2));
        }
        int iMax2 = (((Math.max(minBufferSize, (int) (((double) iMax) * d3)) + iM141307b) - 1) / iM141307b) * iM141307b;
        if (iM142841b == 0) {
            throw new InterfaceC22887zf.a("Invalid output encoding (mode=" + i5 + ") for: " + k80Var, k80Var);
        }
        if (iIntValue == 0) {
            throw new InterfaceC22887zf.a("Invalid output channel config (mode=" + i5 + ") for: " + k80Var, k80Var);
        }
        this.f158045a0 = false;
        f fVar = new f(k80Var, i3, i5, iM141307b, i4, iIntValue, iM142841b, iMax2, interfaceC22755xfArr);
        if (m140531l()) {
            this.f158064s = fVar;
        } else {
            this.f158065t = fVar;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final void mo140537a(@Nullable lc1 lc1Var) {
        this.f158062q = lc1Var;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final void mo140538a(C22068mg c22068mg) {
        if (this.f158041X.equals(c22068mg)) {
            return;
        }
        int i3 = c22068mg.f155513a;
        float f3 = c22068mg.f155514b;
        AudioTrack audioTrack = this.f158066u;
        if (audioTrack != null) {
            if (this.f158041X.f155513a != i3) {
                audioTrack.attachAuxEffect(i3);
            }
            if (i3 != 0) {
                this.f158066u.setAuxEffectSendLevel(f3);
            }
        }
        this.f158041X = c22068mg;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final void mo140539a(C22443sf c22443sf) {
        if (this.f158067v.equals(c22443sf)) {
            return;
        }
        this.f158067v = c22443sf;
        if (this.f158042Y) {
            return;
        }
        flush();
    }

    /* JADX INFO: renamed from: a */
    public final void m140540a(InterfaceC22887zf.c cVar) {
        this.f158063r = cVar;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final boolean mo140541a() {
        return !m140531l() || (this.f158036S && !mo140549e());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final boolean mo140542a(k80 k80Var) {
        return mo140544b(k80Var) != 0;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: a */
    public final boolean mo140543a(ByteBuffer byteBuffer, long j3, int i3) throws Exception {
        int iM140909a;
        int i4;
        byte b3;
        int i5;
        byte b4;
        int i6;
        ByteBuffer byteBuffer2 = this.f158030M;
        if (byteBuffer2 != null && byteBuffer != byteBuffer2) {
            throw new IllegalArgumentException();
        }
        if (this.f158064s != null) {
            if (!m140526h()) {
                return false;
            }
            f fVar = this.f158064s;
            f fVar2 = this.f158065t;
            fVar.getClass();
            if (fVar2.f158083c == fVar.f158083c && fVar2.f158087g == fVar.f158087g && fVar2.f158085e == fVar.f158085e && fVar2.f158086f == fVar.f158086f && fVar2.f158084d == fVar.f158084d) {
                this.f158065t = this.f158064s;
                this.f158064s = null;
                if (m140515a(this.f158066u) && this.f158057l != 3) {
                    if (this.f158066u.getPlayState() == 3) {
                        this.f158066u.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.f158066u;
                    k80 k80Var = this.f158065t.f158081a;
                    audioTrack.setOffloadDelayPadding(k80Var.f154439C, k80Var.f154440D);
                    this.f158047b0 = true;
                }
            } else {
                if (!this.f158037T) {
                    this.f158037T = true;
                    this.f158054i.m134907c(m140529j());
                    this.f158066u.stop();
                    this.f158018A = 0;
                }
                if (mo140549e()) {
                    return false;
                }
                flush();
            }
            m140513a(j3);
        }
        if (!m140531l()) {
            try {
                if (!m140530k()) {
                    return false;
                }
            } catch (InterfaceC22887zf.b e3) {
                if (e3.f161874c) {
                    throw e3;
                }
                j<InterfaceC22887zf.b> jVar = this.f158059n;
                jVar.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (((j) jVar).f158097a == null) {
                    ((j) jVar).f158097a = e3;
                    ((j) jVar).f158098b = 100 + jElapsedRealtime;
                }
                if (jElapsedRealtime < ((j) jVar).f158098b) {
                    return false;
                }
                Exception exc = ((j) jVar).f158097a;
                if (exc != e3) {
                    exc.addSuppressed(e3);
                }
                Exception exc2 = ((j) jVar).f158097a;
                ((j) jVar).f158097a = null;
                throw exc2;
            }
        }
        ((j) this.f158059n).f158097a = null;
        if (this.f158025H) {
            this.f158026I = Math.max(0L, j3);
            this.f158024G = false;
            this.f158025H = false;
            if (this.f158056k && u12.f159069a >= 23) {
                m140519b(this.f158070y);
            }
            m140513a(j3);
            if (this.f158038U) {
                play();
            }
        }
        if (!this.f158054i.m134913f(m140529j())) {
            return false;
        }
        if (this.f158030M == null) {
            if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
                throw new IllegalArgumentException();
            }
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            f fVar3 = this.f158065t;
            if (fVar3.f158083c != 0 && this.f158023F == 0) {
                int i7 = fVar3.f158087g;
                switch (i7) {
                    case 5:
                    case 6:
                    case 18:
                        iM140909a = C22473t.m140909a(byteBuffer);
                        break;
                    case 7:
                    case 8:
                        int iPosition = byteBuffer.position();
                        byte b5 = byteBuffer.get(iPosition);
                        if (b5 != -2) {
                            if (b5 == -1) {
                                i4 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                b4 = byteBuffer.get(iPosition + 7);
                            } else if (b5 != 31) {
                                i4 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                b3 = byteBuffer.get(iPosition + 5);
                            } else {
                                i4 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                b4 = byteBuffer.get(iPosition + 6);
                            }
                            i5 = b4 & 60;
                            iM140909a = (((i5 >> 2) | i4) + 1) * 32;
                        } else {
                            i4 = (byteBuffer.get(iPosition + 5) & 1) << 6;
                            b3 = byteBuffer.get(iPosition + 4);
                        }
                        i5 = b3 & 252;
                        iM140909a = (((i5 >> 2) | i4) + 1) * 32;
                        break;
                    case 9:
                        int iPosition2 = byteBuffer.position();
                        int i8 = u12.f159069a;
                        int iReverseBytes = byteBuffer.getInt(iPosition2);
                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                            iReverseBytes = Integer.reverseBytes(iReverseBytes);
                        }
                        iM140909a = ex0.m136016b(iReverseBytes);
                        if (iM140909a == -1) {
                            throw new IllegalArgumentException();
                        }
                        break;
                    case 10:
                    case 16:
                        iM140909a = 1024;
                        break;
                    case 11:
                    case 12:
                        iM140909a = C13781a.f101803n;
                        break;
                    case 13:
                    default:
                        throw new IllegalStateException(C22550uc.m141386a("Unexpected audio encoding: ", i7));
                    case 14:
                        int iPosition3 = byteBuffer.position();
                        int iLimit = byteBuffer.limit() - 10;
                        int i9 = iPosition3;
                        while (true) {
                            if (i9 <= iLimit) {
                                int i10 = u12.f159069a;
                                int iReverseBytes2 = byteBuffer.getInt(i9 + 4);
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                }
                                if ((iReverseBytes2 & (-2)) == -126718022) {
                                    i6 = i9 - iPosition3;
                                } else {
                                    i9++;
                                }
                            } else {
                                i6 = -1;
                            }
                        }
                        if (i6 != -1) {
                            iM140909a = (40 << ((byteBuffer.get((byteBuffer.position() + i6) + ((byteBuffer.get((byteBuffer.position() + i6) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        } else {
                            iM140909a = 0;
                        }
                        break;
                    case 15:
                        iM140909a = 512;
                        break;
                    case 17:
                        byte[] bArr = new byte[16];
                        int iPosition4 = byteBuffer.position();
                        byteBuffer.get(bArr);
                        byteBuffer.position(iPosition4);
                        iM140909a = C22665w.m142270a(new ba1(16, bArr)).f160371c;
                        break;
                }
                this.f158023F = iM140909a;
                if (iM140909a == 0) {
                    return true;
                }
            }
            if (this.f158068w != null) {
                if (!m140526h()) {
                    return false;
                }
                m140513a(j3);
                this.f158068w = null;
            }
            long j4 = this.f158026I;
            f fVar4 = this.f158065t;
            long jM143461i = ((((fVar4.f158083c == 0 ? this.f158019B / ((long) fVar4.f158082b) : this.f158020C) - this.f158050e.m143461i()) * 1000000) / ((long) fVar4.f158081a.f154437A)) + j4;
            if (!this.f158024G && Math.abs(jM143461i - j3) > 200000) {
                ((qq0.C22336a) this.f158063r).m140131a(new InterfaceC22887zf.d(j3, jM143461i));
                this.f158024G = true;
            }
            if (this.f158024G) {
                if (!m140526h()) {
                    return false;
                }
                long j5 = j3 - jM143461i;
                this.f158026I += j5;
                this.f158024G = false;
                m140513a(j3);
                InterfaceC22887zf.c cVar = this.f158063r;
                if (cVar != null && j5 != 0) {
                    ((qq0.C22336a) cVar).m140134c();
                }
            }
            if (this.f158065t.f158083c == 0) {
                this.f158019B += (long) byteBuffer.remaining();
            } else {
                this.f158020C = (((long) this.f158023F) * ((long) i3)) + this.f158020C;
            }
            this.f158030M = byteBuffer;
            this.f158031N = i3;
        }
        m140518b(j3);
        if (!this.f158030M.hasRemaining()) {
            this.f158030M = null;
            this.f158031N = 0;
            return true;
        }
        if (!this.f158054i.m134912e(m140529j())) {
            return false;
        }
        oo0.m139506d("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: b */
    public final int mo140544b(k80 k80Var) {
        if (!MimeTypes.AUDIO_RAW.equals(k80Var.f154455m)) {
            return ((this.f158045a0 || !m140516a(k80Var, this.f158067v)) && this.f158044a.m141405a(k80Var) == null) ? 0 : 2;
        }
        if (u12.m141324e(k80Var.f154438B)) {
            int i3 = k80Var.f154438B;
            return (i3 == 2 || (this.f158048c && i3 == 4)) ? 2 : 1;
        }
        oo0.m139506d("DefaultAudioSink", "Invalid PCM encoding: " + k80Var.f154438B);
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: b */
    public final void mo140545b() {
        flush();
        for (InterfaceC22755xf interfaceC22755xf : this.f158051f) {
            interfaceC22755xf.mo136706b();
        }
        for (InterfaceC22755xf interfaceC22755xf2 : this.f158052g) {
            interfaceC22755xf2.mo136706b();
        }
        this.f158038U = false;
        this.f158045a0 = false;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: b */
    public final void mo140546b(boolean z2) {
        ac1 ac1Var = m140528i().f158093a;
        i iVarM140528i = m140528i();
        if (ac1Var.equals(iVarM140528i.f158093a) && z2 == iVarM140528i.f158094b) {
            return;
        }
        i iVar = new i(ac1Var, z2, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        if (m140531l()) {
            this.f158068w = iVar;
        } else {
            this.f158069x = iVar;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: c */
    public final void mo140547c() {
        if (u12.f159069a < 21) {
            throw new IllegalStateException();
        }
        if (!this.f158039V) {
            throw new IllegalStateException();
        }
        if (this.f158042Y) {
            return;
        }
        this.f158042Y = true;
        flush();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: d */
    public final void mo140548d() throws InterfaceC22887zf.e {
        if (!this.f158036S && m140531l() && m140526h()) {
            if (!this.f158037T) {
                this.f158037T = true;
                this.f158054i.m134907c(m140529j());
                this.f158066u.stop();
                this.f158018A = 0;
            }
            this.f158036S = true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: e */
    public final boolean mo140549e() {
        return m140531l() && this.f158054i.m134910d(m140529j());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: f */
    public final void mo140550f() {
        if (this.f158042Y) {
            this.f158042Y = false;
            flush();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    public final void flush() {
        if (m140531l()) {
            m140532m();
            if (this.f158054i.m134906b()) {
                this.f158066u.pause();
            }
            if (m140515a(this.f158066u)) {
                l lVar = this.f158058m;
                lVar.getClass();
                lVar.m140573b(this.f158066u);
            }
            AudioTrack audioTrack = this.f158066u;
            this.f158066u = null;
            if (u12.f159069a < 21 && !this.f158039V) {
                this.f158040W = 0;
            }
            f fVar = this.f158064s;
            if (fVar != null) {
                this.f158065t = fVar;
                this.f158064s = null;
            }
            this.f158054i.m134909d();
            this.f158053h.m143285c();
            new a(audioTrack).start();
        }
        ((j) this.f158060o).f158097a = null;
        ((j) this.f158059n).f158097a = null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    /* JADX INFO: renamed from: g */
    public final void mo140551g() {
        this.f158024G = true;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    public final ac1 getPlaybackParameters() {
        return this.f158056k ? this.f158070y : m140528i().f158093a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    public final void pause() {
        this.f158038U = false;
        if (m140531l() && this.f158054i.m134908c()) {
            this.f158066u.pause();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    public final void play() {
        this.f158038U = true;
        if (m140531l()) {
            this.f158054i.m134911e();
            this.f158066u.play();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22887zf
    public final void setVolume(float f3) {
        if (this.f158027J != f3) {
            this.f158027J = f3;
            if (m140531l()) {
                if (u12.f159069a >= 21) {
                    this.f158066u.setVolume(this.f158027J);
                    return;
                }
                AudioTrack audioTrack = this.f158066u;
                float f4 = this.f158027J;
                audioTrack.setStereoVolume(f4, f4);
            }
        }
    }
}
