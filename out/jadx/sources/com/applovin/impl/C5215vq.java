package com.applovin.impl;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.vq */
/* JADX INFO: loaded from: classes13.dex */
public final class C5215vq {

    /* JADX INFO: renamed from: a */
    private final C4867q8 f59874a = new C4867q8();

    /* JADX INFO: renamed from: b */
    private final b f59875b;

    /* JADX INFO: renamed from: c */
    private final e f59876c;

    /* JADX INFO: renamed from: d */
    private boolean f59877d;

    /* JADX INFO: renamed from: e */
    private Surface f59878e;

    /* JADX INFO: renamed from: f */
    private float f59879f;

    /* JADX INFO: renamed from: g */
    private float f59880g;

    /* JADX INFO: renamed from: h */
    private float f59881h;

    /* JADX INFO: renamed from: i */
    private float f59882i;

    /* JADX INFO: renamed from: j */
    private int f59883j;

    /* JADX INFO: renamed from: k */
    private long f59884k;

    /* JADX INFO: renamed from: l */
    private long f59885l;

    /* JADX INFO: renamed from: m */
    private long f59886m;

    /* JADX INFO: renamed from: n */
    private long f59887n;

    /* JADX INFO: renamed from: o */
    private long f59888o;

    /* JADX INFO: renamed from: p */
    private long f59889p;

    /* JADX INFO: renamed from: q */
    private long f59890q;

    /* JADX INFO: renamed from: com.applovin.impl.vq$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class a {
        /* JADX INFO: renamed from: a */
        public static void m53247a(Surface surface, float f3) {
            try {
                surface.setFrameRate(f3, f3 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e3) {
                AbstractC4791oc.m50446a("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.vq$b */
    /* JADX INFO: loaded from: classes11.dex */
    interface b {

        /* JADX INFO: renamed from: com.applovin.impl.vq$b$a */
        /* JADX INFO: loaded from: classes12.dex */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo52850a(Display display);
        }

        /* JADX INFO: renamed from: a */
        void mo53248a();

        /* JADX INFO: renamed from: a */
        void mo53249a(a aVar);
    }

    /* JADX INFO: renamed from: com.applovin.impl.vq$c */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class c implements b {

        /* JADX INFO: renamed from: a */
        private final WindowManager f59891a;

        private c(WindowManager windowManager) {
            this.f59891a = windowManager;
        }

        /* JADX INFO: renamed from: a */
        public static b m53250a(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        @Override // com.applovin.impl.C5215vq.b
        /* JADX INFO: renamed from: a */
        public void mo53248a() {
        }

        @Override // com.applovin.impl.C5215vq.b
        /* JADX INFO: renamed from: a */
        public void mo53249a(b.a aVar) {
            aVar.mo52850a(this.f59891a.getDefaultDisplay());
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.vq$d */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class d implements b, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        private final DisplayManager f59892a;

        /* JADX INFO: renamed from: b */
        private b.a f59893b;

        private d(DisplayManager displayManager) {
            this.f59892a = displayManager;
        }

        /* JADX INFO: renamed from: a */
        public static b m53251a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        private Display m53252b() {
            return this.f59892a.getDisplay(0);
        }

        @Override // com.applovin.impl.C5215vq.b
        /* JADX INFO: renamed from: a */
        public void mo53248a() {
            this.f59892a.unregisterDisplayListener(this);
            this.f59893b = null;
        }

        @Override // com.applovin.impl.C5215vq.b
        /* JADX INFO: renamed from: a */
        public void mo53249a(b.a aVar) {
            this.f59893b = aVar;
            this.f59892a.registerDisplayListener(this, AbstractC5288xp.m53928a());
            aVar.mo52850a(m53252b());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i3) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i3) {
            b.a aVar = this.f59893b;
            if (aVar == null || i3 != 0) {
                return;
            }
            aVar.mo52850a(m53252b());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i3) {
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.vq$e */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class e implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: g */
        private static final e f59894g = new e();

        /* JADX INFO: renamed from: a */
        public volatile long f59895a = C16907C.TIME_UNSET;

        /* JADX INFO: renamed from: b */
        private final Handler f59896b;

        /* JADX INFO: renamed from: c */
        private final HandlerThread f59897c;

        /* JADX INFO: renamed from: d */
        private Choreographer f59898d;

        /* JADX INFO: renamed from: f */
        private int f59899f;

        private e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f59897c = handlerThread;
            handlerThread.start();
            Handler handlerM53930a = AbstractC5288xp.m53930a(handlerThread.getLooper(), (Handler.Callback) this);
            this.f59896b = handlerM53930a;
            handlerM53930a.sendEmptyMessage(0);
        }

        /* JADX INFO: renamed from: b */
        private void m53253b() {
            int i3 = this.f59899f + 1;
            this.f59899f = i3;
            if (i3 == 1) {
                ((Choreographer) AbstractC4198b1.m46363a(this.f59898d)).postFrameCallback(this);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m53254c() {
            this.f59898d = Choreographer.getInstance();
        }

        /* JADX INFO: renamed from: d */
        public static e m53255d() {
            return f59894g;
        }

        /* JADX INFO: renamed from: f */
        private void m53256f() {
            int i3 = this.f59899f - 1;
            this.f59899f = i3;
            if (i3 == 0) {
                ((Choreographer) AbstractC4198b1.m46363a(this.f59898d)).removeFrameCallback(this);
                this.f59895a = C16907C.TIME_UNSET;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m53257a() {
            this.f59896b.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j3) {
            this.f59895a = j3;
            ((Choreographer) AbstractC4198b1.m46363a(this.f59898d)).postFrameCallbackDelayed(this, 500L);
        }

        /* JADX INFO: renamed from: e */
        public void m53258e() {
            this.f59896b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                m53254c();
                return true;
            }
            if (i3 == 1) {
                m53253b();
                return true;
            }
            if (i3 != 2) {
                return false;
            }
            m53256f();
            return true;
        }
    }

    public C5215vq(Context context) {
        b bVarM53228a = m53228a(context);
        this.f59875b = bVarM53228a;
        this.f59876c = bVarM53228a != null ? e.m53255d() : null;
        this.f59884k = C16907C.TIME_UNSET;
        this.f59885l = C16907C.TIME_UNSET;
        this.f59879f = -1.0f;
        this.f59882i = 1.0f;
        this.f59883j = 0;
    }

    /* JADX INFO: renamed from: a */
    private static long m53227a(long j3, long j4, long j5) {
        long j6;
        long j7 = j4 + (((j3 - j4) / j5) * j5);
        if (j3 <= j7) {
            j6 = j7 - j5;
        } else {
            j7 = j5 + j7;
            j6 = j7;
        }
        return j7 - j3 < j3 - j6 ? j7 : j6;
    }

    /* JADX INFO: renamed from: a */
    private static b m53228a(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        b bVarM53251a = AbstractC5288xp.f60487a >= 17 ? d.m53251a(applicationContext) : null;
        return bVarM53251a == null ? c.m53250a(applicationContext) : bVarM53251a;
    }

    /* JADX INFO: renamed from: a */
    private void m53229a() {
        Surface surface;
        if (AbstractC5288xp.f60487a < 30 || (surface = this.f59878e) == null || this.f59883j == Integer.MIN_VALUE || this.f59881h == 0.0f) {
            return;
        }
        this.f59881h = 0.0f;
        a.m53247a(surface, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m53230a(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f59884k = refreshRate;
            this.f59885l = (refreshRate * 80) / 100;
        } else {
            AbstractC4791oc.m50452d("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f59884k = C16907C.TIME_UNSET;
            this.f59885l = C16907C.TIME_UNSET;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX INFO: renamed from: a */
    private void m53232a(boolean z2) {
        Surface surface;
        float f3;
        if (AbstractC5288xp.f60487a < 30 || (surface = this.f59878e) == null || this.f59883j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f59877d) {
            float f4 = this.f59880g;
            if (f4 != -1.0f) {
                f3 = f4 * this.f59882i;
            } else {
                f3 = 0.0f;
            }
        } else {
            f3 = 0.0f;
        }
        if (z2 || this.f59881h != f3) {
            this.f59881h = f3;
            a.m53247a(surface, f3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53233a(long j3, long j4) {
        return Math.abs(j3 - j4) <= 20000000;
    }

    /* JADX INFO: renamed from: g */
    private void m53234g() {
        this.f59886m = 0L;
        this.f59889p = -1L;
        this.f59887n = -1L;
    }

    /* JADX INFO: renamed from: h */
    private void m53235h() {
        if (AbstractC5288xp.f60487a < 30 || this.f59878e == null) {
            return;
        }
        float fM50817b = this.f59874a.m50820e() ? this.f59874a.m50817b() : this.f59879f;
        float f3 = this.f59880g;
        if (fM50817b == f3) {
            return;
        }
        if (fM50817b != -1.0f && f3 != -1.0f) {
            if (Math.abs(fM50817b - this.f59880g) < ((!this.f59874a.m50820e() || this.f59874a.m50819d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM50817b == -1.0f && this.f59874a.m50818c() < 30) {
            return;
        }
        this.f59880g = fM50817b;
        m53232a(false);
    }

    /* JADX INFO: renamed from: a */
    public long m53236a(long j3) {
        long j4;
        if (this.f59889p == -1 || !this.f59874a.m50820e()) {
            j4 = j3;
        } else {
            long jM50815a = this.f59890q + ((long) ((this.f59874a.m50815a() * (this.f59886m - this.f59889p)) / this.f59882i));
            if (m53233a(j3, jM50815a)) {
                j4 = jM50815a;
            } else {
                m53234g();
                j4 = j3;
            }
        }
        this.f59887n = this.f59886m;
        this.f59888o = j4;
        e eVar = this.f59876c;
        if (eVar == null || this.f59884k == C16907C.TIME_UNSET) {
            return j4;
        }
        long j5 = eVar.f59895a;
        return j5 == C16907C.TIME_UNSET ? j4 : m53227a(j4, j5, this.f59884k) - this.f59885l;
    }

    /* JADX INFO: renamed from: a */
    public void m53237a(float f3) {
        this.f59879f = f3;
        this.f59874a.m50821f();
        m53235h();
    }

    /* JADX INFO: renamed from: a */
    public void m53238a(int i3) {
        if (this.f59883j == i3) {
            return;
        }
        this.f59883j = i3;
        m53232a(true);
    }

    /* JADX INFO: renamed from: a */
    public void m53239a(Surface surface) {
        if (surface instanceof C4390g7) {
            surface = null;
        }
        if (this.f59878e == surface) {
            return;
        }
        m53229a();
        this.f59878e = surface;
        m53232a(true);
    }

    /* JADX INFO: renamed from: b */
    public void m53240b() {
        b bVar = this.f59875b;
        if (bVar != null) {
            bVar.mo53248a();
            ((e) AbstractC4198b1.m46363a(this.f59876c)).m53258e();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m53241b(float f3) {
        this.f59882i = f3;
        m53234g();
        m53232a(false);
    }

    /* JADX INFO: renamed from: b */
    public void m53242b(long j3) {
        long j4 = this.f59887n;
        if (j4 != -1) {
            this.f59889p = j4;
            this.f59890q = this.f59888o;
        }
        this.f59886m++;
        this.f59874a.m50816a(j3 * 1000);
        m53235h();
    }

    /* JADX INFO: renamed from: c */
    public void m53243c() {
        if (this.f59875b != null) {
            ((e) AbstractC4198b1.m46363a(this.f59876c)).m53257a();
            this.f59875b.mo53249a(new b.a() { // from class: com.applovin.impl.u70
                @Override // com.applovin.impl.C5215vq.b.a
                /* JADX INFO: renamed from: a */
                public final void mo52850a(Display display) {
                    this.f59426a.m53230a(display);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public void m53244d() {
        m53234g();
    }

    /* JADX INFO: renamed from: e */
    public void m53245e() {
        this.f59877d = true;
        m53234g();
        m53232a(false);
    }

    /* JADX INFO: renamed from: f */
    public void m53246f() {
        this.f59877d = false;
        m53229a();
    }
}
