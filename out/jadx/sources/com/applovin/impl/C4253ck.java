package com.applovin.impl;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.applovin.impl.ck */
/* JADX INFO: loaded from: classes14.dex */
public class C4253ck extends AbstractC4274d2 implements InterfaceC4876qh {

    /* JADX INFO: renamed from: A */
    private int f53630A;

    /* JADX INFO: renamed from: B */
    private int f53631B;

    /* JADX INFO: renamed from: C */
    private C4609m5 f53632C;

    /* JADX INFO: renamed from: D */
    private C4609m5 f53633D;

    /* JADX INFO: renamed from: E */
    private int f53634E;

    /* JADX INFO: renamed from: F */
    private C4568l1 f53635F;

    /* JADX INFO: renamed from: G */
    private float f53636G;

    /* JADX INFO: renamed from: H */
    private boolean f53637H;

    /* JADX INFO: renamed from: I */
    private List f53638I;

    /* JADX INFO: renamed from: J */
    private boolean f53639J;

    /* JADX INFO: renamed from: K */
    private boolean f53640K;

    /* JADX INFO: renamed from: L */
    private boolean f53641L;

    /* JADX INFO: renamed from: M */
    private boolean f53642M;

    /* JADX INFO: renamed from: N */
    private C4865q6 f53643N;

    /* JADX INFO: renamed from: O */
    private C5289xq f53644O;

    /* JADX INFO: renamed from: b */
    protected final InterfaceC4877qi[] f53645b;

    /* JADX INFO: renamed from: c */
    private final C4237c4 f53646c;

    /* JADX INFO: renamed from: d */
    private final Context f53647d;

    /* JADX INFO: renamed from: e */
    private final C4205b8 f53648e;

    /* JADX INFO: renamed from: f */
    private final c f53649f;

    /* JADX INFO: renamed from: g */
    private final d f53650g;

    /* JADX INFO: renamed from: h */
    private final CopyOnWriteArraySet f53651h;

    /* JADX INFO: renamed from: i */
    private final C4896r0 f53652i;

    /* JADX INFO: renamed from: j */
    private final C4605m1 f53653j;

    /* JADX INFO: renamed from: k */
    private final C4780o1 f53654k;

    /* JADX INFO: renamed from: l */
    private final C4478il f53655l;

    /* JADX INFO: renamed from: m */
    private final C4410gr f53656m;

    /* JADX INFO: renamed from: n */
    private final C4263cs f53657n;

    /* JADX INFO: renamed from: o */
    private final long f53658o;

    /* JADX INFO: renamed from: p */
    private C4318e9 f53659p;

    /* JADX INFO: renamed from: q */
    private C4318e9 f53660q;

    /* JADX INFO: renamed from: r */
    private AudioTrack f53661r;

    /* JADX INFO: renamed from: s */
    private Object f53662s;

    /* JADX INFO: renamed from: t */
    private Surface f53663t;

    /* JADX INFO: renamed from: u */
    private SurfaceHolder f53664u;

    /* JADX INFO: renamed from: v */
    private C4916rk f53665v;

    /* JADX INFO: renamed from: w */
    private boolean f53666w;

    /* JADX INFO: renamed from: x */
    private TextureView f53667x;

    /* JADX INFO: renamed from: y */
    private int f53668y;

    /* JADX INFO: renamed from: z */
    private int f53669z;

    /* JADX INFO: renamed from: com.applovin.impl.ck$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Context f53670a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC5133ti f53671b;

        /* JADX INFO: renamed from: c */
        private InterfaceC4570l3 f53672c;

        /* JADX INFO: renamed from: d */
        private long f53673d;

        /* JADX INFO: renamed from: e */
        private AbstractC5213vo f53674e;

        /* JADX INFO: renamed from: f */
        private InterfaceC4247ce f53675f;

        /* JADX INFO: renamed from: g */
        private InterfaceC4542kc f53676g;

        /* JADX INFO: renamed from: h */
        private InterfaceC5301y1 f53677h;

        /* JADX INFO: renamed from: i */
        private C4896r0 f53678i;

        /* JADX INFO: renamed from: j */
        private Looper f53679j;

        /* JADX INFO: renamed from: k */
        private C4568l1 f53680k;

        /* JADX INFO: renamed from: l */
        private boolean f53681l;

        /* JADX INFO: renamed from: m */
        private int f53682m;

        /* JADX INFO: renamed from: n */
        private boolean f53683n;

        /* JADX INFO: renamed from: o */
        private boolean f53684o;

        /* JADX INFO: renamed from: p */
        private int f53685p;

        /* JADX INFO: renamed from: q */
        private int f53686q;

        /* JADX INFO: renamed from: r */
        private boolean f53687r;

        /* JADX INFO: renamed from: s */
        private C4512jj f53688s;

        /* JADX INFO: renamed from: t */
        private long f53689t;

        /* JADX INFO: renamed from: u */
        private long f53690u;

        /* JADX INFO: renamed from: v */
        private InterfaceC4505jc f53691v;

        /* JADX INFO: renamed from: w */
        private long f53692w;

        /* JADX INFO: renamed from: x */
        private long f53693x;

        /* JADX INFO: renamed from: y */
        private boolean f53694y;

        /* JADX INFO: renamed from: z */
        private boolean f53695z;

        public b(Context context) {
            this(context, new C4499j6(context), new C4203b6());
        }

        public b(Context context, InterfaceC5133ti interfaceC5133ti, InterfaceC4750n8 interfaceC4750n8) {
            this(context, interfaceC5133ti, new C4573l6(context), new C4426h6(context, interfaceC4750n8), new C4315e6(), C4938s5.m51415a(context), new C4896r0(InterfaceC4570l3.f55957a));
        }

        public b(Context context, InterfaceC5133ti interfaceC5133ti, AbstractC5213vo abstractC5213vo, InterfaceC4247ce interfaceC4247ce, InterfaceC4542kc interfaceC4542kc, InterfaceC5301y1 interfaceC5301y1, C4896r0 c4896r0) {
            this.f53670a = context;
            this.f53671b = interfaceC5133ti;
            this.f53674e = abstractC5213vo;
            this.f53675f = interfaceC4247ce;
            this.f53676g = interfaceC4542kc;
            this.f53677h = interfaceC5301y1;
            this.f53678i = c4896r0;
            this.f53679j = AbstractC5288xp.m53985d();
            this.f53680k = C4568l1.f55942g;
            this.f53682m = 0;
            this.f53685p = 1;
            this.f53686q = 0;
            this.f53687r = true;
            this.f53688s = C4512jj.f55543g;
            this.f53689t = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            this.f53690u = 15000L;
            this.f53691v = new C4278d6.b().m47112a();
            this.f53672c = InterfaceC4570l3.f55957a;
            this.f53692w = 500L;
            this.f53693x = 2000L;
        }

        /* JADX INFO: renamed from: m */
        static /* synthetic */ AbstractC5169uh m46918m(b bVar) {
            bVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: a */
        public C4253ck m46932a() {
            AbstractC4198b1.m46369b(!this.f53695z);
            this.f53695z = true;
            return new C4253ck(this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ck$c */
    /* JADX INFO: loaded from: classes10.dex */
    private final class c implements InterfaceC5252wq, InterfaceC4860q1, InterfaceC4184ao, InterfaceC4324ef, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C4916rk.b, C4780o1.b, C4605m1.b, C4478il.b, InterfaceC4876qh.c, InterfaceC4127a8 {
        private c() {
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45524a(int i3) {
            u10.m52792a(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: a */
        public void mo46933a(int i3, long j3) {
            C4253ck.this.f53652i.mo46933a(i3, j3);
        }

        @Override // com.applovin.impl.C4478il.b
        /* JADX INFO: renamed from: a */
        public void mo46934a(int i3, boolean z2) {
            Iterator it = C4253ck.this.f53651h.iterator();
            while (it.hasNext()) {
                ((InterfaceC4876qh.e) it.next()).mo45543b(i3, z2);
            }
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: a */
        public void mo46935a(long j3) {
            C4253ck.this.f53652i.mo46935a(j3);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: a */
        public void mo46936a(long j3, int i3) {
            C4253ck.this.f53652i.mo46936a(j3, i3);
        }

        @Override // com.applovin.impl.C4916rk.b
        /* JADX INFO: renamed from: a */
        public void mo46937a(Surface surface) {
            C4253ck.this.m46876a((Object) null);
        }

        @Override // com.applovin.impl.InterfaceC4324ef
        /* JADX INFO: renamed from: a */
        public void mo46938a(C4175af c4175af) {
            C4253ck.this.f53652i.mo45526a(c4175af);
            C4253ck.this.f53648e.m46480a(c4175af);
            Iterator it = C4253ck.this.f53651h.iterator();
            while (it.hasNext()) {
                ((InterfaceC4876qh.e) it.next()).mo45526a(c4175af);
            }
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo46939a(C4318e9 c4318e9) {
            k80.m49234a(this, c4318e9);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: a */
        public void mo46940a(C4318e9 c4318e9, C4821p5 c4821p5) {
            C4253ck.this.f53659p = c4318e9;
            C4253ck.this.f53652i.mo46940a(c4318e9, c4821p5);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45527a(AbstractC4370fo abstractC4370fo, int i3) {
            u10.m52793b(this, abstractC4370fo, i3);
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: a */
        public void mo46941a(C4609m5 c4609m5) {
            C4253ck.this.f53633D = c4609m5;
            C4253ck.this.f53652i.mo46941a(c4609m5);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45528a(C4759nh c4759nh) {
            u10.m52794c(this, c4759nh);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45529a(C4833ph c4833ph) {
            u10.m52795d(this, c4833ph);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45530a(C4840po c4840po, C5139to c5139to) {
            u10.m52796e(this, c4840po, c5139to);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45532a(InterfaceC4876qh.b bVar) {
            u10.m52797f(this, bVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45533a(InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, int i3) {
            u10.m52798g(this, fVar, fVar2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45534a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.d dVar) {
            u10.m52799h(this, interfaceC4876qh, dVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45535a(C4946sd c4946sd, int i3) {
            u10.m52800i(this, c4946sd, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45536a(C5165ud c5165ud) {
            u10.m52801j(this, c5165ud);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: a */
        public void mo46942a(C5289xq c5289xq) {
            C4253ck.this.f53644O = c5289xq;
            C4253ck.this.f53652i.mo45537a(c5289xq);
            Iterator it = C4253ck.this.f53651h.iterator();
            while (it.hasNext()) {
                ((InterfaceC4876qh.e) it.next()).mo45537a(c5289xq);
            }
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: a */
        public void mo46943a(Exception exc) {
            C4253ck.this.f53652i.mo46943a(exc);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: a */
        public void mo46944a(Object obj, long j3) {
            C4253ck.this.f53652i.mo46944a(obj, j3);
            if (C4253ck.this.f53662s == obj) {
                Iterator it = C4253ck.this.f53651h.iterator();
                while (it.hasNext()) {
                    ((InterfaceC4876qh.e) it.next()).mo45521a();
                }
            }
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: a */
        public void mo46945a(String str) {
            C4253ck.this.f53652i.mo46945a(str);
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: a */
        public void mo46946a(String str, long j3, long j4) {
            C4253ck.this.f53652i.mo46946a(str, j3, j4);
        }

        @Override // com.applovin.impl.InterfaceC4184ao
        /* JADX INFO: renamed from: a */
        public void mo46235a(List list) {
            C4253ck.this.f53638I = list;
            Iterator it = C4253ck.this.f53651h.iterator();
            while (it.hasNext()) {
                ((InterfaceC4876qh.e) it.next()).mo45538a(list);
            }
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: a */
        public void mo46947a(boolean z2) {
            if (C4253ck.this.f53637H == z2) {
                return;
            }
            C4253ck.this.f53637H = z2;
            C4253ck.this.m46856U();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public void mo45540a(boolean z2, int i3) {
            C4253ck.this.m46859Y();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45541b() {
            u10.m52803l(this);
        }

        @Override // com.applovin.impl.C4780o1.b
        /* JADX INFO: renamed from: b */
        public void mo46948b(float f3) {
            C4253ck.this.m46858X();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public void mo45542b(int i3) {
            C4253ck.this.m46859Y();
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: b */
        public void mo46949b(int i3, long j3, long j4) {
            C4253ck.this.f53652i.mo46949b(i3, j3, j4);
        }

        @Override // com.applovin.impl.C4916rk.b
        /* JADX INFO: renamed from: b */
        public void mo46950b(Surface surface) {
            C4253ck.this.m46876a(surface);
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo46951b(C4318e9 c4318e9) {
            g10.m48187a(this, c4318e9);
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: b */
        public void mo46952b(C4318e9 c4318e9, C4821p5 c4821p5) {
            C4253ck.this.f53660q = c4318e9;
            C4253ck.this.f53652i.mo46952b(c4318e9, c4821p5);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: b */
        public void mo46953b(C4609m5 c4609m5) {
            C4253ck.this.f53652i.mo46953b(c4609m5);
            C4253ck.this.f53659p = null;
            C4253ck.this.f53632C = null;
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45544b(C4759nh c4759nh) {
            u10.m52804m(this, c4759nh);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: b */
        public void mo46954b(Exception exc) {
            C4253ck.this.f53652i.mo46954b(exc);
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: b */
        public void mo46955b(String str) {
            C4253ck.this.f53652i.mo46955b(str);
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: b */
        public void mo46956b(String str, long j3, long j4) {
            C4253ck.this.f53652i.mo46956b(str, j3, j4);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45545b(boolean z2) {
            u10.m52805n(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45546b(boolean z2, int i3) {
            u10.m52806o(this, z2, i3);
        }

        @Override // com.applovin.impl.C4605m1.b
        /* JADX INFO: renamed from: c */
        public void mo46957c() {
            C4253ck.this.m46877a(false, -1, 3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo45548c(int i3) {
            u10.m52807p(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: c */
        public void mo46958c(C4609m5 c4609m5) {
            C4253ck.this.f53652i.mo46958c(c4609m5);
            C4253ck.this.f53660q = null;
            C4253ck.this.f53633D = null;
        }

        @Override // com.applovin.impl.InterfaceC4860q1
        /* JADX INFO: renamed from: c */
        public void mo46959c(Exception exc) {
            C4253ck.this.f53652i.mo46959c(exc);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public void mo45549c(boolean z2) {
            C4253ck.m46894k(C4253ck.this);
        }

        @Override // com.applovin.impl.C4478il.b
        /* JADX INFO: renamed from: d */
        public void mo46960d(int i3) {
            C4865q6 c4865q6M46882b = C4253ck.m46882b(C4253ck.this.f53655l);
            if (c4865q6M46882b.equals(C4253ck.this.f53643N)) {
                return;
            }
            C4253ck.this.f53643N = c4865q6M46882b;
            Iterator it = C4253ck.this.f53651h.iterator();
            while (it.hasNext()) {
                ((InterfaceC4876qh.e) it.next()).mo45531a(c4865q6M46882b);
            }
        }

        @Override // com.applovin.impl.InterfaceC5252wq
        /* JADX INFO: renamed from: d */
        public void mo46961d(C4609m5 c4609m5) {
            C4253ck.this.f53632C = c4609m5;
            C4253ck.this.f53652i.mo46961d(c4609m5);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo45551d(boolean z2) {
            u10.m52809r(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45552e(int i3) {
            u10.m52810s(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45553e(boolean z2) {
            u10.m52811t(this, z2);
        }

        @Override // com.applovin.impl.C4780o1.b
        /* JADX INFO: renamed from: f */
        public void mo46962f(int i3) {
            boolean zMo46504l = C4253ck.this.mo46504l();
            C4253ck.this.m46877a(zMo46504l, i3, C4253ck.m46879b(zMo46504l, i3));
        }

        @Override // com.applovin.impl.InterfaceC4127a8
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo45821f(boolean z2) {
            AbstractC4770ns.m50334a(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4127a8
        /* JADX INFO: renamed from: g */
        public void mo45822g(boolean z2) {
            C4253ck.this.m46859Y();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
            C4253ck.this.m46871a(surfaceTexture);
            C4253ck.this.m46869a(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C4253ck.this.m46876a((Object) null);
            C4253ck.this.m46869a(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
            C4253ck.this.m46869a(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
            C4253ck.this.m46869a(i4, i5);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (C4253ck.this.f53666w) {
                C4253ck.this.m46876a(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (C4253ck.this.f53666w) {
                C4253ck.this.m46876a((Object) null);
            }
            C4253ck.this.m46869a(0, 0);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ck$d */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class d implements InterfaceC5178uq, InterfaceC5191v2, C4913rh.b {

        /* JADX INFO: renamed from: a */
        private InterfaceC5178uq f53697a;

        /* JADX INFO: renamed from: b */
        private InterfaceC5191v2 f53698b;

        /* JADX INFO: renamed from: c */
        private InterfaceC5178uq f53699c;

        /* JADX INFO: renamed from: d */
        private InterfaceC5191v2 f53700d;

        private d() {
        }

        @Override // com.applovin.impl.InterfaceC5191v2
        /* JADX INFO: renamed from: a */
        public void mo46963a() {
            InterfaceC5191v2 interfaceC5191v2 = this.f53700d;
            if (interfaceC5191v2 != null) {
                interfaceC5191v2.mo46963a();
            }
            InterfaceC5191v2 interfaceC5191v3 = this.f53698b;
            if (interfaceC5191v3 != null) {
                interfaceC5191v3.mo46963a();
            }
        }

        @Override // com.applovin.impl.C4913rh.b
        /* JADX INFO: renamed from: a */
        public void mo46964a(int i3, Object obj) {
            if (i3 == 7) {
                this.f53697a = (InterfaceC5178uq) obj;
                return;
            }
            if (i3 == 8) {
                this.f53698b = (InterfaceC5191v2) obj;
                return;
            }
            if (i3 != 10000) {
                return;
            }
            C4916rk c4916rk = (C4916rk) obj;
            if (c4916rk == null) {
                this.f53699c = null;
                this.f53700d = null;
            } else {
                this.f53699c = c4916rk.getVideoFrameMetadataListener();
                this.f53700d = c4916rk.getCameraMotionListener();
            }
        }

        @Override // com.applovin.impl.InterfaceC5178uq
        /* JADX INFO: renamed from: a */
        public void mo46965a(long j3, long j4, C4318e9 c4318e9, MediaFormat mediaFormat) {
            InterfaceC5178uq interfaceC5178uq = this.f53699c;
            if (interfaceC5178uq != null) {
                interfaceC5178uq.mo46965a(j3, j4, c4318e9, mediaFormat);
            }
            InterfaceC5178uq interfaceC5178uq2 = this.f53697a;
            if (interfaceC5178uq2 != null) {
                interfaceC5178uq2.mo46965a(j3, j4, c4318e9, mediaFormat);
            }
        }

        @Override // com.applovin.impl.InterfaceC5191v2
        /* JADX INFO: renamed from: a */
        public void mo46966a(long j3, float[] fArr) {
            InterfaceC5191v2 interfaceC5191v2 = this.f53700d;
            if (interfaceC5191v2 != null) {
                interfaceC5191v2.mo46966a(j3, fArr);
            }
            InterfaceC5191v2 interfaceC5191v3 = this.f53698b;
            if (interfaceC5191v3 != null) {
                interfaceC5191v3.mo46966a(j3, fArr);
            }
        }
    }

    protected C4253ck(b bVar) throws Throwable {
        C4253ck c4253ck;
        C4237c4 c4237c4 = new C4237c4();
        this.f53646c = c4237c4;
        try {
            Context applicationContext = bVar.f53670a.getApplicationContext();
            this.f53647d = applicationContext;
            C4896r0 c4896r0 = bVar.f53678i;
            this.f53652i = c4896r0;
            b.m46918m(bVar);
            this.f53635F = bVar.f53680k;
            this.f53668y = bVar.f53685p;
            this.f53669z = bVar.f53686q;
            this.f53637H = bVar.f53684o;
            this.f53658o = bVar.f53693x;
            c cVar = new c();
            this.f53649f = cVar;
            d dVar = new d();
            this.f53650g = dVar;
            this.f53651h = new CopyOnWriteArraySet();
            Handler handler = new Handler(bVar.f53679j);
            InterfaceC4877qi[] interfaceC4877qiArrMo48936a = bVar.f53671b.mo48936a(handler, cVar, cVar, cVar, cVar);
            this.f53645b = interfaceC4877qiArrMo48936a;
            this.f53636G = 1.0f;
            if (AbstractC5288xp.f60487a < 21) {
                this.f53634E = m46886d(0);
            } else {
                this.f53634E = AbstractC5117t2.m52558a(applicationContext);
            }
            this.f53638I = Collections.emptyList();
            this.f53639J = true;
            try {
                C4205b8 c4205b8 = new C4205b8(interfaceC4877qiArrMo48936a, bVar.f53674e, bVar.f53675f, bVar.f53676g, bVar.f53677h, c4896r0, bVar.f53687r, bVar.f53688s, bVar.f53689t, bVar.f53690u, bVar.f53691v, bVar.f53692w, bVar.f53694y, bVar.f53672c, bVar.f53679j, this, new InterfaceC4876qh.b.a().m50866a(20, 21, 22, 23, 24, 25, 26, 27).m50867a());
                c4253ck = this;
                try {
                    c4253ck.f53648e = c4205b8;
                    c4205b8.m46481a((InterfaceC4876qh.c) cVar);
                    c4205b8.m46478a((InterfaceC4127a8) cVar);
                    if (bVar.f53673d > 0) {
                        c4205b8.m46494c(bVar.f53673d);
                    }
                    C4605m1 c4605m1 = new C4605m1(bVar.f53670a, handler, cVar);
                    c4253ck.f53653j = c4605m1;
                    c4605m1.m49623a(bVar.f53683n);
                    C4780o1 c4780o1 = new C4780o1(bVar.f53670a, handler, cVar);
                    c4253ck.f53654k = c4780o1;
                    c4780o1.m50352b(bVar.f53681l ? c4253ck.f53635F : null);
                    C4478il c4478il = new C4478il(bVar.f53670a, handler, cVar);
                    c4253ck.f53655l = c4478il;
                    c4478il.m48845a(AbstractC5288xp.m53988e(c4253ck.f53635F.f55946c));
                    C4410gr c4410gr = new C4410gr(bVar.f53670a);
                    c4253ck.f53656m = c4410gr;
                    c4410gr.m48355a(bVar.f53682m != 0);
                    C4263cs c4263cs = new C4263cs(bVar.f53670a);
                    c4253ck.f53657n = c4263cs;
                    c4263cs.m47026a(bVar.f53682m == 2);
                    c4253ck.f53643N = m46882b(c4478il);
                    c4253ck.f53644O = C5289xq.f60502f;
                    c4253ck.m46870a(1, 10, Integer.valueOf(c4253ck.f53634E));
                    c4253ck.m46870a(2, 10, Integer.valueOf(c4253ck.f53634E));
                    c4253ck.m46870a(1, 3, c4253ck.f53635F);
                    c4253ck.m46870a(2, 4, Integer.valueOf(c4253ck.f53668y));
                    c4253ck.m46870a(2, 5, Integer.valueOf(c4253ck.f53669z));
                    c4253ck.m46870a(1, 9, Boolean.valueOf(c4253ck.f53637H));
                    c4253ck.m46870a(2, 7, dVar);
                    c4253ck.m46870a(6, 8, dVar);
                    c4237c4.m46764e();
                } catch (Throwable th) {
                    th = th;
                    c4253ck.f53646c.m46764e();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c4253ck = this;
            }
        } catch (Throwable th3) {
            th = th3;
            c4253ck = this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m46856U() {
        this.f53652i.mo45539a(this.f53637H);
        Iterator it = this.f53651h.iterator();
        while (it.hasNext()) {
            ((InterfaceC4876qh.e) it.next()).mo45539a(this.f53637H);
        }
    }

    /* JADX INFO: renamed from: W */
    private void m46857W() {
        if (this.f53665v != null) {
            this.f53648e.m46473a(this.f53650g).m51263a(10000).m51264a((Object) null).m51276j();
            this.f53665v.m51294b(this.f53649f);
            this.f53665v = null;
        }
        TextureView textureView = this.f53667x;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f53649f) {
                AbstractC4791oc.m50452d("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f53667x.setSurfaceTextureListener(null);
            }
            this.f53667x = null;
        }
        SurfaceHolder surfaceHolder = this.f53664u;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f53649f);
            this.f53664u = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m46858X() {
        m46870a(1, 2, Float.valueOf(this.f53636G * this.f53654k.m50353d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m46859Y() {
        int iMo46507o = mo46507o();
        if (iMo46507o != 1) {
            if (iMo46507o == 2 || iMo46507o == 3) {
                this.f53656m.m48356b(mo46504l() && !m46897S());
                this.f53657n.m47027b(mo46504l());
                return;
            } else if (iMo46507o != 4) {
                throw new IllegalStateException();
            }
        }
        this.f53656m.m48356b(false);
        this.f53657n.m47027b(false);
    }

    /* JADX INFO: renamed from: Z */
    private void m46860Z() {
        this.f53646c.m46761b();
        if (Thread.currentThread() != mo46508p().getThread()) {
            String strM53934a = AbstractC5288xp.m53934a("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), mo46508p().getThread().getName());
            if (this.f53639J) {
                throw new IllegalStateException(strM53934a);
            }
            AbstractC4791oc.m50451c("SimpleExoPlayer", strM53934a, this.f53640K ? null : new IllegalStateException());
            this.f53640K = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m46869a(int i3, int i4) {
        if (i3 == this.f53630A && i4 == this.f53631B) {
            return;
        }
        this.f53630A = i3;
        this.f53631B = i4;
        this.f53652i.mo45525a(i3, i4);
        Iterator it = this.f53651h.iterator();
        while (it.hasNext()) {
            ((InterfaceC4876qh.e) it.next()).mo45525a(i3, i4);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m46870a(int i3, int i4, Object obj) {
        for (InterfaceC4877qi interfaceC4877qi : this.f53645b) {
            if (interfaceC4877qi.mo47435e() == i3) {
                this.f53648e.m46473a(interfaceC4877qi).m51263a(i4).m51264a(obj).m51276j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m46871a(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m46876a(surface);
        this.f53663t = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m46876a(Object obj) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        InterfaceC4877qi[] interfaceC4877qiArr = this.f53645b;
        int length = interfaceC4877qiArr.length;
        int i3 = 0;
        while (true) {
            z2 = true;
            if (i3 >= length) {
                break;
            }
            InterfaceC4877qi interfaceC4877qi = interfaceC4877qiArr[i3];
            if (interfaceC4877qi.mo47435e() == 2) {
                arrayList.add(this.f53648e.m46473a(interfaceC4877qi).m51263a(1).m51264a(obj).m51276j());
            }
            i3++;
        }
        Object obj2 = this.f53662s;
        if (obj2 == null || obj2 == obj) {
            z2 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C4913rh) it.next()).m51267a(this.f53658o);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z2 = false;
            Object obj3 = this.f53662s;
            Surface surface = this.f53663t;
            if (obj3 == surface) {
                surface.release();
                this.f53663t = null;
            }
        }
        this.f53662s = obj;
        if (z2) {
            this.f53648e.m46487a(false, C5344z7.m54404a(new C4354f8(3), 1003));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m46877a(boolean z2, int i3, int i4) {
        int i5 = 0;
        boolean z3 = z2 && i3 != -1;
        if (z3 && i3 != 1) {
            i5 = 1;
        }
        this.f53648e.m46486a(z3, i5, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m46879b(boolean z2, int i3) {
        return (!z2 || i3 == 1) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C4865q6 m46882b(C4478il c4478il) {
        return new C4865q6(0, c4478il.m48846b(), c4478il.m48844a());
    }

    /* JADX INFO: renamed from: b */
    private void m46884b(SurfaceHolder surfaceHolder) {
        this.f53666w = false;
        this.f53664u = surfaceHolder;
        surfaceHolder.addCallback(this.f53649f);
        Surface surface = this.f53664u.getSurface();
        if (surface == null || !surface.isValid()) {
            m46869a(0, 0);
        } else {
            Rect surfaceFrame = this.f53664u.getSurfaceFrame();
            m46869a(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: renamed from: d */
    private int m46886d(int i3) {
        AudioTrack audioTrack = this.f53661r;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i3) {
            this.f53661r.release();
            this.f53661r = null;
        }
        if (this.f53661r == null) {
            this.f53661r = new AudioTrack(3, 4000, 4, 2, 2, 0, i3);
        }
        return this.f53661r.getAudioSessionId();
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ AbstractC5169uh m46894k(C4253ck c4253ck) {
        c4253ck.getClass();
        return null;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: A */
    public C5139to mo46464A() {
        m46860Z();
        return this.f53648e.mo46464A();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: C */
    public C5165ud mo46465C() {
        return this.f53648e.mo46465C();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: E */
    public int mo46466E() {
        m46860Z();
        return this.f53648e.mo46466E();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: F */
    public long mo46467F() {
        m46860Z();
        return this.f53648e.mo46467F();
    }

    /* JADX INFO: renamed from: R */
    public void m46896R() {
        m46860Z();
        m46857W();
        m46876a((Object) null);
        m46869a(0, 0);
    }

    /* JADX INFO: renamed from: S */
    public boolean m46897S() {
        m46860Z();
        return this.f53648e.m46468S();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public C5344z7 mo46493c() {
        m46860Z();
        return this.f53648e.mo46493c();
    }

    /* JADX INFO: renamed from: V */
    public void m46899V() {
        AudioTrack audioTrack;
        m46860Z();
        if (AbstractC5288xp.f60487a < 21 && (audioTrack = this.f53661r) != null) {
            audioTrack.release();
            this.f53661r = null;
        }
        this.f53653j.m49623a(false);
        this.f53655l.m48847c();
        this.f53656m.m48356b(false);
        this.f53657n.m47027b(false);
        this.f53654k.m50354e();
        this.f53648e.m46471W();
        this.f53652i.m51063i();
        m46857W();
        Surface surface = this.f53663t;
        if (surface != null) {
            surface.release();
            this.f53663t = null;
        }
        if (this.f53641L) {
            AbstractC4241c8.m46799a(AbstractC4198b1.m46363a((Object) null));
            throw null;
        }
        this.f53638I = Collections.emptyList();
        this.f53642M = true;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public C4833ph mo46472a() {
        m46860Z();
        return this.f53648e.mo46472a();
    }

    /* JADX INFO: renamed from: a */
    public void m46900a(float f3) {
        m46860Z();
        float fM53910a = AbstractC5288xp.m53910a(f3, 0.0f, 1.0f);
        if (this.f53636G == fM53910a) {
            return;
        }
        this.f53636G = fM53910a;
        m46858X();
        this.f53652i.mo45522a(fM53910a);
        Iterator it = this.f53651h.iterator();
        while (it.hasNext()) {
            ((InterfaceC4876qh.e) it.next()).mo45522a(fM53910a);
        }
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46474a(int i3) {
        m46860Z();
        this.f53648e.mo46474a(i3);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46475a(int i3, long j3) {
        m46860Z();
        this.f53652i.m51062h();
        this.f53648e.mo46475a(i3, j3);
    }

    /* JADX INFO: renamed from: a */
    public void m46901a(SurfaceHolder surfaceHolder) {
        m46860Z();
        if (surfaceHolder == null || surfaceHolder != this.f53664u) {
            return;
        }
        m46896R();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46476a(SurfaceView surfaceView) {
        m46860Z();
        if (surfaceView instanceof InterfaceC5141tq) {
            m46857W();
            m46876a((Object) surfaceView);
            m46884b(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof C4916rk)) {
                m46905c(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            m46857W();
            this.f53665v = (C4916rk) surfaceView;
            this.f53648e.m46473a(this.f53650g).m51263a(10000).m51264a(this.f53665v).m51276j();
            this.f53665v.m51293a(this.f53649f);
            m46876a(this.f53665v.getVideoSurface());
            m46884b(surfaceView.getHolder());
        }
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46477a(TextureView textureView) {
        m46860Z();
        if (textureView == null) {
            m46896R();
            return;
        }
        m46857W();
        this.f53667x = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            AbstractC4791oc.m50452d("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f53649f);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m46876a((Object) null);
            m46869a(0, 0);
        } else {
            m46871a(surfaceTexture);
            m46869a(textureView.getWidth(), textureView.getHeight());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46902a(InterfaceC4174ae interfaceC4174ae) {
        m46860Z();
        this.f53648e.m46479a(interfaceC4174ae);
    }

    /* JADX INFO: renamed from: a */
    public void m46903a(InterfaceC4876qh.c cVar) {
        AbstractC4198b1.m46363a(cVar);
        this.f53648e.m46481a(cVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46482a(InterfaceC4876qh.e eVar) {
        AbstractC4198b1.m46363a(eVar);
        this.f53651h.remove(eVar);
        m46904b((InterfaceC4876qh.c) eVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: a */
    public void mo46485a(boolean z2) {
        m46860Z();
        int iM50351a = this.f53654k.m50351a(z2, mo46507o());
        m46877a(z2, iM50351a, m46879b(z2, iM50351a));
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46488b() {
        m46860Z();
        boolean zMo46504l = mo46504l();
        int iM50351a = this.f53654k.m50351a(zMo46504l, 2);
        m46877a(zMo46504l, iM50351a, m46879b(zMo46504l, iM50351a));
        this.f53648e.mo46488b();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46489b(SurfaceView surfaceView) {
        m46860Z();
        m46901a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46490b(TextureView textureView) {
        m46860Z();
        if (textureView == null || textureView != this.f53667x) {
            return;
        }
        m46896R();
    }

    /* JADX INFO: renamed from: b */
    public void m46904b(InterfaceC4876qh.c cVar) {
        this.f53648e.m46497e(cVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46491b(InterfaceC4876qh.e eVar) {
        AbstractC4198b1.m46363a(eVar);
        this.f53651h.add(eVar);
        m46903a((InterfaceC4876qh.c) eVar);
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: b */
    public void mo46492b(boolean z2) {
        m46860Z();
        this.f53648e.mo46492b(z2);
    }

    /* JADX INFO: renamed from: c */
    public void m46905c(SurfaceHolder surfaceHolder) {
        m46860Z();
        if (surfaceHolder == null) {
            m46896R();
            return;
        }
        m46857W();
        this.f53666w = true;
        this.f53664u = surfaceHolder;
        surfaceHolder.addCallback(this.f53649f);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m46876a((Object) null);
            m46869a(0, 0);
        } else {
            m46876a(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m46869a(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: d */
    public boolean mo46495d() {
        m46860Z();
        return this.f53648e.mo46495d();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: e */
    public long mo46496e() {
        m46860Z();
        return this.f53648e.mo46496e();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: f */
    public int mo46498f() {
        m46860Z();
        return this.f53648e.mo46498f();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: g */
    public long mo46499g() {
        m46860Z();
        return this.f53648e.mo46499g();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    public long getCurrentPosition() {
        m46860Z();
        return this.f53648e.getCurrentPosition();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    public long getDuration() {
        m46860Z();
        return this.f53648e.getDuration();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: h */
    public long mo46500h() {
        m46860Z();
        return this.f53648e.mo46500h();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: i */
    public InterfaceC4876qh.b mo46501i() {
        m46860Z();
        return this.f53648e.mo46501i();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: j */
    public int mo46502j() {
        m46860Z();
        return this.f53648e.mo46502j();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: k */
    public C4840po mo46503k() {
        m46860Z();
        return this.f53648e.mo46503k();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: l */
    public boolean mo46504l() {
        m46860Z();
        return this.f53648e.mo46504l();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: m */
    public int mo46505m() {
        m46860Z();
        return this.f53648e.mo46505m();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: n */
    public AbstractC4370fo mo46506n() {
        m46860Z();
        return this.f53648e.mo46506n();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: o */
    public int mo46507o() {
        m46860Z();
        return this.f53648e.mo46507o();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: p */
    public Looper mo46508p() {
        return this.f53648e.mo46508p();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: q */
    public long mo46509q() {
        m46860Z();
        return this.f53648e.mo46509q();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: r */
    public boolean mo46510r() {
        m46860Z();
        return this.f53648e.mo46510r();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: s */
    public long mo46511s() {
        m46860Z();
        return this.f53648e.mo46511s();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: t */
    public int mo46512t() {
        m46860Z();
        return this.f53648e.mo46512t();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: v */
    public int mo46513v() {
        m46860Z();
        return this.f53648e.mo46513v();
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: x */
    public List mo46514x() {
        m46860Z();
        return this.f53638I;
    }

    @Override // com.applovin.impl.InterfaceC4876qh
    /* JADX INFO: renamed from: z */
    public C5289xq mo46515z() {
        return this.f53644O;
    }
}
