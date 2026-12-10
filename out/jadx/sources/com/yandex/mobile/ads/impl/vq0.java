package com.yandex.mobile.ads.impl;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.drm.AbstractC17605z;
import com.monetization.ads.exo.drm.InterfaceC17575e;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes11.dex */
public abstract class vq0 extends AbstractC22319qi {

    /* JADX INFO: renamed from: F0 */
    private static final wq0 f160154F0 = gg1.m136694f();

    /* JADX INFO: renamed from: G0 */
    private static final byte[] f160155G0 = {0, 0, 1, 103, 66, -64, Ascii.f52493VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.f52489SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.f52480CR, -50, 113, Ascii.CAN, -96, 0, 47, -65, Ascii.f52483FS, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A */
    private final long[] f160156A;

    /* JADX INFO: renamed from: A0 */
    @Nullable
    private t20 f160157A0;

    /* JADX INFO: renamed from: B */
    @Nullable
    private k80 f160158B;

    /* JADX INFO: renamed from: B0 */
    protected C21297aw f160159B0;

    /* JADX INFO: renamed from: C */
    @Nullable
    private k80 f160160C;

    /* JADX INFO: renamed from: C0 */
    private long f160161C0;

    /* JADX INFO: renamed from: D */
    @Nullable
    private InterfaceC17575e f160162D;

    /* JADX INFO: renamed from: D0 */
    private long f160163D0;

    /* JADX INFO: renamed from: E */
    @Nullable
    private InterfaceC17575e f160164E;

    /* JADX INFO: renamed from: E0 */
    private int f160165E0;

    /* JADX INFO: renamed from: F */
    @Nullable
    private MediaCrypto f160166F;

    /* JADX INFO: renamed from: G */
    private boolean f160167G;

    /* JADX INFO: renamed from: H */
    private long f160168H;

    /* JADX INFO: renamed from: I */
    private float f160169I;

    /* JADX INFO: renamed from: J */
    private float f160170J;

    /* JADX INFO: renamed from: K */
    @Nullable
    private pq0 f160171K;

    /* JADX INFO: renamed from: L */
    @Nullable
    private k80 f160172L;

    /* JADX INFO: renamed from: M */
    @Nullable
    private MediaFormat f160173M;

    /* JADX INFO: renamed from: N */
    private boolean f160174N;

    /* JADX INFO: renamed from: O */
    private float f160175O;

    /* JADX INFO: renamed from: P */
    @Nullable
    private ArrayDeque<tq0> f160176P;

    /* JADX INFO: renamed from: Q */
    @Nullable
    private C22647b f160177Q;

    /* JADX INFO: renamed from: R */
    @Nullable
    private tq0 f160178R;

    /* JADX INFO: renamed from: S */
    private int f160179S;

    /* JADX INFO: renamed from: T */
    private boolean f160180T;

    /* JADX INFO: renamed from: U */
    private boolean f160181U;

    /* JADX INFO: renamed from: V */
    private boolean f160182V;

    /* JADX INFO: renamed from: W */
    private boolean f160183W;

    /* JADX INFO: renamed from: X */
    private boolean f160184X;

    /* JADX INFO: renamed from: Y */
    private boolean f160185Y;

    /* JADX INFO: renamed from: Z */
    private boolean f160186Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f160187a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f160188b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f160189c0;

    /* JADX INFO: renamed from: d0 */
    @Nullable
    private C22009lk f160190d0;

    /* JADX INFO: renamed from: e0 */
    private long f160191e0;

    /* JADX INFO: renamed from: f0 */
    private int f160192f0;

    /* JADX INFO: renamed from: g0 */
    private int f160193g0;

    /* JADX INFO: renamed from: h0 */
    @Nullable
    private ByteBuffer f160194h0;

    /* JADX INFO: renamed from: i0 */
    private boolean f160195i0;

    /* JADX INFO: renamed from: j0 */
    private boolean f160196j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f160197k0;

    /* JADX INFO: renamed from: l0 */
    private boolean f160198l0;

    /* JADX INFO: renamed from: m0 */
    private boolean f160199m0;

    /* JADX INFO: renamed from: n */
    private final pq0.InterfaceC22263b f160200n;

    /* JADX INFO: renamed from: n0 */
    private boolean f160201n0;

    /* JADX INFO: renamed from: o */
    private final xq0 f160202o;

    /* JADX INFO: renamed from: o0 */
    private int f160203o0;

    /* JADX INFO: renamed from: p */
    private final boolean f160204p;

    /* JADX INFO: renamed from: p0 */
    private int f160205p0;

    /* JADX INFO: renamed from: q */
    private final float f160206q;

    /* JADX INFO: renamed from: q0 */
    private int f160207q0;

    /* JADX INFO: renamed from: r */
    private final C21434cw f160208r;

    /* JADX INFO: renamed from: r0 */
    private boolean f160209r0;

    /* JADX INFO: renamed from: s */
    private final C21434cw f160210s;

    /* JADX INFO: renamed from: s0 */
    private boolean f160211s0;

    /* JADX INFO: renamed from: t */
    private final C21434cw f160212t;

    /* JADX INFO: renamed from: t0 */
    private boolean f160213t0;

    /* JADX INFO: renamed from: u */
    private final C22763xi f160214u;

    /* JADX INFO: renamed from: u0 */
    private long f160215u0;

    /* JADX INFO: renamed from: v */
    private final by1<k80> f160216v;

    /* JADX INFO: renamed from: v0 */
    private long f160217v0;

    /* JADX INFO: renamed from: w */
    private final ArrayList<Long> f160218w;

    /* JADX INFO: renamed from: w0 */
    private boolean f160219w0;

    /* JADX INFO: renamed from: x */
    private final MediaCodec.BufferInfo f160220x;

    /* JADX INFO: renamed from: x0 */
    private boolean f160221x0;

    /* JADX INFO: renamed from: y */
    private final long[] f160222y;

    /* JADX INFO: renamed from: y0 */
    private boolean f160223y0;

    /* JADX INFO: renamed from: z */
    private final long[] f160224z;

    /* JADX INFO: renamed from: z0 */
    private boolean f160225z0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vq0$a */
    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static final class C22646a {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m142211a(pq0.C22262a c22262a, lc1 lc1Var) {
            LogSessionId logSessionIdM138513a = lc1Var.m138513a();
            if (logSessionIdM138513a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            c22262a.f156824b.setString("log-session-id", logSessionIdM138513a.getStringId());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vq0$b */
    /* JADX INFO: loaded from: classes.dex */
    public static class C22647b extends Exception {

        /* JADX INFO: renamed from: b */
        public final String f160226b;

        /* JADX INFO: renamed from: c */
        public final boolean f160227c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public final tq0 f160228d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public final String f160229e;

        public C22647b(int i3, k80 k80Var, @Nullable br0.C21363b c21363b, boolean z2) {
            this("Decoder init failed: [" + i3 + "], " + k80Var, c21363b, k80Var.f154455m, z2, null, m142212a(i3));
        }

        private C22647b(String str, @Nullable Throwable th, String str2, boolean z2, @Nullable tq0 tq0Var, @Nullable String str3) {
            super(str, th);
            this.f160226b = str2;
            this.f160227c = z2;
            this.f160228d = tq0Var;
            this.f160229e = str3;
        }

        /* JADX INFO: renamed from: a */
        private static String m142212a(int i3) {
            return "com.monetization.ads.exoplayer2.mediacodec.MediaCodecRenderer_" + (i3 < 0 ? "neg_" : "") + Math.abs(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Nullable
        @RequiresApi
        /* JADX INFO: renamed from: a */
        public static String m142213a(@Nullable Exception exc) {
            if (exc instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) exc).getDiagnosticInfo();
            }
            return null;
        }
    }

    public vq0(int i3, C22026lx c22026lx, xq0 xq0Var, float f3) {
        super(i3);
        this.f160200n = c22026lx;
        this.f160202o = (xq0) C21988le.m138527a(xq0Var);
        this.f160204p = false;
        this.f160206q = f3;
        this.f160208r = C21434cw.m135086j();
        this.f160210s = new C21434cw(0);
        this.f160212t = new C21434cw(2);
        C22763xi c22763xi = new C22763xi();
        this.f160214u = c22763xi;
        this.f160216v = new by1<>();
        this.f160218w = new ArrayList<>();
        this.f160220x = new MediaCodec.BufferInfo();
        this.f160169I = 1.0f;
        this.f160170J = 1.0f;
        this.f160168H = C16907C.TIME_UNSET;
        this.f160222y = new long[10];
        this.f160224z = new long[10];
        this.f160156A = new long[10];
        this.f160161C0 = C16907C.TIME_UNSET;
        this.f160163D0 = C16907C.TIME_UNSET;
        c22763xi.m135087e(0);
        c22763xi.f151161d.order(ByteOrder.nativeOrder());
        this.f160175O = -1.0f;
        this.f160179S = 0;
        this.f160203o0 = 0;
        this.f160192f0 = -1;
        this.f160193g0 = -1;
        this.f160191e0 = C16907C.TIME_UNSET;
        this.f160215u0 = C16907C.TIME_UNSET;
        this.f160217v0 = C16907C.TIME_UNSET;
        this.f160205p0 = 0;
        this.f160207q0 = 0;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x026d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0270  */
    /* JADX WARN: Code duplicated, block: B:147:0x0273  */
    /* JADX WARN: Code duplicated, block: B:74:0x012a  */
    /* JADX WARN: Code duplicated, block: B:75:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX INFO: renamed from: A */
    private boolean m142184A() throws t20 {
        int i3;
        int i4;
        pq0 pq0Var = this.f160171K;
        if (pq0Var == null || this.f160205p0 == 2 || this.f160219w0) {
            return false;
        }
        if (this.f160192f0 < 0) {
            int iMo138192b = pq0Var.mo138192b();
            this.f160192f0 = iMo138192b;
            if (iMo138192b < 0) {
                return false;
            }
            this.f160210s.f151161d = this.f160171K.mo138193b(iMo138192b);
            this.f160210s.mo134512b();
        }
        if (this.f160205p0 == 1) {
            if (!this.f160189c0) {
                this.f160211s0 = true;
                this.f160171K.mo138185a(this.f160192f0, 0, 0L, 4);
                this.f160192f0 = -1;
                this.f160210s.f151161d = null;
            }
            this.f160205p0 = 2;
            return false;
        }
        if (this.f160187a0) {
            this.f160187a0 = false;
            ByteBuffer byteBuffer = this.f160210s.f151161d;
            byte[] bArr = f160155G0;
            byteBuffer.put(bArr);
            this.f160171K.mo138185a(this.f160192f0, bArr.length, 0L, 0);
            this.f160192f0 = -1;
            this.f160210s.f151161d = null;
            this.f160209r0 = true;
            return true;
        }
        if (this.f160203o0 == 1) {
            for (int i5 = 0; i5 < this.f160172L.f154457o.size(); i5++) {
                this.f160210s.f151161d.put(this.f160172L.f154457o.get(i5));
            }
            this.f160203o0 = 2;
        }
        int iPosition = this.f160210s.f151161d.position();
        l80 l80VarM140076q = m140076q();
        try {
            int iM140071a = m140071a(l80VarM140076q, this.f160210s, 0);
            if (mo139147e()) {
                this.f160217v0 = this.f160215u0;
            }
            if (iM140071a == -3) {
                return false;
            }
            if (iM140071a == -5) {
                if (this.f160203o0 == 2) {
                    this.f160210s.mo134512b();
                    this.f160203o0 = 1;
                }
                mo135923a(l80VarM140076q);
                return true;
            }
            if (this.f160210s.m134519f()) {
                if (this.f160203o0 == 2) {
                    this.f160210s.mo134512b();
                    this.f160203o0 = 1;
                }
                this.f160219w0 = true;
                if (!this.f160209r0) {
                    m142186M();
                    return false;
                }
                try {
                    if (!this.f160189c0) {
                        this.f160211s0 = true;
                        this.f160171K.mo138185a(this.f160192f0, 0, 0L, 4);
                        this.f160192f0 = -1;
                        this.f160210s.f151161d = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e3) {
                    k80 k80Var = this.f160158B;
                    int errorCode = e3.getErrorCode();
                    int i6 = u12.f159069a;
                    if (errorCode == 2 || errorCode == 4) {
                        i4 = 6005;
                    } else if (errorCode == 10) {
                        i4 = GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
                    } else if (errorCode == 7) {
                        i4 = 6005;
                    } else if (errorCode != 8) {
                        switch (errorCode) {
                            case 15:
                                i4 = 6003;
                                break;
                            case 16:
                            case 18:
                                i4 = 6005;
                                break;
                            case 17:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                i4 = GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
                                break;
                            default:
                                switch (errorCode) {
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                        i4 = 6002;
                                        break;
                                    default:
                                        i4 = 6006;
                                        break;
                                }
                                break;
                        }
                    } else {
                        i4 = 6003;
                    }
                    throw m140073a(e3, k80Var, i4);
                }
            }
            if (!this.f160209r0 && !this.f160210s.m134520g()) {
                this.f160210s.mo134512b();
                if (this.f160203o0 == 2) {
                    this.f160203o0 = 1;
                }
                return true;
            }
            boolean zM135089i = this.f160210s.m135089i();
            if (zM135089i) {
                this.f160210s.f151160c.m140489a(iPosition);
            }
            if (this.f160180T && !zM135089i) {
                ByteBuffer byteBuffer2 = this.f160210s.f151161d;
                byte[] bArr2 = dz0.f151738a;
                int iPosition2 = byteBuffer2.position();
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    if (i9 >= iPosition2) {
                        byteBuffer2.clear();
                        break;
                    }
                    int i10 = byteBuffer2.get(i7) & 255;
                    if (i8 == 3) {
                        if (i10 == 1 && (byteBuffer2.get(i9) & Ascii.f52492US) == 7) {
                            ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
                            byteBufferDuplicate.position(i7 - 3);
                            byteBufferDuplicate.limit(iPosition2);
                            byteBuffer2.position(0);
                            byteBuffer2.put(byteBufferDuplicate);
                            break;
                        }
                    } else if (i10 == 0) {
                        i8++;
                    }
                    if (i10 != 0) {
                        i8 = 0;
                    }
                    i7 = i9;
                }
                if (this.f160210s.f151161d.position() == 0) {
                    return true;
                }
                this.f160180T = false;
            }
            C21434cw c21434cw = this.f160210s;
            long jM138612a = c21434cw.f151163f;
            C22009lk c22009lk = this.f160190d0;
            if (c22009lk != null) {
                jM138612a = c22009lk.m138612a(this.f160158B, c21434cw);
                this.f160215u0 = Math.max(this.f160215u0, this.f160190d0.m138611a(this.f160158B));
            }
            if (this.f160210s.m134518e()) {
                this.f160218w.add(Long.valueOf(jM138612a));
            }
            if (this.f160223y0) {
                this.f160216v.m134649a(this.f160158B, jM138612a);
                this.f160223y0 = false;
            }
            this.f160215u0 = Math.max(this.f160215u0, jM138612a);
            this.f160210s.m135088h();
            if (this.f160210s.m134517d()) {
                mo135931a(this.f160210s);
            }
            mo135941b(this.f160210s);
            try {
                if (zM135089i) {
                    this.f160171K.mo138187a(this.f160192f0, this.f160210s.f151160c, jM138612a);
                } else {
                    this.f160171K.mo138185a(this.f160192f0, this.f160210s.f151161d.limit(), jM138612a, 0);
                }
                this.f160192f0 = -1;
                this.f160210s.f151161d = null;
                this.f160209r0 = true;
                this.f160203o0 = 0;
                this.f160159B0.f150092c++;
                return true;
            } catch (MediaCodec.CryptoException e4) {
                k80 k80Var2 = this.f160158B;
                int errorCode2 = e4.getErrorCode();
                int i11 = u12.f159069a;
                if (errorCode2 == 2 || errorCode2 == 4) {
                    i3 = 6005;
                } else if (errorCode2 == 10) {
                    i3 = GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
                } else if (errorCode2 == 7) {
                    i3 = 6005;
                } else if (errorCode2 != 8) {
                    switch (errorCode2) {
                        case 15:
                            i3 = 6003;
                            break;
                        case 16:
                        case 18:
                            i3 = 6005;
                            break;
                        case 17:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            i3 = GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
                            break;
                        default:
                            switch (errorCode2) {
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                    i3 = 6002;
                                    break;
                                default:
                                    i3 = 6006;
                                    break;
                            }
                            break;
                    }
                } else {
                    i3 = 6003;
                }
                throw m140073a(e4, k80Var2, i3);
            }
        } catch (C21434cw.a e5) {
            mo135935a(e5);
            m142193c(0);
            m142185B();
            return true;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m142185B() {
        try {
            this.f160171K.flush();
        } finally {
            mo135920P();
        }
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: M */
    private void m142186M() throws t20 {
        int i3 = this.f160207q0;
        if (i3 == 1) {
            m142185B();
            return;
        }
        if (i3 == 2) {
            m142185B();
            m142187S();
        } else if (i3 != 3) {
            this.f160221x0 = true;
            mo140126O();
        } else {
            m142206N();
            m142205K();
        }
    }

    @RequiresApi
    /* JADX INFO: renamed from: S */
    private void m142187S() throws t20 {
        try {
            this.f160166F.setMediaDrmSession(m142188a(this.f160164E).f158258b);
            InterfaceC17575e interfaceC17575e = this.f160164E;
            AbstractC17605z.m116242b(this.f160162D, interfaceC17575e);
            this.f160162D = interfaceC17575e;
            this.f160205p0 = 0;
            this.f160207q0 = 0;
        } catch (MediaCryptoException e3) {
            throw m140073a(e3, this.f160158B, 6006);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private s80 m142188a(InterfaceC17575e interfaceC17575e) throws t20 {
        InterfaceC22338qs cryptoConfig = interfaceC17575e.getCryptoConfig();
        if (cryptoConfig == null || (cryptoConfig instanceof s80)) {
            return (s80) cryptoConfig;
        }
        throw m140073a(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + cryptoConfig), this.f160158B, 6001);
    }

    /* JADX INFO: renamed from: a */
    private List<tq0> m142189a(boolean z2) throws br0.C21363b {
        ArrayList arrayListMo135927a = mo135927a(this.f160202o, this.f160158B, z2);
        if (arrayListMo135927a.isEmpty() && z2) {
            arrayListMo135927a = mo135927a(this.f160202o, this.f160158B, false);
            if (!arrayListMo135927a.isEmpty()) {
                oo0.m139506d("MediaCodecRenderer", "Drm session requires secure decoder for " + this.f160158B.f154455m + ", but no secure decoder available. Trying to proceed with " + arrayListMo135927a + ".");
            }
        }
        return arrayListMo135927a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x004a A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private void m142190a(MediaCrypto mediaCrypto, boolean z2) throws C22647b {
        C22647b c22647b;
        String strM142213a;
        C22647b c22647b2;
        if (this.f160176P == null) {
            try {
                List<tq0> listM142189a = m142189a(z2);
                ArrayDeque<tq0> arrayDeque = new ArrayDeque<>();
                this.f160176P = arrayDeque;
                if (this.f160204p) {
                    arrayDeque.addAll(listM142189a);
                } else if (!listM142189a.isEmpty()) {
                    this.f160176P.add(listM142189a.get(0));
                }
                this.f160177Q = null;
            } catch (br0.C21363b e3) {
                throw new C22647b(-49998, this.f160158B, e3, z2);
            }
        }
        if (this.f160176P.isEmpty()) {
            throw new C22647b(-49999, this.f160158B, null, z2);
        }
        tq0 tq0VarPeekFirst = this.f160176P.peekFirst();
        while (this.f160171K == null) {
            tq0 tq0VarPeekFirst2 = this.f160176P.peekFirst();
            if (!mo135940a(tq0VarPeekFirst2)) {
                return;
            }
            try {
                m142191a(tq0VarPeekFirst2, mediaCrypto);
            } catch (Exception e4) {
                if (tq0VarPeekFirst2 != tq0VarPeekFirst) {
                    throw e4;
                }
                try {
                    oo0.m139506d("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                    Thread.sleep(50L);
                    m142191a(tq0VarPeekFirst2, mediaCrypto);
                } catch (Exception e5) {
                    oo0.m139504b("MediaCodecRenderer", "Failed to initialize decoder: " + tq0VarPeekFirst2, e5);
                    this.f160176P.removeFirst();
                    k80 k80Var = this.f160158B;
                    String str = "Decoder init failed: " + tq0VarPeekFirst2.f158901a + ", " + k80Var;
                    String str2 = k80Var.f154455m;
                    if (u12.f159069a >= 21) {
                        strM142213a = C22647b.m142213a(e5);
                    } else {
                        strM142213a = null;
                    }
                    c22647b = new C22647b(str, e5, str2, z2, tq0VarPeekFirst2, strM142213a);
                    mo135935a(c22647b);
                    c22647b2 = this.f160177Q;
                    if (c22647b2 == null) {
                        this.f160177Q = c22647b;
                    } else {
                        this.f160177Q = new C22647b(c22647b2.getMessage(), c22647b2.getCause(), c22647b2.f160226b, c22647b2.f160227c, c22647b2.f160228d, c22647b2.f160229e);
                    }
                    if (!this.f160176P.isEmpty()) {
                        throw this.f160177Q;
                    }
                }
                oo0.m139504b("MediaCodecRenderer", "Failed to initialize decoder: " + tq0VarPeekFirst2, e5);
                this.f160176P.removeFirst();
                k80 k80Var2 = this.f160158B;
                String str3 = "Decoder init failed: " + tq0VarPeekFirst2.f158901a + ", " + k80Var2;
                String str4 = k80Var2.f154455m;
                if (u12.f159069a >= 21) {
                    strM142213a = C22647b.m142213a(e5);
                } else {
                    strM142213a = null;
                }
                c22647b = new C22647b(str3, e5, str4, z2, tq0VarPeekFirst2, strM142213a);
                mo135935a(c22647b);
                c22647b2 = this.f160177Q;
                if (c22647b2 == null) {
                    this.f160177Q = c22647b;
                } else {
                    this.f160177Q = new C22647b(c22647b2.getMessage(), c22647b2.getCause(), c22647b2.f160226b, c22647b2.f160227c, c22647b2.f160228d, c22647b2.f160229e);
                }
                if (!this.f160176P.isEmpty()) {
                    throw this.f160177Q;
                }
            }
        }
        this.f160176P = null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0212  */
    /* JADX WARN: Code duplicated, block: B:136:0x0266  */
    /* JADX WARN: Code duplicated, block: B:145:0x028b  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a0  */
    /* JADX INFO: renamed from: a */
    private void m142191a(tq0 tq0Var, MediaCrypto mediaCrypto) throws Exception {
        int i3;
        wq0 wq0Var;
        String strM142524f;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        wq0 wq0Var2;
        boolean z5;
        String str2;
        wq0 wq0Var3;
        String str3 = tq0Var.f158901a;
        int i4 = u12.f159069a;
        float fMo135921a = i4 < 23 ? -1.0f : mo135921a(this.f160170J, m140078s());
        float f3 = fMo135921a > this.f160206q ? fMo135921a : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        pq0.C22262a c22262aMo135925a = mo135925a(tq0Var, this.f160158B, mediaCrypto, f3);
        if (i4 >= 31) {
            C22646a.m142211a(c22262aMo135925a, m140077r());
        }
        try {
            ny1.m139267a("createCodec:" + str3);
            this.f160171K = this.f160200n.mo138199a(c22262aMo135925a);
            ny1.m139266a();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f160178R = tq0Var;
            this.f160175O = f3;
            this.f160172L = this.f160158B;
            if (i4 <= 25) {
                wq0 wq0Var4 = f160154F0;
                if (wq0Var4.m142534p().equals(str3)) {
                    String str4 = u12.f159072d;
                    if (str4.startsWith(wq0Var4.m142515J()) || str4.startsWith(wq0Var4.m142511F()) || str4.startsWith(wq0Var4.m142512G()) || str4.startsWith(wq0Var4.m142514I())) {
                        i3 = 2;
                    } else if (i4 < 24) {
                        wq0Var = f160154F0;
                        if (!wq0Var.m142537s().equals(str3) || wq0Var.m142538t().equals(str3)) {
                            strM142524f = wq0Var.m142524f();
                            str = u12.f159070b;
                            if (!strM142524f.equals(str) || wq0Var.m142525g().equals(str) || wq0Var.m142529k().equals(str) || wq0Var.m142518M().equals(str)) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                        } else {
                            i3 = 0;
                        }
                    } else {
                        i3 = 0;
                    }
                } else if (i4 < 24) {
                    wq0Var = f160154F0;
                    if (wq0Var.m142537s().equals(str3)) {
                        strM142524f = wq0Var.m142524f();
                        str = u12.f159070b;
                        if (strM142524f.equals(str)) {
                        }
                        i3 = 1;
                    } else {
                        strM142524f = wq0Var.m142524f();
                        str = u12.f159070b;
                        if (strM142524f.equals(str)) {
                        }
                        i3 = 1;
                    }
                } else {
                    i3 = 0;
                }
            } else if (i4 < 24) {
                wq0Var = f160154F0;
                if (wq0Var.m142537s().equals(str3)) {
                    strM142524f = wq0Var.m142524f();
                    str = u12.f159070b;
                    if (strM142524f.equals(str)) {
                    }
                    i3 = 1;
                } else {
                    strM142524f = wq0Var.m142524f();
                    str = u12.f159070b;
                    if (strM142524f.equals(str)) {
                    }
                    i3 = 1;
                }
            } else {
                i3 = 0;
            }
            this.f160179S = i3;
            this.f160180T = i4 < 21 && this.f160172L.f154457o.isEmpty() && f160154F0.m142536r().equals(str3);
            if (i4 < 18) {
                z2 = true;
            } else if (i4 == 18) {
                wq0 wq0Var5 = f160154F0;
                if (wq0Var5.m142539u().equals(str3) || wq0Var5.m142540v().equals(str3)) {
                    z2 = true;
                } else {
                    if (i4 == 19) {
                        str2 = u12.f159072d;
                        wq0Var3 = f160154F0;
                        if (!str2.startsWith(wq0Var3.m142513H()) && (wq0Var3.m142533o().equals(str3) || wq0Var3.m142534p().equals(str3))) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                }
            } else {
                if (i4 == 19) {
                    str2 = u12.f159072d;
                    wq0Var3 = f160154F0;
                    if (!str2.startsWith(wq0Var3.m142513H())) {
                    }
                }
                z2 = false;
            }
            this.f160181U = z2;
            this.f160182V = i4 == 29 && f160154F0.m142522d().equals(str3);
            if (i4 > 23 || !f160154F0.m142509D().equals(str3)) {
                if (i4 <= 19) {
                    wq0 wq0Var6 = f160154F0;
                    String strM142530l = wq0Var6.m142530l();
                    String str5 = u12.f159070b;
                    z3 = (strM142530l.equals(str5) || wq0Var6.m142517L().equals(str5)) && (wq0Var6.m142543y().equals(str3) || wq0Var6.m142544z().equals(str3));
                }
            }
            this.f160183W = z3;
            this.f160184X = i4 == 21 && f160154F0.m142508C().equals(str3);
            if (i4 < 21) {
                wq0 wq0Var7 = f160154F0;
                if (wq0Var7.m142541w().equals(str3) && wq0Var7.m142516K().equals(u12.f159071c)) {
                    String str6 = u12.f159070b;
                    if (str6.startsWith(wq0Var7.m142521c()) || str6.startsWith(wq0Var7.m142528j()) || str6.startsWith(wq0Var7.m142526h()) || str6.startsWith(wq0Var7.m142527i()) || str6.startsWith(wq0Var7.m142531m()) || str6.startsWith(wq0Var7.m142532n())) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            this.f160185Y = z4;
            this.f160186Z = i4 <= 18 && this.f160172L.f154468z == 1 && f160154F0.m142535q().equals(str3);
            String str7 = tq0Var.f158901a;
            if ((i4 <= 25 && f160154F0.m142510E().equals(str7)) || (i4 <= 17 && f160154F0.m142542x().equals(str7))) {
                z5 = true;
            } else if (i4 <= 29) {
                wq0 wq0Var8 = f160154F0;
                if (wq0Var8.m142506A().equals(str7) || wq0Var8.m142507B().equals(str7)) {
                    z5 = true;
                } else {
                    wq0Var2 = f160154F0;
                    if ((!wq0Var2.m142520b().equals(u12.f159071c) && wq0Var2.m142519a().equals(u12.f159072d) && tq0Var.f158906f) || mo135918G()) {
                        z5 = true;
                    }
                }
            } else {
                wq0Var2 = f160154F0;
                z5 = !wq0Var2.m142520b().equals(u12.f159071c) ? false : false;
            }
            this.f160189c0 = z5;
            this.f160171K.getClass();
            if (f160154F0.m142523e().equals(tq0Var.f158901a)) {
                this.f160190d0 = new C22009lk();
            }
            if (getState() == 2) {
                this.f160191e0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f160159B0.f150090a++;
            mo135937a(str3, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            ny1.m139266a();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m142192b(long j3, long j4) throws t20 {
        if (this.f160221x0) {
            throw new IllegalStateException();
        }
        if (this.f160214u.m142788m()) {
            C22763xi c22763xi = this.f160214u;
            ByteBuffer byteBuffer = c22763xi.f151161d;
            int i3 = this.f160193g0;
            int iM142787l = c22763xi.m142787l();
            C22763xi c22763xi2 = this.f160214u;
            if (!mo135939a(j3, j4, null, byteBuffer, i3, 0, iM142787l, c22763xi2.f151163f, c22763xi2.m134518e(), this.f160214u.m134519f(), this.f160160C)) {
                return false;
            }
            mo135943c(this.f160214u.m142786k());
            this.f160214u.mo134512b();
        }
        if (this.f160219w0) {
            this.f160221x0 = true;
            return false;
        }
        if (this.f160198l0) {
            if (!this.f160214u.m142784a(this.f160212t)) {
                throw new IllegalStateException();
            }
            this.f160198l0 = false;
        }
        if (this.f160199m0) {
            if (this.f160214u.m142788m()) {
                return true;
            }
            this.f160199m0 = false;
            this.f160214u.mo134512b();
            this.f160212t.mo134512b();
            this.f160198l0 = false;
            this.f160197k0 = false;
            this.f160199m0 = false;
            m142205K();
            if (!this.f160197k0) {
                return false;
            }
        }
        m142196y();
        if (this.f160214u.m142788m()) {
            this.f160214u.m135088h();
        }
        return this.f160214u.m142788m() || this.f160219w0 || this.f160199m0;
    }

    /* JADX INFO: renamed from: c */
    private boolean m142193c(int i3) throws t20 {
        l80 l80VarM140076q = m140076q();
        this.f160208r.mo134512b();
        int iM140071a = m140071a(l80VarM140076q, this.f160208r, i3 | 4);
        if (iM140071a == -5) {
            mo135923a(l80VarM140076q);
            return true;
        }
        if (iM140071a != -4 || !this.f160208r.m134519f()) {
            return false;
        }
        this.f160219w0 = true;
        m142186M();
        return false;
    }

    /* JADX INFO: renamed from: c */
    private boolean m142194c(long j3, long j4) throws t20 {
        boolean z2;
        boolean z3;
        boolean zMo135939a;
        int iMo138182a;
        boolean z4;
        if (this.f160193g0 < 0) {
            if (this.f160184X && this.f160211s0) {
                try {
                    iMo138182a = this.f160171K.mo138182a(this.f160220x);
                } catch (IllegalStateException unused) {
                    m142186M();
                    if (this.f160221x0) {
                        m142206N();
                    }
                    return false;
                }
            } else {
                iMo138182a = this.f160171K.mo138182a(this.f160220x);
            }
            if (iMo138182a < 0) {
                if (iMo138182a != -2) {
                    if (this.f160189c0 && (this.f160219w0 || this.f160205p0 == 2)) {
                        m142186M();
                    }
                    return false;
                }
                this.f160213t0 = true;
                MediaFormat mediaFormatMo138183a = this.f160171K.mo138183a();
                if (this.f160179S != 0 && mediaFormatMo138183a.getInteger("width") == 32 && mediaFormatMo138183a.getInteger("height") == 32) {
                    this.f160188b0 = true;
                } else {
                    if (this.f160186Z) {
                        mediaFormatMo138183a.setInteger("channel-count", 1);
                    }
                    this.f160173M = mediaFormatMo138183a;
                    this.f160174N = true;
                }
                return true;
            }
            if (this.f160188b0) {
                this.f160188b0 = false;
                this.f160171K.mo138191a(false, iMo138182a);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f160220x;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m142186M();
                return false;
            }
            this.f160193g0 = iMo138182a;
            ByteBuffer byteBufferMo138194c = this.f160171K.mo138194c(iMo138182a);
            this.f160194h0 = byteBufferMo138194c;
            if (byteBufferMo138194c != null) {
                byteBufferMo138194c.position(this.f160220x.offset);
                ByteBuffer byteBuffer = this.f160194h0;
                MediaCodec.BufferInfo bufferInfo2 = this.f160220x;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f160185Y) {
                MediaCodec.BufferInfo bufferInfo3 = this.f160220x;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j5 = this.f160215u0;
                    if (j5 != C16907C.TIME_UNSET) {
                        bufferInfo3.presentationTimeUs = j5;
                    }
                }
            }
            long j6 = this.f160220x.presentationTimeUs;
            int size = this.f160218w.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z4 = false;
                    break;
                }
                if (this.f160218w.get(i3).longValue() == j6) {
                    this.f160218w.remove(i3);
                    z4 = true;
                    break;
                }
                i3++;
            }
            this.f160195i0 = z4;
            long j7 = this.f160217v0;
            long j8 = this.f160220x.presentationTimeUs;
            this.f160196j0 = j7 == j8;
            m142210d(j8);
        }
        if (this.f160184X && this.f160211s0) {
            try {
                pq0 pq0Var = this.f160171K;
                ByteBuffer byteBuffer2 = this.f160194h0;
                int i4 = this.f160193g0;
                MediaCodec.BufferInfo bufferInfo4 = this.f160220x;
                z2 = false;
                z3 = true;
                try {
                    zMo135939a = mo135939a(j3, j4, pq0Var, byteBuffer2, i4, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f160195i0, this.f160196j0, this.f160160C);
                } catch (IllegalStateException unused2) {
                    m142186M();
                    if (this.f160221x0) {
                        m142206N();
                    }
                    return z2;
                }
            } catch (IllegalStateException unused3) {
                z2 = false;
            }
        } else {
            z2 = false;
            z3 = true;
            pq0 pq0Var2 = this.f160171K;
            ByteBuffer byteBuffer3 = this.f160194h0;
            int i5 = this.f160193g0;
            MediaCodec.BufferInfo bufferInfo5 = this.f160220x;
            zMo135939a = mo135939a(j3, j4, pq0Var2, byteBuffer3, i5, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f160195i0, this.f160196j0, this.f160160C);
        }
        if (zMo135939a) {
            mo135943c(this.f160220x.presentationTimeUs);
            boolean z5 = (this.f160220x.flags & 4) != 0;
            this.f160193g0 = -1;
            this.f160194h0 = null;
            if (!z5) {
                return z3;
            }
            m142186M();
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    private boolean m142195c(k80 k80Var) throws t20 {
        if (u12.f159069a >= 23 && this.f160171K != null && this.f160207q0 != 3 && getState() != 0) {
            float fMo135921a = mo135921a(this.f160170J, m140078s());
            float f3 = this.f160175O;
            if (f3 == fMo135921a) {
                return true;
            }
            if (fMo135921a == -1.0f) {
                if (this.f160209r0) {
                    this.f160205p0 = 1;
                    this.f160207q0 = 3;
                    return false;
                }
                m142206N();
                m142205K();
                return false;
            }
            if (f3 == -1.0f && fMo135921a <= this.f160206q) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo135921a);
            this.f160171K.mo138188a(bundle);
            this.f160175O = fMo135921a;
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    private void m142196y() throws t20 {
        if (this.f160219w0) {
            throw new IllegalStateException();
        }
        l80 l80VarM140076q = m140076q();
        this.f160212t.mo134512b();
        do {
            this.f160212t.mo134512b();
            int iM140071a = m140071a(l80VarM140076q, this.f160212t, 0);
            if (iM140071a == -5) {
                mo135923a(l80VarM140076q);
                return;
            }
            if (iM140071a != -4) {
                if (iM140071a != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f160212t.m134519f()) {
                    this.f160219w0 = true;
                    return;
                }
                if (this.f160223y0) {
                    k80 k80Var = this.f160158B;
                    k80Var.getClass();
                    this.f160160C = k80Var;
                    mo135932a(k80Var, (MediaFormat) null);
                    this.f160223y0 = false;
                }
                this.f160212t.m135088h();
            }
        } while (this.f160214u.m142784a(this.f160212t));
        this.f160198l0 = true;
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: z */
    private boolean m142197z() throws t20 {
        if (this.f160209r0) {
            this.f160205p0 = 1;
            if (this.f160181U || this.f160183W) {
                this.f160207q0 = 3;
                return false;
            }
            this.f160207q0 = 2;
        } else {
            m142187S();
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    protected final void m142198C() throws t20 {
        if (m142199D()) {
            m142205K();
        }
    }

    /* JADX INFO: renamed from: D */
    protected final boolean m142199D() {
        if (this.f160171K == null) {
            return false;
        }
        int i3 = this.f160207q0;
        if (i3 == 3 || this.f160181U || ((this.f160182V && !this.f160213t0) || (this.f160183W && this.f160211s0))) {
            m142206N();
            return true;
        }
        if (i3 == 2) {
            int i4 = u12.f159069a;
            if (i4 < 23) {
                throw new IllegalStateException();
            }
            if (i4 >= 23) {
                try {
                    m142187S();
                } catch (t20 e3) {
                    oo0.m139504b("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e3);
                    m142206N();
                    return true;
                }
            }
        }
        m142185B();
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: E */
    protected final pq0 m142200E() {
        return this.f160171K;
    }

    @Nullable
    /* JADX INFO: renamed from: F */
    protected final tq0 m142201F() {
        return this.f160178R;
    }

    /* JADX INFO: renamed from: G */
    protected boolean mo135918G() {
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: H */
    protected final MediaFormat m142202H() {
        return this.f160173M;
    }

    /* JADX INFO: renamed from: I */
    protected final long m142203I() {
        return this.f160163D0;
    }

    /* JADX INFO: renamed from: J */
    protected final float m142204J() {
        return this.f160169I;
    }

    /* JADX INFO: renamed from: K */
    protected final void m142205K() throws t20 {
        k80 k80Var;
        if (this.f160171K != null || this.f160197k0 || (k80Var = this.f160158B) == null) {
            return;
        }
        boolean z2 = false;
        if (this.f160164E == null && mo140127b(k80Var)) {
            k80 k80Var2 = this.f160158B;
            this.f160199m0 = false;
            this.f160214u.mo134512b();
            this.f160212t.mo134512b();
            this.f160198l0 = false;
            this.f160197k0 = false;
            String str = k80Var2.f154455m;
            if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                this.f160214u.m142785f(32);
            } else {
                this.f160214u.m142785f(1);
            }
            this.f160197k0 = true;
            return;
        }
        InterfaceC17575e interfaceC17575e = this.f160164E;
        AbstractC17605z.m116242b(this.f160162D, interfaceC17575e);
        this.f160162D = interfaceC17575e;
        String str2 = this.f160158B.f154455m;
        if (interfaceC17575e != null) {
            if (this.f160166F == null) {
                s80 s80VarM142188a = m142188a(interfaceC17575e);
                if (s80VarM142188a != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(s80VarM142188a.f158257a, s80VarM142188a.f158258b);
                        this.f160166F = mediaCrypto;
                        if (!s80VarM142188a.f158259c && mediaCrypto.requiresSecureDecoderComponent(str2)) {
                            z2 = true;
                        }
                        this.f160167G = z2;
                    } catch (MediaCryptoException e3) {
                        throw m140073a(e3, this.f160158B, 6006);
                    }
                } else if (this.f160162D.getError() == null) {
                    return;
                }
            }
            if (s80.f158256d) {
                int state = this.f160162D.getState();
                if (state == 1) {
                    InterfaceC17575e.a error = this.f160162D.getError();
                    error.getClass();
                    throw m140073a(error, this.f160158B, error.f127445b);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            m142190a(this.f160166F, this.f160167G);
        } catch (C22647b e4) {
            throw m140073a(e4, this.f160158B, 4001);
        }
    }

    /* JADX INFO: renamed from: L */
    protected abstract void mo135919L();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    protected final void m142206N() {
        try {
            pq0 pq0Var = this.f160171K;
            if (pq0Var != null) {
                pq0Var.release();
                this.f160159B0.f150091b++;
                mo135936a(this.f160178R.f158901a);
            }
            this.f160171K = null;
            try {
                MediaCrypto mediaCrypto = this.f160166F;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f160166F = null;
                AbstractC17605z.m116242b(this.f160162D, null);
                this.f160162D = null;
                m142207Q();
            }
        } catch (Throwable th) {
            this.f160171K = null;
            try {
                MediaCrypto mediaCrypto2 = this.f160166F;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f160166F = null;
                AbstractC17605z.m116242b(this.f160162D, null);
                this.f160162D = null;
                m142207Q();
            }
        }
    }

    /* JADX INFO: renamed from: O */
    protected void mo140126O() throws t20 {
    }

    @CallSuper
    /* JADX INFO: renamed from: P */
    protected void mo135920P() {
        this.f160192f0 = -1;
        this.f160210s.f151161d = null;
        this.f160193g0 = -1;
        this.f160194h0 = null;
        this.f160191e0 = C16907C.TIME_UNSET;
        this.f160211s0 = false;
        this.f160209r0 = false;
        this.f160187a0 = false;
        this.f160188b0 = false;
        this.f160195i0 = false;
        this.f160196j0 = false;
        this.f160218w.clear();
        this.f160215u0 = C16907C.TIME_UNSET;
        this.f160217v0 = C16907C.TIME_UNSET;
        C22009lk c22009lk = this.f160190d0;
        if (c22009lk != null) {
            c22009lk.m138613a();
        }
        this.f160205p0 = 0;
        this.f160207q0 = 0;
        this.f160203o0 = this.f160201n0 ? 1 : 0;
    }

    @CallSuper
    /* JADX INFO: renamed from: Q */
    protected final void m142207Q() {
        mo135920P();
        this.f160157A0 = null;
        this.f160190d0 = null;
        this.f160176P = null;
        this.f160178R = null;
        this.f160172L = null;
        this.f160173M = null;
        this.f160174N = false;
        this.f160213t0 = false;
        this.f160175O = -1.0f;
        this.f160179S = 0;
        this.f160180T = false;
        this.f160181U = false;
        this.f160182V = false;
        this.f160183W = false;
        this.f160184X = false;
        this.f160185Y = false;
        this.f160186Z = false;
        this.f160189c0 = false;
        this.f160201n0 = false;
        this.f160203o0 = 0;
        this.f160167G = false;
    }

    /* JADX INFO: renamed from: R */
    protected final void m142208R() {
        this.f160225z0 = true;
    }

    /* JADX INFO: renamed from: a */
    protected abstract float mo135921a(float f3, k80[] k80VarArr);

    @Override // com.yandex.mobile.ads.impl.oi1
    /* JADX INFO: renamed from: a */
    public final int mo116251a(k80 k80Var) throws t20 {
        try {
            return mo135922a(this.f160202o, k80Var);
        } catch (br0.C21363b e3) {
            throw m140073a(e3, k80Var, 4002);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract int mo135922a(xq0 xq0Var, k80 k80Var) throws br0.C21363b;

    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        if (r12 != false) goto L112;
     */
    @Nullable
    @CallSuper
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected C21571ew mo135923a(l80 l80Var) throws t20 {
        int i3;
        s80 s80VarM142188a;
        boolean z2 = true;
        this.f160223y0 = true;
        k80 k80Var = l80Var.f155015b;
        k80Var.getClass();
        if (k80Var.f154455m == null) {
            throw m140073a(new IllegalArgumentException(), k80Var, 4005);
        }
        InterfaceC17575e interfaceC17575e = l80Var.f155014a;
        AbstractC17605z.m116242b(this.f160164E, interfaceC17575e);
        this.f160164E = interfaceC17575e;
        this.f160158B = k80Var;
        if (this.f160197k0) {
            this.f160199m0 = true;
            return null;
        }
        pq0 pq0Var = this.f160171K;
        if (pq0Var == null) {
            this.f160176P = null;
            m142205K();
            return null;
        }
        tq0 tq0Var = this.f160178R;
        k80 k80Var2 = this.f160172L;
        InterfaceC17575e interfaceC17575e2 = this.f160162D;
        if (interfaceC17575e2 != interfaceC17575e) {
            if (interfaceC17575e != null && interfaceC17575e2 != null && u12.f159069a >= 23) {
                UUID uuid = C22074mk.f155561e;
                if (!uuid.equals(interfaceC17575e2.getSchemeUuid()) && !uuid.equals(interfaceC17575e.getSchemeUuid()) && (s80VarM142188a = m142188a(interfaceC17575e)) != null) {
                    boolean zRequiresSecureDecoder = s80VarM142188a.f158259c ? false : interfaceC17575e.requiresSecureDecoder(k80Var.f154455m);
                    if (!tq0Var.f158906f) {
                    }
                }
            }
            if (this.f160209r0) {
                this.f160205p0 = 1;
                this.f160207q0 = 3;
            } else {
                m142206N();
                m142205K();
            }
            return new C21571ew(tq0Var.f158901a, k80Var2, k80Var, 0, 128);
        }
        boolean z3 = this.f160164E != this.f160162D;
        if (z3 && u12.f159069a < 23) {
            throw new IllegalStateException();
        }
        C21571ew c21571ewMo135924a = mo135924a(tq0Var, k80Var2, k80Var);
        int i4 = c21571ewMo135924a.f152158d;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    if (m142195c(k80Var)) {
                        this.f160172L = k80Var;
                        if (z3 && !m142197z()) {
                            i3 = 2;
                        }
                    } else {
                        i3 = 16;
                    }
                } else if (m142195c(k80Var)) {
                    this.f160201n0 = true;
                    this.f160203o0 = 1;
                    int i5 = this.f160179S;
                    if (i5 != 2 && (i5 != 1 || k80Var.f154460r != k80Var2.f154460r || k80Var.f154461s != k80Var2.f154461s)) {
                        z2 = false;
                    }
                    this.f160187a0 = z2;
                    this.f160172L = k80Var;
                    if (z3 && !m142197z()) {
                        i3 = 2;
                    }
                } else {
                    i3 = 16;
                }
            } else if (m142195c(k80Var)) {
                this.f160172L = k80Var;
                if (z3) {
                    if (!m142197z()) {
                        i3 = 2;
                    }
                } else if (this.f160209r0) {
                    this.f160205p0 = 1;
                    if (this.f160181U || this.f160183W) {
                        this.f160207q0 = 3;
                        i3 = 2;
                    } else {
                        this.f160207q0 = 1;
                    }
                }
            } else {
                i3 = 16;
            }
            return (c21571ewMo135924a.f152158d != 0 || (this.f160171K == pq0Var && this.f160207q0 != 3)) ? c21571ewMo135924a : new C21571ew(tq0Var.f158901a, k80Var2, k80Var, 0, i3);
        }
        if (this.f160209r0) {
            this.f160205p0 = 1;
            this.f160207q0 = 3;
        } else {
            m142206N();
            m142205K();
        }
        i3 = 0;
        if (c21571ewMo135924a.f152158d != 0) {
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract C21571ew mo135924a(tq0 tq0Var, k80 k80Var, k80 k80Var2);

    /* JADX INFO: renamed from: a */
    protected abstract pq0.C22262a mo135925a(tq0 tq0Var, k80 k80Var, @Nullable MediaCrypto mediaCrypto, float f3);

    /* JADX INFO: renamed from: a */
    protected sq0 mo135926a(IllegalStateException illegalStateException, @Nullable tq0 tq0Var) {
        return new sq0(illegalStateException, tq0Var);
    }

    /* JADX INFO: renamed from: a */
    protected abstract ArrayList mo135927a(xq0 xq0Var, k80 k80Var, boolean z2) throws br0.C21363b;

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public void mo135928a(float f3, float f4) throws t20 {
        this.f160169I = f3;
        this.f160170J = f4;
        m142195c(this.f160172L);
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo116252a(long j3, long j4) throws t20 {
        boolean z2 = false;
        if (this.f160225z0) {
            this.f160225z0 = false;
            m142186M();
        }
        t20 t20Var = this.f160157A0;
        if (t20Var != null) {
            this.f160157A0 = null;
            throw t20Var;
        }
        try {
            if (this.f160221x0) {
                mo140126O();
                return;
            }
            if (this.f160158B != null || m142193c(2)) {
                m142205K();
                if (this.f160197k0) {
                    ny1.m139267a("bypassRender");
                    while (m142192b(j3, j4)) {
                    }
                    ny1.m139266a();
                } else if (this.f160171K != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    ny1.m139267a("drainAndFeed");
                    while (m142194c(j3, j4) && (this.f160168H == C16907C.TIME_UNSET || SystemClock.elapsedRealtime() - jElapsedRealtime < this.f160168H)) {
                    }
                    while (m142184A() && (this.f160168H == C16907C.TIME_UNSET || SystemClock.elapsedRealtime() - jElapsedRealtime < this.f160168H)) {
                    }
                    ny1.m139266a();
                } else {
                    this.f160159B0.f150093d += m140074b(j3);
                    m142193c(1);
                }
                synchronized (this.f160159B0) {
                }
            }
        } catch (IllegalStateException e3) {
            int i3 = u12.f159069a;
            if (i3 < 21 || !(e3 instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e3.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e3;
                }
            }
            mo135935a(e3);
            if (i3 >= 21 && (e3 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e3).isRecoverable()) {
                z2 = true;
            }
            if (z2) {
                m142206N();
            }
            throw m140072a(GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED, this.f160158B, mo135926a(e3, this.f160178R), z2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected void mo116253a(long j3, boolean z2) throws t20 {
        this.f160219w0 = false;
        this.f160221x0 = false;
        this.f160225z0 = false;
        if (this.f160197k0) {
            this.f160214u.mo134512b();
            this.f160212t.mo134512b();
            this.f160198l0 = false;
        } else {
            m142198C();
        }
        if (this.f160216v.m134652d() > 0) {
            this.f160223y0 = true;
        }
        this.f160216v.m134648a();
        int i3 = this.f160165E0;
        if (i3 != 0) {
            int i4 = i3 - 1;
            this.f160163D0 = this.f160224z[i4];
            this.f160161C0 = this.f160222y[i4];
            this.f160165E0 = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    protected void mo135931a(C21434cw c21434cw) throws t20 {
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo135932a(k80 k80Var, @Nullable MediaFormat mediaFormat) throws t20;

    /* JADX INFO: renamed from: a */
    protected final void m142209a(t20 t20Var) {
        this.f160157A0 = t20Var;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo135935a(Exception exc);

    /* JADX INFO: renamed from: a */
    protected abstract void mo135936a(String str);

    /* JADX INFO: renamed from: a */
    protected abstract void mo135937a(String str, long j3, long j4);

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected void mo135938a(boolean z2, boolean z3) throws t20 {
        this.f160159B0 = new C21297aw();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116254a(k80[] k80VarArr, long j3, long j4) throws t20 {
        if (this.f160163D0 == C16907C.TIME_UNSET) {
            if (this.f160161C0 != C16907C.TIME_UNSET) {
                throw new IllegalStateException();
            }
            this.f160161C0 = j3;
            this.f160163D0 = j4;
            return;
        }
        int i3 = this.f160165E0;
        if (i3 == this.f160224z.length) {
            oo0.m139506d("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.f160224z[this.f160165E0 - 1]);
        } else {
            this.f160165E0 = i3 + 1;
        }
        long[] jArr = this.f160222y;
        int i4 = this.f160165E0 - 1;
        jArr[i4] = j3;
        this.f160224z[i4] = j4;
        this.f160156A[i4] = this.f160215u0;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public boolean mo116255a() {
        return this.f160221x0;
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo135939a(long j3, long j4, @Nullable pq0 pq0Var, @Nullable ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, k80 k80Var) throws t20;

    /* JADX INFO: renamed from: a */
    protected boolean mo135940a(tq0 tq0Var) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo135941b(C21434cw c21434cw) throws t20;

    /* JADX INFO: renamed from: b */
    protected boolean mo140127b(k80 k80Var) {
        return false;
    }

    @CallSuper
    /* JADX INFO: renamed from: c */
    protected void mo135943c(long j3) {
        while (true) {
            int i3 = this.f160165E0;
            if (i3 == 0 || j3 < this.f160156A[0]) {
                return;
            }
            long[] jArr = this.f160222y;
            this.f160161C0 = jArr[0];
            this.f160163D0 = this.f160224z[0];
            int i4 = i3 - 1;
            this.f160165E0 = i4;
            System.arraycopy(jArr, 1, jArr, 0, i4);
            long[] jArr2 = this.f160224z;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f160165E0);
            long[] jArr3 = this.f160156A;
            System.arraycopy(jArr3, 1, jArr3, 0, this.f160165E0);
            mo135919L();
        }
    }

    /* JADX INFO: renamed from: d */
    protected final void m142210d(long j3) throws t20 {
        k80 k80VarM134650b = this.f160216v.m134650b(j3);
        if (k80VarM134650b == null && this.f160174N) {
            k80VarM134650b = this.f160216v.m134651c();
        }
        if (k80VarM134650b != null) {
            this.f160160C = k80VarM134650b;
        } else if (!this.f160174N || this.f160160C == null) {
            return;
        }
        mo135932a(this.f160160C, this.f160173M);
        this.f160174N = false;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: d */
    public boolean mo116256d() {
        return this.f160158B != null && (m140079t() || this.f160193g0 >= 0 || (this.f160191e0 != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() < this.f160191e0));
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.oi1
    /* JADX INFO: renamed from: f */
    public final int mo139474f() {
        return 8;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: u */
    protected void mo116257u() {
        this.f160158B = null;
        this.f160161C0 = C16907C.TIME_UNSET;
        this.f160163D0 = C16907C.TIME_UNSET;
        this.f160165E0 = 0;
        m142199D();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: v */
    protected void mo135946v() {
        try {
            this.f160199m0 = false;
            this.f160214u.mo134512b();
            this.f160212t.mo134512b();
            this.f160198l0 = false;
            this.f160197k0 = false;
            m142206N();
        } finally {
            AbstractC17605z.m116242b(this.f160164E, null);
            this.f160164E = null;
        }
    }
}
