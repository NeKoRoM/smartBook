package com.monetization.ads.exo.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.mobile.ads.impl.C21890jx;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.C22074mk;
import com.yandex.mobile.ads.impl.a12;
import com.yandex.mobile.ads.impl.ag0;
import com.yandex.mobile.ads.impl.cr1;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.lc1;
import com.yandex.mobile.ads.impl.nn0;
import com.yandex.mobile.ads.impl.oo0;
import com.yandex.mobile.ads.impl.s80;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.xv0;
import com.yandex.mobile.ads.impl.yf0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.c */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public final class C17571c implements InterfaceC17579g {

    /* JADX INFO: renamed from: b */
    private final UUID f127396b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC17591m.c f127397c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC17595p f127398d;

    /* JADX INFO: renamed from: e */
    private final HashMap<String, String> f127399e;

    /* JADX INFO: renamed from: f */
    private final boolean f127400f;

    /* JADX INFO: renamed from: g */
    private final int[] f127401g;

    /* JADX INFO: renamed from: h */
    private final boolean f127402h;

    /* JADX INFO: renamed from: i */
    private final f f127403i;

    /* JADX INFO: renamed from: j */
    private final nn0 f127404j;

    /* JADX INFO: renamed from: k */
    private final g f127405k;

    /* JADX INFO: renamed from: l */
    private final long f127406l;

    /* JADX INFO: renamed from: m */
    private final ArrayList f127407m;

    /* JADX INFO: renamed from: n */
    private final Set<e> f127408n;

    /* JADX INFO: renamed from: o */
    private final Set<C17569b> f127409o;

    /* JADX INFO: renamed from: p */
    private int f127410p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private InterfaceC17591m f127411q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private C17569b f127412r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private C17569b f127413s;

    /* JADX INFO: renamed from: t */
    private Looper f127414t;

    /* JADX INFO: renamed from: u */
    private Handler f127415u;

    /* JADX INFO: renamed from: v */
    private int f127416v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private byte[] f127417w;

    /* JADX INFO: renamed from: x */
    private lc1 f127418x;

    /* JADX INFO: renamed from: y */
    @Nullable
    volatile c f127419y;

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.c$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: d */
        private boolean f127423d;

        /* JADX INFO: renamed from: f */
        private boolean f127425f;

        /* JADX INFO: renamed from: a */
        private final HashMap<String, String> f127420a = new HashMap<>();

        /* JADX INFO: renamed from: b */
        private UUID f127421b = C22074mk.f155560d;

        /* JADX INFO: renamed from: c */
        private InterfaceC17591m.c f127422c = C17593n.f127468e;

        /* JADX INFO: renamed from: g */
        private C21890jx f127426g = new C21890jx();

        /* JADX INFO: renamed from: e */
        private int[] f127424e = new int[0];

        /* JADX INFO: renamed from: h */
        private long f127427h = 300000;

        /* JADX INFO: renamed from: a */
        public final a m116149a(UUID uuid, InterfaceC17591m.c cVar) {
            uuid.getClass();
            this.f127421b = uuid;
            cVar.getClass();
            this.f127422c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m116150a(boolean z2) {
            this.f127423d = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m116151a(int... iArr) {
            for (int i3 : iArr) {
                if (i3 != 2 && i3 != 1) {
                    throw new IllegalArgumentException();
                }
            }
            this.f127424e = (int[]) iArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C17571c m116152a(C17594o c17594o) {
            return new C17571c(this.f127421b, this.f127422c, c17594o, this.f127420a, this.f127423d, this.f127424e, this.f127425f, this.f127426g, this.f127427h);
        }

        /* JADX INFO: renamed from: b */
        public final a m116153b(boolean z2) {
            this.f127425f = z2;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.c$b */
    /* JADX INFO: loaded from: classes9.dex */
    class b implements InterfaceC17591m.b {
        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.c$c */
    /* JADX INFO: loaded from: classes9.dex */
    @SuppressLint({"HandlerLeak"})
    class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C17569b c17569b : C17571c.this.f127407m) {
                if (c17569b.m116119a(bArr)) {
                    c17569b.m116116a(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.c$d */
    public static final class d extends Exception {
        private d(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.c$e */
    /* JADX INFO: loaded from: classes12.dex */
    class e implements InterfaceC17579g.b {

        /* JADX INFO: renamed from: b */
        @Nullable
        private final InterfaceC17577f.a f127430b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private InterfaceC17575e f127431c;

        /* JADX INFO: renamed from: d */
        private boolean f127432d;

        public e(InterfaceC17577f.a aVar) {
            this.f127430b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m116154a() {
            if (this.f127432d) {
                return;
            }
            InterfaceC17575e interfaceC17575e = this.f127431c;
            if (interfaceC17575e != null) {
                interfaceC17575e.mo116121b(this.f127430b);
            }
            C17571c.this.f127408n.remove(this);
            this.f127432d = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m116157b(k80 k80Var) {
            C17571c c17571c = C17571c.this;
            if (c17571c.f127410p == 0 || this.f127432d) {
                return;
            }
            Looper looper = c17571c.f127414t;
            looper.getClass();
            this.f127431c = c17571c.m116128a(looper, this.f127430b, k80Var, false);
            C17571c.this.f127408n.add(this);
        }

        /* JADX INFO: renamed from: a */
        public final void m116158a(final k80 k80Var) {
            Handler handler = C17571c.this.f127415u;
            handler.getClass();
            handler.post(new Runnable() { // from class: com.monetization.ads.exo.drm.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f127479b.m116157b(k80Var);
                }
            });
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17579g.b
        public final void release() {
            Handler handler = C17571c.this.f127415u;
            handler.getClass();
            u12.m141296a(handler, new Runnable() { // from class: com.monetization.ads.exo.drm.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f127478b.m116154a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.c$f */
    /* JADX INFO: loaded from: classes6.dex */
    class f implements C17569b.a {

        /* JADX INFO: renamed from: a */
        private final HashSet f127434a = new HashSet();

        /* JADX INFO: renamed from: b */
        @Nullable
        private C17569b f127435b;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m116162a() {
            this.f127435b = null;
            yf0 yf0VarM143219a = yf0.m143219a((Collection) this.f127434a);
            this.f127434a.clear();
            a12 a12VarListIterator = yf0VarM143219a.listIterator(0);
            while (a12VarListIterator.hasNext()) {
                ((C17569b) a12VarListIterator.next()).m116120b();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m116163a(C17569b c17569b) {
            this.f127434a.add(c17569b);
            if (this.f127435b != null) {
                return;
            }
            this.f127435b = c17569b;
            c17569b.m116122d();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m116164a(Exception exc, boolean z2) {
            this.f127435b = null;
            yf0 yf0VarM143219a = yf0.m143219a((Collection) this.f127434a);
            this.f127434a.clear();
            a12 a12VarListIterator = yf0VarM143219a.listIterator(0);
            while (a12VarListIterator.hasNext()) {
                ((C17569b) a12VarListIterator.next()).m116118a(exc, z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.c$g */
    /* JADX INFO: loaded from: classes2.dex */
    class g implements C17569b.b {
        private g() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003f  */
        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        /* JADX WARN: Code duplicated, block: B:15:0x0059  */
        /* JADX WARN: Code duplicated, block: B:18:0x006d  */
        /* JADX WARN: Code duplicated, block: B:20:0x007a  */
        /* JADX WARN: Code duplicated, block: B:23:0x0098  */
        /* JADX WARN: Code duplicated, block: B:9:0x003d A[DONT_INVERT] */
        /* JADX INFO: renamed from: a */
        public final void m116167a(final C17569b c17569b, int i3) {
            C17571c c17571c;
            f fVar;
            C17571c c17571c2;
            if (i3 == 1) {
                C17571c c17571c3 = C17571c.this;
                if (c17571c3.f127410p > 0 && c17571c3.f127406l != C16907C.TIME_UNSET) {
                    c17571c3.f127409o.add(c17569b);
                    Handler handler = C17571c.this.f127415u;
                    handler.getClass();
                    handler.postAtTime(new Runnable() { // from class: com.monetization.ads.exo.drm.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            c17569b.mo116121b(null);
                        }
                    }, c17569b, SystemClock.uptimeMillis() + C17571c.this.f127406l);
                } else if (i3 == 0) {
                    C17571c.this.f127407m.remove(c17569b);
                    c17571c = C17571c.this;
                    if (c17571c.f127412r == c17569b) {
                        c17571c.f127412r = null;
                    }
                    if (c17571c.f127413s == c17569b) {
                        c17571c.f127413s = null;
                    }
                    fVar = c17571c.f127403i;
                    fVar.f127434a.remove(c17569b);
                    if (fVar.f127435b == c17569b) {
                        fVar.f127435b = null;
                        if (!fVar.f127434a.isEmpty()) {
                            C17569b c17569b2 = (C17569b) fVar.f127434a.iterator().next();
                            fVar.f127435b = c17569b2;
                            c17569b2.m116122d();
                        }
                    }
                    c17571c2 = C17571c.this;
                    if (c17571c2.f127406l != C16907C.TIME_UNSET) {
                        Handler handler2 = c17571c2.f127415u;
                        handler2.getClass();
                        handler2.removeCallbacksAndMessages(c17569b);
                        C17571c.this.f127409o.remove(c17569b);
                    }
                }
            } else if (i3 == 0) {
                C17571c.this.f127407m.remove(c17569b);
                c17571c = C17571c.this;
                if (c17571c.f127412r == c17569b) {
                    c17571c.f127412r = null;
                }
                if (c17571c.f127413s == c17569b) {
                    c17571c.f127413s = null;
                }
                fVar = c17571c.f127403i;
                fVar.f127434a.remove(c17569b);
                if (fVar.f127435b == c17569b) {
                    fVar.f127435b = null;
                    if (!fVar.f127434a.isEmpty()) {
                        C17569b c17569b3 = (C17569b) fVar.f127434a.iterator().next();
                        fVar.f127435b = c17569b3;
                        c17569b3.m116122d();
                    }
                }
                c17571c2 = C17571c.this;
                if (c17571c2.f127406l != C16907C.TIME_UNSET) {
                    Handler handler3 = c17571c2.f127415u;
                    handler3.getClass();
                    handler3.removeCallbacksAndMessages(c17569b);
                    C17571c.this.f127409o.remove(c17569b);
                }
            }
            C17571c c17571c4 = C17571c.this;
            if (c17571c4.f127411q != null && c17571c4.f127410p == 0 && c17571c4.f127407m.isEmpty() && c17571c4.f127408n.isEmpty()) {
                InterfaceC17591m interfaceC17591m = c17571c4.f127411q;
                interfaceC17591m.getClass();
                interfaceC17591m.release();
                c17571c4.f127411q = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m116168b(C17569b c17569b) {
            C17571c c17571c = C17571c.this;
            if (c17571c.f127406l != C16907C.TIME_UNSET) {
                c17571c.f127409o.remove(c17569b);
                Handler handler = C17571c.this.f127415u;
                handler.getClass();
                handler.removeCallbacksAndMessages(c17569b);
            }
        }
    }

    private C17571c(UUID uuid, InterfaceC17591m.c cVar, C17594o c17594o, HashMap map, boolean z2, int[] iArr, boolean z3, C21890jx c21890jx, long j3) {
        C21988le.m138527a(uuid);
        C21988le.m138530a("Use C.CLEARKEY_UUID instead", !C22074mk.f155558b.equals(uuid));
        this.f127396b = uuid;
        this.f127397c = cVar;
        this.f127398d = c17594o;
        this.f127399e = map;
        this.f127400f = z2;
        this.f127401g = iArr;
        this.f127402h = z3;
        this.f127404j = c21890jx;
        this.f127403i = new f();
        this.f127405k = new g();
        this.f127416v = 0;
        this.f127407m = new ArrayList();
        this.f127408n = cr1.m135054a();
        this.f127409o = cr1.m135054a();
        this.f127406l = j3;
    }

    /* JADX INFO: renamed from: a */
    private C17569b m116125a(@Nullable List<DrmInitData.SchemeData> list, boolean z2, @Nullable InterfaceC17577f.a aVar) {
        this.f127411q.getClass();
        boolean z3 = this.f127402h | z2;
        UUID uuid = this.f127396b;
        InterfaceC17591m interfaceC17591m = this.f127411q;
        f fVar = this.f127403i;
        g gVar = this.f127405k;
        int i3 = this.f127416v;
        byte[] bArr = this.f127417w;
        HashMap<String, String> map = this.f127399e;
        InterfaceC17595p interfaceC17595p = this.f127398d;
        Looper looper = this.f127414t;
        looper.getClass();
        nn0 nn0Var = this.f127404j;
        lc1 lc1Var = this.f127418x;
        lc1Var.getClass();
        C17569b c17569b = new C17569b(uuid, interfaceC17591m, fVar, gVar, list, i3, z3, z2, bArr, map, interfaceC17595p, looper, nn0Var, lc1Var);
        c17569b.mo116117a(aVar);
        if (this.f127406l != C16907C.TIME_UNSET) {
            c17569b.mo116117a((InterfaceC17577f.a) null);
        }
        return c17569b;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x003e A[LOOP:0: B:11:0x0038->B:13:0x003e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX INFO: renamed from: a */
    private C17569b m116126a(@Nullable List<DrmInitData.SchemeData> list, boolean z2, @Nullable InterfaceC17577f.a aVar, boolean z3) {
        Iterator it;
        C17569b c17569bM116125a = m116125a(list, z2, aVar);
        if (c17569bM116125a.getState() == 1) {
            if (u12.f159069a >= 19) {
                InterfaceC17575e.a error = c17569bM116125a.getError();
                error.getClass();
                if (error.getCause() instanceof ResourceBusyException) {
                    if (!this.f127409o.isEmpty()) {
                        it = ag0.m133945a(this.f127409o).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC17575e) it.next()).mo116121b(null);
                        }
                        c17569bM116125a.mo116121b(aVar);
                        if (this.f127406l != C16907C.TIME_UNSET) {
                            c17569bM116125a.mo116121b(null);
                        }
                        c17569bM116125a = m116125a(list, z2, aVar);
                    }
                }
            } else if (!this.f127409o.isEmpty()) {
                it = ag0.m133945a(this.f127409o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC17575e) it.next()).mo116121b(null);
                }
                c17569bM116125a.mo116121b(aVar);
                if (this.f127406l != C16907C.TIME_UNSET) {
                    c17569bM116125a.mo116121b(null);
                }
                c17569bM116125a = m116125a(list, z2, aVar);
            }
        }
        if (c17569bM116125a.getState() != 1) {
            return c17569bM116125a;
        }
        if (u12.f159069a >= 19) {
            InterfaceC17575e.a error2 = c17569bM116125a.getError();
            error2.getClass();
            if (!(error2.getCause() instanceof ResourceBusyException)) {
                return c17569bM116125a;
            }
        }
        if (!z3 || this.f127408n.isEmpty()) {
            return c17569bM116125a;
        }
        Iterator it2 = ag0.m133945a(this.f127408n).iterator();
        while (it2.hasNext()) {
            ((e) it2.next()).release();
        }
        if (!this.f127409o.isEmpty()) {
            Iterator it3 = ag0.m133945a(this.f127409o).iterator();
            while (it3.hasNext()) {
                ((InterfaceC17575e) it3.next()).mo116121b(null);
            }
        }
        c17569bM116125a.mo116121b(aVar);
        if (this.f127406l != C16907C.TIME_UNSET) {
            c17569bM116125a.mo116121b(null);
        }
        return m116125a(list, z2, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* JADX INFO: renamed from: a */
    public InterfaceC17575e m116128a(Looper looper, @Nullable InterfaceC17577f.a aVar, k80 k80Var, boolean z2) {
        ArrayList arrayListM116129a;
        if (this.f127419y == null) {
            this.f127419y = new c(looper);
        }
        DrmInitData drmInitData = k80Var.f154458p;
        C17569b c17569bM116126a = null;
        Object[] objArr = 0;
        if (drmInitData == null) {
            int iM142843c = xv0.m142843c(k80Var.f154455m);
            InterfaceC17591m interfaceC17591m = this.f127411q;
            interfaceC17591m.getClass();
            if (interfaceC17591m.mo116214b() == 2 && s80.f158256d) {
                return null;
            }
            int[] iArr = this.f127401g;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                if (iArr[i3] == iM142843c) {
                    if (i3 == -1 || interfaceC17591m.mo116214b() == 1) {
                        return null;
                    }
                    C17569b c17569b = this.f127412r;
                    if (c17569b == null) {
                        C17569b c17569bM116126a2 = m116126a(yf0.m143224h(), true, (InterfaceC17577f.a) null, z2);
                        this.f127407m.add(c17569bM116126a2);
                        this.f127412r = c17569bM116126a2;
                    } else {
                        c17569b.mo116117a((InterfaceC17577f.a) null);
                    }
                    return this.f127412r;
                }
            }
            return null;
        }
        if (this.f127417w == null) {
            arrayListM116129a = m116129a(drmInitData, this.f127396b, false);
            if (arrayListM116129a.isEmpty()) {
                d dVar = new d(this.f127396b);
                oo0.m139502a("DefaultDrmSessionMgr", "DRM error", dVar);
                if (aVar != null) {
                    aVar.m116193a(dVar);
                }
                return new C17589l(new InterfaceC17575e.a(dVar, 6003));
            }
        } else {
            arrayListM116129a = null;
        }
        if (this.f127400f) {
            for (C17569b c17569b2 : this.f127407m) {
                if (u12.m141302a(c17569b2.f127363a, arrayListM116129a)) {
                    c17569bM116126a = c17569b2;
                    break;
                }
            }
        } else {
            c17569bM116126a = this.f127413s;
        }
        if (c17569bM116126a == null) {
            c17569bM116126a = m116126a((List<DrmInitData.SchemeData>) arrayListM116129a, false, aVar, z2);
            if (!this.f127400f) {
                this.f127413s = c17569bM116126a;
            }
            this.f127407m.add(c17569bM116126a);
        } else {
            c17569bM116126a.mo116117a(aVar);
        }
        return c17569bM116126a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX INFO: renamed from: a */
    private static ArrayList m116129a(DrmInitData drmInitData, UUID uuid, boolean z2) {
        ArrayList arrayList = new ArrayList(drmInitData.f127357e);
        for (int i3 = 0; i3 < drmInitData.f127357e; i3++) {
            DrmInitData.SchemeData schemeDataM116088a = drmInitData.m116088a(i3);
            schemeDataM116088a.getClass();
            UUID uuid2 = C22074mk.f155557a;
            if (uuid2.equals(schemeDataM116088a.f127359c) || uuid.equals(schemeDataM116088a.f127359c)) {
                if (schemeDataM116088a.f127362f == null || z2) {
                    arrayList.add(schemeDataM116088a);
                }
            } else if (C22074mk.f155559c.equals(uuid)) {
                UUID uuid3 = C22074mk.f155558b;
                if (uuid2.equals(schemeDataM116088a.f127359c) || uuid3.equals(schemeDataM116088a.f127359c)) {
                    if (schemeDataM116088a.f127362f == null) {
                        arrayList.add(schemeDataM116088a);
                    } else {
                        arrayList.add(schemeDataM116088a);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17579g
    /* JADX INFO: renamed from: a */
    public final int mo116144a(k80 k80Var) {
        String str;
        InterfaceC17591m interfaceC17591m = this.f127411q;
        interfaceC17591m.getClass();
        int iMo116214b = interfaceC17591m.mo116214b();
        DrmInitData drmInitData = k80Var.f154458p;
        if (drmInitData == null) {
            int iM142843c = xv0.m142843c(k80Var.f154455m);
            int[] iArr = this.f127401g;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                if (iArr[i3] == iM142843c) {
                    if (i3 != -1) {
                        return iMo116214b;
                    }
                }
            }
            return 0;
        }
        if (this.f127417w != null) {
            return iMo116214b;
        }
        if (!m116129a(drmInitData, this.f127396b, true).isEmpty()) {
            str = drmInitData.f127356d;
            if (str == null && !C16907C.CENC_TYPE_cenc.equals(str)) {
                if (!C16907C.CENC_TYPE_cbcs.equals(str)) {
                    if (!C16907C.CENC_TYPE_cbc1.equals(str) && !C16907C.CENC_TYPE_cens.equals(str)) {
                        return iMo116214b;
                    }
                } else if (u12.f159069a >= 25) {
                    return iMo116214b;
                }
            }
        } else if (drmInitData.f127357e == 1) {
            DrmInitData.SchemeData schemeDataM116088a = drmInitData.m116088a(0);
            UUID uuid = C22074mk.f155558b;
            schemeDataM116088a.getClass();
            if (C22074mk.f155557a.equals(schemeDataM116088a.f127359c) || uuid.equals(schemeDataM116088a.f127359c)) {
                oo0.m139506d("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f127396b);
                str = drmInitData.f127356d;
                return str == null ? iMo116214b : iMo116214b;
            }
        }
        return 1;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17579g
    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC17575e mo116145a(@Nullable InterfaceC17577f.a aVar, k80 k80Var) {
        if (this.f127410p <= 0) {
            throw new IllegalStateException();
        }
        Looper looper = this.f127414t;
        if (looper != null) {
            return m116128a(looper, aVar, k80Var, true);
        }
        throw new IllegalStateException();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17579g
    /* JADX INFO: renamed from: a */
    public final void mo116146a(Looper looper, lc1 lc1Var) {
        synchronized (this) {
            try {
                Looper looper2 = this.f127414t;
                if (looper2 == null) {
                    this.f127414t = looper;
                    this.f127415u = new Handler(looper);
                } else {
                    if (looper2 != looper) {
                        throw new IllegalStateException();
                    }
                    this.f127415u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f127418x = lc1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m116147a(@Nullable byte[] bArr) {
        if (!this.f127407m.isEmpty()) {
            throw new IllegalStateException();
        }
        this.f127416v = 0;
        this.f127417w = bArr;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17579g
    /* JADX INFO: renamed from: b */
    public final InterfaceC17579g.b mo116148b(@Nullable InterfaceC17577f.a aVar, k80 k80Var) {
        if (this.f127410p <= 0) {
            throw new IllegalStateException();
        }
        if (this.f127414t == null) {
            throw new IllegalStateException();
        }
        e eVar = new e(aVar);
        eVar.m116158a(k80Var);
        return eVar;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17579g
    public final void prepare() {
        int i3 = this.f127410p;
        this.f127410p = i3 + 1;
        if (i3 != 0) {
            return;
        }
        if (this.f127411q == null) {
            InterfaceC17591m interfaceC17591mMo116221a = this.f127397c.mo116221a(this.f127396b);
            this.f127411q = interfaceC17591mMo116221a;
            interfaceC17591mMo116221a.mo116210a(new b());
        } else if (this.f127406l != C16907C.TIME_UNSET) {
            for (int i4 = 0; i4 < this.f127407m.size(); i4++) {
                ((C17569b) this.f127407m.get(i4)).mo116117a((InterfaceC17577f.a) null);
            }
        }
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17579g
    public final void release() {
        int i3 = this.f127410p - 1;
        this.f127410p = i3;
        if (i3 != 0) {
            return;
        }
        if (this.f127406l != C16907C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.f127407m);
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((C17569b) arrayList.get(i4)).mo116121b(null);
            }
        }
        Iterator it = ag0.m133945a(this.f127408n).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
        if (this.f127411q != null && this.f127410p == 0 && this.f127407m.isEmpty() && this.f127408n.isEmpty()) {
            InterfaceC17591m interfaceC17591m = this.f127411q;
            interfaceC17591m.getClass();
            interfaceC17591m.release();
            this.f127411q = null;
        }
    }
}
