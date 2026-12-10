package com.applovin.impl;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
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

/* JADX INFO: renamed from: com.applovin.impl.r5 */
/* JADX INFO: loaded from: classes8.dex */
public final class C4901r5 implements InterfaceC4897r1 {

    /* JADX INFO: renamed from: a0 */
    public static boolean f57675a0;

    /* JADX INFO: renamed from: A */
    private long f57676A;

    /* JADX INFO: renamed from: B */
    private long f57677B;

    /* JADX INFO: renamed from: C */
    private long f57678C;

    /* JADX INFO: renamed from: D */
    private int f57679D;

    /* JADX INFO: renamed from: E */
    private boolean f57680E;

    /* JADX INFO: renamed from: F */
    private boolean f57681F;

    /* JADX INFO: renamed from: G */
    private long f57682G;

    /* JADX INFO: renamed from: H */
    private float f57683H;

    /* JADX INFO: renamed from: I */
    private InterfaceC4817p1[] f57684I;

    /* JADX INFO: renamed from: J */
    private ByteBuffer[] f57685J;

    /* JADX INFO: renamed from: K */
    private ByteBuffer f57686K;

    /* JADX INFO: renamed from: L */
    private int f57687L;

    /* JADX INFO: renamed from: M */
    private ByteBuffer f57688M;

    /* JADX INFO: renamed from: N */
    private byte[] f57689N;

    /* JADX INFO: renamed from: O */
    private int f57690O;

    /* JADX INFO: renamed from: P */
    private int f57691P;

    /* JADX INFO: renamed from: Q */
    private boolean f57692Q;

    /* JADX INFO: renamed from: R */
    private boolean f57693R;

    /* JADX INFO: renamed from: S */
    private boolean f57694S;

    /* JADX INFO: renamed from: T */
    private boolean f57695T;

    /* JADX INFO: renamed from: U */
    private int f57696U;

    /* JADX INFO: renamed from: V */
    private C5190v1 f57697V;

    /* JADX INFO: renamed from: W */
    private boolean f57698W;

    /* JADX INFO: renamed from: X */
    private long f57699X;

    /* JADX INFO: renamed from: Y */
    private boolean f57700Y;

    /* JADX INFO: renamed from: Z */
    private boolean f57701Z;

    /* JADX INFO: renamed from: a */
    private final C4743n1 f57702a;

    /* JADX INFO: renamed from: b */
    private final b f57703b;

    /* JADX INFO: renamed from: c */
    private final boolean f57704c;

    /* JADX INFO: renamed from: d */
    private final C4275d3 f57705d;

    /* JADX INFO: renamed from: e */
    private final C5361zo f57706e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC4817p1[] f57707f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC4817p1[] f57708g;

    /* JADX INFO: renamed from: h */
    private final ConditionVariable f57709h;

    /* JADX INFO: renamed from: i */
    private final C5153u1 f57710i;

    /* JADX INFO: renamed from: j */
    private final ArrayDeque f57711j;

    /* JADX INFO: renamed from: k */
    private final boolean f57712k;

    /* JADX INFO: renamed from: l */
    private final int f57713l;

    /* JADX INFO: renamed from: m */
    private i f57714m;

    /* JADX INFO: renamed from: n */
    private final g f57715n;

    /* JADX INFO: renamed from: o */
    private final g f57716o;

    /* JADX INFO: renamed from: p */
    private InterfaceC4897r1.c f57717p;

    /* JADX INFO: renamed from: q */
    private c f57718q;

    /* JADX INFO: renamed from: r */
    private c f57719r;

    /* JADX INFO: renamed from: s */
    private AudioTrack f57720s;

    /* JADX INFO: renamed from: t */
    private C4568l1 f57721t;

    /* JADX INFO: renamed from: u */
    private f f57722u;

    /* JADX INFO: renamed from: v */
    private f f57723v;

    /* JADX INFO: renamed from: w */
    private C4833ph f57724w;

    /* JADX INFO: renamed from: x */
    private ByteBuffer f57725x;

    /* JADX INFO: renamed from: y */
    private int f57726y;

    /* JADX INFO: renamed from: z */
    private long f57727z;

    /* JADX INFO: renamed from: com.applovin.impl.r5$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a extends Thread {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AudioTrack f57728a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, AudioTrack audioTrack) {
            super(str);
            this.f57728a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f57728a.flush();
                this.f57728a.release();
            } finally {
                C4901r5.this.f57709h.open();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        long mo51154a(long j3);

        /* JADX INFO: renamed from: a */
        C4833ph mo51155a(C4833ph c4833ph);

        /* JADX INFO: renamed from: a */
        boolean mo51156a(boolean z2);

        /* JADX INFO: renamed from: a */
        InterfaceC4817p1[] mo51157a();

        /* JADX INFO: renamed from: b */
        long mo51158b();
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$c */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final C4318e9 f57730a;

        /* JADX INFO: renamed from: b */
        public final int f57731b;

        /* JADX INFO: renamed from: c */
        public final int f57732c;

        /* JADX INFO: renamed from: d */
        public final int f57733d;

        /* JADX INFO: renamed from: e */
        public final int f57734e;

        /* JADX INFO: renamed from: f */
        public final int f57735f;

        /* JADX INFO: renamed from: g */
        public final int f57736g;

        /* JADX INFO: renamed from: h */
        public final int f57737h;

        /* JADX INFO: renamed from: i */
        public final InterfaceC4817p1[] f57738i;

        public c(C4318e9 c4318e9, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z2, InterfaceC4817p1[] interfaceC4817p1Arr) {
            this.f57730a = c4318e9;
            this.f57731b = i3;
            this.f57732c = i4;
            this.f57733d = i5;
            this.f57734e = i6;
            this.f57735f = i7;
            this.f57736g = i8;
            this.f57738i = interfaceC4817p1Arr;
            this.f57737h = m51160a(i9, z2);
        }

        /* JADX INFO: renamed from: a */
        private int m51159a(float f3) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f57734e, this.f57735f, this.f57736g);
            AbstractC4198b1.m46369b(minBufferSize != -2);
            int iM53913a = AbstractC5288xp.m53913a(minBufferSize * 4, ((int) m51168a(250000L)) * this.f57733d, Math.max(minBufferSize, ((int) m51168a(750000L)) * this.f57733d));
            return f3 != 1.0f ? Math.round(iM53913a * f3) : iM53913a;
        }

        /* JADX INFO: renamed from: a */
        private int m51160a(int i3, boolean z2) {
            if (i3 != 0) {
                return i3;
            }
            int i4 = this.f57732c;
            if (i4 == 0) {
                return m51159a(z2 ? 8.0f : 1.0f);
            }
            if (i4 == 1) {
                return m51165c(50000000L);
            }
            if (i4 == 2) {
                return m51165c(250000L);
            }
            throw new IllegalStateException();
        }

        /* JADX INFO: renamed from: a */
        private static AudioAttributes m51161a() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* JADX INFO: renamed from: a */
        private static AudioAttributes m51162a(C4568l1 c4568l1, boolean z2) {
            return z2 ? m51161a() : c4568l1.m49359a();
        }

        /* JADX INFO: renamed from: a */
        private AudioTrack m51163a(C4568l1 c4568l1, int i3) {
            int iM53988e = AbstractC5288xp.m53988e(c4568l1.f55946c);
            return i3 == 0 ? new AudioTrack(iM53988e, this.f57734e, this.f57735f, this.f57736g, this.f57737h, 1) : new AudioTrack(iM53988e, this.f57734e, this.f57735f, this.f57736g, this.f57737h, 1, i3);
        }

        /* JADX INFO: renamed from: b */
        private AudioTrack m51164b(boolean z2, C4568l1 c4568l1, int i3) {
            int i4 = AbstractC5288xp.f60487a;
            if (i4 >= 29) {
                return m51167d(z2, c4568l1, i3);
            }
            return i4 >= 21 ? m51166c(z2, c4568l1, i3) : m51163a(c4568l1, i3);
        }

        /* JADX INFO: renamed from: c */
        private int m51165c(long j3) {
            int iM51130d = C4901r5.m51130d(this.f57736g);
            if (this.f57736g == 5) {
                iM51130d *= 2;
            }
            return (int) ((j3 * ((long) iM51130d)) / 1000000);
        }

        /* JADX INFO: renamed from: c */
        private AudioTrack m51166c(boolean z2, C4568l1 c4568l1, int i3) {
            return new AudioTrack(m51162a(c4568l1, z2), C4901r5.m51121b(this.f57734e, this.f57735f, this.f57736g), this.f57737h, 1, i3);
        }

        /* JADX INFO: renamed from: d */
        private AudioTrack m51167d(boolean z2, C4568l1 c4568l1, int i3) {
            return AbstractC2740n0.m34850a().setAudioAttributes(m51162a(c4568l1, z2)).setAudioFormat(C4901r5.m51121b(this.f57734e, this.f57735f, this.f57736g)).setTransferMode(1).setBufferSizeInBytes(this.f57737h).setSessionId(i3).setOffloadedPlayback(this.f57732c == 1).build();
        }

        /* JADX INFO: renamed from: a */
        public long m51168a(long j3) {
            return (j3 * ((long) this.f57734e)) / 1000000;
        }

        /* JADX INFO: renamed from: a */
        public AudioTrack m51169a(boolean z2, C4568l1 c4568l1, int i3) throws InterfaceC4897r1.b {
            try {
                AudioTrack audioTrackM51164b = m51164b(z2, c4568l1, i3);
                int state = audioTrackM51164b.getState();
                if (state == 1) {
                    return audioTrackM51164b;
                }
                try {
                    audioTrackM51164b.release();
                } catch (Exception unused) {
                }
                throw new InterfaceC4897r1.b(state, this.f57734e, this.f57735f, this.f57737h, this.f57730a, m51172b(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e3) {
                throw new InterfaceC4897r1.b(0, this.f57734e, this.f57735f, this.f57737h, this.f57730a, m51172b(), e3);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m51170a(c cVar) {
            return cVar.f57732c == this.f57732c && cVar.f57736g == this.f57736g && cVar.f57734e == this.f57734e && cVar.f57735f == this.f57735f && cVar.f57733d == this.f57733d;
        }

        /* JADX INFO: renamed from: b */
        public long m51171b(long j3) {
            return (j3 * 1000000) / ((long) this.f57734e);
        }

        /* JADX INFO: renamed from: b */
        public boolean m51172b() {
            return this.f57732c == 1;
        }

        /* JADX INFO: renamed from: d */
        public long m51173d(long j3) {
            return (j3 * 1000000) / ((long) this.f57730a.f54128A);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static class d implements b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC4817p1[] f57739a;

        /* JADX INFO: renamed from: b */
        private final C4180ak f57740b;

        /* JADX INFO: renamed from: c */
        private final C4799ok f57741c;

        public d(InterfaceC4817p1... interfaceC4817p1Arr) {
            this(interfaceC4817p1Arr, new C4180ak(), new C4799ok());
        }

        public d(InterfaceC4817p1[] interfaceC4817p1Arr, C4180ak c4180ak, C4799ok c4799ok) {
            InterfaceC4817p1[] interfaceC4817p1Arr2 = new InterfaceC4817p1[interfaceC4817p1Arr.length + 2];
            this.f57739a = interfaceC4817p1Arr2;
            System.arraycopy(interfaceC4817p1Arr, 0, interfaceC4817p1Arr2, 0, interfaceC4817p1Arr.length);
            this.f57740b = c4180ak;
            this.f57741c = c4799ok;
            interfaceC4817p1Arr2[interfaceC4817p1Arr.length] = c4180ak;
            interfaceC4817p1Arr2[interfaceC4817p1Arr.length + 1] = c4799ok;
        }

        @Override // com.applovin.impl.C4901r5.b
        /* JADX INFO: renamed from: a */
        public long mo51154a(long j3) {
            return this.f57741c.m50578a(j3);
        }

        @Override // com.applovin.impl.C4901r5.b
        /* JADX INFO: renamed from: a */
        public C4833ph mo51155a(C4833ph c4833ph) {
            this.f57741c.m50582b(c4833ph.f57376a);
            this.f57741c.m50580a(c4833ph.f57377b);
            return c4833ph;
        }

        @Override // com.applovin.impl.C4901r5.b
        /* JADX INFO: renamed from: a */
        public boolean mo51156a(boolean z2) {
            this.f57740b.m46221a(z2);
            return z2;
        }

        @Override // com.applovin.impl.C4901r5.b
        /* JADX INFO: renamed from: a */
        public InterfaceC4817p1[] mo51157a() {
            return this.f57739a;
        }

        @Override // com.applovin.impl.C4901r5.b
        /* JADX INFO: renamed from: b */
        public long mo51158b() {
            return this.f57740b.m46227j();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$e */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class e extends RuntimeException {
        private e(String str) {
            super(str);
        }

        /* synthetic */ e(String str, a aVar) {
            this(str);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$f */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class f {

        /* JADX INFO: renamed from: a */
        public final C4833ph f57742a;

        /* JADX INFO: renamed from: b */
        public final boolean f57743b;

        /* JADX INFO: renamed from: c */
        public final long f57744c;

        /* JADX INFO: renamed from: d */
        public final long f57745d;

        private f(C4833ph c4833ph, boolean z2, long j3, long j4) {
            this.f57742a = c4833ph;
            this.f57743b = z2;
            this.f57744c = j3;
            this.f57745d = j4;
        }

        /* synthetic */ f(C4833ph c4833ph, boolean z2, long j3, long j4, a aVar) {
            this(c4833ph, z2, j3, j4);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$g */
    private static final class g {

        /* JADX INFO: renamed from: a */
        private final long f57746a;

        /* JADX INFO: renamed from: b */
        private Exception f57747b;

        /* JADX INFO: renamed from: c */
        private long f57748c;

        public g(long j3) {
            this.f57746a = j3;
        }

        /* JADX INFO: renamed from: a */
        public void m51174a() {
            this.f57747b = null;
        }

        /* JADX INFO: renamed from: a */
        public void m51175a(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f57747b == null) {
                this.f57747b = exc;
                this.f57748c = this.f57746a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f57748c) {
                Exception exc2 = this.f57747b;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f57747b;
                m51174a();
                throw exc3;
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$h */
    /* JADX INFO: loaded from: classes11.dex */
    private final class h implements C5153u1.a {
        private h() {
        }

        /* synthetic */ h(C4901r5 c4901r5, a aVar) {
            this();
        }

        @Override // com.applovin.impl.C5153u1.a
        /* JADX INFO: renamed from: a */
        public void mo51176a(int i3, long j3) {
            if (C4901r5.this.f57717p != null) {
                C4901r5.this.f57717p.mo48508a(i3, j3, SystemClock.elapsedRealtime() - C4901r5.this.f57699X);
            }
        }

        @Override // com.applovin.impl.C5153u1.a
        /* JADX INFO: renamed from: a */
        public void mo51177a(long j3) {
            if (C4901r5.this.f57717p != null) {
                C4901r5.this.f57717p.mo48509a(j3);
            }
        }

        @Override // com.applovin.impl.C5153u1.a
        /* JADX INFO: renamed from: a */
        public void mo51178a(long j3, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + C4901r5.this.m51143q() + ", " + C4901r5.this.m51144r();
            if (C4901r5.f57675a0) {
                throw new e(str, null);
            }
            AbstractC4791oc.m50452d("DefaultAudioSink", str);
        }

        @Override // com.applovin.impl.C5153u1.a
        /* JADX INFO: renamed from: b */
        public void mo51179b(long j3) {
            AbstractC4791oc.m50452d("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j3);
        }

        @Override // com.applovin.impl.C5153u1.a
        /* JADX INFO: renamed from: b */
        public void mo51180b(long j3, long j4, long j5, long j6) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j3 + ", " + j4 + ", " + j5 + ", " + j6 + ", " + C4901r5.this.m51143q() + ", " + C4901r5.this.m51144r();
            if (C4901r5.f57675a0) {
                throw new e(str, null);
            }
            AbstractC4791oc.m50452d("DefaultAudioSink", str);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r5$i */
    /* JADX INFO: loaded from: classes3.dex */
    private final class i {

        /* JADX INFO: renamed from: a */
        private final Handler f57750a = new Handler();

        /* JADX INFO: renamed from: b */
        private final AudioTrack.StreamEventCallback f57751b;

        /* JADX INFO: renamed from: com.applovin.impl.r5$i$a */
        /* JADX INFO: loaded from: classes5.dex */
        class a extends AudioTrack.StreamEventCallback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4901r5 f57753a;

            a(C4901r5 c4901r5) {
                this.f57753a = c4901r5;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i3) {
                AbstractC4198b1.m46369b(audioTrack == C4901r5.this.f57720s);
                if (C4901r5.this.f57717p == null || !C4901r5.this.f57694S) {
                    return;
                }
                C4901r5.this.f57717p.mo48507a();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                AbstractC4198b1.m46369b(audioTrack == C4901r5.this.f57720s);
                if (C4901r5.this.f57717p == null || !C4901r5.this.f57694S) {
                    return;
                }
                C4901r5.this.f57717p.mo48507a();
            }
        }

        public i() {
            this.f57751b = new a(C4901r5.this);
        }

        /* JADX INFO: renamed from: a */
        public void m51181a(AudioTrack audioTrack) {
            Handler handler = this.f57750a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC2760x0(handler), this.f57751b);
        }

        /* JADX INFO: renamed from: b */
        public void m51182b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f57751b);
            this.f57750a.removeCallbacksAndMessages(null);
        }
    }

    public C4901r5(C4743n1 c4743n1, b bVar, boolean z2, boolean z3, int i3) {
        this.f57702a = c4743n1;
        this.f57703b = (b) AbstractC4198b1.m46363a(bVar);
        int i4 = AbstractC5288xp.f60487a;
        this.f57704c = i4 >= 21 && z2;
        this.f57712k = i4 >= 23 && z3;
        this.f57713l = i4 >= 29 ? i3 : 0;
        this.f57709h = new ConditionVariable(true);
        this.f57710i = new C5153u1(new h(this, null));
        C4275d3 c4275d3 = new C4275d3();
        this.f57705d = c4275d3;
        C5361zo c5361zo = new C5361zo();
        this.f57706e = c5361zo;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C5244wi(), c4275d3, c5361zo);
        Collections.addAll(arrayList, bVar.mo51157a());
        this.f57707f = (InterfaceC4817p1[]) arrayList.toArray(new InterfaceC4817p1[0]);
        this.f57708g = new InterfaceC4817p1[]{new C4206b9()};
        this.f57683H = 1.0f;
        this.f57721t = C4568l1.f55942g;
        this.f57696U = 0;
        this.f57697V = new C5190v1(0, 0.0f);
        C4833ph c4833ph = C4833ph.f57374d;
        this.f57723v = new f(c4833ph, false, 0L, 0L, null);
        this.f57724w = c4833ph;
        this.f57691P = -1;
        this.f57684I = new InterfaceC4817p1[0];
        this.f57685J = new ByteBuffer[0];
        this.f57711j = new ArrayDeque();
        this.f57715n = new g(100L);
        this.f57716o = new g(100L);
    }

    /* JADX INFO: renamed from: a */
    private static int m51105a(int i3, int i4) {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i5 = 8; i5 > 0; i5--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i3).setSampleRate(i4).setChannelMask(AbstractC5288xp.m53911a(i5)).build(), audioAttributesBuild)) {
                return i5;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private static int m51106a(int i3, ByteBuffer byteBuffer) {
        switch (i3) {
            case 5:
            case 6:
            case 18:
                return AbstractC4529k.m49151b(byteBuffer);
            case 7:
            case 8:
                return AbstractC4316e7.m47492a(byteBuffer);
            case 9:
                int iM52506d = AbstractC5093sf.m52506d(AbstractC5288xp.m53918a(byteBuffer, byteBuffer.position()));
                if (iM52506d != -1) {
                    return iM52506d;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return C13781a.f101803n;
            case 13:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i3);
            case 14:
                int iM49146a = AbstractC4529k.m49146a(byteBuffer);
                if (iM49146a == -1) {
                    return 0;
                }
                return AbstractC4529k.m49147a(byteBuffer, iM49146a) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return AbstractC4741n.m50185a(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m51107a(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        int i3 = AbstractC5288xp.f60487a;
        if (i3 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i3 == 30 && AbstractC5288xp.f60490d.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private static int m51108a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3) {
        return audioTrack.write(byteBuffer, i3, 1);
    }

    /* JADX INFO: renamed from: a */
    private int m51109a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3, long j3) {
        if (AbstractC5288xp.f60487a >= 26) {
            return audioTrack.write(byteBuffer, i3, 1, j3 * 1000);
        }
        if (this.f57725x == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f57725x = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f57725x.putInt(1431633921);
        }
        if (this.f57726y == 0) {
            this.f57725x.putInt(4, i3);
            this.f57725x.putLong(8, j3 * 1000);
            this.f57725x.position(0);
            this.f57726y = i3;
        }
        int iRemaining = this.f57725x.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f57725x, iRemaining, 1);
            if (iWrite < 0) {
                this.f57726y = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iM51108a = m51108a(audioTrack, byteBuffer, i3);
        if (iM51108a < 0) {
            this.f57726y = 0;
            return iM51108a;
        }
        this.f57726y -= iM51108a;
        return iM51108a;
    }

    /* JADX INFO: renamed from: a */
    private static Pair m51112a(C4318e9 c4318e9, C4743n1 c4743n1) {
        if (c4743n1 == null) {
            return null;
        }
        int iM48535b = AbstractC4435hf.m48535b((String) AbstractC4198b1.m46363a((Object) c4318e9.f54146m), c4318e9.f54143j);
        int iM51105a = 6;
        if (iM48535b != 5 && iM48535b != 6 && iM48535b != 18 && iM48535b != 17 && iM48535b != 7 && iM48535b != 8 && iM48535b != 14) {
            return null;
        }
        if (iM48535b == 18 && !c4743n1.m50199a(18)) {
            iM48535b = 6;
        } else if (iM48535b == 8 && !c4743n1.m50199a(8)) {
            iM48535b = 7;
        }
        if (!c4743n1.m50199a(iM48535b)) {
            return null;
        }
        if (iM48535b != 18) {
            iM51105a = c4318e9.f54159z;
            if (iM51105a > c4743n1.m50200c()) {
                return null;
            }
        } else if (AbstractC5288xp.f60487a >= 29 && (iM51105a = m51105a(18, c4318e9.f54128A)) == 0) {
            AbstractC4791oc.m50452d("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
            return null;
        }
        int iM51127c = m51127c(iM51105a);
        if (iM51127c == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM48535b), Integer.valueOf(iM51127c));
    }

    /* JADX INFO: renamed from: a */
    private void m51113a(long j3) {
        C4833ph c4833phMo51155a = m51152z() ? this.f57703b.mo51155a(m51141n()) : C4833ph.f57374d;
        boolean zMo51156a = m51152z() ? this.f57703b.mo51156a(m51153p()) : false;
        this.f57711j.add(new f(c4833phMo51155a, zMo51156a, Math.max(0L, j3), this.f57719r.m51171b(m51144r()), null));
        m51151y();
        InterfaceC4897r1.c cVar = this.f57717p;
        if (cVar != null) {
            cVar.mo48511a(zMo51156a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m51114a(AudioTrack audioTrack, float f3) {
        audioTrack.setVolume(f3);
    }

    /* JADX INFO: renamed from: a */
    private void m51115a(C4833ph c4833ph, boolean z2) {
        f fVarM51142o = m51142o();
        if (c4833ph.equals(fVarM51142o.f57742a) && z2 == fVarM51142o.f57743b) {
            return;
        }
        f fVar = new f(c4833ph, z2, C16907C.TIME_UNSET, C16907C.TIME_UNSET, null);
        if (m51146t()) {
            this.f57722u = fVar;
        } else {
            this.f57723v = fVar;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51116a(ByteBuffer byteBuffer, long j3) throws Exception {
        int iM51108a;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f57688M;
            if (byteBuffer2 != null) {
                AbstractC4198b1.m46366a(byteBuffer2 == byteBuffer);
            } else {
                this.f57688M = byteBuffer;
                if (AbstractC5288xp.f60487a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f57689N;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f57689N = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f57689N, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f57690O = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (AbstractC5288xp.f60487a < 21) {
                int iM52782b = this.f57710i.m52782b(this.f57677B);
                if (iM52782b > 0) {
                    iM51108a = this.f57720s.write(this.f57689N, this.f57690O, Math.min(iRemaining2, iM52782b));
                    if (iM51108a > 0) {
                        this.f57690O += iM51108a;
                        byteBuffer.position(byteBuffer.position() + iM51108a);
                    }
                } else {
                    iM51108a = 0;
                }
            } else if (this.f57698W) {
                AbstractC4198b1.m46369b(j3 != C16907C.TIME_UNSET);
                iM51108a = m51109a(this.f57720s, byteBuffer, iRemaining2, j3);
            } else {
                iM51108a = m51108a(this.f57720s, byteBuffer, iRemaining2);
            }
            this.f57699X = SystemClock.elapsedRealtime();
            if (iM51108a < 0) {
                boolean zM51134e = m51134e(iM51108a);
                if (zM51134e) {
                    m51147u();
                }
                InterfaceC4897r1.e eVar = new InterfaceC4897r1.e(iM51108a, this.f57719r.f57730a, zM51134e);
                InterfaceC4897r1.c cVar = this.f57717p;
                if (cVar != null) {
                    cVar.mo48510a(eVar);
                }
                if (eVar.f57653b) {
                    throw eVar;
                }
                this.f57716o.m51175a(eVar);
                return;
            }
            this.f57716o.m51174a();
            if (m51117a(this.f57720s)) {
                long j4 = this.f57678C;
                if (j4 > 0) {
                    this.f57701Z = false;
                }
                if (this.f57694S && this.f57717p != null && iM51108a < iRemaining2 && !this.f57701Z) {
                    this.f57717p.mo48513b(this.f57710i.m52783c(j4));
                }
            }
            int i3 = this.f57719r.f57732c;
            if (i3 == 0) {
                this.f57677B += (long) iM51108a;
            }
            if (iM51108a == iRemaining2) {
                if (i3 != 0) {
                    AbstractC4198b1.m46369b(byteBuffer == this.f57686K);
                    this.f57678C += (long) (this.f57679D * this.f57687L);
                }
                this.f57688M = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m51117a(AudioTrack audioTrack) {
        return AbstractC5288xp.f60487a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: renamed from: a */
    private boolean m51118a(C4318e9 c4318e9, C4568l1 c4568l1) {
        int iM48535b;
        int iM53911a;
        int iM51107a;
        if (AbstractC5288xp.f60487a < 29 || this.f57713l == 0 || (iM48535b = AbstractC4435hf.m48535b((String) AbstractC4198b1.m46363a((Object) c4318e9.f54146m), c4318e9.f54143j)) == 0 || (iM53911a = AbstractC5288xp.m53911a(c4318e9.f54159z)) == 0 || (iM51107a = m51107a(m51121b(c4318e9.f54128A, iM53911a, iM48535b), c4568l1.m49359a())) == 0) {
            return false;
        }
        if (iM51107a == 1) {
            return ((c4318e9.f54130C != 0 || c4318e9.f54131D != 0) && (this.f57713l == 1)) ? false : true;
        }
        if (iM51107a == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: b */
    private long m51120b(long j3) {
        while (!this.f57711j.isEmpty() && j3 >= ((f) this.f57711j.getFirst()).f57745d) {
            this.f57723v = (f) this.f57711j.remove();
        }
        f fVar = this.f57723v;
        long j4 = j3 - fVar.f57745d;
        if (fVar.f57742a.equals(C4833ph.f57374d)) {
            return this.f57723v.f57744c + j4;
        }
        if (this.f57711j.isEmpty()) {
            return this.f57723v.f57744c + this.f57703b.mo51154a(j4);
        }
        f fVar2 = (f) this.f57711j.getFirst();
        return fVar2.f57744c - AbstractC5288xp.m53925a(fVar2.f57745d - j3, this.f57723v.f57742a.f57376a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static AudioFormat m51121b(int i3, int i4, int i5) {
        return new AudioFormat.Builder().setSampleRate(i3).setChannelMask(i4).setEncoding(i5).build();
    }

    /* JADX INFO: renamed from: b */
    private void m51123b(AudioTrack audioTrack) {
        if (this.f57714m == null) {
            this.f57714m = new i();
        }
        this.f57714m.m51181a(audioTrack);
    }

    /* JADX INFO: renamed from: b */
    private static void m51124b(AudioTrack audioTrack, float f3) {
        audioTrack.setStereoVolume(f3, f3);
    }

    /* JADX INFO: renamed from: b */
    private void m51125b(C4833ph c4833ph) {
        if (m51146t()) {
            try {
                this.f57720s.setPlaybackParams(AbstractC2759x.m34871a().allowDefaults().setSpeed(c4833ph.f57376a).setPitch(c4833ph.f57377b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e3) {
                AbstractC4791oc.m50451c("DefaultAudioSink", "Failed to set playback params", e3);
            }
            c4833ph = new C4833ph(this.f57720s.getPlaybackParams().getSpeed(), this.f57720s.getPlaybackParams().getPitch());
            this.f57710i.m52780a(c4833ph.f57376a);
        }
        this.f57724w = c4833ph;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m51126b(C4318e9 c4318e9, C4743n1 c4743n1) {
        return m51112a(c4318e9, c4743n1) != null;
    }

    /* JADX INFO: renamed from: c */
    private static int m51127c(int i3) {
        int i4 = AbstractC5288xp.f60487a;
        if (i4 <= 28) {
            if (i3 == 7) {
                i3 = 8;
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                i3 = 6;
            }
        }
        if (i4 <= 26 && "fugu".equals(AbstractC5288xp.f60488b) && i3 == 1) {
            i3 = 2;
        }
        return AbstractC5288xp.m53911a(i3);
    }

    /* JADX INFO: renamed from: c */
    private long m51128c(long j3) {
        return j3 + this.f57719r.m51171b(this.f57703b.mo51158b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m51130d(int i3) {
        switch (i3) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m51131d(long j3) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.f57684I.length;
        int i3 = length;
        while (i3 >= 0) {
            if (i3 > 0) {
                byteBuffer = this.f57685J[i3 - 1];
            } else {
                byteBuffer = this.f57686K;
                if (byteBuffer == null) {
                    byteBuffer = InterfaceC4817p1.f57330a;
                }
            }
            if (i3 == length) {
                m51116a(byteBuffer, j3);
            } else {
                InterfaceC4817p1 interfaceC4817p1 = this.f57684I[i3];
                if (i3 > this.f57691P) {
                    interfaceC4817p1.mo46220a(byteBuffer);
                }
                ByteBuffer byteBufferMo50584d = interfaceC4817p1.mo50584d();
                this.f57685J[i3] = byteBufferMo50584d;
                if (byteBufferMo50584d.hasRemaining()) {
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

    /* JADX INFO: renamed from: e */
    private static boolean m51134e(int i3) {
        return (AbstractC5288xp.f60487a >= 24 && i3 == -6) || i3 == -32;
    }

    /* JADX INFO: renamed from: f */
    private boolean m51136f(int i3) {
        return this.f57704c && AbstractC5288xp.m53992f(i3);
    }

    /* JADX INFO: renamed from: k */
    private AudioTrack m51138k() throws InterfaceC4897r1.b {
        try {
            return ((c) AbstractC4198b1.m46363a(this.f57719r)).m51169a(this.f57698W, this.f57721t, this.f57696U);
        } catch (InterfaceC4897r1.b e3) {
            m51147u();
            InterfaceC4897r1.c cVar = this.f57717p;
            if (cVar != null) {
                cVar.mo48510a(e3);
            }
            throw e3;
        }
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
    /* JADX INFO: renamed from: l */
    private boolean m51139l() {
        /*
            r9 = this;
            int r0 = r9.f57691P
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.f57691P = r2
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.f57691P
            com.applovin.impl.p1[] r5 = r9.f57684I
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.mo50585e()
        L1f:
            r9.m51131d(r7)
            boolean r0 = r4.mo50583c()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.f57691P
            int r0 = r0 + r1
            r9.f57691P = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f57688M
            if (r0 == 0) goto L3b
            r9.m51116a(r0, r7)
            java.nio.ByteBuffer r0 = r9.f57688M
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.f57691P = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C4901r5.m51139l():boolean");
    }

    /* JADX INFO: renamed from: m */
    private void m51140m() {
        int i3 = 0;
        while (true) {
            InterfaceC4817p1[] interfaceC4817p1Arr = this.f57684I;
            if (i3 >= interfaceC4817p1Arr.length) {
                return;
            }
            InterfaceC4817p1 interfaceC4817p1 = interfaceC4817p1Arr[i3];
            interfaceC4817p1.mo50581b();
            this.f57685J[i3] = interfaceC4817p1.mo50584d();
            i3++;
        }
    }

    /* JADX INFO: renamed from: n */
    private C4833ph m51141n() {
        return m51142o().f57742a;
    }

    /* JADX INFO: renamed from: o */
    private f m51142o() {
        f fVar = this.f57722u;
        if (fVar != null) {
            return fVar;
        }
        return !this.f57711j.isEmpty() ? (f) this.f57711j.getLast() : this.f57723v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public long m51143q() {
        c cVar = this.f57719r;
        return cVar.f57732c == 0 ? this.f57727z / ((long) cVar.f57731b) : this.f57676A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public long m51144r() {
        c cVar = this.f57719r;
        return cVar.f57732c == 0 ? this.f57677B / ((long) cVar.f57733d) : this.f57678C;
    }

    /* JADX INFO: renamed from: s */
    private void m51145s() throws InterfaceC4897r1.b {
        this.f57709h.block();
        AudioTrack audioTrackM51138k = m51138k();
        this.f57720s = audioTrackM51138k;
        if (m51117a(audioTrackM51138k)) {
            m51123b(this.f57720s);
            if (this.f57713l != 3) {
                AudioTrack audioTrack = this.f57720s;
                C4318e9 c4318e9 = this.f57719r.f57730a;
                audioTrack.setOffloadDelayPadding(c4318e9.f54130C, c4318e9.f54131D);
            }
        }
        this.f57696U = this.f57720s.getAudioSessionId();
        C5153u1 c5153u1 = this.f57710i;
        AudioTrack audioTrack2 = this.f57720s;
        c cVar = this.f57719r;
        c5153u1.m52781a(audioTrack2, cVar.f57732c == 2, cVar.f57736g, cVar.f57733d, cVar.f57737h);
        m51150x();
        int i3 = this.f57697V.f59785a;
        if (i3 != 0) {
            this.f57720s.attachAuxEffect(i3);
            this.f57720s.setAuxEffectSendLevel(this.f57697V.f59786b);
        }
        this.f57681F = true;
    }

    /* JADX INFO: renamed from: t */
    private boolean m51146t() {
        return this.f57720s != null;
    }

    /* JADX INFO: renamed from: u */
    private void m51147u() {
        if (this.f57719r.m51172b()) {
            this.f57700Y = true;
        }
    }

    /* JADX INFO: renamed from: v */
    private void m51148v() {
        if (this.f57693R) {
            return;
        }
        this.f57693R = true;
        this.f57710i.m52784d(m51144r());
        this.f57720s.stop();
        this.f57726y = 0;
    }

    /* JADX INFO: renamed from: w */
    private void m51149w() {
        this.f57727z = 0L;
        this.f57676A = 0L;
        this.f57677B = 0L;
        this.f57678C = 0L;
        this.f57701Z = false;
        this.f57679D = 0;
        this.f57723v = new f(m51141n(), m51153p(), 0L, 0L, null);
        this.f57682G = 0L;
        this.f57722u = null;
        this.f57711j.clear();
        this.f57686K = null;
        this.f57687L = 0;
        this.f57688M = null;
        this.f57693R = false;
        this.f57692Q = false;
        this.f57691P = -1;
        this.f57725x = null;
        this.f57726y = 0;
        this.f57706e.m54527k();
        m51140m();
    }

    /* JADX INFO: renamed from: x */
    private void m51150x() {
        if (m51146t()) {
            if (AbstractC5288xp.f60487a >= 21) {
                m51114a(this.f57720s, this.f57683H);
            } else {
                m51124b(this.f57720s, this.f57683H);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private void m51151y() {
        InterfaceC4817p1[] interfaceC4817p1Arr = this.f57719r.f57738i;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC4817p1 interfaceC4817p1 : interfaceC4817p1Arr) {
            if (interfaceC4817p1.mo46223f()) {
                arrayList.add(interfaceC4817p1);
            } else {
                interfaceC4817p1.mo50581b();
            }
        }
        int size = arrayList.size();
        this.f57684I = (InterfaceC4817p1[]) arrayList.toArray(new InterfaceC4817p1[size]);
        this.f57685J = new ByteBuffer[size];
        m51140m();
    }

    /* JADX INFO: renamed from: z */
    private boolean m51152z() {
        return (this.f57698W || !MimeTypes.AUDIO_RAW.equals(this.f57719r.f57730a.f54146m) || m51136f(this.f57719r.f57730a.f54129B)) ? false : true;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public long mo51077a(boolean z2) {
        if (!m51146t() || this.f57681F) {
            return Long.MIN_VALUE;
        }
        return m51128c(m51120b(Math.min(this.f57710i.m52779a(z2), this.f57719r.m51171b(m51144r()))));
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public C4833ph mo51078a() {
        return this.f57712k ? this.f57724w : m51141n();
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public void mo51079a(float f3) {
        if (this.f57683H != f3) {
            this.f57683H = f3;
            m51150x();
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public void mo51080a(int i3) {
        if (this.f57696U != i3) {
            this.f57696U = i3;
            this.f57695T = i3 != 0;
            mo51089b();
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public void mo51081a(C4318e9 c4318e9, int i3, int[] iArr) throws InterfaceC4897r1.a {
        InterfaceC4817p1[] interfaceC4817p1Arr;
        int iM53958b;
        int iIntValue;
        int iM48535b;
        int i4;
        int i5;
        int i6;
        int[] iArr2;
        if (MimeTypes.AUDIO_RAW.equals(c4318e9.f54146m)) {
            AbstractC4198b1.m46366a(AbstractC5288xp.m53994g(c4318e9.f54129B));
            int iM53958b2 = AbstractC5288xp.m53958b(c4318e9.f54129B, c4318e9.f54159z);
            InterfaceC4817p1[] interfaceC4817p1Arr2 = m51136f(c4318e9.f54129B) ? this.f57708g : this.f57707f;
            this.f57706e.m54525a(c4318e9.f54130C, c4318e9.f54131D);
            if (AbstractC5288xp.f60487a < 21 && c4318e9.f54159z == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i7 = 0; i7 < 6; i7++) {
                    iArr2[i7] = i7;
                }
            } else {
                iArr2 = iArr;
            }
            this.f57705d.m47061a(iArr2);
            InterfaceC4817p1.a aVar = new InterfaceC4817p1.a(c4318e9.f54128A, c4318e9.f54159z, c4318e9.f54129B);
            for (InterfaceC4817p1 interfaceC4817p1 : interfaceC4817p1Arr2) {
                try {
                    InterfaceC4817p1.a aVarMo50579a = interfaceC4817p1.mo50579a(aVar);
                    if (interfaceC4817p1.mo46223f()) {
                        aVar = aVarMo50579a;
                    }
                } catch (InterfaceC4817p1.b e3) {
                    throw new InterfaceC4897r1.a(e3, c4318e9);
                }
            }
            int i8 = aVar.f57334c;
            i5 = aVar.f57332a;
            iIntValue = AbstractC5288xp.m53911a(aVar.f57333b);
            interfaceC4817p1Arr = interfaceC4817p1Arr2;
            iM48535b = i8;
            i6 = iM53958b2;
            iM53958b = AbstractC5288xp.m53958b(i8, aVar.f57333b);
            i4 = 0;
        } else {
            interfaceC4817p1Arr = new InterfaceC4817p1[0];
            int i9 = c4318e9.f54128A;
            iM53958b = -1;
            if (m51118a(c4318e9, this.f57721t)) {
                iM48535b = AbstractC4435hf.m48535b((String) AbstractC4198b1.m46363a((Object) c4318e9.f54146m), c4318e9.f54143j);
                iIntValue = AbstractC5288xp.m53911a(c4318e9.f54159z);
                i4 = 1;
            } else {
                Pair pairM51112a = m51112a(c4318e9, this.f57702a);
                if (pairM51112a == null) {
                    throw new InterfaceC4897r1.a("Unable to configure passthrough for: " + c4318e9, c4318e9);
                }
                int iIntValue2 = ((Integer) pairM51112a.first).intValue();
                iIntValue = ((Integer) pairM51112a.second).intValue();
                iM48535b = iIntValue2;
                i4 = 2;
            }
            i5 = i9;
            i6 = -1;
        }
        if (iM48535b == 0) {
            throw new InterfaceC4897r1.a("Invalid output encoding (mode=" + i4 + ") for: " + c4318e9, c4318e9);
        }
        if (iIntValue == 0) {
            throw new InterfaceC4897r1.a("Invalid output channel config (mode=" + i4 + ") for: " + c4318e9, c4318e9);
        }
        this.f57700Y = false;
        c cVar = new c(c4318e9, i6, i4, iM53958b, i5, iIntValue, iM48535b, i3, this.f57712k, interfaceC4817p1Arr);
        if (m51146t()) {
            this.f57718q = cVar;
        } else {
            this.f57719r = cVar;
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public void mo51082a(C4568l1 c4568l1) {
        if (this.f57721t.equals(c4568l1)) {
            return;
        }
        this.f57721t = c4568l1;
        if (this.f57698W) {
            return;
        }
        mo51089b();
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public void mo51083a(C4833ph c4833ph) {
        C4833ph c4833ph2 = new C4833ph(AbstractC5288xp.m53910a(c4833ph.f57376a, 0.1f, 8.0f), AbstractC5288xp.m53910a(c4833ph.f57377b, 0.1f, 8.0f));
        if (!this.f57712k || AbstractC5288xp.f60487a < 23) {
            m51115a(c4833ph2, m51153p());
        } else {
            m51125b(c4833ph2);
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public void mo51084a(InterfaceC4897r1.c cVar) {
        this.f57717p = cVar;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public void mo51085a(C5190v1 c5190v1) {
        if (this.f57697V.equals(c5190v1)) {
            return;
        }
        int i3 = c5190v1.f59785a;
        float f3 = c5190v1.f59786b;
        AudioTrack audioTrack = this.f57720s;
        if (audioTrack != null) {
            if (this.f57697V.f59785a != i3) {
                audioTrack.attachAuxEffect(i3);
            }
            if (i3 != 0) {
                this.f57720s.setAuxEffectSendLevel(f3);
            }
        }
        this.f57697V = c5190v1;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public boolean mo51086a(C4318e9 c4318e9) {
        return mo51088b(c4318e9) != 0;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: a */
    public boolean mo51087a(ByteBuffer byteBuffer, long j3, int i3) throws Exception {
        ByteBuffer byteBuffer2 = this.f57686K;
        AbstractC4198b1.m46366a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f57718q != null) {
            if (!m51139l()) {
                return false;
            }
            if (this.f57718q.m51170a(this.f57719r)) {
                this.f57719r = this.f57718q;
                this.f57718q = null;
                if (m51117a(this.f57720s) && this.f57713l != 3) {
                    this.f57720s.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f57720s;
                    C4318e9 c4318e9 = this.f57719r.f57730a;
                    audioTrack.setOffloadDelayPadding(c4318e9.f54130C, c4318e9.f54131D);
                    this.f57701Z = true;
                }
            } else {
                m51148v();
                if (mo51095g()) {
                    return false;
                }
                mo51089b();
            }
            m51113a(j3);
        }
        if (!m51146t()) {
            try {
                m51145s();
            } catch (InterfaceC4897r1.b e3) {
                if (e3.f57648b) {
                    throw e3;
                }
                this.f57715n.m51175a(e3);
                return false;
            }
        }
        this.f57715n.m51174a();
        if (this.f57681F) {
            this.f57682G = Math.max(0L, j3);
            this.f57680E = false;
            this.f57681F = false;
            if (this.f57712k && AbstractC5288xp.f60487a >= 23) {
                m51125b(this.f57724w);
            }
            m51113a(j3);
            if (this.f57694S) {
                mo51098j();
            }
        }
        if (!this.f57710i.m52790g(m51144r())) {
            return false;
        }
        if (this.f57686K == null) {
            AbstractC4198b1.m46366a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            c cVar = this.f57719r;
            if (cVar.f57732c != 0 && this.f57679D == 0) {
                int iM51106a = m51106a(cVar.f57736g, byteBuffer);
                this.f57679D = iM51106a;
                if (iM51106a == 0) {
                    return true;
                }
            }
            if (this.f57722u != null) {
                if (!m51139l()) {
                    return false;
                }
                m51113a(j3);
                this.f57722u = null;
            }
            long jM51173d = this.f57682G + this.f57719r.m51173d(m51143q() - this.f57706e.m54526j());
            if (!this.f57680E && Math.abs(jM51173d - j3) > 200000) {
                this.f57717p.mo48510a(new InterfaceC4897r1.d(j3, jM51173d));
                this.f57680E = true;
            }
            if (this.f57680E) {
                if (!m51139l()) {
                    return false;
                }
                long j4 = j3 - jM51173d;
                this.f57682G += j4;
                this.f57680E = false;
                m51113a(j3);
                InterfaceC4897r1.c cVar2 = this.f57717p;
                if (cVar2 != null && j4 != 0) {
                    cVar2.mo48512b();
                }
            }
            if (this.f57719r.f57732c == 0) {
                this.f57727z += (long) byteBuffer.remaining();
            } else {
                this.f57676A += (long) (this.f57679D * i3);
            }
            this.f57686K = byteBuffer;
            this.f57687L = i3;
        }
        m51131d(j3);
        if (!this.f57686K.hasRemaining()) {
            this.f57686K = null;
            this.f57687L = 0;
            return true;
        }
        if (!this.f57710i.m52788f(m51144r())) {
            return false;
        }
        AbstractC4791oc.m50452d("DefaultAudioSink", "Resetting stalled audio track");
        mo51089b();
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: b */
    public int mo51088b(C4318e9 c4318e9) {
        if (!MimeTypes.AUDIO_RAW.equals(c4318e9.f54146m)) {
            return ((this.f57700Y || !m51118a(c4318e9, this.f57721t)) && !m51126b(c4318e9, this.f57702a)) ? 0 : 2;
        }
        if (AbstractC5288xp.m53994g(c4318e9.f54129B)) {
            int i3 = c4318e9.f54129B;
            return (i3 == 2 || (this.f57704c && i3 == 4)) ? 2 : 1;
        }
        AbstractC4791oc.m50452d("DefaultAudioSink", "Invalid PCM encoding: " + c4318e9.f54129B);
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: b */
    public void mo51089b() {
        if (m51146t()) {
            m51149w();
            if (this.f57710i.m52785d()) {
                this.f57720s.pause();
            }
            if (m51117a(this.f57720s)) {
                ((i) AbstractC4198b1.m46363a(this.f57714m)).m51182b(this.f57720s);
            }
            AudioTrack audioTrack = this.f57720s;
            this.f57720s = null;
            if (AbstractC5288xp.f60487a < 21 && !this.f57695T) {
                this.f57696U = 0;
            }
            c cVar = this.f57718q;
            if (cVar != null) {
                this.f57719r = cVar;
                this.f57718q = null;
            }
            this.f57710i.m52789g();
            this.f57709h.close();
            new a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f57716o.m51174a();
        this.f57715n.m51174a();
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: b */
    public void mo51090b(boolean z2) {
        m51115a(m51141n(), z2);
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: c */
    public boolean mo51091c() {
        return !m51146t() || (this.f57692Q && !mo51095g());
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: d */
    public void mo51092d() {
        if (this.f57698W) {
            this.f57698W = false;
            mo51089b();
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: e */
    public void mo51093e() {
        AbstractC4198b1.m46369b(AbstractC5288xp.f60487a >= 21);
        AbstractC4198b1.m46369b(this.f57695T);
        if (this.f57698W) {
            return;
        }
        this.f57698W = true;
        mo51089b();
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: f */
    public void mo51094f() {
        if (!this.f57692Q && m51146t() && m51139l()) {
            m51148v();
            this.f57692Q = true;
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: g */
    public boolean mo51095g() {
        return m51146t() && this.f57710i.m52786e(m51144r());
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: h */
    public void mo51096h() {
        if (AbstractC5288xp.f60487a < 25) {
            mo51089b();
            return;
        }
        this.f57716o.m51174a();
        this.f57715n.m51174a();
        if (m51146t()) {
            m51149w();
            if (this.f57710i.m52785d()) {
                this.f57720s.pause();
            }
            this.f57720s.flush();
            this.f57710i.m52789g();
            C5153u1 c5153u1 = this.f57710i;
            AudioTrack audioTrack = this.f57720s;
            c cVar = this.f57719r;
            c5153u1.m52781a(audioTrack, cVar.f57732c == 2, cVar.f57736g, cVar.f57733d, cVar.f57737h);
            this.f57681F = true;
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: i */
    public void mo51097i() {
        this.f57680E = true;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    /* JADX INFO: renamed from: j */
    public void mo51098j() {
        this.f57694S = true;
        if (m51146t()) {
            this.f57710i.m52791i();
            this.f57720s.play();
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m51153p() {
        return m51142o().f57743b;
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    public void pause() {
        this.f57694S = false;
        if (m51146t() && this.f57710i.m52787f()) {
            this.f57720s.pause();
        }
    }

    @Override // com.applovin.impl.InterfaceC4897r1
    public void reset() {
        mo51089b();
        for (InterfaceC4817p1 interfaceC4817p1 : this.f57707f) {
            interfaceC4817p1.reset();
        }
        for (InterfaceC4817p1 interfaceC4817p2 : this.f57708g) {
            interfaceC4817p2.reset();
        }
        this.f57694S = false;
        this.f57700Y = false;
    }
}
