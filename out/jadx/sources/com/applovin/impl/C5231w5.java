package com.applovin.impl;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.w5 */
/* JADX INFO: loaded from: classes11.dex */
class C5231w5 implements InterfaceC5306y6 {

    /* JADX INFO: renamed from: a */
    public final List f59982a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5307y7 f59983b;

    /* JADX INFO: renamed from: c */
    private final a f59984c;

    /* JADX INFO: renamed from: d */
    private final b f59985d;

    /* JADX INFO: renamed from: e */
    private final int f59986e;

    /* JADX INFO: renamed from: f */
    private final boolean f59987f;

    /* JADX INFO: renamed from: g */
    private final boolean f59988g;

    /* JADX INFO: renamed from: h */
    private final HashMap f59989h;

    /* JADX INFO: renamed from: i */
    private final C5119t4 f59990i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC4579lc f59991j;

    /* JADX INFO: renamed from: k */
    final InterfaceC4829pd f59992k;

    /* JADX INFO: renamed from: l */
    final UUID f59993l;

    /* JADX INFO: renamed from: m */
    final e f59994m;

    /* JADX INFO: renamed from: n */
    private int f59995n;

    /* JADX INFO: renamed from: o */
    private int f59996o;

    /* JADX INFO: renamed from: p */
    private HandlerThread f59997p;

    /* JADX INFO: renamed from: q */
    private c f59998q;

    /* JADX INFO: renamed from: r */
    private InterfaceC5304y4 f59999r;

    /* JADX INFO: renamed from: s */
    private InterfaceC5306y6.a f60000s;

    /* JADX INFO: renamed from: t */
    private byte[] f60001t;

    /* JADX INFO: renamed from: u */
    private byte[] f60002u;

    /* JADX INFO: renamed from: v */
    private InterfaceC5307y7.a f60003v;

    /* JADX INFO: renamed from: w */
    private InterfaceC5307y7.d f60004w;

    /* JADX INFO: renamed from: com.applovin.impl.w5$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo53364a();

        /* JADX INFO: renamed from: a */
        void mo53365a(C5231w5 c5231w5);

        /* JADX INFO: renamed from: a */
        void mo53366a(Exception exc, boolean z2);
    }

    /* JADX INFO: renamed from: com.applovin.impl.w5$b */
    /* JADX INFO: loaded from: classes8.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo53367a(C5231w5 c5231w5, int i3);

        /* JADX INFO: renamed from: b */
        void mo53368b(C5231w5 c5231w5, int i3);
    }

    /* JADX INFO: renamed from: com.applovin.impl.w5$c */
    /* JADX INFO: loaded from: classes3.dex */
    private class c extends Handler {

        /* JADX INFO: renamed from: a */
        private boolean f60005a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        private boolean m53369a(Message message, C4872qd c4872qd) {
            d dVar = (d) message.obj;
            if (!dVar.f60008b) {
                return false;
            }
            int i3 = dVar.f60011e + 1;
            dVar.f60011e = i3;
            if (i3 > C5231w5.this.f59991j.mo47775a(3)) {
                return false;
            }
            long jMo47776a = C5231w5.this.f59991j.mo47776a(new InterfaceC4579lc.a(new C4616mc(dVar.f60007a, c4872qd.f57537a, c4872qd.f57538b, c4872qd.f57539c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f60009c, c4872qd.f57540d), new C5128td(3), c4872qd.getCause() instanceof IOException ? (IOException) c4872qd.getCause() : new f(c4872qd.getCause()), dVar.f60011e));
            if (jMo47776a == C16907C.TIME_UNSET) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f60005a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo47776a);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m53370a() {
            removeCallbacksAndMessages(null);
            this.f60005a = true;
        }

        /* JADX INFO: renamed from: a */
        void m53371a(int i3, Object obj, boolean z2) {
            obtainMessage(i3, new d(C4616mc.m49687a(), z2, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objMo50672a;
            d dVar = (d) message.obj;
            try {
                int i3 = message.what;
                if (i3 == 0) {
                    C5231w5 c5231w5 = C5231w5.this;
                    objMo50672a = c5231w5.f59992k.mo50672a(c5231w5.f59993l, (InterfaceC5307y7.d) dVar.f60010d);
                } else {
                    if (i3 != 1) {
                        throw new RuntimeException();
                    }
                    C5231w5 c5231w6 = C5231w5.this;
                    objMo50672a = c5231w6.f59992k.mo50671a(c5231w6.f59993l, (InterfaceC5307y7.a) dVar.f60010d);
                }
            } catch (C4872qd e3) {
                boolean zM53369a = m53369a(message, e3);
                objMo50672a = e3;
                if (zM53369a) {
                    return;
                }
            } catch (Exception e4) {
                AbstractC4791oc.m50451c("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e4);
                objMo50672a = e4;
            }
            C5231w5.this.f59991j.mo47777a(dVar.f60007a);
            synchronized (this) {
                try {
                    if (!this.f60005a) {
                        C5231w5.this.f59994m.obtainMessage(message.what, Pair.create(dVar.f60010d, objMo50672a)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w5$d */
    private static final class d {

        /* JADX INFO: renamed from: a */
        public final long f60007a;

        /* JADX INFO: renamed from: b */
        public final boolean f60008b;

        /* JADX INFO: renamed from: c */
        public final long f60009c;

        /* JADX INFO: renamed from: d */
        public final Object f60010d;

        /* JADX INFO: renamed from: e */
        public int f60011e;

        public d(long j3, boolean z2, long j4, Object obj) {
            this.f60007a = j3;
            this.f60008b = z2;
            this.f60009c = j4;
            this.f60010d = obj;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w5$e */
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i3 = message.what;
            if (i3 == 0) {
                C5231w5.this.m53353b(obj, obj2);
            } else {
                if (i3 != 1) {
                    return;
                }
                C5231w5.this.m53348a(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w5$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public C5231w5(UUID uuid, InterfaceC5307y7 interfaceC5307y7, a aVar, b bVar, List list, int i3, boolean z2, boolean z3, byte[] bArr, HashMap map, InterfaceC4829pd interfaceC4829pd, Looper looper, InterfaceC4579lc interfaceC4579lc) {
        if (i3 == 1 || i3 == 3) {
            AbstractC4198b1.m46363a(bArr);
        }
        this.f59993l = uuid;
        this.f59984c = aVar;
        this.f59985d = bVar;
        this.f59983b = interfaceC5307y7;
        this.f59986e = i3;
        this.f59987f = z2;
        this.f59988g = z3;
        if (bArr != null) {
            this.f60002u = bArr;
            this.f59982a = null;
        } else {
            this.f59982a = Collections.unmodifiableList((List) AbstractC4198b1.m46363a(list));
        }
        this.f59989h = map;
        this.f59992k = interfaceC4829pd;
        this.f59990i = new C5119t4();
        this.f59991j = interfaceC4579lc;
        this.f59995n = 2;
        this.f59994m = new e(looper);
    }

    /* JADX INFO: renamed from: a */
    private long m53340a() {
        if (!AbstractC5117t2.f59162d.equals(this.f59993l)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) AbstractC4198b1.m46363a(AbstractC4225bs.m46739a(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: a */
    private void m53343a(InterfaceC4863q4 interfaceC4863q4) {
        Iterator it = this.f59990i.m52563a().iterator();
        while (it.hasNext()) {
            interfaceC4863q4.accept((InterfaceC5343z6.a) it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53345a(final Exception exc, int i3) {
        this.f60000s = new InterfaceC5306y6.a(exc, AbstractC4240c7.m46793a(exc, i3));
        AbstractC4791oc.m50446a("DefaultDrmSession", "DRM session error", exc);
        m53343a(new InterfaceC4863q4() { // from class: com.applovin.impl.x70
            @Override // com.applovin.impl.InterfaceC4863q4
            public final void accept(Object obj) {
                ((InterfaceC5343z6.a) obj).m54397a(exc);
            }
        });
        if (this.f59995n != 4) {
            this.f59995n = 1;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53347a(Exception exc, boolean z2) {
        if (exc instanceof NotProvisionedException) {
            this.f59984c.mo53365a(this);
        } else {
            m53345a(exc, z2 ? 1 : 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m53348a(Object obj, Object obj2) {
        if (obj == this.f60003v && m53355g()) {
            this.f60003v = null;
            if (obj2 instanceof Exception) {
                m53347a((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f59986e == 3) {
                    this.f59983b.mo47786b((byte[]) AbstractC5288xp.m53932a((Object) this.f60002u), bArr);
                    m53343a(new InterfaceC4863q4() { // from class: com.applovin.impl.y70
                        @Override // com.applovin.impl.InterfaceC4863q4
                        public final void accept(Object obj3) {
                            ((InterfaceC5343z6.a) obj3).m54398b();
                        }
                    });
                    return;
                }
                byte[] bArrMo47786b = this.f59983b.mo47786b(this.f60001t, bArr);
                int i3 = this.f59986e;
                if ((i3 == 2 || (i3 == 0 && this.f60002u != null)) && bArrMo47786b != null && bArrMo47786b.length != 0) {
                    this.f60002u = bArrMo47786b;
                }
                this.f59995n = 4;
                m53343a(new InterfaceC4863q4() { // from class: com.applovin.impl.z70
                    @Override // com.applovin.impl.InterfaceC4863q4
                    public final void accept(Object obj3) {
                        ((InterfaceC5343z6.a) obj3).m54394a();
                    }
                });
            } catch (Exception e3) {
                m53347a(e3, true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53349a(boolean z2) {
        if (this.f59988g) {
            return;
        }
        byte[] bArr = (byte[]) AbstractC5288xp.m53932a((Object) this.f60001t);
        int i3 = this.f59986e;
        if (i3 != 0 && i3 != 1) {
            if (i3 == 2) {
                if (this.f60002u == null || m53358l()) {
                    m53350a(bArr, 2, z2);
                    return;
                }
                return;
            }
            if (i3 != 3) {
                return;
            }
            AbstractC4198b1.m46363a(this.f60002u);
            AbstractC4198b1.m46363a(this.f60001t);
            m53350a(this.f60002u, 3, z2);
            return;
        }
        if (this.f60002u == null) {
            m53350a(bArr, 1, z2);
            return;
        }
        if (this.f59995n == 4 || m53358l()) {
            long jM53340a = m53340a();
            if (this.f59986e != 0 || jM53340a > 60) {
                if (jM53340a <= 0) {
                    m53345a(new C5311yb(), 2);
                    return;
                } else {
                    this.f59995n = 4;
                    m53343a(new InterfaceC4863q4() { // from class: com.applovin.impl.w70
                        @Override // com.applovin.impl.InterfaceC4863q4
                        public final void accept(Object obj) {
                            ((InterfaceC5343z6.a) obj).m54399c();
                        }
                    });
                    return;
                }
            }
            AbstractC4791oc.m50445a("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM53340a);
            m53350a(bArr, 2, z2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53350a(byte[] bArr, int i3, boolean z2) {
        try {
            this.f60003v = this.f59983b.mo47778a(bArr, this.f59982a, i3, this.f59989h);
            ((c) AbstractC5288xp.m53932a(this.f59998q)).m53371a(1, AbstractC4198b1.m46363a(this.f60003v), z2);
        } catch (Exception e3) {
            m53347a(e3, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m53353b(Object obj, Object obj2) {
        if (obj == this.f60004w) {
            if (this.f59995n == 2 || m53355g()) {
                this.f60004w = null;
                if (obj2 instanceof Exception) {
                    this.f59984c.mo53366a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f59983b.mo47781a((byte[]) obj2);
                    this.f59984c.mo53364a();
                } catch (Exception e3) {
                    this.f59984c.mo53366a(e3, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m53355g() {
        int i3 = this.f59995n;
        return i3 == 3 || i3 == 4;
    }

    /* JADX INFO: renamed from: h */
    private void m53356h() {
        if (this.f59986e == 0 && this.f59995n == 4) {
            AbstractC5288xp.m53932a((Object) this.f60001t);
            m53349a(false);
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m53357j() {
        if (m53355g()) {
            return true;
        }
        try {
            byte[] bArrMo47790d = this.f59983b.mo47790d();
            this.f60001t = bArrMo47790d;
            this.f59999r = this.f59983b.mo47789d(bArrMo47790d);
            final int i3 = 3;
            this.f59995n = 3;
            m53343a(new InterfaceC4863q4() { // from class: com.applovin.impl.a80
                @Override // com.applovin.impl.InterfaceC4863q4
                public final void accept(Object obj) {
                    ((InterfaceC5343z6.a) obj).m54395a(i3);
                }
            });
            AbstractC4198b1.m46363a(this.f60001t);
            return true;
        } catch (NotProvisionedException unused) {
            this.f59984c.mo53365a(this);
            return false;
        } catch (Exception e3) {
            m53345a(e3, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m53358l() {
        try {
            this.f59983b.mo47782a(this.f60001t, this.f60002u);
            return true;
        } catch (Exception e3) {
            m53345a(e3, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53359a(int i3) {
        if (i3 != 2) {
            return;
        }
        m53356h();
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: a */
    public void mo52573a(InterfaceC5343z6.a aVar) {
        AbstractC4198b1.m46369b(this.f59996o > 0);
        int i3 = this.f59996o - 1;
        this.f59996o = i3;
        if (i3 == 0) {
            this.f59995n = 0;
            ((e) AbstractC5288xp.m53932a(this.f59994m)).removeCallbacksAndMessages(null);
            ((c) AbstractC5288xp.m53932a(this.f59998q)).m53370a();
            this.f59998q = null;
            ((HandlerThread) AbstractC5288xp.m53932a(this.f59997p)).quit();
            this.f59997p = null;
            this.f59999r = null;
            this.f60000s = null;
            this.f60003v = null;
            this.f60004w = null;
            byte[] bArr = this.f60001t;
            if (bArr != null) {
                this.f59983b.mo47788c(bArr);
                this.f60001t = null;
            }
        }
        if (aVar != null) {
            this.f59990i.m52566c(aVar);
            if (this.f59990i.m52565b(aVar) == 0) {
                aVar.m54400d();
            }
        }
        this.f59985d.mo53368b(this, this.f59996o);
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: a */
    public boolean mo52574a(String str) {
        return this.f59983b.mo47783a((byte[]) AbstractC4198b1.m46368b(this.f60001t), str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m53360a(byte[] bArr) {
        return Arrays.equals(this.f60001t, bArr);
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: b */
    public final int mo52575b() {
        return this.f59995n;
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: b */
    public void mo52576b(InterfaceC5343z6.a aVar) {
        AbstractC4198b1.m46369b(this.f59996o >= 0);
        if (aVar != null) {
            this.f59990i.m52564a(aVar);
        }
        int i3 = this.f59996o + 1;
        this.f59996o = i3;
        if (i3 == 1) {
            AbstractC4198b1.m46369b(this.f59995n == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f59997p = handlerThread;
            handlerThread.start();
            this.f59998q = new c(this.f59997p.getLooper());
            if (m53357j()) {
                m53349a(true);
            }
        } else if (aVar != null && m53355g() && this.f59990i.m52565b(aVar) == 1) {
            aVar.m54395a(this.f59995n);
        }
        this.f59985d.mo53367a(this, this.f59996o);
    }

    /* JADX INFO: renamed from: b */
    public void m53361b(Exception exc, boolean z2) {
        m53345a(exc, z2 ? 1 : 3);
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: c */
    public boolean mo52577c() {
        return this.f59987f;
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: d */
    public Map mo52578d() {
        byte[] bArr = this.f60001t;
        if (bArr == null) {
            return null;
        }
        return this.f59983b.mo47785b(bArr);
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: e */
    public final UUID mo52579e() {
        return this.f59993l;
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    /* JADX INFO: renamed from: f */
    public final InterfaceC5304y4 mo52580f() {
        return this.f59999r;
    }

    @Override // com.applovin.impl.InterfaceC5306y6
    public final InterfaceC5306y6.a getError() {
        if (this.f59995n == 1) {
            return this.f60000s;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public void m53362i() {
        if (m53357j()) {
            m53349a(true);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m53363k() {
        this.f60004w = this.f59983b.mo47784b();
        ((c) AbstractC5288xp.m53932a(this.f59998q)).m53371a(0, AbstractC4198b1.m46363a(this.f60004w), true);
    }
}
