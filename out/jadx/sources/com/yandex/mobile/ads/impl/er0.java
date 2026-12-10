package com.yandex.mobile.ads.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.video.PlaceholderSurface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class er0 extends vq0 {

    /* JADX INFO: renamed from: q1 */
    private static final fr0 f152066q1 = gg1.m136696h();

    /* JADX INFO: renamed from: r1 */
    private static final int[] f152067r1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: s1 */
    private static boolean f152068s1;

    /* JADX INFO: renamed from: t1 */
    private static boolean f152069t1;

    /* JADX INFO: renamed from: H0 */
    private final Context f152070H0;

    /* JADX INFO: renamed from: I0 */
    private final v62 f152071I0;

    /* JADX INFO: renamed from: J0 */
    private final w72.C22676a f152072J0;

    /* JADX INFO: renamed from: K0 */
    private final long f152073K0;

    /* JADX INFO: renamed from: L0 */
    private final int f152074L0;

    /* JADX INFO: renamed from: M0 */
    private final boolean f152075M0;

    /* JADX INFO: renamed from: N0 */
    private C21564a f152076N0;

    /* JADX INFO: renamed from: O0 */
    private boolean f152077O0;

    /* JADX INFO: renamed from: P0 */
    private boolean f152078P0;

    /* JADX INFO: renamed from: Q0 */
    @Nullable
    private Surface f152079Q0;

    /* JADX INFO: renamed from: R0 */
    @Nullable
    private PlaceholderSurface f152080R0;

    /* JADX INFO: renamed from: S0 */
    private boolean f152081S0;

    /* JADX INFO: renamed from: T0 */
    private int f152082T0;

    /* JADX INFO: renamed from: U0 */
    private boolean f152083U0;

    /* JADX INFO: renamed from: V0 */
    private boolean f152084V0;

    /* JADX INFO: renamed from: W0 */
    private boolean f152085W0;

    /* JADX INFO: renamed from: X0 */
    private long f152086X0;

    /* JADX INFO: renamed from: Y0 */
    private long f152087Y0;

    /* JADX INFO: renamed from: Z0 */
    private long f152088Z0;

    /* JADX INFO: renamed from: a1 */
    private int f152089a1;

    /* JADX INFO: renamed from: b1 */
    private int f152090b1;

    /* JADX INFO: renamed from: c1 */
    private int f152091c1;

    /* JADX INFO: renamed from: d1 */
    private long f152092d1;

    /* JADX INFO: renamed from: e1 */
    private long f152093e1;

    /* JADX INFO: renamed from: f1 */
    private long f152094f1;

    /* JADX INFO: renamed from: g1 */
    private int f152095g1;

    /* JADX INFO: renamed from: h1 */
    private int f152096h1;

    /* JADX INFO: renamed from: i1 */
    private int f152097i1;

    /* JADX INFO: renamed from: j1 */
    private int f152098j1;

    /* JADX INFO: renamed from: k1 */
    private float f152099k1;

    /* JADX INFO: renamed from: l1 */
    @Nullable
    private d82 f152100l1;

    /* JADX INFO: renamed from: m1 */
    private boolean f152101m1;

    /* JADX INFO: renamed from: n1 */
    private int f152102n1;

    /* JADX INFO: renamed from: o1 */
    @Nullable
    C21565b f152103o1;

    /* JADX INFO: renamed from: p1 */
    @Nullable
    private u62 f152104p1;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.er0$a */
    /* JADX INFO: loaded from: classes12.dex */
    protected static final class C21564a {

        /* JADX INFO: renamed from: a */
        public final int f152105a;

        /* JADX INFO: renamed from: b */
        public final int f152106b;

        /* JADX INFO: renamed from: c */
        public final int f152107c;

        public C21564a(int i3, int i4, int i5) {
            this.f152105a = i3;
            this.f152106b = i4;
            this.f152107c = i5;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.er0$b */
    @RequiresApi
    private final class C21565b implements pq0.InterfaceC22264c, Handler.Callback {

        /* JADX INFO: renamed from: b */
        private final Handler f152108b;

        public C21565b(pq0 pq0Var) {
            Handler handlerM141289a = u12.m141289a((Handler.Callback) this);
            this.f152108b = handlerM141289a;
            pq0Var.mo138190a(this, handlerM141289a);
        }

        @Override // com.yandex.mobile.ads.impl.pq0.InterfaceC22264c
        /* JADX INFO: renamed from: a */
        public final void mo135949a(long j3) {
            if (u12.f159069a < 30) {
                this.f152108b.sendMessageAtFrontOfQueue(Message.obtain(this.f152108b, 0, (int) (j3 >> 32), (int) j3));
                return;
            }
            er0 er0Var = er0.this;
            if (this != er0Var.f152103o1) {
                return;
            }
            if (j3 == Long.MAX_VALUE) {
                er0Var.m135908Y();
                return;
            }
            try {
                er0Var.m135944e(j3);
            } catch (t20 e3) {
                er0.this.m142209a(e3);
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            int i3 = message.arg1;
            int i4 = message.arg2;
            int i5 = u12.f159069a;
            long j3 = ((((long) i3) & 4294967295L) << 32) | (4294967295L & ((long) i4));
            er0 er0Var = er0.this;
            if (this != er0Var.f152103o1) {
                return true;
            }
            if (j3 == Long.MAX_VALUE) {
                er0Var.m135908Y();
                return true;
            }
            try {
                er0Var.m135944e(j3);
                return true;
            } catch (t20 e3) {
                er0.this.m142209a(e3);
                return true;
            }
        }
    }

    public er0(Context context, C22026lx c22026lx, xq0 xq0Var, @Nullable Handler handler, @Nullable w72 w72Var) {
        super(2, c22026lx, xq0Var, 30.0f);
        this.f152073K0 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.f152074L0 = 50;
        Context applicationContext = context.getApplicationContext();
        this.f152070H0 = applicationContext;
        this.f152071I0 = new v62(applicationContext);
        this.f152072J0 = new w72.C22676a(handler, w72Var);
        this.f152075M0 = m135905V();
        this.f152087Y0 = C16907C.TIME_UNSET;
        this.f152096h1 = -1;
        this.f152097i1 = -1;
        this.f152099k1 = -1.0f;
        this.f152082T0 = 1;
        this.f152102n1 = 0;
        m135904U();
    }

    /* JADX INFO: renamed from: T */
    private void m135903T() {
        pq0 pq0VarM142200E;
        this.f152083U0 = false;
        if (u12.f159069a < 23 || !this.f152101m1 || (pq0VarM142200E = m142200E()) == null) {
            return;
        }
        this.f152103o1 = new C21565b(pq0VarM142200E);
    }

    /* JADX INFO: renamed from: U */
    private void m135904U() {
        this.f152100l1 = null;
    }

    /* JADX INFO: renamed from: V */
    private static boolean m135905V() {
        return f152066q1.m136351Z0().equals(u12.f159071c);
    }

    /* JADX INFO: renamed from: W */
    private static boolean m135906W() {
        int i3 = u12.f159069a;
        if (i3 <= 28) {
            fr0 fr0Var = f152066q1;
            String strM136406r = fr0Var.m136406r();
            String str = u12.f159070b;
            if (strM136406r.equals(str) || fr0Var.m136299I().equals(str) || fr0Var.m136305K().equals(str) || fr0Var.m136302J().equals(str) || fr0Var.m136324Q0().equals(str) || fr0Var.m136321P0().equals(str) || fr0Var.m136366d1().equals(str) || fr0Var.m136369e1().equals(str)) {
                return true;
            }
        }
        if (i3 <= 27 && f152066q1.m136422w0().equals(u12.f159070b)) {
            return true;
        }
        if (i3 > 26) {
            return false;
        }
        fr0 fr0Var2 = f152066q1;
        String strM136353a = fr0Var2.m136353a();
        String str2 = u12.f159070b;
        if (!strM136353a.equals(str2) && !fr0Var2.m136357b().equals(str2) && !fr0Var2.m136361c().equals(str2) && !fr0Var2.m136364d().equals(str2) && !fr0Var2.m136367e().equals(str2) && !fr0Var2.m136370f().equals(str2) && !fr0Var2.m136373g().equals(str2) && !fr0Var2.m136376h().equals(str2) && !fr0Var2.m136379i().equals(str2) && !fr0Var2.m136382j().equals(str2) && !fr0Var2.m136385k().equals(str2) && !fr0Var2.m136388l().equals(str2) && !fr0Var2.m136391m().equals(str2) && !fr0Var2.m136409s().equals(str2) && !fr0Var2.m136412t().equals(str2) && !fr0Var2.m136415u().equals(str2) && !fr0Var2.m136418v().equals(str2) && !fr0Var2.m136421w().equals(str2) && !fr0Var2.m136427y().equals(str2) && !fr0Var2.m136430z().equals(str2) && !fr0Var2.m136275A().equals(str2) && !fr0Var2.m136278B().equals(str2) && !fr0Var2.m136281C().equals(str2) && !fr0Var2.m136284D().equals(str2) && !fr0Var2.m136287E().equals(str2) && !fr0Var2.m136290F().equals(str2) && !fr0Var2.m136293G().equals(str2) && !fr0Var2.m136296H().equals(str2) && !fr0Var2.m136308L().equals(str2) && !fr0Var2.m136311M().equals(str2) && !fr0Var2.m136314N().equals(str2) && !fr0Var2.m136317O().equals(str2) && !fr0Var2.m136320P().equals(str2) && !fr0Var2.m136323Q().equals(str2) && !fr0Var2.m136326R().equals(str2) && !fr0Var2.m136329S().equals(str2) && !fr0Var2.m136332T().equals(str2) && !fr0Var2.m136335U().equals(str2) && !fr0Var2.m136338V().equals(str2) && !fr0Var2.m136341W().equals(str2) && !fr0Var2.m136344X().equals(str2) && !fr0Var2.m136347Y().equals(str2) && !fr0Var2.m136350Z().equals(str2) && !fr0Var2.m136354a0().equals(str2) && !fr0Var2.m136358b0().equals(str2) && !fr0Var2.m136362c0().equals(str2) && !fr0Var2.m136365d0().equals(str2) && !fr0Var2.m136368e0().equals(str2) && !fr0Var2.m136371f0().equals(str2) && !fr0Var2.m136374g0().equals(str2) && !fr0Var2.m136377h0().equals(str2) && !fr0Var2.m136380i0().equals(str2) && !fr0Var2.m136383j0().equals(str2) && !fr0Var2.m136386k0().equals(str2) && !fr0Var2.m136389l0().equals(str2) && !fr0Var2.m136392m0().equals(str2) && !fr0Var2.m136395n0().equals(str2) && !fr0Var2.m136398o0().equals(str2) && !fr0Var2.m136401p0().equals(str2) && !fr0Var2.m136404q0().equals(str2) && !fr0Var2.m136407r0().equals(str2) && !fr0Var2.m136410s0().equals(str2) && !fr0Var2.m136413t0().equals(str2) && !fr0Var2.m136416u0().equals(str2) && !fr0Var2.m136419v0().equals(str2) && !fr0Var2.m136425x0().equals(str2) && !fr0Var2.m136428y0().equals(str2) && !fr0Var2.m136431z0().equals(str2) && !fr0Var2.m136276A0().equals(str2) && !fr0Var2.m136279B0().equals(str2) && !fr0Var2.m136282C0().equals(str2) && !fr0Var2.m136285D0().equals(str2) && !fr0Var2.m136288E0().equals(str2) && !fr0Var2.m136291F0().equals(str2) && !fr0Var2.m136297H0().equals(str2) && !fr0Var2.m136300I0().equals(str2) && !fr0Var2.m136306K0().equals(str2) && !fr0Var2.m136309L0().equals(str2) && !fr0Var2.m136312M0().equals(str2) && !fr0Var2.m136315N0().equals(str2) && !fr0Var2.m136318O0().equals(str2) && !fr0Var2.m136327R0().equals(str2) && !fr0Var2.m136330S0().equals(str2) && !fr0Var2.m136333T0().equals(str2) && !fr0Var2.m136336U0().equals(str2) && !fr0Var2.m136339V0().equals(str2) && !fr0Var2.m136342W0().equals(str2) && !fr0Var2.m136345X0().equals(str2) && !fr0Var2.m136348Y0().equals(str2) && !fr0Var2.m136355a1().equals(str2) && !fr0Var2.m136359b1().equals(str2) && !fr0Var2.m136372f1().equals(str2) && !fr0Var2.m136375g1().equals(str2) && !fr0Var2.m136378h1().equals(str2) && !fr0Var2.m136381i1().equals(str2) && !fr0Var2.m136384j1().equals(str2) && !fr0Var2.m136387k1().equals(str2) && !fr0Var2.m136390l1().equals(str2) && !fr0Var2.m136393m1().equals(str2) && !fr0Var2.m136396n1().equals(str2) && !fr0Var2.m136399o1().equals(str2) && !fr0Var2.m136402p1().equals(str2) && !fr0Var2.m136405q1().equals(str2) && !fr0Var2.m136408r1().equals(str2) && !fr0Var2.m136411s1().equals(str2) && !fr0Var2.m136414t1().equals(str2) && !fr0Var2.m136417u1().equals(str2) && !fr0Var2.m136420v1().equals(str2) && !fr0Var2.m136423w1().equals(str2) && !fr0Var2.m136426x1().equals(str2) && !fr0Var2.m136429y1().equals(str2) && !fr0Var2.m136432z1().equals(str2) && !fr0Var2.m136277A1().equals(str2) && !fr0Var2.m136280B1().equals(str2) && !fr0Var2.m136283C1().equals(str2) && !fr0Var2.m136286D1().equals(str2) && !fr0Var2.m136289E1().equals(str2) && !fr0Var2.m136295G1().equals(str2) && !fr0Var2.m136298H1().equals(str2) && !fr0Var2.m136301I1().equals(str2) && !fr0Var2.m136292F1().equals(str2) && !fr0Var2.m136304J1().equals(str2) && !fr0Var2.m136307K1().equals(str2) && !fr0Var2.m136310L1().equals(str2) && !fr0Var2.m136313M1().equals(str2) && !fr0Var2.m136316N1().equals(str2) && !fr0Var2.m136319O1().equals(str2) && !fr0Var2.m136322P1().equals(str2) && !fr0Var2.m136325Q1().equals(str2) && !fr0Var2.m136328R1().equals(str2) && !fr0Var2.m136331S1().equals(str2) && !fr0Var2.m136334T1().equals(str2) && !fr0Var2.m136337U1().equals(str2) && !fr0Var2.m136340V1().equals(str2) && !fr0Var2.m136343W1().equals(str2) && !fr0Var2.m136346X1().equals(str2) && !fr0Var2.m136349Y1().equals(str2) && !fr0Var2.m136352Z1().equals(str2) && !fr0Var2.m136356a2().equals(str2) && !fr0Var2.m136360b2().equals(str2)) {
            String strM136394n = fr0Var2.m136394n();
            String str3 = u12.f159072d;
            if (!strM136394n.equals(str3) && !fr0Var2.m136397o().equals(str3) && !fr0Var2.m136294G0().equals(str3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: X */
    private void m135907X() {
        int i3 = this.f152096h1;
        if (i3 == -1 && this.f152097i1 == -1) {
            return;
        }
        d82 d82Var = this.f152100l1;
        if (d82Var != null && d82Var.f151330b == i3 && d82Var.f151331c == this.f152097i1 && d82Var.f151332d == this.f152098j1 && d82Var.f151333e == this.f152099k1) {
            return;
        }
        d82 d82Var2 = new d82(this.f152096h1, this.f152097i1, this.f152098j1, this.f152099k1);
        this.f152100l1 = d82Var2;
        this.f152072J0.m142347b(d82Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m135908Y() {
        m142208R();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX INFO: renamed from: a */
    public static int m135909a(k80 k80Var, tq0 tq0Var) {
        int i3;
        int iIntValue;
        int i4 = 4;
        byte b3 = 1;
        int i5 = k80Var.f154460r;
        int i6 = k80Var.f154461s;
        if (i5 == -1 || i6 == -1) {
            return -1;
        }
        String str = k80Var.f154455m;
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairM134579b = br0.m134579b(k80Var);
            str = (pairM134579b == null || !((iIntValue = ((Integer) pairM134579b.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                if (!str.equals(MimeTypes.VIDEO_H263)) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1662735862:
                if (!str.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1)) {
                    b3 = -1;
                }
                break;
            case -1662541442:
                if (!str.equals("video/hevc")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1187890754:
                if (!str.equals(MimeTypes.VIDEO_MP4V)) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 1331836730:
                if (!str.equals("video/avc")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1599127256:
                if (!str.equals(MimeTypes.VIDEO_VP8)) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 1599127257:
                if (!str.equals(MimeTypes.VIDEO_VP9)) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
            case 3:
            case 5:
                i3 = i6 * i5;
                i4 = 2;
                return (i3 * 3) / (i4 * 2);
            case 2:
            case 6:
                i3 = i6 * i5;
                return (i3 * 3) / (i4 * 2);
            case 4:
                fr0 fr0Var = f152066q1;
                String strM136424x = fr0Var.m136424x();
                String str2 = u12.f159072d;
                if (strM136424x.equals(str2) || (fr0Var.m136403q().equals(u12.f159071c) && (fr0Var.m136303J0().equals(str2) || (fr0Var.m136400p().equals(str2) && tq0Var.f158906f)))) {
                    return -1;
                }
                i3 = ((i6 + 15) / 16) * ((i5 + 15) / 16) * 256;
                i4 = 2;
                return (i3 * 3) / (i4 * 2);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private static yf0 m135910a(xq0 xq0Var, k80 k80Var, boolean z2, boolean z3) throws br0.C21363b {
        String str = k80Var.f154455m;
        if (str == null) {
            return yf0.m143224h();
        }
        List<tq0> listMo142817a = xq0Var.mo142817a(str, z2, z3);
        String strM134569a = br0.m134569a(k80Var);
        if (strM134569a == null) {
            return yf0.m143219a((Collection) listMo142817a);
        }
        List<tq0> listMo142817a2 = xq0Var.mo142817a(strM134569a, z2, z3);
        int i3 = yf0.f161414d;
        return new yf0.C22831a().m143228b((List) listMo142817a).m143228b((List) listMo142817a2).m143227a();
    }

    /* JADX INFO: renamed from: a */
    private void m135911a(long j3, long j4, k80 k80Var) {
        u62 u62Var = this.f152104p1;
        if (u62Var != null) {
            u62Var.mo141366a(j3, j4, k80Var, m142202H());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.yandex.mobile.ads.impl.v62] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.yandex.mobile.ads.impl.pq0] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.monetization.ads.exo.video.PlaceholderSurface] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    private void m135913a(@Nullable Object obj) throws t20 {
        ?? M116343a = obj instanceof Surface ? (Surface) obj : 0;
        if (M116343a == 0) {
            PlaceholderSurface placeholderSurface = this.f152080R0;
            if (placeholderSurface != null) {
                M116343a = placeholderSurface;
            } else {
                tq0 tq0VarM142201F = m142201F();
                if (tq0VarM142201F != null && m135915b(tq0VarM142201F)) {
                    M116343a = PlaceholderSurface.m116343a(this.f152070H0, tq0VarM142201F.f158906f);
                    this.f152080R0 = M116343a;
                }
            }
        }
        if (this.f152079Q0 == M116343a) {
            if (M116343a == 0 || M116343a == this.f152080R0) {
                return;
            }
            d82 d82Var = this.f152100l1;
            if (d82Var != null) {
                this.f152072J0.m142347b(d82Var);
            }
            if (this.f152081S0) {
                this.f152072J0.m142341a(this.f152079Q0);
                return;
            }
            return;
        }
        this.f152079Q0 = M116343a;
        this.f152071I0.m141927a(M116343a);
        this.f152081S0 = false;
        int state = getState();
        ?? M142200E = m142200E();
        if (M142200E != 0) {
            if (u12.f159069a < 23 || M116343a == 0 || this.f152077O0) {
                m142206N();
                m142205K();
            } else {
                M142200E.mo138189a(M116343a);
            }
        }
        if (M116343a == 0 || M116343a == this.f152080R0) {
            this.f152100l1 = null;
            m135903T();
            return;
        }
        d82 d82Var2 = this.f152100l1;
        if (d82Var2 != null) {
            this.f152072J0.m142347b(d82Var2);
        }
        m135903T();
        if (state == 2) {
            this.f152087Y0 = this.f152073K0 > 0 ? SystemClock.elapsedRealtime() + this.f152073K0 : C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: b */
    protected static int m135914b(k80 k80Var, tq0 tq0Var) {
        if (k80Var.f154456n == -1) {
            return m135909a(k80Var, tq0Var);
        }
        int size = k80Var.f154457o.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += k80Var.f154457o.get(i3).length;
        }
        return k80Var.f154456n + length;
    }

    /* JADX INFO: renamed from: b */
    private boolean m135915b(tq0 tq0Var) {
        return u12.f159069a >= 23 && !this.f152101m1 && !m135916b(tq0Var.f158901a) && (!tq0Var.f158906f || PlaceholderSurface.m116344a(this.f152070H0));
    }

    /* JADX INFO: renamed from: b */
    protected static boolean m135916b(String str) {
        if (str.startsWith(f152066q1.m136363c1())) {
            return false;
        }
        synchronized (er0.class) {
            try {
                if (!f152068s1) {
                    f152069t1 = m135906W();
                    f152068s1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f152069t1;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: G */
    protected final boolean mo135918G() {
        return this.f152101m1 && u12.f159069a < 23;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: L */
    protected final void mo135919L() {
        m135903T();
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    @CallSuper
    /* JADX INFO: renamed from: P */
    protected final void mo135920P() {
        super.mo135920P();
        this.f152091c1 = 0;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final float mo135921a(float f3, k80[] k80VarArr) {
        float fMax = -1.0f;
        for (k80 k80Var : k80VarArr) {
            float f4 = k80Var.f154462t;
            if (f4 != -1.0f) {
                fMax = Math.max(fMax, f4);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final int mo135922a(xq0 xq0Var, k80 k80Var) throws br0.C21363b {
        boolean z2;
        int i3 = 0;
        if (!xv0.m142846f(k80Var.f154455m)) {
            return yo2.m143305b(0, 0, 0);
        }
        boolean z3 = k80Var.f154458p != null;
        yf0 yf0VarM135910a = m135910a(xq0Var, k80Var, z3, false);
        if (z3 && yf0VarM135910a.isEmpty()) {
            yf0VarM135910a = m135910a(xq0Var, k80Var, false, false);
        }
        if (yf0VarM135910a.isEmpty()) {
            return yo2.m143305b(1, 0, 0);
        }
        int i4 = k80Var.f154442F;
        if (i4 != 0 && i4 != 2) {
            return yo2.m143305b(2, 0, 0);
        }
        tq0 tq0Var = (tq0) yf0VarM135910a.get(0);
        boolean zM141168a = tq0Var.m141168a(k80Var);
        if (!zM141168a) {
            int i5 = 1;
            while (true) {
                if (i5 >= yf0VarM135910a.size()) {
                    z2 = true;
                    break;
                }
                tq0 tq0Var2 = (tq0) yf0VarM135910a.get(i5);
                if (tq0Var2.m141168a(k80Var)) {
                    tq0Var = tq0Var2;
                    z2 = false;
                    zM141168a = true;
                    break;
                }
                i5++;
            }
        } else {
            z2 = true;
            break;
        }
        int i6 = zM141168a ? 4 : 3;
        int i7 = tq0Var.m141169b(k80Var) ? 16 : 8;
        int i8 = tq0Var.f158907g ? 64 : 0;
        int i9 = z2 ? 128 : 0;
        if (zM141168a) {
            yf0 yf0VarM135910a2 = m135910a(xq0Var, k80Var, z3, true);
            if (!yf0VarM135910a2.isEmpty()) {
                tq0 tq0Var3 = (tq0) br0.m134571a(yf0VarM135910a2, k80Var).get(0);
                if (tq0Var3.m141168a(k80Var) && tq0Var3.m141169b(k80Var)) {
                    i3 = 32;
                }
            }
        }
        return i6 | i7 | i3 | i8 | i9;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    @Nullable
    /* JADX INFO: renamed from: a */
    protected final C21571ew mo135923a(l80 l80Var) throws t20 {
        C21571ew c21571ewMo135923a = super.mo135923a(l80Var);
        this.f152072J0.m142343a(l80Var.f155015b, c21571ewMo135923a);
        return c21571ewMo135923a;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final C21571ew mo135924a(tq0 tq0Var, k80 k80Var, k80 k80Var2) {
        C21571ew c21571ewM141165a = tq0Var.m141165a(k80Var, k80Var2);
        int i3 = c21571ewM141165a.f152159e;
        int i4 = k80Var2.f154460r;
        C21564a c21564a = this.f152076N0;
        if (i4 > c21564a.f152105a || k80Var2.f154461s > c21564a.f152106b) {
            i3 |= 256;
        }
        if (m135914b(k80Var2, tq0Var) > this.f152076N0.f152107c) {
            i3 |= 64;
        }
        int i5 = i3;
        return new C21571ew(tq0Var.f158901a, k80Var, k80Var2, i5 != 0 ? 0 : c21571ewM141165a.f152158d, i5);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0142  */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x0142, please report this as an issue */
    @Override // com.yandex.mobile.ads.impl.vq0
    @TargetApi(17)
    /* JADX INFO: renamed from: a */
    protected final pq0.C22262a mo135925a(tq0 tq0Var, k80 k80Var, @Nullable MediaCrypto mediaCrypto, float f3) {
        String str;
        C21564a c21564a;
        Point point;
        boolean z2;
        Pair<Integer, Integer> pairM134579b;
        int iM135909a;
        PlaceholderSurface placeholderSurface = this.f152080R0;
        if (placeholderSurface != null && placeholderSurface.f127690b != tq0Var.f158906f) {
            if (this.f152079Q0 == placeholderSurface) {
                this.f152079Q0 = null;
            }
            placeholderSurface.release();
            this.f152080R0 = null;
        }
        String str2 = tq0Var.f158903c;
        k80[] k80VarArrM140078s = m140078s();
        int iMax = k80Var.f154460r;
        int iMax2 = k80Var.f154461s;
        int iM135914b = m135914b(k80Var, tq0Var);
        if (k80VarArrM140078s.length == 1) {
            if (iM135914b != -1 && (iM135909a = m135909a(k80Var, tq0Var)) != -1) {
                iM135914b = Math.min((int) (iM135914b * 1.5f), iM135909a);
            }
            c21564a = new C21564a(iMax, iMax2, iM135914b);
            str = str2;
        } else {
            int length = k80VarArrM140078s.length;
            boolean z3 = false;
            for (int i3 = 0; i3 < length; i3++) {
                k80 k80VarM138026a = k80VarArrM140078s[i3];
                if (k80Var.f154467y != null && k80VarM138026a.f154467y == null) {
                    k80VarM138026a = k80VarM138026a.m137954a().m138022a(k80Var.f154467y).m138026a();
                }
                if (tq0Var.m141165a(k80Var, k80VarM138026a).f152158d != 0) {
                    int i4 = k80VarM138026a.f154460r;
                    z3 |= i4 == -1 || k80VarM138026a.f154461s == -1;
                    iMax = Math.max(iMax, i4);
                    iMax2 = Math.max(iMax2, k80VarM138026a.f154461s);
                    iM135914b = Math.max(iM135914b, m135914b(k80VarM138026a, tq0Var));
                }
            }
            if (z3) {
                oo0.m139506d("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                int i5 = k80Var.f154461s;
                int i6 = k80Var.f154460r;
                boolean z4 = i5 > i6;
                int i7 = z4 ? i5 : i6;
                if (z4) {
                    i5 = i6;
                }
                float f4 = i5 / i7;
                int[] iArr = f152067r1;
                int length2 = iArr.length;
                int i8 = 0;
                while (true) {
                    if (i8 < length2) {
                        int i9 = length2;
                        int i10 = iArr[i8];
                        int[] iArr2 = iArr;
                        int i11 = (int) (i10 * f4);
                        if (i10 > i7 && i11 > i5) {
                            int i12 = i5;
                            float f5 = f4;
                            if (u12.f159069a >= 21) {
                                int i13 = z4 ? i11 : i10;
                                if (!z4) {
                                    i10 = i11;
                                }
                                Point pointM141164a = tq0Var.m141164a(i13, i10);
                                str = str2;
                                if (tq0Var.m141167a(pointM141164a.x, pointM141164a.y, k80Var.f154462t)) {
                                    point = pointM141164a;
                                } else {
                                    i8++;
                                    length2 = i9;
                                    iArr = iArr2;
                                    i5 = i12;
                                    f4 = f5;
                                    str2 = str;
                                }
                            } else {
                                str = str2;
                                try {
                                    int i14 = ((i10 + 15) / 16) * 16;
                                    int i15 = ((i11 + 15) / 16) * 16;
                                    if (i14 * i15 <= br0.m134564a()) {
                                        int i16 = z4 ? i15 : i14;
                                        if (!z4) {
                                            i14 = i15;
                                        }
                                        point = new Point(i16, i14);
                                    } else {
                                        i8++;
                                        length2 = i9;
                                        iArr = iArr2;
                                        i5 = i12;
                                        f4 = f5;
                                        str2 = str;
                                    }
                                } catch (br0.C21363b unused) {
                                    point = null;
                                }
                            }
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            iM135914b = Math.max(iM135914b, m135909a(k80Var.m137954a().m138047o(iMax).m138038f(iMax2).m138026a(), tq0Var));
                            oo0.m139506d("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                        }
                    }
                    str = str2;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        iM135914b = Math.max(iM135914b, m135909a(k80Var.m137954a().m138047o(iMax).m138038f(iMax2).m138026a(), tq0Var));
                        oo0.m139506d("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                    }
                }
            } else {
                str = str2;
            }
            c21564a = new C21564a(iMax, iMax2, iM135914b);
        }
        this.f152076N0 = c21564a;
        boolean z5 = this.f152075M0;
        int i17 = this.f152101m1 ? this.f152102n1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", k80Var.f154460r);
        mediaFormat.setInteger("height", k80Var.f154461s);
        List<byte[]> list = k80Var.f154457o;
        for (int i18 = 0; i18 < list.size(); i18++) {
            mediaFormat.setByteBuffer(C22550uc.m141386a("csd-", i18), ByteBuffer.wrap(list.get(i18)));
        }
        float f6 = k80Var.f154462t;
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
        qr0.m140138a(mediaFormat, "rotation-degrees", k80Var.f154463u);
        C21744ho c21744ho = k80Var.f154467y;
        if (c21744ho != null) {
            qr0.m140138a(mediaFormat, "color-transfer", c21744ho.f153271d);
            qr0.m140138a(mediaFormat, "color-standard", c21744ho.f153269b);
            qr0.m140138a(mediaFormat, "color-range", c21744ho.f153270c);
            byte[] bArr = c21744ho.f153272e;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(k80Var.f154455m) && (pairM134579b = br0.m134579b(k80Var)) != null) {
            qr0.m140138a(mediaFormat, Scopes.PROFILE, ((Integer) pairM134579b.first).intValue());
        }
        mediaFormat.setInteger("max-width", c21564a.f152105a);
        mediaFormat.setInteger("max-height", c21564a.f152106b);
        qr0.m140138a(mediaFormat, "max-input-size", c21564a.f152107c);
        if (u12.f159069a >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f3);
            }
        }
        if (z5) {
            z2 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z2 = true;
        }
        if (i17 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z2);
            mediaFormat.setInteger("audio-session-id", i17);
        }
        if (this.f152079Q0 == null) {
            if (!m135915b(tq0Var)) {
                throw new IllegalStateException();
            }
            if (this.f152080R0 == null) {
                this.f152080R0 = PlaceholderSurface.m116343a(this.f152070H0, tq0Var.f158906f);
            }
            this.f152079Q0 = this.f152080R0;
        }
        return pq0.C22262a.m139854a(tq0Var, mediaFormat, k80Var, this.f152079Q0, mediaCrypto);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final sq0 mo135926a(IllegalStateException illegalStateException, @Nullable tq0 tq0Var) {
        return new dr0(illegalStateException, tq0Var, this.f152079Q0);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final ArrayList mo135927a(xq0 xq0Var, k80 k80Var, boolean z2) throws br0.C21363b {
        return br0.m134571a(m135910a(xq0Var, k80Var, z2, this.f152101m1), k80Var);
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo135928a(float f3, float f4) throws t20 {
        super.mo135928a(f3, f4);
        this.f152071I0.m141929b(f3);
    }

    /* JADX INFO: renamed from: a */
    protected final void m135929a(int i3, int i4) {
        int i5;
        C21297aw c21297aw = this.f160159B0;
        c21297aw.f150097h += i3;
        int i6 = i3 + i4;
        c21297aw.f150096g += i6;
        this.f152089a1 += i6;
        int i7 = this.f152090b1 + i6;
        this.f152090b1 = i7;
        c21297aw.f150098i = Math.max(i7, c21297aw.f150098i);
        int i8 = this.f152074L0;
        if (i8 <= 0 || (i5 = this.f152089a1) < i8 || i5 <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f152072J0.m142340a(this.f152089a1, jElapsedRealtime - this.f152088Z0);
        this.f152089a1 = 0;
        this.f152088Z0 = jElapsedRealtime;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.mc1.InterfaceC22054b
    /* JADX INFO: renamed from: a */
    public final void mo135930a(int i3, @Nullable Object obj) throws t20 {
        if (i3 == 1) {
            m135913a(obj);
            return;
        }
        if (i3 == 7) {
            this.f152104p1 = (u62) obj;
            return;
        }
        if (i3 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f152102n1 != iIntValue) {
                this.f152102n1 = iIntValue;
                if (this.f152101m1) {
                    m142206N();
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 4) {
            if (i3 != 5) {
                return;
            }
            this.f152071I0.m141926a(((Integer) obj).intValue());
        } else {
            this.f152082T0 = ((Integer) obj).intValue();
            pq0 pq0VarM142200E = m142200E();
            if (pq0VarM142200E != null) {
                pq0VarM142200E.mo138184a(this.f152082T0);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116253a(long j3, boolean z2) throws t20 {
        super.mo116253a(j3, z2);
        m135903T();
        this.f152071I0.m141924a();
        long jElapsedRealtime = C16907C.TIME_UNSET;
        this.f152092d1 = C16907C.TIME_UNSET;
        this.f152086X0 = C16907C.TIME_UNSET;
        this.f152090b1 = 0;
        if (!z2) {
            this.f152087Y0 = C16907C.TIME_UNSET;
            return;
        }
        if (this.f152073K0 > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() + this.f152073K0;
        }
        this.f152087Y0 = jElapsedRealtime;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    @TargetApi(29)
    /* JADX INFO: renamed from: a */
    protected final void mo135931a(C21434cw c21434cw) throws t20 {
        if (this.f152078P0) {
            ByteBuffer byteBuffer = c21434cw.f151164g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b3 = byteBuffer.get();
                short s2 = byteBuffer.getShort();
                short s3 = byteBuffer.getShort();
                byte b4 = byteBuffer.get();
                byte b5 = byteBuffer.get();
                byteBuffer.position(0);
                if (b3 == -75 && s2 == 60 && s3 == 1 && b4 == 4 && b5 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    pq0 pq0VarM142200E = m142200E();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    pq0VarM142200E.mo138188a(bundle);
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135932a(k80 k80Var, @Nullable MediaFormat mediaFormat) {
        pq0 pq0VarM142200E = m142200E();
        if (pq0VarM142200E != null) {
            pq0VarM142200E.mo138184a(this.f152082T0);
        }
        if (this.f152101m1) {
            this.f152096h1 = k80Var.f154460r;
            this.f152097i1 = k80Var.f154461s;
        } else {
            mediaFormat.getClass();
            boolean z2 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f152096h1 = z2 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f152097i1 = z2 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f3 = k80Var.f154464v;
        this.f152099k1 = f3;
        if (u12.f159069a >= 21) {
            int i3 = k80Var.f154463u;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f152096h1;
                this.f152096h1 = this.f152097i1;
                this.f152097i1 = i4;
                this.f152099k1 = 1.0f / f3;
            }
        } else {
            this.f152098j1 = k80Var.f154463u;
        }
        this.f152071I0.m141925a(k80Var.f154462t);
    }

    /* JADX INFO: renamed from: a */
    protected final void m135933a(pq0 pq0Var, int i3) {
        m135907X();
        ny1.m139267a("releaseOutputBuffer");
        pq0Var.mo138191a(true, i3);
        ny1.m139266a();
        this.f152093e1 = SystemClock.elapsedRealtime() * 1000;
        this.f160159B0.f150094e++;
        this.f152090b1 = 0;
        this.f152085W0 = true;
        if (this.f152083U0) {
            return;
        }
        this.f152083U0 = true;
        this.f152072J0.m142341a(this.f152079Q0);
        this.f152081S0 = true;
    }

    @RequiresApi
    /* JADX INFO: renamed from: a */
    protected final void m135934a(pq0 pq0Var, int i3, long j3) {
        m135907X();
        ny1.m139267a("releaseOutputBuffer");
        pq0Var.mo138186a(i3, j3);
        ny1.m139266a();
        this.f152093e1 = SystemClock.elapsedRealtime() * 1000;
        this.f160159B0.f150094e++;
        this.f152090b1 = 0;
        this.f152085W0 = true;
        if (this.f152083U0) {
            return;
        }
        this.f152083U0 = true;
        this.f152072J0.m142341a(this.f152079Q0);
        this.f152081S0 = true;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135935a(Exception exc) {
        oo0.m139502a("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f152072J0.m142348b(exc);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135936a(String str) {
        this.f152072J0.m142344a(str);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final void mo135937a(String str, long j3, long j4) {
        this.f152072J0.m142345a(str, j3, j4);
        this.f152077O0 = m135916b(str);
        tq0 tq0VarM142201F = m142201F();
        tq0VarM142201F.getClass();
        this.f152078P0 = tq0VarM142201F.m141166a();
        if (u12.f159069a < 23 || !this.f152101m1) {
            return;
        }
        pq0 pq0VarM142200E = m142200E();
        pq0VarM142200E.getClass();
        this.f152103o1 = new C21565b(pq0VarM142200E);
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo135938a(boolean z2, boolean z3) throws t20 {
        super.mo135938a(z2, z3);
        boolean z4 = m140075p().f156760a;
        if (z4 && this.f152102n1 == 0) {
            throw new IllegalStateException();
        }
        if (this.f152101m1 != z4) {
            this.f152101m1 = z4;
            m142206N();
        }
        this.f152072J0.m142346b(this.f160159B0);
        this.f152084V0 = z3;
        this.f152085W0 = false;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final boolean mo135939a(long j3, long j4, @Nullable pq0 pq0Var, @Nullable ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, k80 k80Var) throws t20 {
        boolean z4;
        pq0Var.getClass();
        if (this.f152086X0 == C16907C.TIME_UNSET) {
            this.f152086X0 = j3;
        }
        if (j5 != this.f152092d1) {
            this.f152071I0.m141930b(j5);
            this.f152092d1 = j5;
        }
        long jM142203I = m142203I();
        long j6 = j5 - jM142203I;
        if (z2 && !z3) {
            ny1.m139267a("skipVideoBuffer");
            pq0Var.mo138191a(false, i3);
            ny1.m139266a();
            this.f160159B0.f150095f++;
            return true;
        }
        double dM142204J = m142204J();
        boolean z5 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j7 = (long) ((j5 - j3) / dM142204J);
        if (z5) {
            j7 -= jElapsedRealtime - j4;
        }
        if (this.f152079Q0 == this.f152080R0) {
            if (j7 >= -30000) {
                return false;
            }
            ny1.m139267a("skipVideoBuffer");
            pq0Var.mo138191a(false, i3);
            ny1.m139266a();
            this.f160159B0.f150095f++;
            m135945f(j7);
            return true;
        }
        long j8 = jElapsedRealtime - this.f152093e1;
        boolean z6 = this.f152085W0 ? !this.f152083U0 : z5 || this.f152084V0;
        if (this.f152087Y0 == C16907C.TIME_UNSET && j3 >= jM142203I && (z6 || (z5 && j7 < -30000 && j8 > 100000))) {
            long jNanoTime = System.nanoTime();
            m135911a(j6, jNanoTime, k80Var);
            if (u12.f159069a >= 21) {
                m135934a(pq0Var, i3, jNanoTime);
            } else {
                m135933a(pq0Var, i3);
            }
            m135945f(j7);
            return true;
        }
        if (!z5 || j3 == this.f152086X0) {
            return false;
        }
        long jNanoTime2 = System.nanoTime();
        long jM141923a = this.f152071I0.m141923a((j7 * 1000) + jNanoTime2);
        long j9 = (jM141923a - jNanoTime2) / 1000;
        boolean z7 = this.f152087Y0 != C16907C.TIME_UNSET;
        if (j9 < -500000 && !z3 && m135942b(j3, z7)) {
            return false;
        }
        if (j9 < -30000 && !z3) {
            if (z7) {
                ny1.m139267a("skipVideoBuffer");
                pq0Var.mo138191a(false, i3);
                ny1.m139266a();
                z4 = true;
                this.f160159B0.f150095f++;
            } else {
                z4 = true;
                ny1.m139267a("dropVideoBuffer");
                pq0Var.mo138191a(false, i3);
                ny1.m139266a();
                m135929a(0, 1);
            }
            m135945f(j9);
            return z4;
        }
        if (u12.f159069a >= 21) {
            if (j9 < 50000) {
                m135911a(j6, jM141923a, k80Var);
                m135934a(pq0Var, i3, jM141923a);
                m135945f(j9);
                return true;
            }
        } else if (j9 < 30000) {
            if (j9 > 11000) {
                try {
                    Thread.sleep((j9 - 10000) / 1000);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            m135911a(j6, jM141923a, k80Var);
            m135933a(pq0Var, i3);
            m135945f(j9);
            return true;
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    /* JADX INFO: renamed from: a */
    protected final boolean mo135940a(tq0 tq0Var) {
        return this.f152079Q0 != null || m135915b(tq0Var);
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    @CallSuper
    /* JADX INFO: renamed from: b */
    protected final void mo135941b(C21434cw c21434cw) throws t20 {
        boolean z2 = this.f152101m1;
        if (!z2) {
            this.f152091c1++;
        }
        if (u12.f159069a >= 23 || !z2) {
            return;
        }
        m135944e(c21434cw.f151163f);
    }

    /* JADX INFO: renamed from: b */
    protected final boolean m135942b(long j3, boolean z2) throws t20 {
        int iM140074b = m140074b(j3);
        if (iM140074b == 0) {
            return false;
        }
        if (z2) {
            C21297aw c21297aw = this.f160159B0;
            c21297aw.f150093d += iM140074b;
            c21297aw.f150095f += this.f152091c1;
        } else {
            this.f160159B0.f150099j++;
            m135929a(iM140074b, this.f152091c1);
        }
        m142198C();
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.vq0
    @CallSuper
    /* JADX INFO: renamed from: c */
    protected final void mo135943c(long j3) {
        super.mo135943c(j3);
        if (this.f152101m1) {
            return;
        }
        this.f152091c1--;
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: d */
    public final boolean mo116256d() {
        PlaceholderSurface placeholderSurface;
        if (super.mo116256d() && (this.f152083U0 || (((placeholderSurface = this.f152080R0) != null && this.f152079Q0 == placeholderSurface) || m142200E() == null || this.f152101m1))) {
            this.f152087Y0 = C16907C.TIME_UNSET;
            return true;
        }
        if (this.f152087Y0 == C16907C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f152087Y0) {
            return true;
        }
        this.f152087Y0 = C16907C.TIME_UNSET;
        return false;
    }

    /* JADX INFO: renamed from: e */
    protected final void m135944e(long j3) throws t20 {
        m142210d(j3);
        m135907X();
        this.f160159B0.f150094e++;
        this.f152085W0 = true;
        if (!this.f152083U0) {
            this.f152083U0 = true;
            this.f152072J0.m142341a(this.f152079Q0);
            this.f152081S0 = true;
        }
        mo135943c(j3);
    }

    /* JADX INFO: renamed from: f */
    protected final void m135945f(long j3) {
        C21297aw c21297aw = this.f160159B0;
        c21297aw.f150100k += j3;
        c21297aw.f150101l++;
        this.f152094f1 += j3;
        this.f152095g1++;
    }

    @Override // com.yandex.mobile.ads.impl.ni1, com.yandex.mobile.ads.impl.oi1
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: u */
    protected final void mo116257u() {
        this.f152100l1 = null;
        m135903T();
        this.f152081S0 = false;
        this.f152103o1 = null;
        try {
            super.mo116257u();
        } finally {
            this.f152072J0.m142342a(this.f160159B0);
        }
    }

    @Override // com.yandex.mobile.ads.impl.vq0, com.yandex.mobile.ads.impl.AbstractC22319qi
    @TargetApi(17)
    /* JADX INFO: renamed from: v */
    protected final void mo135946v() {
        PlaceholderSurface placeholderSurface;
        try {
            super.mo135946v();
            placeholderSurface = this.f152080R0;
            if (placeholderSurface != null) {
                if (this.f152079Q0 == placeholderSurface) {
                    this.f152079Q0 = null;
                }
            }
        } finally {
            if (this.f152080R0 != null) {
                Surface surface = this.f152079Q0;
                placeholderSurface = this.f152080R0;
                if (surface == placeholderSurface) {
                    this.f152079Q0 = null;
                }
                placeholderSurface.release();
                this.f152080R0 = null;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: w */
    protected final void mo135947w() {
        this.f152089a1 = 0;
        this.f152088Z0 = SystemClock.elapsedRealtime();
        this.f152093e1 = SystemClock.elapsedRealtime() * 1000;
        this.f152094f1 = 0L;
        this.f152095g1 = 0;
        this.f152071I0.m141928b();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: x */
    protected final void mo135948x() {
        this.f152087Y0 = C16907C.TIME_UNSET;
        if (this.f152089a1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f152072J0.m142340a(this.f152089a1, jElapsedRealtime - this.f152088Z0);
            this.f152089a1 = 0;
            this.f152088Z0 = jElapsedRealtime;
        }
        int i3 = this.f152095g1;
        if (i3 != 0) {
            this.f152072J0.m142349c(i3, this.f152094f1);
            this.f152094f1 = 0L;
            this.f152095g1 = 0;
        }
        this.f152071I0.m141931c();
    }
}
