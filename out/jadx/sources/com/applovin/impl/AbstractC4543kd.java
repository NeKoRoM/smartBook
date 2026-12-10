package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.kd */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4543kd extends AbstractC4311e2 {

    /* JADX INFO: renamed from: I0 */
    private static final byte[] f55796I0 = {0, 0, 1, 103, 66, -64, Ascii.f52493VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.f52489SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.f52480CR, -50, 113, Ascii.CAN, -96, 0, 47, -65, Ascii.f52483FS, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A */
    private final long[] f55797A;

    /* JADX INFO: renamed from: A0 */
    private boolean f55798A0;

    /* JADX INFO: renamed from: B */
    private C4318e9 f55799B;

    /* JADX INFO: renamed from: B0 */
    private boolean f55800B0;

    /* JADX INFO: renamed from: C */
    private C4318e9 f55801C;

    /* JADX INFO: renamed from: C0 */
    private boolean f55802C0;

    /* JADX INFO: renamed from: D */
    private InterfaceC5306y6 f55803D;

    /* JADX INFO: renamed from: D0 */
    private C5344z7 f55804D0;

    /* JADX INFO: renamed from: E */
    private InterfaceC5306y6 f55805E;

    /* JADX INFO: renamed from: E0 */
    protected C4609m5 f55806E0;

    /* JADX INFO: renamed from: F */
    private MediaCrypto f55807F;

    /* JADX INFO: renamed from: F0 */
    private long f55808F0;

    /* JADX INFO: renamed from: G */
    private boolean f55809G;

    /* JADX INFO: renamed from: G0 */
    private long f55810G0;

    /* JADX INFO: renamed from: H */
    private long f55811H;

    /* JADX INFO: renamed from: H0 */
    private int f55812H0;

    /* JADX INFO: renamed from: I */
    private float f55813I;

    /* JADX INFO: renamed from: J */
    private float f55814J;

    /* JADX INFO: renamed from: K */
    private InterfaceC4396gd f55815K;

    /* JADX INFO: renamed from: L */
    private C4318e9 f55816L;

    /* JADX INFO: renamed from: M */
    private MediaFormat f55817M;

    /* JADX INFO: renamed from: N */
    private boolean f55818N;

    /* JADX INFO: renamed from: O */
    private float f55819O;

    /* JADX INFO: renamed from: P */
    private ArrayDeque f55820P;

    /* JADX INFO: renamed from: Q */
    private a f55821Q;

    /* JADX INFO: renamed from: R */
    private C4506jd f55822R;

    /* JADX INFO: renamed from: S */
    private int f55823S;

    /* JADX INFO: renamed from: T */
    private boolean f55824T;

    /* JADX INFO: renamed from: U */
    private boolean f55825U;

    /* JADX INFO: renamed from: V */
    private boolean f55826V;

    /* JADX INFO: renamed from: W */
    private boolean f55827W;

    /* JADX INFO: renamed from: X */
    private boolean f55828X;

    /* JADX INFO: renamed from: Y */
    private boolean f55829Y;

    /* JADX INFO: renamed from: Z */
    private boolean f55830Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f55831a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f55832b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f55833c0;

    /* JADX INFO: renamed from: d0 */
    private C4935s2 f55834d0;

    /* JADX INFO: renamed from: e0 */
    private long f55835e0;

    /* JADX INFO: renamed from: f0 */
    private int f55836f0;

    /* JADX INFO: renamed from: g0 */
    private int f55837g0;

    /* JADX INFO: renamed from: h0 */
    private ByteBuffer f55838h0;

    /* JADX INFO: renamed from: i0 */
    private boolean f55839i0;

    /* JADX INFO: renamed from: j0 */
    private boolean f55840j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f55841k0;

    /* JADX INFO: renamed from: l0 */
    private boolean f55842l0;

    /* JADX INFO: renamed from: m0 */
    private boolean f55843m0;

    /* JADX INFO: renamed from: n */
    private final InterfaceC4396gd.b f55844n;

    /* JADX INFO: renamed from: n0 */
    private boolean f55845n0;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4580ld f55846o;

    /* JADX INFO: renamed from: o0 */
    private int f55847o0;

    /* JADX INFO: renamed from: p */
    private final boolean f55848p;

    /* JADX INFO: renamed from: p0 */
    private int f55849p0;

    /* JADX INFO: renamed from: q */
    private final float f55850q;

    /* JADX INFO: renamed from: q0 */
    private int f55851q0;

    /* JADX INFO: renamed from: r */
    private final C4784o5 f55852r;

    /* JADX INFO: renamed from: r0 */
    private boolean f55853r0;

    /* JADX INFO: renamed from: s */
    private final C4784o5 f55854s;

    /* JADX INFO: renamed from: s0 */
    private boolean f55855s0;

    /* JADX INFO: renamed from: t */
    private final C4784o5 f55856t;

    /* JADX INFO: renamed from: t0 */
    private boolean f55857t0;

    /* JADX INFO: renamed from: u */
    private final C4385g2 f55858u;

    /* JADX INFO: renamed from: u0 */
    private long f55859u0;

    /* JADX INFO: renamed from: v */
    private final C4333eo f55860v;

    /* JADX INFO: renamed from: v0 */
    private long f55861v0;

    /* JADX INFO: renamed from: w */
    private final ArrayList f55862w;

    /* JADX INFO: renamed from: w0 */
    private boolean f55863w0;

    /* JADX INFO: renamed from: x */
    private final MediaCodec.BufferInfo f55864x;

    /* JADX INFO: renamed from: x0 */
    private boolean f55865x0;

    /* JADX INFO: renamed from: y */
    private final long[] f55866y;

    /* JADX INFO: renamed from: y0 */
    private boolean f55867y0;

    /* JADX INFO: renamed from: z */
    private final long[] f55868z;

    /* JADX INFO: renamed from: z0 */
    private boolean f55869z0;

    /* JADX INFO: renamed from: com.applovin.impl.kd$a */
    public static class a extends Exception {

        /* JADX INFO: renamed from: a */
        public final String f55870a;

        /* JADX INFO: renamed from: b */
        public final boolean f55871b;

        /* JADX INFO: renamed from: c */
        public final C4506jd f55872c;

        /* JADX INFO: renamed from: d */
        public final String f55873d;

        /* JADX INFO: renamed from: f */
        public final a f55874f;

        public a(C4318e9 c4318e9, Throwable th, boolean z2, int i3) {
            this("Decoder init failed: [" + i3 + "], " + c4318e9, th, c4318e9.f54146m, z2, null, m49309a(i3), null);
        }

        public a(C4318e9 c4318e9, Throwable th, boolean z2, C4506jd c4506jd) {
            this("Decoder init failed: " + c4506jd.f55459a + ", " + c4318e9, th, c4318e9.f54146m, z2, c4506jd, AbstractC5288xp.f60487a >= 21 ? m49310a(th) : null, null);
        }

        private a(String str, Throwable th, String str2, boolean z2, C4506jd c4506jd, String str3, a aVar) {
            super(str, th);
            this.f55870a = str2;
            this.f55871b = z2;
            this.f55872c = c4506jd;
            this.f55873d = str3;
            this.f55874f = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public a m49307a(a aVar) {
            return new a(getMessage(), getCause(), this.f55870a, this.f55871b, this.f55872c, this.f55873d, aVar);
        }

        /* JADX INFO: renamed from: a */
        private static String m49309a(int i3) {
            return "com.applovin.exoplayer2.mediacodec.MediaCodecRenderer_" + (i3 < 0 ? "neg_" : "") + Math.abs(i3);
        }

        /* JADX INFO: renamed from: a */
        private static String m49310a(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    public AbstractC4543kd(int i3, InterfaceC4396gd.b bVar, InterfaceC4580ld interfaceC4580ld, boolean z2, float f3) {
        super(i3);
        this.f55844n = bVar;
        this.f55846o = (InterfaceC4580ld) AbstractC4198b1.m46363a(interfaceC4580ld);
        this.f55848p = z2;
        this.f55850q = f3;
        this.f55852r = C4784o5.m50368i();
        this.f55854s = new C4784o5(0);
        this.f55856t = new C4784o5(2);
        C4385g2 c4385g2 = new C4385g2();
        this.f55858u = c4385g2;
        this.f55860v = new C4333eo();
        this.f55862w = new ArrayList();
        this.f55864x = new MediaCodec.BufferInfo();
        this.f55813I = 1.0f;
        this.f55814J = 1.0f;
        this.f55811H = C16907C.TIME_UNSET;
        this.f55866y = new long[10];
        this.f55868z = new long[10];
        this.f55797A = new long[10];
        this.f55808F0 = C16907C.TIME_UNSET;
        this.f55810G0 = C16907C.TIME_UNSET;
        c4385g2.m50370g(0);
        c4385g2.f57078c.order(ByteOrder.nativeOrder());
        this.f55819O = -1.0f;
        this.f55823S = 0;
        this.f55847o0 = 0;
        this.f55836f0 = -1;
        this.f55837g0 = -1;
        this.f55835e0 = C16907C.TIME_UNSET;
        this.f55859u0 = C16907C.TIME_UNSET;
        this.f55861v0 = C16907C.TIME_UNSET;
        this.f55849p0 = 0;
        this.f55851q0 = 0;
    }

    /* JADX INFO: renamed from: A */
    private void m49244A() {
        this.f55843m0 = false;
        this.f55858u.mo48190b();
        this.f55856t.mo48190b();
        this.f55842l0 = false;
        this.f55841k0 = false;
    }

    /* JADX INFO: renamed from: B */
    private boolean m49245B() {
        if (this.f55853r0) {
            this.f55849p0 = 1;
            if (this.f55825U || this.f55827W) {
                this.f55851q0 = 3;
                return false;
            }
            this.f55851q0 = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    private void m49246C() throws C5344z7 {
        if (!this.f55853r0) {
            m49253T();
        } else {
            this.f55849p0 = 1;
            this.f55851q0 = 3;
        }
    }

    /* JADX INFO: renamed from: D */
    private boolean m49247D() throws C5344z7 {
        if (this.f55853r0) {
            this.f55849p0 = 1;
            if (this.f55825U || this.f55827W) {
                this.f55851q0 = 3;
                return false;
            }
            this.f55851q0 = 2;
        } else {
            m49270b0();
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    private boolean m49248E() throws C5344z7 {
        InterfaceC4396gd interfaceC4396gd = this.f55815K;
        if (interfaceC4396gd == null || this.f55849p0 == 2 || this.f55863w0) {
            return false;
        }
        if (this.f55836f0 < 0) {
            int iMo48179d = interfaceC4396gd.mo48179d();
            this.f55836f0 = iMo48179d;
            if (iMo48179d < 0) {
                return false;
            }
            this.f55854s.f57078c = this.f55815K.mo48166a(iMo48179d);
            this.f55854s.mo48190b();
        }
        if (this.f55849p0 == 1) {
            if (!this.f55833c0) {
                this.f55855s0 = true;
                this.f55815K.mo48168a(this.f55836f0, 0, 0, 0L, 4);
                m49254Y();
            }
            this.f55849p0 = 2;
            return false;
        }
        if (this.f55831a0) {
            this.f55831a0 = false;
            ByteBuffer byteBuffer = this.f55854s.f57078c;
            byte[] bArr = f55796I0;
            byteBuffer.put(bArr);
            this.f55815K.mo48168a(this.f55836f0, 0, bArr.length, 0L, 0);
            m49254Y();
            this.f55853r0 = true;
            return true;
        }
        if (this.f55847o0 == 1) {
            for (int i3 = 0; i3 < this.f55816L.f54148o.size(); i3++) {
                this.f55854s.f57078c.put((byte[]) this.f55816L.f54148o.get(i3));
            }
            this.f55847o0 = 2;
        }
        int iPosition = this.f55854s.f57078c.position();
        C4355f9 c4355f9M47447r = m47447r();
        try {
            int iM47424a = m47424a(c4355f9M47447r, this.f55854s, 0);
            if (mo47440j()) {
                this.f55861v0 = this.f55859u0;
            }
            if (iM47424a == -3) {
                return false;
            }
            if (iM47424a == -5) {
                if (this.f55847o0 == 2) {
                    this.f55854s.mo48190b();
                    this.f55847o0 = 1;
                }
                mo48496a(c4355f9M47447r);
                return true;
            }
            if (this.f55854s.m49371e()) {
                if (this.f55847o0 == 2) {
                    this.f55854s.mo48190b();
                    this.f55847o0 = 1;
                }
                this.f55863w0 = true;
                if (!this.f55853r0) {
                    m49251R();
                    return false;
                }
                try {
                    if (!this.f55833c0) {
                        this.f55855s0 = true;
                        this.f55815K.mo48168a(this.f55836f0, 0, 0, 0L, 4);
                        m49254Y();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e3) {
                    throw m47425a(e3, this.f55799B, AbstractC5117t2.m52557a(e3.getErrorCode()));
                }
            }
            if (!this.f55853r0 && !this.f55854s.m49372f()) {
                this.f55854s.mo48190b();
                if (this.f55847o0 == 2) {
                    this.f55847o0 = 1;
                }
                return true;
            }
            boolean zM50372h = this.f55854s.m50372h();
            if (zM50372h) {
                this.f55854s.f57077b.m54371a(iPosition);
            }
            if (this.f55824T && !zM50372h) {
                AbstractC5315yf.m54159a(this.f55854s.f57078c);
                if (this.f55854s.f57078c.position() == 0) {
                    return true;
                }
                this.f55824T = false;
            }
            C4784o5 c4784o5 = this.f55854s;
            long jM51398a = c4784o5.f57080f;
            C4935s2 c4935s2 = this.f55834d0;
            if (c4935s2 != null) {
                jM51398a = c4935s2.m51398a(this.f55799B, c4784o5);
                this.f55859u0 = Math.max(this.f55859u0, this.f55834d0.m51397a(this.f55799B));
            }
            long j3 = jM51398a;
            if (this.f55854s.m49368d()) {
                this.f55862w.add(Long.valueOf(j3));
            }
            if (this.f55867y0) {
                this.f55860v.m47678a(j3, this.f55799B);
                this.f55867y0 = false;
            }
            this.f55859u0 = Math.max(this.f55859u0, j3);
            this.f55854s.m50369g();
            if (this.f55854s.m49367c()) {
                mo49298a(this.f55854s);
            }
            mo48503b(this.f55854s);
            try {
                if (zM50372h) {
                    this.f55815K.mo48169a(this.f55836f0, 0, this.f55854s.f57077b, j3, 0);
                } else {
                    this.f55815K.mo48168a(this.f55836f0, 0, this.f55854s.f57078c.limit(), j3, 0);
                }
                m49254Y();
                this.f55853r0 = true;
                this.f55847o0 = 0;
                this.f55806E0.f56251c++;
                return true;
            } catch (MediaCodec.CryptoException e4) {
                throw m47425a(e4, this.f55799B, AbstractC5117t2.m52557a(e4.getErrorCode()));
            }
        } catch (C4784o5.a e5) {
            mo48500a(e5);
            m49279e(0);
            m49249F();
            return true;
        }
    }

    /* JADX INFO: renamed from: F */
    private void m49249F() {
        try {
            this.f55815K.mo48176b();
        } finally {
            mo49295W();
        }
    }

    /* JADX INFO: renamed from: O */
    private boolean m49250O() {
        return this.f55837g0 >= 0;
    }

    /* JADX INFO: renamed from: R */
    private void m49251R() throws C5344z7 {
        int i3 = this.f55851q0;
        if (i3 == 1) {
            m49249F();
            return;
        }
        if (i3 == 2) {
            m49249F();
            m49270b0();
        } else if (i3 == 3) {
            m49253T();
        } else {
            this.f55865x0 = true;
            mo48490V();
        }
    }

    /* JADX INFO: renamed from: S */
    private void m49252S() {
        this.f55857t0 = true;
        MediaFormat mediaFormatMo48180e = this.f55815K.mo48180e();
        if (this.f55823S != 0 && mediaFormatMo48180e.getInteger("width") == 32 && mediaFormatMo48180e.getInteger("height") == 32) {
            this.f55832b0 = true;
            return;
        }
        if (this.f55830Z) {
            mediaFormatMo48180e.setInteger("channel-count", 1);
        }
        this.f55817M = mediaFormatMo48180e;
        this.f55818N = true;
    }

    /* JADX INFO: renamed from: T */
    private void m49253T() throws C5344z7 {
        m49294U();
        m49293P();
    }

    /* JADX INFO: renamed from: Y */
    private void m49254Y() {
        this.f55836f0 = -1;
        this.f55854s.f57078c = null;
    }

    /* JADX INFO: renamed from: Z */
    private void m49255Z() {
        this.f55837g0 = -1;
        this.f55838h0 = null;
    }

    /* JADX INFO: renamed from: a */
    private int m49256a(String str) {
        int i3 = AbstractC5288xp.f60487a;
        if (i3 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = AbstractC5288xp.f60490d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i3 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = AbstractC5288xp.f60488b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    private C4539k9 m49257a(InterfaceC5306y6 interfaceC5306y6) throws C5344z7 {
        InterfaceC5304y4 interfaceC5304y4Mo52580f = interfaceC5306y6.mo52580f();
        if (interfaceC5304y4Mo52580f == null || (interfaceC5304y4Mo52580f instanceof C4539k9)) {
            return (C4539k9) interfaceC5304y4Mo52580f;
        }
        throw m47425a(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + interfaceC5304y4Mo52580f), this.f55799B, 6001);
    }

    /* JADX INFO: renamed from: a */
    private void m49258a(MediaCrypto mediaCrypto, boolean z2) throws a {
        if (this.f55820P == null) {
            try {
                List listM49276d = m49276d(z2);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f55820P = arrayDeque;
                if (this.f55848p) {
                    arrayDeque.addAll(listM49276d);
                } else if (!listM49276d.isEmpty()) {
                    this.f55820P.add((C4506jd) listM49276d.get(0));
                }
                this.f55821Q = null;
            } catch (AbstractC4617md.c e3) {
                throw new a(this.f55799B, e3, z2, -49998);
            }
        }
        if (this.f55820P.isEmpty()) {
            throw new a(this.f55799B, (Throwable) null, z2, -49999);
        }
        while (this.f55815K == null) {
            C4506jd c4506jd = (C4506jd) this.f55820P.peekFirst();
            if (!mo49303b(c4506jd)) {
                return;
            }
            try {
                m49259a(c4506jd, mediaCrypto);
            } catch (Exception e4) {
                AbstractC4791oc.m50451c("MediaCodecRenderer", "Failed to initialize decoder: " + c4506jd, e4);
                this.f55820P.removeFirst();
                a aVar = new a(this.f55799B, e4, z2, c4506jd);
                mo48500a(aVar);
                if (this.f55821Q == null) {
                    this.f55821Q = aVar;
                } else {
                    this.f55821Q = this.f55821Q.m49307a(aVar);
                }
                if (this.f55820P.isEmpty()) {
                    throw this.f55821Q;
                }
            }
        }
        this.f55820P = null;
    }

    /* JADX INFO: renamed from: a */
    private void m49259a(C4506jd c4506jd, MediaCrypto mediaCrypto) {
        String str = c4506jd.f55459a;
        int i3 = AbstractC5288xp.f60487a;
        float fMo48491a = i3 < 23 ? -1.0f : mo48491a(this.f55814J, this.f55799B, m47449t());
        float f3 = fMo48491a > this.f55850q ? fMo48491a : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AbstractC4554ko.m49326a("createCodec:" + str);
        InterfaceC4396gd.a aVarMo48495a = mo48495a(c4506jd, this.f55799B, mediaCrypto, f3);
        InterfaceC4396gd interfaceC4396gdMo48185a = (!this.f55798A0 || i3 < 23) ? this.f55844n.mo48185a(aVarMo48495a) : new C4384g1.b(mo47435e(), this.f55800B0, this.f55802C0).mo48185a(aVarMo48495a);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        this.f55815K = interfaceC4396gdMo48185a;
        this.f55822R = c4506jd;
        this.f55819O = f3;
        this.f55816L = this.f55799B;
        this.f55823S = m49256a(str);
        this.f55824T = m49263a(str, this.f55816L);
        this.f55825U = m49282e(str);
        this.f55826V = m49283f(str);
        this.f55827W = m49275c(str);
        this.f55828X = m49278d(str);
        this.f55829Y = m49268b(str);
        this.f55830Z = m49269b(str, this.f55816L);
        this.f55833c0 = m49260a(c4506jd) || mo49289K();
        if (interfaceC4396gdMo48185a.mo48178c()) {
            this.f55845n0 = true;
            this.f55847o0 = 1;
            this.f55831a0 = this.f55823S != 0;
        }
        if ("c2.android.mp3.decoder".equals(c4506jd.f55459a)) {
            this.f55834d0 = new C4935s2();
        }
        if (mo47432b() == 2) {
            this.f55835e0 = SystemClock.elapsedRealtime() + 1000;
        }
        this.f55806E0.f56249a++;
        mo48501a(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49260a(C4506jd c4506jd) {
        String str = c4506jd.f55459a;
        int i3 = AbstractC5288xp.f60487a;
        return (i3 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i3 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i3 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(AbstractC5288xp.f60489c) && "AFTS".equals(AbstractC5288xp.f60490d) && c4506jd.f55465g));
    }

    /* JADX INFO: renamed from: a */
    private boolean m49261a(C4506jd c4506jd, C4318e9 c4318e9, InterfaceC5306y6 interfaceC5306y6, InterfaceC5306y6 interfaceC5306y7) {
        C4539k9 c4539k9M49257a;
        if (interfaceC5306y6 == interfaceC5306y7) {
            return false;
        }
        if (interfaceC5306y7 == null || interfaceC5306y6 == null || AbstractC5288xp.f60487a < 23) {
            return true;
        }
        UUID uuid = AbstractC5117t2.f59163e;
        if (uuid.equals(interfaceC5306y6.mo52579e()) || uuid.equals(interfaceC5306y7.mo52579e()) || (c4539k9M49257a = m49257a(interfaceC5306y7)) == null) {
            return true;
        }
        return !c4506jd.f55465g && (c4539k9M49257a.f55731c ? false : interfaceC5306y7.mo52574a(c4318e9.f54146m));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49262a(IllegalStateException illegalStateException) {
        if (AbstractC5288xp.f60487a >= 21 && m49267b(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49263a(String str, C4318e9 c4318e9) {
        return AbstractC5288xp.f60487a < 21 && c4318e9.f54148o.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* JADX INFO: renamed from: b */
    private void m49264b(C4318e9 c4318e9) {
        m49244A();
        String str = c4318e9.f54146m;
        if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
            this.f55858u.m48191i(32);
        } else {
            this.f55858u.m48191i(1);
        }
        this.f55841k0 = true;
    }

    /* JADX INFO: renamed from: b */
    private void m49265b(InterfaceC5306y6 interfaceC5306y6) {
        s90.m51453a(this.f55803D, interfaceC5306y6);
        this.f55803D = interfaceC5306y6;
    }

    /* JADX INFO: renamed from: b */
    private boolean m49266b(long j3, long j4) throws C5344z7 {
        AbstractC4198b1.m46369b(!this.f55865x0);
        if (this.f55858u.m48195m()) {
            C4385g2 c4385g2 = this.f55858u;
            if (!mo48502a(j3, j4, null, c4385g2.f57078c, this.f55837g0, 0, c4385g2.m48194l(), this.f55858u.m48192j(), this.f55858u.m49368d(), this.f55858u.m49371e(), this.f55801C)) {
                return false;
            }
            mo49305d(this.f55858u.m48193k());
            this.f55858u.mo48190b();
        }
        if (this.f55863w0) {
            this.f55865x0 = true;
            return false;
        }
        if (this.f55842l0) {
            AbstractC4198b1.m46369b(this.f55858u.m48189a(this.f55856t));
            this.f55842l0 = false;
        }
        if (this.f55843m0) {
            if (this.f55858u.m48195m()) {
                return true;
            }
            m49244A();
            this.f55843m0 = false;
            m49293P();
            if (!this.f55841k0) {
                return false;
            }
        }
        m49284z();
        if (this.f55858u.m48195m()) {
            this.f55858u.m50369g();
        }
        return this.f55858u.m48195m() || this.f55863w0 || this.f55843m0;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m49267b(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m49268b(String str) {
        if (AbstractC5288xp.f60487a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(AbstractC5288xp.f60489c)) {
            String str2 = AbstractC5288xp.f60488b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m49269b(String str, C4318e9 c4318e9) {
        return AbstractC5288xp.f60487a <= 18 && c4318e9.f54159z == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* JADX INFO: renamed from: b0 */
    private void m49270b0() throws C5344z7 {
        try {
            this.f55807F.setMediaDrmSession(m49257a(this.f55805E).f55730b);
            m49265b(this.f55805E);
            this.f55849p0 = 0;
            this.f55851q0 = 0;
        } catch (MediaCryptoException e3) {
            throw m47425a(e3, this.f55799B, 6006);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m49271c(InterfaceC5306y6 interfaceC5306y6) {
        s90.m51453a(this.f55805E, interfaceC5306y6);
        this.f55805E = interfaceC5306y6;
    }

    /* JADX INFO: renamed from: c */
    private boolean m49272c(long j3) {
        int size = this.f55862w.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((Long) this.f55862w.get(i3)).longValue() == j3) {
                this.f55862w.remove(i3);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private boolean m49273c(long j3, long j4) throws C5344z7 {
        boolean z2;
        boolean zMo48502a;
        int iMo48165a;
        if (!m49250O()) {
            if (this.f55828X && this.f55855s0) {
                try {
                    iMo48165a = this.f55815K.mo48165a(this.f55864x);
                } catch (IllegalStateException unused) {
                    m49251R();
                    if (this.f55865x0) {
                        m49294U();
                    }
                    return false;
                }
            } else {
                iMo48165a = this.f55815K.mo48165a(this.f55864x);
            }
            if (iMo48165a < 0) {
                if (iMo48165a == -2) {
                    m49252S();
                    return true;
                }
                if (this.f55833c0 && (this.f55863w0 || this.f55849p0 == 2)) {
                    m49251R();
                }
                return false;
            }
            if (this.f55832b0) {
                this.f55832b0 = false;
                this.f55815K.mo48171a(iMo48165a, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f55864x;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m49251R();
                return false;
            }
            this.f55837g0 = iMo48165a;
            ByteBuffer byteBufferMo48175b = this.f55815K.mo48175b(iMo48165a);
            this.f55838h0 = byteBufferMo48175b;
            if (byteBufferMo48175b != null) {
                byteBufferMo48175b.position(this.f55864x.offset);
                ByteBuffer byteBuffer = this.f55838h0;
                MediaCodec.BufferInfo bufferInfo2 = this.f55864x;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f55829Y) {
                MediaCodec.BufferInfo bufferInfo3 = this.f55864x;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j5 = this.f55859u0;
                    if (j5 != C16907C.TIME_UNSET) {
                        bufferInfo3.presentationTimeUs = j5;
                    }
                }
            }
            this.f55839i0 = m49272c(this.f55864x.presentationTimeUs);
            long j6 = this.f55861v0;
            long j7 = this.f55864x.presentationTimeUs;
            this.f55840j0 = j6 == j7;
            m49306f(j7);
        }
        if (this.f55828X && this.f55855s0) {
            try {
                InterfaceC4396gd interfaceC4396gd = this.f55815K;
                ByteBuffer byteBuffer2 = this.f55838h0;
                int i3 = this.f55837g0;
                MediaCodec.BufferInfo bufferInfo4 = this.f55864x;
                z2 = false;
                try {
                    zMo48502a = mo48502a(j3, j4, interfaceC4396gd, byteBuffer2, i3, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f55839i0, this.f55840j0, this.f55801C);
                } catch (IllegalStateException unused2) {
                    m49251R();
                    if (this.f55865x0) {
                        m49294U();
                    }
                    return z2;
                }
            } catch (IllegalStateException unused3) {
                z2 = false;
            }
        } else {
            z2 = false;
            InterfaceC4396gd interfaceC4396gd2 = this.f55815K;
            ByteBuffer byteBuffer3 = this.f55838h0;
            int i4 = this.f55837g0;
            MediaCodec.BufferInfo bufferInfo5 = this.f55864x;
            zMo48502a = mo48502a(j3, j4, interfaceC4396gd2, byteBuffer3, i4, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f55839i0, this.f55840j0, this.f55801C);
        }
        if (zMo48502a) {
            mo49305d(this.f55864x.presentationTimeUs);
            boolean z3 = (this.f55864x.flags & 4) != 0;
            m49255Z();
            if (!z3) {
                return true;
            }
            m49251R();
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m49274c(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m49275c(String str) {
        int i3 = AbstractC5288xp.f60487a;
        if (i3 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i3 <= 19) {
                String str2 = AbstractC5288xp.f60488b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private List m49276d(boolean z2) {
        List listMo48498a = mo48498a(this.f55846o, this.f55799B, z2);
        if (listMo48498a.isEmpty() && z2) {
            listMo48498a = mo48498a(this.f55846o, this.f55799B, false);
            if (!listMo48498a.isEmpty()) {
                AbstractC4791oc.m50452d("MediaCodecRenderer", "Drm session requires secure decoder for " + this.f55799B.f54146m + ", but no secure decoder available. Trying to proceed with " + listMo48498a + ".");
            }
        }
        return listMo48498a;
    }

    /* JADX INFO: renamed from: d */
    protected static boolean m49277d(C4318e9 c4318e9) {
        int i3 = c4318e9.f54133F;
        return i3 == 0 || i3 == 2;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m49278d(String str) {
        return AbstractC5288xp.f60487a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: e */
    private boolean m49279e(int i3) throws C5344z7 {
        C4355f9 c4355f9M47447r = m47447r();
        this.f55852r.mo48190b();
        int iM47424a = m47424a(c4355f9M47447r, this.f55852r, i3 | 4);
        if (iM47424a == -5) {
            mo48496a(c4355f9M47447r);
            return true;
        }
        if (iM47424a != -4 || !this.f55852r.m49371e()) {
            return false;
        }
        this.f55863w0 = true;
        m49251R();
        return false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m49280e(long j3) {
        return this.f55811H == C16907C.TIME_UNSET || SystemClock.elapsedRealtime() - j3 < this.f55811H;
    }

    /* JADX INFO: renamed from: e */
    private boolean m49281e(C4318e9 c4318e9) throws C5344z7 {
        if (AbstractC5288xp.f60487a >= 23 && this.f55815K != null && this.f55851q0 != 3 && mo47432b() != 0) {
            float fMo48491a = mo48491a(this.f55814J, c4318e9, m47449t());
            float f3 = this.f55819O;
            if (f3 == fMo48491a) {
                return true;
            }
            if (fMo48491a == -1.0f) {
                m49246C();
                return false;
            }
            if (f3 == -1.0f && fMo48491a <= this.f55850q) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo48491a);
            this.f55815K.mo48172a(bundle);
            this.f55819O = fMo48491a;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m49282e(String str) {
        int i3 = AbstractC5288xp.f60487a;
        return i3 < 18 || (i3 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i3 == 19 && AbstractC5288xp.f60490d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* JADX INFO: renamed from: f */
    private static boolean m49283f(String str) {
        return AbstractC5288xp.f60487a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: z */
    private void m49284z() throws C5344z7 {
        AbstractC4198b1.m46369b(!this.f55863w0);
        C4355f9 c4355f9M47447r = m47447r();
        this.f55856t.mo48190b();
        do {
            this.f55856t.mo48190b();
            int iM47424a = m47424a(c4355f9M47447r, this.f55856t, 0);
            if (iM47424a == -5) {
                mo48496a(c4355f9M47447r);
                return;
            }
            if (iM47424a != -4) {
                if (iM47424a != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f55856t.m49371e()) {
                    this.f55863w0 = true;
                    return;
                }
                if (this.f55867y0) {
                    C4318e9 c4318e9 = (C4318e9) AbstractC4198b1.m46363a(this.f55799B);
                    this.f55801C = c4318e9;
                    mo48499a(c4318e9, (MediaFormat) null);
                    this.f55867y0 = false;
                }
                this.f55856t.m50369g();
            }
        } while (this.f55858u.m48189a(this.f55856t));
        this.f55842l0 = true;
    }

    /* JADX INFO: renamed from: G */
    protected final boolean m49285G() throws C5344z7 {
        boolean zM49286H = m49286H();
        if (zM49286H) {
            m49293P();
        }
        return zM49286H;
    }

    /* JADX INFO: renamed from: H */
    protected boolean m49286H() {
        if (this.f55815K == null) {
            return false;
        }
        if (this.f55851q0 == 3 || this.f55825U || ((this.f55826V && !this.f55857t0) || (this.f55827W && this.f55855s0))) {
            m49294U();
            return true;
        }
        m49249F();
        return false;
    }

    /* JADX INFO: renamed from: I */
    protected final InterfaceC4396gd m49287I() {
        return this.f55815K;
    }

    /* JADX INFO: renamed from: J */
    protected final C4506jd m49288J() {
        return this.f55822R;
    }

    /* JADX INFO: renamed from: K */
    protected boolean mo49289K() {
        return false;
    }

    /* JADX INFO: renamed from: L */
    protected final MediaFormat m49290L() {
        return this.f55817M;
    }

    /* JADX INFO: renamed from: M */
    protected final long m49291M() {
        return this.f55810G0;
    }

    /* JADX INFO: renamed from: N */
    protected float m49292N() {
        return this.f55813I;
    }

    /* JADX INFO: renamed from: P */
    protected final void m49293P() throws C5344z7 {
        C4318e9 c4318e9;
        if (this.f55815K != null || this.f55841k0 || (c4318e9 = this.f55799B) == null) {
            return;
        }
        if (this.f55805E == null && mo48504c(c4318e9)) {
            m49264b(this.f55799B);
            return;
        }
        m49265b(this.f55805E);
        String str = this.f55799B.f54146m;
        InterfaceC5306y6 interfaceC5306y6 = this.f55803D;
        if (interfaceC5306y6 != null) {
            if (this.f55807F == null) {
                C4539k9 c4539k9M49257a = m49257a(interfaceC5306y6);
                if (c4539k9M49257a != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(c4539k9M49257a.f55729a, c4539k9M49257a.f55730b);
                        this.f55807F = mediaCrypto;
                        this.f55809G = !c4539k9M49257a.f55731c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e3) {
                        throw m47425a(e3, this.f55799B, 6006);
                    }
                } else if (this.f55803D.getError() == null) {
                    return;
                }
            }
            if (C4539k9.f55728d) {
                int iMo52575b = this.f55803D.mo52575b();
                if (iMo52575b == 1) {
                    InterfaceC5306y6.a aVar = (InterfaceC5306y6.a) AbstractC4198b1.m46363a(this.f55803D.getError());
                    throw m47425a(aVar, this.f55799B, aVar.f60626a);
                }
                if (iMo52575b != 4) {
                    return;
                }
            }
        }
        try {
            m49258a(this.f55807F, this.f55809G);
        } catch (a e4) {
            throw m47425a(e4, this.f55799B, 4001);
        }
    }

    /* JADX INFO: renamed from: Q */
    protected void mo48489Q() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U */
    protected void m49294U() {
        try {
            InterfaceC4396gd interfaceC4396gd = this.f55815K;
            if (interfaceC4396gd != null) {
                interfaceC4396gd.mo48167a();
                this.f55806E0.f56250b++;
                mo48506g(this.f55822R.f55459a);
            }
            this.f55815K = null;
            try {
                MediaCrypto mediaCrypto = this.f55807F;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f55807F = null;
                m49265b((InterfaceC5306y6) null);
                m49296X();
            }
        } catch (Throwable th) {
            this.f55815K = null;
            try {
                MediaCrypto mediaCrypto2 = this.f55807F;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f55807F = null;
                m49265b((InterfaceC5306y6) null);
                m49296X();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    protected void mo48490V() {
    }

    /* JADX INFO: renamed from: W */
    protected void mo49295W() {
        m49254Y();
        m49255Z();
        this.f55835e0 = C16907C.TIME_UNSET;
        this.f55855s0 = false;
        this.f55853r0 = false;
        this.f55831a0 = false;
        this.f55832b0 = false;
        this.f55839i0 = false;
        this.f55840j0 = false;
        this.f55862w.clear();
        this.f55859u0 = C16907C.TIME_UNSET;
        this.f55861v0 = C16907C.TIME_UNSET;
        C4935s2 c4935s2 = this.f55834d0;
        if (c4935s2 != null) {
            c4935s2.m51399a();
        }
        this.f55849p0 = 0;
        this.f55851q0 = 0;
        this.f55847o0 = this.f55845n0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: X */
    protected void m49296X() {
        mo49295W();
        this.f55804D0 = null;
        this.f55834d0 = null;
        this.f55820P = null;
        this.f55822R = null;
        this.f55816L = null;
        this.f55817M = null;
        this.f55818N = false;
        this.f55857t0 = false;
        this.f55819O = -1.0f;
        this.f55823S = 0;
        this.f55824T = false;
        this.f55825U = false;
        this.f55826V = false;
        this.f55827W = false;
        this.f55828X = false;
        this.f55829Y = false;
        this.f55830Z = false;
        this.f55833c0 = false;
        this.f55845n0 = false;
        this.f55847o0 = 0;
        this.f55809G = false;
    }

    /* JADX INFO: renamed from: a */
    protected abstract float mo48491a(float f3, C4318e9 c4318e9, C4318e9[] c4318e9Arr);

    @Override // com.applovin.impl.InterfaceC4914ri
    /* JADX INFO: renamed from: a */
    public final int mo46703a(C4318e9 c4318e9) throws C5344z7 {
        try {
            return mo48493a(this.f55846o, c4318e9);
        } catch (AbstractC4617md.c e3) {
            throw m47425a(e3, c4318e9, 4002);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract int mo48493a(InterfaceC4580ld interfaceC4580ld, C4318e9 c4318e9);

    /* JADX INFO: renamed from: a */
    protected abstract InterfaceC4396gd.a mo48495a(C4506jd c4506jd, C4318e9 c4318e9, MediaCrypto mediaCrypto, float f3);

    /* JADX INFO: renamed from: a */
    protected C4470id mo49297a(Throwable th, C4506jd c4506jd) {
        return new C4470id(th, c4506jd);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX INFO: renamed from: a */
    protected C4821p5 mo48496a(C4355f9 c4355f9) throws C5344z7 {
        int i3;
        boolean z2 = true;
        this.f55867y0 = true;
        C4318e9 c4318e9 = (C4318e9) AbstractC4198b1.m46363a(c4355f9.f54389b);
        if (c4318e9.f54146m == null) {
            throw m47425a(new IllegalArgumentException(), c4318e9, 4005);
        }
        m49271c(c4355f9.f54388a);
        this.f55799B = c4318e9;
        if (this.f55841k0) {
            this.f55843m0 = true;
            return null;
        }
        InterfaceC4396gd interfaceC4396gd = this.f55815K;
        if (interfaceC4396gd == null) {
            this.f55820P = null;
            m49293P();
            return null;
        }
        C4506jd c4506jd = this.f55822R;
        C4318e9 c4318e10 = this.f55816L;
        if (m49261a(c4506jd, c4318e9, this.f55803D, this.f55805E)) {
            m49246C();
            return new C4821p5(c4506jd.f55459a, c4318e10, c4318e9, 0, 128);
        }
        boolean z3 = this.f55805E != this.f55803D;
        AbstractC4198b1.m46369b(!z3 || AbstractC5288xp.f60487a >= 23);
        C4821p5 c4821p5Mo48497a = mo48497a(c4506jd, c4318e10, c4318e9);
        int i4 = c4821p5Mo48497a.f57346d;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    if (m49281e(c4318e9)) {
                        this.f55816L = c4318e9;
                        if (z3 && !m49247D()) {
                            i3 = 2;
                        }
                    } else {
                        i3 = 16;
                    }
                } else if (m49281e(c4318e9)) {
                    this.f55845n0 = true;
                    this.f55847o0 = 1;
                    int i5 = this.f55823S;
                    if (i5 != 2 && (i5 != 1 || c4318e9.f54151r != c4318e10.f54151r || c4318e9.f54152s != c4318e10.f54152s)) {
                        z2 = false;
                    }
                    this.f55831a0 = z2;
                    this.f55816L = c4318e9;
                    if (z3 && !m49247D()) {
                        i3 = 2;
                    }
                } else {
                    i3 = 16;
                }
            } else if (m49281e(c4318e9)) {
                this.f55816L = c4318e9;
                if (!z3 ? !m49245B() : !m49247D()) {
                    i3 = 2;
                }
            } else {
                i3 = 16;
            }
            return (c4821p5Mo48497a.f57346d != 0 || (this.f55815K == interfaceC4396gd && this.f55851q0 != 3)) ? c4821p5Mo48497a : new C4821p5(c4506jd.f55459a, c4318e10, c4318e9, 0, i3);
        }
        m49246C();
        i3 = 0;
        if (c4821p5Mo48497a.f57346d != 0) {
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract C4821p5 mo48497a(C4506jd c4506jd, C4318e9 c4318e9, C4318e9 c4318e10);

    /* JADX INFO: renamed from: a */
    protected abstract List mo48498a(InterfaceC4580ld interfaceC4580ld, C4318e9 c4318e9, boolean z2);

    @Override // com.applovin.impl.AbstractC4311e2, com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public void mo47427a(float f3, float f4) throws C5344z7 {
        this.f55813I = f3;
        this.f55814J = f4;
        m49281e(this.f55816L);
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public void mo46704a(long j3, long j4) throws C5344z7 {
        boolean z2 = false;
        if (this.f55869z0) {
            this.f55869z0 = false;
            m49251R();
        }
        C5344z7 c5344z7 = this.f55804D0;
        if (c5344z7 != null) {
            this.f55804D0 = null;
            throw c5344z7;
        }
        try {
            if (this.f55865x0) {
                mo48490V();
                return;
            }
            if (this.f55799B != null || m49279e(2)) {
                m49293P();
                if (this.f55841k0) {
                    AbstractC4554ko.m49326a("bypassRender");
                    while (m49266b(j3, j4)) {
                    }
                    AbstractC4554ko.m49325a();
                } else if (this.f55815K != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    AbstractC4554ko.m49326a("drainAndFeed");
                    while (m49273c(j3, j4) && m49280e(jElapsedRealtime)) {
                    }
                    while (m49248E() && m49280e(jElapsedRealtime)) {
                    }
                    AbstractC4554ko.m49325a();
                } else {
                    this.f55806E0.f56252d += m47433b(j3);
                    m49279e(1);
                }
                this.f55806E0.m49661a();
            }
        } catch (IllegalStateException e3) {
            if (!m49262a(e3)) {
                throw e3;
            }
            mo48500a((Exception) e3);
            if (AbstractC5288xp.f60487a >= 21 && m49274c(e3)) {
                z2 = true;
            }
            if (z2) {
                m49294U();
            }
            throw m47426a(mo49297a(e3, m49288J()), this.f55799B, z2, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
        }
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46705a(long j3, boolean z2) throws C5344z7 {
        this.f55863w0 = false;
        this.f55865x0 = false;
        this.f55869z0 = false;
        if (this.f55841k0) {
            this.f55858u.mo48190b();
            this.f55856t.mo48190b();
            this.f55842l0 = false;
        } else {
            m49285G();
        }
        if (this.f55860v.m47682e() > 0) {
            this.f55867y0 = true;
        }
        this.f55860v.m47677a();
        int i3 = this.f55812H0;
        if (i3 != 0) {
            int i4 = i3 - 1;
            this.f55810G0 = this.f55868z[i4];
            this.f55808F0 = this.f55866y[i4];
            this.f55812H0 = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo48499a(C4318e9 c4318e9, MediaFormat mediaFormat);

    /* JADX INFO: renamed from: a */
    protected void mo49298a(C4784o5 c4784o5) {
    }

    /* JADX INFO: renamed from: a */
    protected final void m49299a(C5344z7 c5344z7) {
        this.f55804D0 = c5344z7;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo48500a(Exception exc);

    /* JADX INFO: renamed from: a */
    protected abstract void mo48501a(String str, long j3, long j4);

    /* JADX INFO: renamed from: a */
    public void m49300a(boolean z2) {
        this.f55798A0 = z2;
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo47430a(boolean z2, boolean z3) {
        this.f55806E0 = new C4609m5();
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46706a(C4318e9[] c4318e9Arr, long j3, long j4) {
        if (this.f55810G0 == C16907C.TIME_UNSET) {
            AbstractC4198b1.m46369b(this.f55808F0 == C16907C.TIME_UNSET);
            this.f55808F0 = j3;
            this.f55810G0 = j4;
            return;
        }
        int i3 = this.f55812H0;
        if (i3 == this.f55868z.length) {
            AbstractC4791oc.m50452d("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.f55868z[this.f55812H0 - 1]);
        } else {
            this.f55812H0 = i3 + 1;
        }
        long[] jArr = this.f55866y;
        int i4 = this.f55812H0 - 1;
        jArr[i4] = j3;
        this.f55868z[i4] = j4;
        this.f55797A[i4] = this.f55859u0;
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo48502a(long j3, long j4, InterfaceC4396gd interfaceC4396gd, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, C4318e9 c4318e9);

    /* JADX INFO: renamed from: a0 */
    protected final void m49301a0() {
        this.f55869z0 = true;
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo48503b(C4784o5 c4784o5);

    /* JADX INFO: renamed from: b */
    public void m49302b(boolean z2) {
        this.f55800B0 = z2;
    }

    /* JADX INFO: renamed from: b */
    protected boolean mo49303b(C4506jd c4506jd) {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m49304c(boolean z2) {
        this.f55802C0 = z2;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: c */
    public boolean mo46708c() {
        return this.f55865x0;
    }

    /* JADX INFO: renamed from: c */
    protected boolean mo48504c(C4318e9 c4318e9) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    protected void mo49305d(long j3) {
        while (true) {
            int i3 = this.f55812H0;
            if (i3 == 0 || j3 < this.f55797A[0]) {
                return;
            }
            long[] jArr = this.f55866y;
            this.f55808F0 = jArr[0];
            this.f55810G0 = this.f55868z[0];
            int i4 = i3 - 1;
            this.f55812H0 = i4;
            System.arraycopy(jArr, 1, jArr, 0, i4);
            long[] jArr2 = this.f55868z;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f55812H0);
            long[] jArr3 = this.f55797A;
            System.arraycopy(jArr3, 1, jArr3, 0, this.f55812H0);
            mo48489Q();
        }
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: d */
    public boolean mo46709d() {
        return this.f55799B != null && (m47450u() || m49250O() || (this.f55835e0 != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() < this.f55835e0));
    }

    /* JADX INFO: renamed from: f */
    protected final void m49306f(long j3) {
        C4318e9 c4318e9 = (C4318e9) this.f55860v.m47681c(j3);
        if (c4318e9 == null && this.f55818N) {
            c4318e9 = (C4318e9) this.f55860v.m47680c();
        }
        if (c4318e9 != null) {
            this.f55801C = c4318e9;
        } else if (!this.f55818N || this.f55801C == null) {
            return;
        }
        mo48499a(this.f55801C, this.f55817M);
        this.f55818N = false;
    }

    /* JADX INFO: renamed from: g */
    protected abstract void mo48506g(String str);

    @Override // com.applovin.impl.AbstractC4311e2, com.applovin.impl.InterfaceC4914ri
    /* JADX INFO: renamed from: m */
    public final int mo47443m() {
        return 8;
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: v */
    protected void mo46710v() {
        this.f55799B = null;
        this.f55808F0 = C16907C.TIME_UNSET;
        this.f55810G0 = C16907C.TIME_UNSET;
        this.f55812H0 = 0;
        m49286H();
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: w */
    protected void mo47451w() {
        try {
            m49244A();
            m49294U();
        } finally {
            m49271c((InterfaceC5306y6) null);
        }
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: x */
    protected void mo47452x() {
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: y */
    protected void mo47453y() {
    }
}
