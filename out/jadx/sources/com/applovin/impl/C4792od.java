package com.applovin.impl;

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
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.od */
/* JADX INFO: loaded from: classes13.dex */
public class C4792od extends AbstractC4543kd {

    /* JADX INFO: renamed from: s1 */
    private static final int[] f57146s1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: t1 */
    private static boolean f57147t1;

    /* JADX INFO: renamed from: u1 */
    private static boolean f57148u1;

    /* JADX INFO: renamed from: J0 */
    private final Context f57149J0;

    /* JADX INFO: renamed from: K0 */
    private final C5215vq f57150K0;

    /* JADX INFO: renamed from: L0 */
    private final InterfaceC5252wq.a f57151L0;

    /* JADX INFO: renamed from: M0 */
    private final long f57152M0;

    /* JADX INFO: renamed from: N0 */
    private final int f57153N0;

    /* JADX INFO: renamed from: O0 */
    private final boolean f57154O0;

    /* JADX INFO: renamed from: P0 */
    private a f57155P0;

    /* JADX INFO: renamed from: Q0 */
    private boolean f57156Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f57157R0;

    /* JADX INFO: renamed from: S0 */
    private Surface f57158S0;

    /* JADX INFO: renamed from: T0 */
    private C4390g7 f57159T0;

    /* JADX INFO: renamed from: U0 */
    private boolean f57160U0;

    /* JADX INFO: renamed from: V0 */
    private int f57161V0;

    /* JADX INFO: renamed from: W0 */
    private boolean f57162W0;

    /* JADX INFO: renamed from: X0 */
    private boolean f57163X0;

    /* JADX INFO: renamed from: Y0 */
    private boolean f57164Y0;

    /* JADX INFO: renamed from: Z0 */
    private long f57165Z0;

    /* JADX INFO: renamed from: a1 */
    private long f57166a1;

    /* JADX INFO: renamed from: b1 */
    private long f57167b1;

    /* JADX INFO: renamed from: c1 */
    private int f57168c1;

    /* JADX INFO: renamed from: d1 */
    private int f57169d1;

    /* JADX INFO: renamed from: e1 */
    private int f57170e1;

    /* JADX INFO: renamed from: f1 */
    private long f57171f1;

    /* JADX INFO: renamed from: g1 */
    private long f57172g1;

    /* JADX INFO: renamed from: h1 */
    private long f57173h1;

    /* JADX INFO: renamed from: i1 */
    private int f57174i1;

    /* JADX INFO: renamed from: j1 */
    private int f57175j1;

    /* JADX INFO: renamed from: k1 */
    private int f57176k1;

    /* JADX INFO: renamed from: l1 */
    private int f57177l1;

    /* JADX INFO: renamed from: m1 */
    private float f57178m1;

    /* JADX INFO: renamed from: n1 */
    private C5289xq f57179n1;

    /* JADX INFO: renamed from: o1 */
    private boolean f57180o1;

    /* JADX INFO: renamed from: p1 */
    private int f57181p1;

    /* JADX INFO: renamed from: q1 */
    b f57182q1;

    /* JADX INFO: renamed from: r1 */
    private InterfaceC5178uq f57183r1;

    /* JADX INFO: renamed from: com.applovin.impl.od$a */
    /* JADX INFO: loaded from: classes12.dex */
    protected static final class a {

        /* JADX INFO: renamed from: a */
        public final int f57184a;

        /* JADX INFO: renamed from: b */
        public final int f57185b;

        /* JADX INFO: renamed from: c */
        public final int f57186c;

        public a(int i3, int i4, int i5) {
            this.f57184a = i3;
            this.f57185b = i4;
            this.f57186c = i5;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.od$b */
    /* JADX INFO: loaded from: classes12.dex */
    private final class b implements InterfaceC4396gd.c, Handler.Callback {

        /* JADX INFO: renamed from: a */
        private final Handler f57187a;

        public b(InterfaceC4396gd interfaceC4396gd) {
            Handler handlerM53929a = AbstractC5288xp.m53929a((Handler.Callback) this);
            this.f57187a = handlerM53929a;
            interfaceC4396gd.mo48174a(this, handlerM53929a);
        }

        /* JADX INFO: renamed from: a */
        private void m50493a(long j3) {
            C4792od c4792od = C4792od.this;
            if (this != c4792od.f57182q1) {
                return;
            }
            if (j3 == Long.MAX_VALUE) {
                c4792od.m50475m0();
                return;
            }
            try {
                c4792od.m50491i(j3);
            } catch (C5344z7 e3) {
                C4792od.this.m49299a(e3);
            }
        }

        @Override // com.applovin.impl.InterfaceC4396gd.c
        /* JADX INFO: renamed from: a */
        public void mo48262a(InterfaceC4396gd interfaceC4396gd, long j3, long j4) {
            if (AbstractC5288xp.f60487a >= 30) {
                m50493a(j3);
            } else {
                this.f57187a.sendMessageAtFrontOfQueue(Message.obtain(this.f57187a, 0, (int) (j3 >> 32), (int) j3));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m50493a(AbstractC5288xp.m53975c(message.arg1, message.arg2));
            return true;
        }
    }

    public C4792od(Context context, InterfaceC4396gd.b bVar, InterfaceC4580ld interfaceC4580ld, long j3, boolean z2, Handler handler, InterfaceC5252wq interfaceC5252wq, int i3) {
        super(2, bVar, interfaceC4580ld, z2, 30.0f);
        this.f57152M0 = j3;
        this.f57153N0 = i3;
        Context applicationContext = context.getApplicationContext();
        this.f57149J0 = applicationContext;
        this.f57150K0 = new C5215vq(applicationContext);
        this.f57151L0 = new InterfaceC5252wq.a(handler, interfaceC5252wq);
        this.f57154O0 = m50466e0();
        this.f57166a1 = C16907C.TIME_UNSET;
        this.f57175j1 = -1;
        this.f57176k1 = -1;
        this.f57178m1 = -1.0f;
        this.f57161V0 = 1;
        this.f57181p1 = 0;
        m50465d0();
    }

    public C4792od(Context context, InterfaceC4580ld interfaceC4580ld, long j3, boolean z2, Handler handler, InterfaceC5252wq interfaceC5252wq, int i3) {
        this(context, InterfaceC4396gd.b.f54721a, interfaceC4580ld, j3, z2, handler, interfaceC5252wq, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX INFO: renamed from: a */
    private static int m50453a(C4506jd c4506jd, C4318e9 c4318e9) {
        int iM53912a;
        int iIntValue;
        int i3 = 4;
        byte b3 = 1;
        int i4 = c4318e9.f54151r;
        int i5 = c4318e9.f54152s;
        if (i4 == -1 || i5 == -1) {
            return -1;
        }
        String str = c4318e9.f54146m;
        if ("video/dolby-vision".equals(str)) {
            Pair pairM49692a = AbstractC4617md.m49692a(c4318e9);
            str = (pairM49692a == null || !((iIntValue = ((Integer) pairM49692a.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1664118616:
                if (!str.equals(MimeTypes.VIDEO_H263)) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1662541442:
                if (!str.equals("video/hevc")) {
                    b3 = -1;
                }
                break;
            case 1187890754:
                if (!str.equals(MimeTypes.VIDEO_MP4V)) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1331836730:
                if (!str.equals("video/avc")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 1599127256:
                if (!str.equals(MimeTypes.VIDEO_VP8)) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1599127257:
                if (!str.equals(MimeTypes.VIDEO_VP9)) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 2:
            case 4:
                iM53912a = i4 * i5;
                i3 = 2;
                return (iM53912a * 3) / (i3 * 2);
            case 1:
            case 5:
                iM53912a = i4 * i5;
                return (iM53912a * 3) / (i3 * 2);
            case 3:
                String str2 = AbstractC5288xp.f60490d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(AbstractC5288xp.f60489c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && c4506jd.f55465g)))) {
                    return -1;
                }
                iM53912a = AbstractC5288xp.m53912a(i4, 16) * AbstractC5288xp.m53912a(i5, 16) * 256;
                i3 = 2;
                return (iM53912a * 3) / (i3 * 2);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private static List m50454a(InterfaceC4580ld interfaceC4580ld, C4318e9 c4318e9, boolean z2, boolean z3) {
        Pair pairM49692a;
        String str = c4318e9.f54146m;
        if (str == null) {
            return Collections.emptyList();
        }
        List listM49700a = AbstractC4617md.m49700a(interfaceC4580ld.mo49521a(str, z2, z3), c4318e9);
        if ("video/dolby-vision".equals(str) && (pairM49692a = AbstractC4617md.m49692a(c4318e9)) != null) {
            int iIntValue = ((Integer) pairM49692a.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                listM49700a.addAll(interfaceC4580ld.mo49521a("video/hevc", z2, z3));
            } else if (iIntValue == 512) {
                listM49700a.addAll(interfaceC4580ld.mo49521a("video/avc", z2, z3));
            }
        }
        return Collections.unmodifiableList(listM49700a);
    }

    /* JADX INFO: renamed from: a */
    private void m50455a(long j3, long j4, C4318e9 c4318e9) {
        InterfaceC5178uq interfaceC5178uq = this.f57183r1;
        if (interfaceC5178uq != null) {
            interfaceC5178uq.mo46965a(j3, j4, c4318e9, m49290L());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m50456a(MediaFormat mediaFormat, int i3) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i3);
    }

    /* JADX INFO: renamed from: a */
    private static void m50457a(InterfaceC4396gd interfaceC4396gd, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        interfaceC4396gd.mo48172a(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.applovin.impl.vq] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.applovin.impl.e2, com.applovin.impl.kd, com.applovin.impl.od] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.applovin.impl.g7] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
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
    private void m50460a(Object obj) throws C5344z7 {
        ?? M48209a = obj instanceof Surface ? (Surface) obj : 0;
        if (M48209a == 0) {
            C4390g7 c4390g7 = this.f57159T0;
            if (c4390g7 != null) {
                M48209a = c4390g7;
            } else {
                C4506jd c4506jdM49288J = m49288J();
                if (c4506jdM49288J != null && m50463c(c4506jdM49288J)) {
                    M48209a = C4390g7.m48209a(this.f57149J0, c4506jdM49288J.f55465g);
                    this.f57159T0 = M48209a;
                }
            }
        }
        if (this.f57158S0 == M48209a) {
            if (M48209a == 0 || M48209a == this.f57159T0) {
                return;
            }
            m50474l0();
            m50473k0();
            return;
        }
        this.f57158S0 = M48209a;
        this.f57150K0.m53239a(M48209a);
        this.f57160U0 = false;
        int iMo47432b = mo47432b();
        InterfaceC4396gd interfaceC4396gdM49287I = m49287I();
        if (interfaceC4396gdM49287I != null) {
            if (AbstractC5288xp.f60487a < 23 || M48209a == 0 || this.f57156Q0) {
                m49294U();
                m49293P();
            } else {
                m50481a(interfaceC4396gdM49287I, M48209a);
            }
        }
        if (M48209a == 0 || M48209a == this.f57159T0) {
            m50465d0();
            m50464c0();
            return;
        }
        m50474l0();
        m50464c0();
        if (iMo47432b == 2) {
            m50476n0();
        }
    }

    /* JADX INFO: renamed from: b */
    private static Point m50461b(C4506jd c4506jd, C4318e9 c4318e9) {
        int i3 = c4318e9.f54152s;
        int i4 = c4318e9.f54151r;
        boolean z2 = i3 > i4;
        int i5 = z2 ? i3 : i4;
        if (z2) {
            i3 = i4;
        }
        float f3 = i3 / i5;
        for (int i6 : f57146s1) {
            int i7 = (int) (i6 * f3);
            if (i6 <= i5 || i7 <= i3) {
                break;
            }
            if (AbstractC5288xp.f60487a >= 21) {
                int i8 = z2 ? i7 : i6;
                if (!z2) {
                    i6 = i7;
                }
                Point pointM49001a = c4506jd.m49001a(i8, i6);
                if (c4506jd.m49004a(pointM49001a.x, pointM49001a.y, c4318e9.f54153t)) {
                    return pointM49001a;
                }
            } else {
                try {
                    int iM53912a = AbstractC5288xp.m53912a(i6, 16) * 16;
                    int iM53912a2 = AbstractC5288xp.m53912a(i7, 16) * 16;
                    if (iM53912a * iM53912a2 <= AbstractC4617md.m49705b()) {
                        int i9 = z2 ? iM53912a2 : iM53912a;
                        if (!z2) {
                            iM53912a = iM53912a2;
                        }
                        return new Point(i9, iM53912a);
                    }
                } catch (AbstractC4617md.c unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    protected static int m50462c(C4506jd c4506jd, C4318e9 c4318e9) {
        if (c4318e9.f54147n == -1) {
            return m50453a(c4506jd, c4318e9);
        }
        int size = c4318e9.f54148o.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += ((byte[]) c4318e9.f54148o.get(i3)).length;
        }
        return c4318e9.f54147n + length;
    }

    /* JADX INFO: renamed from: c */
    private boolean m50463c(C4506jd c4506jd) {
        return AbstractC5288xp.f60487a >= 23 && !this.f57180o1 && !m50489h(c4506jd.f55459a) && (!c4506jd.f55465g || C4390g7.m48210b(this.f57149J0));
    }

    /* JADX INFO: renamed from: c0 */
    private void m50464c0() {
        InterfaceC4396gd interfaceC4396gdM49287I;
        this.f57162W0 = false;
        if (AbstractC5288xp.f60487a < 23 || !this.f57180o1 || (interfaceC4396gdM49287I = m49287I()) == null) {
            return;
        }
        this.f57182q1 = new b(interfaceC4396gdM49287I);
    }

    /* JADX INFO: renamed from: d0 */
    private void m50465d0() {
        this.f57179n1 = null;
    }

    /* JADX INFO: renamed from: e0 */
    private static boolean m50466e0() {
        return "NVIDIA".equals(AbstractC5288xp.f60489c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:608:0x0828  */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: f0 */
    private static boolean m50467f0() {
        /*
            Method dump skipped, instruction units count: 3044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C4792od.m50467f0():boolean");
    }

    /* JADX INFO: renamed from: g */
    private static boolean m50468g(long j3) {
        return j3 < -30000;
    }

    /* JADX INFO: renamed from: g0 */
    private void m50469g0() {
        if (this.f57168c1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f57151L0.m53626a(this.f57168c1, jElapsedRealtime - this.f57167b1);
            this.f57168c1 = 0;
            this.f57167b1 = jElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m50470h(long j3) {
        return j3 < -500000;
    }

    /* JADX INFO: renamed from: i0 */
    private void m50471i0() {
        int i3 = this.f57174i1;
        if (i3 != 0) {
            this.f57151L0.m53632b(this.f57173h1, i3);
            this.f57173h1 = 0L;
            this.f57174i1 = 0;
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m50472j0() {
        int i3 = this.f57175j1;
        if (i3 == -1 && this.f57176k1 == -1) {
            return;
        }
        C5289xq c5289xq = this.f57179n1;
        if (c5289xq != null && c5289xq.f60504a == i3 && c5289xq.f60505b == this.f57176k1 && c5289xq.f60506c == this.f57177l1 && c5289xq.f60507d == this.f57178m1) {
            return;
        }
        C5289xq c5289xq2 = new C5289xq(this.f57175j1, this.f57176k1, this.f57177l1, this.f57178m1);
        this.f57179n1 = c5289xq2;
        this.f57151L0.m53634b(c5289xq2);
    }

    /* JADX INFO: renamed from: k0 */
    private void m50473k0() {
        if (this.f57160U0) {
            this.f57151L0.m53629a(this.f57158S0);
        }
    }

    /* JADX INFO: renamed from: l0 */
    private void m50474l0() {
        C5289xq c5289xq = this.f57179n1;
        if (c5289xq != null) {
            this.f57151L0.m53634b(c5289xq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public void m50475m0() {
        m49301a0();
    }

    /* JADX INFO: renamed from: n0 */
    private void m50476n0() {
        this.f57166a1 = this.f57152M0 > 0 ? SystemClock.elapsedRealtime() + this.f57152M0 : C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: K */
    protected boolean mo49289K() {
        return this.f57180o1 && AbstractC5288xp.f60487a < 23;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: Q */
    protected void mo48489Q() {
        super.mo48489Q();
        m50464c0();
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: W */
    protected void mo49295W() {
        super.mo49295W();
        this.f57170e1 = 0;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected float mo48491a(float f3, C4318e9 c4318e9, C4318e9[] c4318e9Arr) {
        float fMax = -1.0f;
        for (C4318e9 c4318e10 : c4318e9Arr) {
            float f4 = c4318e10.f54153t;
            if (f4 != -1.0f) {
                fMax = Math.max(fMax, f4);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f3;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected int mo48493a(InterfaceC4580ld interfaceC4580ld, C4318e9 c4318e9) {
        int i3 = 0;
        if (!AbstractC4435hf.m48543i(c4318e9.f54146m)) {
            return d50.m47099a(0);
        }
        boolean z2 = c4318e9.f54149p != null;
        List listM50454a = m50454a(interfaceC4580ld, c4318e9, z2, false);
        if (z2 && listM50454a.isEmpty()) {
            listM50454a = m50454a(interfaceC4580ld, c4318e9, false, false);
        }
        if (listM50454a.isEmpty()) {
            return d50.m47099a(1);
        }
        if (!AbstractC4543kd.m49277d(c4318e9)) {
            return d50.m47099a(2);
        }
        C4506jd c4506jd = (C4506jd) listM50454a.get(0);
        boolean zM49009b = c4506jd.m49009b(c4318e9);
        int i4 = c4506jd.m49010c(c4318e9) ? 16 : 8;
        if (zM49009b) {
            List listM50454a2 = m50454a(interfaceC4580ld, c4318e9, z2, true);
            if (!listM50454a2.isEmpty()) {
                C4506jd c4506jd2 = (C4506jd) listM50454a2.get(0);
                if (c4506jd2.m49009b(c4318e9) && c4506jd2.m49010c(c4318e9)) {
                    i3 = 32;
                }
            }
        }
        return d50.m47100b(zM49009b ? 4 : 3, i4, i3);
    }

    /* JADX INFO: renamed from: a */
    protected MediaFormat m50477a(C4318e9 c4318e9, String str, a aVar, float f3, boolean z2, int i3) {
        Pair pairM49692a;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", c4318e9.f54151r);
        mediaFormat.setInteger("height", c4318e9.f54152s);
        AbstractC4909rd.m51221a(mediaFormat, c4318e9.f54148o);
        AbstractC4909rd.m51218a(mediaFormat, "frame-rate", c4318e9.f54153t);
        AbstractC4909rd.m51219a(mediaFormat, "rotation-degrees", c4318e9.f54154u);
        AbstractC4909rd.m51217a(mediaFormat, c4318e9.f54158y);
        if ("video/dolby-vision".equals(c4318e9.f54146m) && (pairM49692a = AbstractC4617md.m49692a(c4318e9)) != null) {
            AbstractC4909rd.m51219a(mediaFormat, Scopes.PROFILE, ((Integer) pairM49692a.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f57184a);
        mediaFormat.setInteger("max-height", aVar.f57185b);
        AbstractC4909rd.m51219a(mediaFormat, "max-input-size", aVar.f57186c);
        if (AbstractC5288xp.f60487a >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f3);
            }
        }
        if (z2) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i3 != 0) {
            m50456a(mediaFormat, i3);
        }
        return mediaFormat;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected InterfaceC4396gd.a mo48495a(C4506jd c4506jd, C4318e9 c4318e9, MediaCrypto mediaCrypto, float f3) {
        C4390g7 c4390g7 = this.f57159T0;
        if (c4390g7 != null && c4390g7.f54630a != c4506jd.f55465g) {
            c4390g7.release();
            this.f57159T0 = null;
        }
        String str = c4506jd.f55461c;
        a aVarM50478a = m50478a(c4506jd, c4318e9, m47449t());
        this.f57155P0 = aVarM50478a;
        MediaFormat mediaFormatM50477a = m50477a(c4318e9, str, aVarM50478a, f3, this.f57154O0, this.f57180o1 ? this.f57181p1 : 0);
        if (this.f57158S0 == null) {
            if (!m50463c(c4506jd)) {
                throw new IllegalStateException();
            }
            if (this.f57159T0 == null) {
                this.f57159T0 = C4390g7.m48209a(this.f57149J0, c4506jd.f55465g);
            }
            this.f57158S0 = this.f57159T0;
        }
        return InterfaceC4396gd.a.m48261a(c4506jd, mediaFormatM50477a, c4318e9, this.f57158S0, mediaCrypto);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected C4470id mo49297a(Throwable th, C4506jd c4506jd) {
        return new C4755nd(th, c4506jd, this.f57158S0);
    }

    /* JADX INFO: renamed from: a */
    protected a m50478a(C4506jd c4506jd, C4318e9 c4318e9, C4318e9[] c4318e9Arr) {
        int iM50453a;
        int iMax = c4318e9.f54151r;
        int iMax2 = c4318e9.f54152s;
        int iM50462c = m50462c(c4506jd, c4318e9);
        if (c4318e9Arr.length == 1) {
            if (iM50462c != -1 && (iM50453a = m50453a(c4506jd, c4318e9)) != -1) {
                iM50462c = Math.min((int) (iM50462c * 1.5f), iM50453a);
            }
            return new a(iMax, iMax2, iM50462c);
        }
        int length = c4318e9Arr.length;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3++) {
            C4318e9 c4318e9M47549a = c4318e9Arr[i3];
            if (c4318e9.f54158y != null && c4318e9M47549a.f54158y == null) {
                c4318e9M47549a = c4318e9M47549a.m47506a().m47544a(c4318e9.f54158y).m47549a();
            }
            if (c4506jd.m49002a(c4318e9, c4318e9M47549a).f57346d != 0) {
                int i4 = c4318e9M47549a.f54151r;
                z2 |= i4 == -1 || c4318e9M47549a.f54152s == -1;
                iMax = Math.max(iMax, i4);
                iMax2 = Math.max(iMax2, c4318e9M47549a.f54152s);
                iM50462c = Math.max(iM50462c, m50462c(c4506jd, c4318e9M47549a));
            }
        }
        if (z2) {
            AbstractC4791oc.m50452d("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointM50461b = m50461b(c4506jd, c4318e9);
            if (pointM50461b != null) {
                iMax = Math.max(iMax, pointM50461b.x);
                iMax2 = Math.max(iMax2, pointM50461b.y);
                iM50462c = Math.max(iM50462c, m50453a(c4506jd, c4318e9.m47506a().m47571q(iMax).m47561g(iMax2).m47549a()));
                AbstractC4791oc.m50452d("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new a(iMax, iMax2, iM50462c);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected C4821p5 mo48496a(C4355f9 c4355f9) throws C5344z7 {
        C4821p5 c4821p5Mo48496a = super.mo48496a(c4355f9);
        this.f57151L0.m53627a(c4355f9.f54389b, c4821p5Mo48496a);
        return c4821p5Mo48496a;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected C4821p5 mo48497a(C4506jd c4506jd, C4318e9 c4318e9, C4318e9 c4318e10) {
        C4821p5 c4821p5M49002a = c4506jd.m49002a(c4318e9, c4318e10);
        int i3 = c4821p5M49002a.f57347e;
        int i4 = c4318e10.f54151r;
        a aVar = this.f57155P0;
        if (i4 > aVar.f57184a || c4318e10.f54152s > aVar.f57185b) {
            i3 |= 256;
        }
        if (m50462c(c4506jd, c4318e10) > this.f57155P0.f57186c) {
            i3 |= 64;
        }
        int i5 = i3;
        return new C4821p5(c4506jd.f55459a, c4318e9, c4318e10, i5 != 0 ? 0 : c4821p5M49002a.f57346d, i5);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected List mo48498a(InterfaceC4580ld interfaceC4580ld, C4318e9 c4318e9, boolean z2) {
        return m50454a(interfaceC4580ld, c4318e9, z2, this.f57180o1);
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2, com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public void mo47427a(float f3, float f4) throws C5344z7 {
        super.mo47427a(f3, f4);
        this.f57150K0.m53241b(f3);
    }

    @Override // com.applovin.impl.AbstractC4311e2, com.applovin.impl.C4913rh.b
    /* JADX INFO: renamed from: a */
    public void mo46964a(int i3, Object obj) throws C5344z7 {
        if (i3 == 1) {
            m50460a(obj);
            return;
        }
        if (i3 == 7) {
            this.f57183r1 = (InterfaceC5178uq) obj;
            return;
        }
        if (i3 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f57181p1 != iIntValue) {
                this.f57181p1 = iIntValue;
                if (this.f57180o1) {
                    m49294U();
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 4) {
            if (i3 != 5) {
                super.mo46964a(i3, obj);
                return;
            } else {
                this.f57150K0.m53238a(((Integer) obj).intValue());
                return;
            }
        }
        this.f57161V0 = ((Integer) obj).intValue();
        InterfaceC4396gd interfaceC4396gdM49287I = m49287I();
        if (interfaceC4396gdM49287I != null) {
            interfaceC4396gdM49287I.mo48177c(this.f57161V0);
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46705a(long j3, boolean z2) throws C5344z7 {
        super.mo46705a(j3, z2);
        m50464c0();
        this.f57150K0.m53244d();
        this.f57171f1 = C16907C.TIME_UNSET;
        this.f57165Z0 = C16907C.TIME_UNSET;
        this.f57169d1 = 0;
        if (z2) {
            m50476n0();
        } else {
            this.f57166a1 = C16907C.TIME_UNSET;
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected void mo48499a(C4318e9 c4318e9, MediaFormat mediaFormat) {
        InterfaceC4396gd interfaceC4396gdM49287I = m49287I();
        if (interfaceC4396gdM49287I != null) {
            interfaceC4396gdM49287I.mo48177c(this.f57161V0);
        }
        if (this.f57180o1) {
            this.f57175j1 = c4318e9.f54151r;
            this.f57176k1 = c4318e9.f54152s;
        } else {
            AbstractC4198b1.m46363a(mediaFormat);
            boolean z2 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f57175j1 = z2 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f57176k1 = z2 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f3 = c4318e9.f54155v;
        this.f57178m1 = f3;
        if (AbstractC5288xp.f60487a >= 21) {
            int i3 = c4318e9.f54154u;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f57175j1;
                this.f57175j1 = this.f57176k1;
                this.f57176k1 = i4;
                this.f57178m1 = 1.0f / f3;
            }
        } else {
            this.f57177l1 = c4318e9.f54154u;
        }
        this.f57150K0.m53237a(c4318e9.f54153t);
    }

    /* JADX INFO: renamed from: a */
    protected void m50479a(InterfaceC4396gd interfaceC4396gd, int i3, long j3) {
        AbstractC4554ko.m49326a("dropVideoBuffer");
        interfaceC4396gd.mo48171a(i3, false);
        AbstractC4554ko.m49325a();
        m50488f(1);
    }

    /* JADX INFO: renamed from: a */
    protected void m50480a(InterfaceC4396gd interfaceC4396gd, int i3, long j3, long j4) {
        m50472j0();
        AbstractC4554ko.m49326a("releaseOutputBuffer");
        interfaceC4396gd.mo48170a(i3, j4);
        AbstractC4554ko.m49325a();
        this.f57172g1 = SystemClock.elapsedRealtime() * 1000;
        this.f55806E0.f56253e++;
        this.f57169d1 = 0;
        m50490h0();
    }

    /* JADX INFO: renamed from: a */
    protected void m50481a(InterfaceC4396gd interfaceC4396gd, Surface surface) {
        interfaceC4396gd.mo48173a(surface);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected void mo49298a(C4784o5 c4784o5) {
        if (this.f57157R0) {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC4198b1.m46363a(c4784o5.f57081g);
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
                    m50457a(m49287I(), bArr);
                }
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected void mo48500a(Exception exc) {
        AbstractC4791oc.m50446a("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f57151L0.m53635b(exc);
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected void mo48501a(String str, long j3, long j4) {
        this.f57151L0.m53631a(str, j3, j4);
        this.f57156Q0 = m50489h(str);
        this.f57157R0 = ((C4506jd) AbstractC4198b1.m46363a(m49288J())).m49007b();
        if (AbstractC5288xp.f60487a < 23 || !this.f57180o1) {
            return;
        }
        this.f57182q1 = new b((InterfaceC4396gd) AbstractC4198b1.m46363a(m49287I()));
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo47430a(boolean z2, boolean z3) {
        super.mo47430a(z2, z3);
        boolean z4 = m47446q().f58719a;
        AbstractC4198b1.m46369b((z4 && this.f57181p1 == 0) ? false : true);
        if (this.f57180o1 != z4) {
            this.f57180o1 = z4;
            m49294U();
        }
        this.f57151L0.m53633b(this.f55806E0);
        this.f57150K0.m53243c();
        this.f57163X0 = z3;
        this.f57164Y0 = false;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: a */
    protected boolean mo48502a(long j3, long j4, InterfaceC4396gd interfaceC4396gd, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, C4318e9 c4318e9) {
        AbstractC4198b1.m46363a(interfaceC4396gd);
        if (this.f57165Z0 == C16907C.TIME_UNSET) {
            this.f57165Z0 = j3;
        }
        if (j5 != this.f57171f1) {
            this.f57150K0.m53242b(j5);
            this.f57171f1 = j5;
        }
        long jM49291M = m49291M();
        long j6 = j5 - jM49291M;
        if (z2 && !z3) {
            m50486c(interfaceC4396gd, i3, j6);
            return true;
        }
        double dM49292N = m49292N();
        boolean z4 = mo47432b() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j7 = (long) ((j5 - j3) / dM49292N);
        if (z4) {
            j7 -= jElapsedRealtime - j4;
        }
        if (this.f57158S0 == this.f57159T0) {
            if (!m50468g(j7)) {
                return false;
            }
            m50486c(interfaceC4396gd, i3, j6);
            m50492j(j7);
            return true;
        }
        long j8 = jElapsedRealtime - this.f57172g1;
        boolean z5 = this.f57164Y0 ? !this.f57162W0 : z4 || this.f57163X0;
        if (this.f57166a1 == C16907C.TIME_UNSET && j3 >= jM49291M && (z5 || (z4 && m50487d(j7, j8)))) {
            long jNanoTime = System.nanoTime();
            m50455a(j6, jNanoTime, c4318e9);
            if (AbstractC5288xp.f60487a >= 21) {
                m50480a(interfaceC4396gd, i3, j6, jNanoTime);
            } else {
                m50483b(interfaceC4396gd, i3, j6);
            }
            m50492j(j7);
            return true;
        }
        if (z4 && j3 != this.f57165Z0) {
            long jNanoTime2 = System.nanoTime();
            long jM53236a = this.f57150K0.m53236a((j7 * 1000) + jNanoTime2);
            long j9 = (jM53236a - jNanoTime2) / 1000;
            boolean z6 = this.f57166a1 != C16907C.TIME_UNSET;
            if (m50482a(j9, j4, z3) && m50485b(j3, z6)) {
                return false;
            }
            if (m50484b(j9, j4, z3)) {
                if (z6) {
                    m50486c(interfaceC4396gd, i3, j6);
                } else {
                    m50479a(interfaceC4396gd, i3, j6);
                }
                m50492j(j9);
                return true;
            }
            if (AbstractC5288xp.f60487a >= 21) {
                if (j9 < 50000) {
                    m50455a(j6, jM53236a, c4318e9);
                    m50480a(interfaceC4396gd, i3, j6, jM53236a);
                    m50492j(j9);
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
                m50455a(j6, jM53236a, c4318e9);
                m50483b(interfaceC4396gd, i3, j6);
                m50492j(j9);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    protected boolean m50482a(long j3, long j4, boolean z2) {
        return m50470h(j3) && !z2;
    }

    /* JADX INFO: renamed from: b */
    protected void m50483b(InterfaceC4396gd interfaceC4396gd, int i3, long j3) {
        m50472j0();
        AbstractC4554ko.m49326a("releaseOutputBuffer");
        interfaceC4396gd.mo48171a(i3, true);
        AbstractC4554ko.m49325a();
        this.f57172g1 = SystemClock.elapsedRealtime() * 1000;
        this.f55806E0.f56253e++;
        this.f57169d1 = 0;
        m50490h0();
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: b */
    protected void mo48503b(C4784o5 c4784o5) {
        boolean z2 = this.f57180o1;
        if (!z2) {
            this.f57170e1++;
        }
        if (AbstractC5288xp.f60487a >= 23 || !z2) {
            return;
        }
        m50491i(c4784o5.f57080f);
    }

    /* JADX INFO: renamed from: b */
    protected boolean m50484b(long j3, long j4, boolean z2) {
        return m50468g(j3) && !z2;
    }

    /* JADX INFO: renamed from: b */
    protected boolean m50485b(long j3, boolean z2) throws C5344z7 {
        int iM47433b = m47433b(j3);
        if (iM47433b == 0) {
            return false;
        }
        C4609m5 c4609m5 = this.f55806E0;
        c4609m5.f56257i++;
        int i3 = this.f57170e1 + iM47433b;
        if (z2) {
            c4609m5.f56254f += i3;
        } else {
            m50488f(i3);
        }
        m49285G();
        return true;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: b */
    protected boolean mo49303b(C4506jd c4506jd) {
        return this.f57158S0 != null || m50463c(c4506jd);
    }

    /* JADX INFO: renamed from: c */
    protected void m50486c(InterfaceC4396gd interfaceC4396gd, int i3, long j3) {
        AbstractC4554ko.m49326a("skipVideoBuffer");
        interfaceC4396gd.mo48171a(i3, false);
        AbstractC4554ko.m49325a();
        this.f55806E0.f56254f++;
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: d */
    protected void mo49305d(long j3) {
        super.mo49305d(j3);
        if (this.f57180o1) {
            return;
        }
        this.f57170e1--;
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: d */
    public boolean mo46709d() {
        C4390g7 c4390g7;
        if (super.mo46709d() && (this.f57162W0 || (((c4390g7 = this.f57159T0) != null && this.f57158S0 == c4390g7) || m49287I() == null || this.f57180o1))) {
            this.f57166a1 = C16907C.TIME_UNSET;
            return true;
        }
        if (this.f57166a1 == C16907C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f57166a1) {
            return true;
        }
        this.f57166a1 = C16907C.TIME_UNSET;
        return false;
    }

    /* JADX INFO: renamed from: d */
    protected boolean m50487d(long j3, long j4) {
        return m50468g(j3) && j4 > 100000;
    }

    /* JADX INFO: renamed from: f */
    protected void m50488f(int i3) {
        C4609m5 c4609m5 = this.f55806E0;
        c4609m5.f56255g += i3;
        this.f57168c1 += i3;
        int i4 = this.f57169d1 + i3;
        this.f57169d1 = i4;
        c4609m5.f56256h = Math.max(i4, c4609m5.f56256h);
        int i5 = this.f57153N0;
        if (i5 <= 0 || this.f57168c1 < i5) {
            return;
        }
        m50469g0();
    }

    @Override // com.applovin.impl.AbstractC4543kd
    /* JADX INFO: renamed from: g */
    protected void mo48506g(String str) {
        this.f57151L0.m53630a(str);
    }

    @Override // com.applovin.impl.InterfaceC4877qi, com.applovin.impl.InterfaceC4914ri
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX INFO: renamed from: h */
    protected boolean m50489h(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C4792od.class) {
            try {
                if (!f57147t1) {
                    f57148u1 = m50467f0();
                    f57147t1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f57148u1;
    }

    /* JADX INFO: renamed from: h0 */
    void m50490h0() {
        this.f57164Y0 = true;
        if (this.f57162W0) {
            return;
        }
        this.f57162W0 = true;
        this.f57151L0.m53629a(this.f57158S0);
        this.f57160U0 = true;
    }

    /* JADX INFO: renamed from: i */
    protected void m50491i(long j3) {
        m49306f(j3);
        m50472j0();
        this.f55806E0.f56253e++;
        m50490h0();
        mo49305d(j3);
    }

    /* JADX INFO: renamed from: j */
    protected void m50492j(long j3) {
        this.f55806E0.m49662a(j3);
        this.f57173h1 += j3;
        this.f57174i1++;
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: v */
    protected void mo46710v() {
        m50465d0();
        m50464c0();
        this.f57160U0 = false;
        this.f57150K0.m53240b();
        this.f57182q1 = null;
        try {
            super.mo46710v();
        } finally {
            this.f57151L0.m53628a(this.f55806E0);
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: w */
    protected void mo47451w() {
        C4390g7 c4390g7;
        try {
            super.mo47451w();
            c4390g7 = this.f57159T0;
            if (c4390g7 != null) {
                if (this.f57158S0 == c4390g7) {
                    this.f57158S0 = null;
                }
            }
        } finally {
            if (this.f57159T0 != null) {
                Surface surface = this.f57158S0;
                c4390g7 = this.f57159T0;
                if (surface == c4390g7) {
                    this.f57158S0 = null;
                }
                c4390g7.release();
                this.f57159T0 = null;
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: x */
    protected void mo47452x() {
        super.mo47452x();
        this.f57168c1 = 0;
        this.f57167b1 = SystemClock.elapsedRealtime();
        this.f57172g1 = SystemClock.elapsedRealtime() * 1000;
        this.f57173h1 = 0L;
        this.f57174i1 = 0;
        this.f57150K0.m53245e();
    }

    @Override // com.applovin.impl.AbstractC4543kd, com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: y */
    protected void mo47453y() {
        this.f57166a1 = C16907C.TIME_UNSET;
        m50469g0();
        m50471i0();
        this.f57150K0.m53246f();
        super.mo47453y();
    }
}
