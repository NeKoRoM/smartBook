package com.monetization.ads.exo.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.mobile.ads.impl.C21623fq;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.C22074mk;
import com.yandex.mobile.ads.impl.InterfaceC22082mp;
import com.yandex.mobile.ads.impl.InterfaceC22338qs;
import com.yandex.mobile.ads.impl.c12;
import com.yandex.mobile.ads.impl.ec2;
import com.yandex.mobile.ads.impl.km0;
import com.yandex.mobile.ads.impl.kr0;
import com.yandex.mobile.ads.impl.lc1;
import com.yandex.mobile.ads.impl.nn0;
import com.yandex.mobile.ads.impl.on0;
import com.yandex.mobile.ads.impl.oo0;
import com.yandex.mobile.ads.impl.u12;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.b */
/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
final class C17569b implements InterfaceC17575e {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final List<DrmInitData.SchemeData> f127363a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17591m f127364b;

    /* JADX INFO: renamed from: c */
    private final a f127365c;

    /* JADX INFO: renamed from: d */
    private final b f127366d;

    /* JADX INFO: renamed from: e */
    private final int f127367e;

    /* JADX INFO: renamed from: f */
    private final boolean f127368f;

    /* JADX INFO: renamed from: g */
    private final boolean f127369g;

    /* JADX INFO: renamed from: h */
    private final HashMap<String, String> f127370h;

    /* JADX INFO: renamed from: i */
    private final C21623fq<InterfaceC17577f.a> f127371i;

    /* JADX INFO: renamed from: j */
    private final nn0 f127372j;

    /* JADX INFO: renamed from: k */
    private final lc1 f127373k;

    /* JADX INFO: renamed from: l */
    final InterfaceC17595p f127374l;

    /* JADX INFO: renamed from: m */
    final UUID f127375m;

    /* JADX INFO: renamed from: n */
    final e f127376n;

    /* JADX INFO: renamed from: o */
    private int f127377o;

    /* JADX INFO: renamed from: p */
    private int f127378p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private HandlerThread f127379q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private c f127380r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private InterfaceC22338qs f127381s;

    /* JADX INFO: renamed from: t */
    @Nullable
    private InterfaceC17575e.a f127382t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private byte[] f127383u;

    /* JADX INFO: renamed from: v */
    private byte[] f127384v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private InterfaceC17591m.a f127385w;

    /* JADX INFO: renamed from: x */
    @Nullable
    private InterfaceC17591m.d f127386x;

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.b$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.b$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.b$c */
    /* JADX INFO: loaded from: classes10.dex */
    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* JADX INFO: renamed from: a */
        @GuardedBy
        private boolean f127387a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        private boolean m116124a(Message message, kr0 kr0Var) {
            d dVar = (d) message.obj;
            if (!dVar.f127390b) {
                return false;
            }
            int i3 = dVar.f127392d + 1;
            dVar.f127392d = i3;
            if (i3 > C17569b.this.f127372j.mo137869a(3)) {
                return false;
            }
            SystemClock.elapsedRealtime();
            SystemClock.elapsedRealtime();
            long jMo137870a = C17569b.this.f127372j.mo137870a(new nn0.C22138a(kr0Var.getCause() instanceof IOException ? (IOException) kr0Var.getCause() : new f(kr0Var.getCause()), dVar.f127392d));
            if (jMo137870a == C16907C.TIME_UNSET) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f127387a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo137870a);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object objM116238a;
            d dVar = (d) message.obj;
            try {
                int i3 = message.what;
                if (i3 == 0) {
                    objM116238a = ((C17594o) C17569b.this.f127374l).m116238a((InterfaceC17591m.d) dVar.f127391c);
                } else {
                    if (i3 != 1) {
                        throw new RuntimeException();
                    }
                    C17569b c17569b = C17569b.this;
                    objM116238a = ((C17594o) c17569b.f127374l).m116239a(c17569b.f127375m, (InterfaceC17591m.a) dVar.f127391c);
                }
            } catch (kr0 e3) {
                boolean zM116124a = m116124a(message, e3);
                objM116238a = e3;
                if (zM116124a) {
                    return;
                }
            } catch (Exception e4) {
                oo0.m139504b("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e4);
                objM116238a = e4;
            }
            nn0 nn0Var = C17569b.this.f127372j;
            long j3 = dVar.f127389a;
            nn0Var.getClass();
            synchronized (this) {
                try {
                    if (!this.f127387a) {
                        C17569b.this.f127376n.obtainMessage(message.what, Pair.create(dVar.f127391c, objM116238a)).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.b$d */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class d {

        /* JADX INFO: renamed from: a */
        public final long f127389a;

        /* JADX INFO: renamed from: b */
        public final boolean f127390b;

        /* JADX INFO: renamed from: c */
        public final Object f127391c;

        /* JADX INFO: renamed from: d */
        public int f127392d;

        public d(long j3, boolean z2, long j4, Object obj) {
            this.f127389a = j3;
            this.f127390b = z2;
            this.f127391c = obj;
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.b$e */
    /* JADX INFO: loaded from: classes6.dex */
    @SuppressLint({"HandlerLeak"})
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i3 = message.what;
            if (i3 != 0) {
                if (i3 != 1) {
                    return;
                }
                C17569b.this.m116101a(obj, obj2);
                return;
            }
            C17569b c17569b = C17569b.this;
            if (obj == c17569b.f127386x) {
                if (c17569b.f127377o == 2 || c17569b.m116104a()) {
                    c17569b.f127386x = null;
                    if (obj2 instanceof Exception) {
                        ((C17571c.f) c17569b.f127365c).m116164a((Exception) obj2, false);
                        return;
                    }
                    try {
                        c17569b.f127364b.mo116217c((byte[]) obj2);
                        ((C17571c.f) c17569b.f127365c).m116162a();
                    } catch (Exception e3) {
                        ((C17571c.f) c17569b.f127365c).m116164a(e3, true);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.b$f */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class f extends IOException {
        public f(@Nullable Throwable th) {
            super(th);
        }
    }

    public C17569b(UUID uuid, InterfaceC17591m interfaceC17591m, a aVar, b bVar, @Nullable List<DrmInitData.SchemeData> list, int i3, boolean z2, boolean z3, @Nullable byte[] bArr, HashMap<String, String> map, InterfaceC17595p interfaceC17595p, Looper looper, nn0 nn0Var, lc1 lc1Var) {
        if (i3 == 1 || i3 == 3) {
            C21988le.m138527a(bArr);
        }
        this.f127375m = uuid;
        this.f127365c = aVar;
        this.f127366d = bVar;
        this.f127364b = interfaceC17591m;
        this.f127367e = i3;
        this.f127368f = z2;
        this.f127369g = z3;
        if (bArr != null) {
            this.f127384v = bArr;
            this.f127363a = null;
        } else {
            this.f127363a = Collections.unmodifiableList((List) C21988le.m138527a(list));
        }
        this.f127370h = map;
        this.f127374l = interfaceC17595p;
        this.f127371i = new C21623fq<>();
        this.f127372j = nn0Var;
        this.f127373k = lc1Var;
        this.f127377o = 2;
        this.f127376n = new e(looper);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004c  */
    /* JADX INFO: renamed from: a */
    private void m116098a(int i3, final Exception exc) {
        int iM116204b;
        int i4 = u12.f159069a;
        if (i4 >= 21 && C17583i.m116203a(exc)) {
            iM116204b = C17583i.m116204b(exc);
        } else if (i4 >= 23 && C17585j.m116205a(exc)) {
            iM116204b = 6006;
        } else if (i4 >= 18 && C17581h.m116199b(exc)) {
            iM116204b = 6002;
        } else if (i4 >= 18 && C17581h.m116198a(exc)) {
            iM116204b = 6007;
        } else if (exc instanceof c12) {
            iM116204b = 6001;
        } else if (exc instanceof C17571c.d) {
            iM116204b = 6003;
        } else if (exc instanceof km0) {
            iM116204b = 6008;
        } else if (i3 == 1) {
            iM116204b = 6006;
        } else if (i3 == 2) {
            iM116204b = GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
        } else {
            if (i3 != 3) {
                throw new IllegalArgumentException();
            }
            iM116204b = 6002;
        }
        this.f127382t = new InterfaceC17575e.a(exc, iM116204b);
        oo0.m139502a("DefaultDrmSession", "DRM session error", exc);
        m116099a(new InterfaceC22082mp() { // from class: com.monetization.ads.exo.drm.t
            @Override // com.yandex.mobile.ads.impl.InterfaceC22082mp
            /* JADX INFO: renamed from: a */
            public final void mo116240a(Object obj) {
                ((InterfaceC17577f.a) obj).m116193a(exc);
            }
        });
        if (this.f127377o != 4) {
            this.f127377o = 1;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m116099a(InterfaceC22082mp<InterfaceC17577f.a> interfaceC22082mp) {
        Iterator<InterfaceC17577f.a> it = this.f127371i.m136268a().iterator();
        while (it.hasNext()) {
            interfaceC22082mp.mo116240a(it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m116101a(Object obj, Object obj2) {
        if (obj == this.f127385w && m116104a()) {
            this.f127385w = null;
            if (obj2 instanceof Exception) {
                Exception exc = (Exception) obj2;
                if (exc instanceof NotProvisionedException) {
                    ((C17571c.f) this.f127365c).m116163a(this);
                    return;
                } else {
                    m116098a(2, exc);
                    return;
                }
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f127367e == 3) {
                    InterfaceC17591m interfaceC17591m = this.f127364b;
                    byte[] bArr2 = this.f127384v;
                    int i3 = u12.f159069a;
                    interfaceC17591m.mo116216b(bArr2, bArr);
                    m116099a(new InterfaceC22082mp() { // from class: com.monetization.ads.exo.drm.r
                        @Override // com.yandex.mobile.ads.impl.InterfaceC22082mp
                        /* JADX INFO: renamed from: a */
                        public final void mo116240a(Object obj3) {
                            ((InterfaceC17577f.a) obj3).m116194b();
                        }
                    });
                    return;
                }
                byte[] bArrMo116216b = this.f127364b.mo116216b(this.f127383u, bArr);
                int i4 = this.f127367e;
                if ((i4 == 2 || (i4 == 0 && this.f127384v != null)) && bArrMo116216b != null && bArrMo116216b.length != 0) {
                    this.f127384v = bArrMo116216b;
                }
                this.f127377o = 4;
                m116099a(new InterfaceC22082mp() { // from class: com.monetization.ads.exo.drm.s
                    @Override // com.yandex.mobile.ads.impl.InterfaceC22082mp
                    /* JADX INFO: renamed from: a */
                    public final void mo116240a(Object obj3) {
                        ((InterfaceC17577f.a) obj3).m116190a();
                    }
                });
            } catch (Exception e3) {
                if (e3 instanceof NotProvisionedException) {
                    ((C17571c.f) this.f127365c).m116163a(this);
                } else {
                    m116098a(1, e3);
                }
            }
        }
    }

    @RequiresNonNull
    /* JADX INFO: renamed from: a */
    private void m116102a(boolean z2) {
        long jMin;
        if (this.f127369g) {
            return;
        }
        byte[] bArr = this.f127383u;
        int i3 = u12.f159069a;
        int i4 = this.f127367e;
        if (i4 != 0 && i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    return;
                }
                this.f127384v.getClass();
                this.f127383u.getClass();
                m116103a(this.f127384v, 3, z2);
                return;
            }
            byte[] bArr2 = this.f127384v;
            if (bArr2 != null) {
                try {
                    this.f127364b.mo116212a(bArr, bArr2);
                } catch (Exception e3) {
                    m116098a(1, e3);
                    return;
                }
            }
            m116103a(bArr, 2, z2);
            return;
        }
        byte[] bArr3 = this.f127384v;
        if (bArr3 == null) {
            m116103a(bArr, 1, z2);
            return;
        }
        if (this.f127377o != 4) {
            try {
                this.f127364b.mo116212a(bArr, bArr3);
            } catch (Exception e4) {
                m116098a(1, e4);
                return;
            }
        }
        if (C22074mk.f155560d.equals(this.f127375m)) {
            Pair<Long, Long> pairM135756a = ec2.m135756a(this);
            pairM135756a.getClass();
            jMin = Math.min(((Long) pairM135756a.first).longValue(), ((Long) pairM135756a.second).longValue());
        } else {
            jMin = Long.MAX_VALUE;
        }
        if (this.f127367e == 0 && jMin <= 60) {
            oo0.m139501a("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jMin);
            m116103a(bArr, 2, z2);
            return;
        }
        if (jMin <= 0) {
            m116098a(2, new km0());
        } else {
            this.f127377o = 4;
            m116099a(new InterfaceC22082mp() { // from class: com.monetization.ads.exo.drm.q
                @Override // com.yandex.mobile.ads.impl.InterfaceC22082mp
                /* JADX INFO: renamed from: a */
                public final void mo116240a(Object obj) {
                    ((InterfaceC17577f.a) obj).m116195c();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m116103a(byte[] bArr, int i3, boolean z2) {
        try {
            InterfaceC17591m.a aVarMo116207a = this.f127364b.mo116207a(bArr, this.f127363a, i3, this.f127370h);
            this.f127385w = aVarMo116207a;
            c cVar = this.f127380r;
            int i4 = u12.f159069a;
            aVarMo116207a.getClass();
            cVar.getClass();
            cVar.obtainMessage(1, new d(on0.m139497a(), z2, SystemClock.elapsedRealtime(), aVarMo116207a)).sendToTarget();
        } catch (Exception e3) {
            if (e3 instanceof NotProvisionedException) {
                ((C17571c.f) this.f127365c).m116163a(this);
            } else {
                m116098a(1, e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @EnsuresNonNullIf
    /* JADX INFO: renamed from: a */
    public boolean m116104a() {
        int i3 = this.f127377o;
        return i3 == 3 || i3 == 4;
    }

    @EnsuresNonNullIf
    /* JADX INFO: renamed from: c */
    private boolean m116107c() {
        if (m116104a()) {
            return true;
        }
        try {
            byte[] bArrMo116218c = this.f127364b.mo116218c();
            this.f127383u = bArrMo116218c;
            this.f127364b.mo116211a(bArrMo116218c, this.f127373k);
            this.f127381s = this.f127364b.mo116219d(this.f127383u);
            final int i3 = 3;
            this.f127377o = 3;
            m116099a(new InterfaceC22082mp() { // from class: com.monetization.ads.exo.drm.u
                @Override // com.yandex.mobile.ads.impl.InterfaceC22082mp
                /* JADX INFO: renamed from: a */
                public final void mo116240a(Object obj) {
                    ((InterfaceC17577f.a) obj).m116191a(i3);
                }
            });
            this.f127383u.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            ((C17571c.f) this.f127365c).m116163a(this);
            return false;
        } catch (Exception e3) {
            m116098a(1, e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116116a(int i3) {
        if (i3 == 2 && this.f127367e == 0 && this.f127377o == 4) {
            int i4 = u12.f159069a;
            m116102a(false);
        }
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    /* JADX INFO: renamed from: a */
    public final void mo116117a(@Nullable InterfaceC17577f.a aVar) {
        if (this.f127378p < 0) {
            oo0.m139503b("DefaultDrmSession", "Session reference count less than zero: " + this.f127378p);
            this.f127378p = 0;
        }
        if (aVar != null) {
            this.f127371i.m136269a(aVar);
        }
        int i3 = this.f127378p + 1;
        this.f127378p = i3;
        if (i3 == 1) {
            if (this.f127377o != 2) {
                throw new IllegalStateException();
            }
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f127379q = handlerThread;
            handlerThread.start();
            this.f127380r = new c(this.f127379q.getLooper());
            if (m116107c()) {
                m116102a(true);
            }
        } else if (aVar != null && m116104a() && this.f127371i.m136270b(aVar) == 1) {
            aVar.m116191a(this.f127377o);
        }
        ((C17571c.g) this.f127366d).m116168b(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m116118a(Exception exc, boolean z2) {
        m116098a(z2 ? 1 : 3, exc);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116119a(byte[] bArr) {
        return Arrays.equals(this.f127383u, bArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m116120b() {
        if (m116107c()) {
            m116102a(true);
        }
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    /* JADX INFO: renamed from: b */
    public final void mo116121b(@Nullable InterfaceC17577f.a aVar) {
        int i3 = this.f127378p;
        if (i3 <= 0) {
            oo0.m139503b("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i4 = i3 - 1;
        this.f127378p = i4;
        if (i4 == 0) {
            this.f127377o = 0;
            e eVar = this.f127376n;
            int i5 = u12.f159069a;
            eVar.removeCallbacksAndMessages(null);
            c cVar = this.f127380r;
            synchronized (cVar) {
                cVar.removeCallbacksAndMessages(null);
                cVar.f127387a = true;
            }
            this.f127380r = null;
            this.f127379q.quit();
            this.f127379q = null;
            this.f127381s = null;
            this.f127382t = null;
            this.f127385w = null;
            this.f127386x = null;
            byte[] bArr = this.f127383u;
            if (bArr != null) {
                this.f127364b.mo116215b(bArr);
                this.f127383u = null;
            }
        }
        if (aVar != null) {
            this.f127371i.m136271c(aVar);
            if (this.f127371i.m136270b(aVar) == 0) {
                aVar.m116196d();
            }
        }
        ((C17571c.g) this.f127366d).m116167a(this, this.f127378p);
    }

    /* JADX INFO: renamed from: d */
    public final void m116122d() {
        InterfaceC17591m.d dVarMo116208a = this.f127364b.mo116208a();
        this.f127386x = dVarMo116208a;
        c cVar = this.f127380r;
        int i3 = u12.f159069a;
        dVarMo116208a.getClass();
        cVar.getClass();
        cVar.obtainMessage(0, new d(on0.m139497a(), true, SystemClock.elapsedRealtime(), dVarMo116208a)).sendToTarget();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    @Nullable
    public final InterfaceC22338qs getCryptoConfig() {
        return this.f127381s;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    @Nullable
    public final InterfaceC17575e.a getError() {
        if (this.f127377o == 1) {
            return this.f127382t;
        }
        return null;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final UUID getSchemeUuid() {
        return this.f127375m;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final int getState() {
        return this.f127377o;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final boolean playClearSamplesWithoutKeys() {
        return this.f127368f;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    @Nullable
    public final Map<String, String> queryKeyStatus() {
        byte[] bArr = this.f127383u;
        if (bArr == null) {
            return null;
        }
        return this.f127364b.mo116209a(bArr);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17575e
    public final boolean requiresSecureDecoder(String str) {
        InterfaceC17591m interfaceC17591m = this.f127364b;
        byte[] bArr = this.f127383u;
        if (bArr != null) {
            return interfaceC17591m.mo116213a(str, bArr);
        }
        throw new IllegalStateException();
    }
}
