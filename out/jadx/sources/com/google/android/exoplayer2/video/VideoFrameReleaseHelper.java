package com.google.android.exoplayer2.video;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class VideoFrameReleaseHelper {

    /* JADX INFO: renamed from: a */
    private final FixedFrameRateEstimator f80828a;

    /* JADX INFO: renamed from: b */
    private final DisplayHelper f80829b;

    /* JADX INFO: renamed from: c */
    private final VSyncSampler f80830c;

    /* JADX INFO: renamed from: d */
    private boolean f80831d;

    /* JADX INFO: renamed from: e */
    private Surface f80832e;

    /* JADX INFO: renamed from: f */
    private float f80833f;

    /* JADX INFO: renamed from: g */
    private float f80834g;

    /* JADX INFO: renamed from: h */
    private float f80835h;

    /* JADX INFO: renamed from: i */
    private float f80836i;

    /* JADX INFO: renamed from: j */
    private int f80837j;

    /* JADX INFO: renamed from: k */
    private long f80838k;

    /* JADX INFO: renamed from: l */
    private long f80839l;

    /* JADX INFO: renamed from: m */
    private long f80840m;

    /* JADX INFO: renamed from: n */
    private long f80841n;

    /* JADX INFO: renamed from: o */
    private long f80842o;

    /* JADX INFO: renamed from: p */
    private long f80843p;

    /* JADX INFO: renamed from: q */
    private long f80844q;

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static final class Api30 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m74265a(Surface surface, float f3) {
            try {
                surface.setFrameRate(f3, f3 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e3) {
                Log.m73737d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    interface DisplayHelper {

        public interface Listener {
            /* JADX INFO: renamed from: a */
            void mo74268a(Display display);
        }

        /* JADX INFO: renamed from: a */
        void mo74266a();

        /* JADX INFO: renamed from: b */
        void mo74267b(Listener listener);
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class DisplayHelperV16 implements DisplayHelper {

        /* JADX INFO: renamed from: a */
        private final WindowManager f80845a;

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: a */
        public void mo74266a() {
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: b */
        public void mo74267b(DisplayHelper.Listener listener) {
            listener.mo74268a(this.f80845a.getDefaultDisplay());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class DisplayHelperV17 implements DisplayHelper, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        private final DisplayManager f80846a;

        /* JADX INFO: renamed from: b */
        private DisplayHelper.Listener f80847b;

        /* JADX INFO: renamed from: c */
        private Display m74269c() {
            return this.f80846a.getDisplay(0);
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: a */
        public void mo74266a() {
            this.f80846a.unregisterDisplayListener(this);
            this.f80847b = null;
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: b */
        public void mo74267b(DisplayHelper.Listener listener) {
            this.f80847b = listener;
            this.f80846a.registerDisplayListener(this, Util.m74062w());
            listener.mo74268a(m74269c());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i3) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i3) {
            DisplayHelper.Listener listener = this.f80847b;
            if (listener == null || i3 != 0) {
                return;
            }
            listener.mo74268a(m74269c());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i3) {
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: h */
        private static final VSyncSampler f80848h = new VSyncSampler();

        /* JADX INFO: renamed from: b */
        public volatile long f80849b = C16907C.TIME_UNSET;

        /* JADX INFO: renamed from: c */
        private final Handler f80850c;

        /* JADX INFO: renamed from: d */
        private final HandlerThread f80851d;

        /* JADX INFO: renamed from: f */
        private Choreographer f80852f;

        /* JADX INFO: renamed from: g */
        private int f80853g;

        private VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f80851d = handlerThread;
            handlerThread.start();
            Handler handlerM74060v = Util.m74060v(handlerThread.getLooper(), this);
            this.f80850c = handlerM74060v;
            handlerM74060v.sendEmptyMessage(0);
        }

        /* JADX INFO: renamed from: b */
        private void m74270b() {
            Choreographer choreographer = this.f80852f;
            if (choreographer != null) {
                int i3 = this.f80853g + 1;
                this.f80853g = i3;
                if (i3 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private void m74271c() {
            try {
                this.f80852f = Choreographer.getInstance();
            } catch (RuntimeException e3) {
                Log.m73743j("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e3);
            }
        }

        /* JADX INFO: renamed from: e */
        private void m74272e() {
            Choreographer choreographer = this.f80852f;
            if (choreographer != null) {
                int i3 = this.f80853g - 1;
                this.f80853g = i3;
                if (i3 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f80849b = C16907C.TIME_UNSET;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m74273a() {
            this.f80850c.sendEmptyMessage(1);
        }

        /* JADX INFO: renamed from: d */
        public void m74274d() {
            this.f80850c.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j3) {
            this.f80849b = j3;
            ((Choreographer) Assertions.m73586e(this.f80852f)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                m74271c();
                return true;
            }
            if (i3 == 1) {
                m74270b();
                return true;
            }
            if (i3 != 2) {
                return false;
            }
            m74272e();
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m74249c(long j3, long j4) {
        return Math.abs(j3 - j4) <= 20000000;
    }

    /* JADX INFO: renamed from: d */
    private void m74250d() {
        Surface surface;
        if (Util.f80617a < 30 || (surface = this.f80832e) == null || this.f80837j == Integer.MIN_VALUE || this.f80835h == 0.0f) {
            return;
        }
        this.f80835h = 0.0f;
        Api30.m74265a(surface, 0.0f);
    }

    /* JADX INFO: renamed from: e */
    private static long m74251e(long j3, long j4, long j5) {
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

    /* JADX INFO: renamed from: m */
    private void m74252m() {
        this.f80840m = 0L;
        this.f80843p = -1L;
        this.f80841n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m74253o(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f80838k = refreshRate;
            this.f80839l = (refreshRate * 80) / 100;
        } else {
            Log.m73742i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f80838k = C16907C.TIME_UNSET;
            this.f80839l = C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m74254p() {
        if (Util.f80617a < 30 || this.f80832e == null) {
            return;
        }
        float fM74147b = this.f80828a.m74150e() ? this.f80828a.m74147b() : this.f80833f;
        float f3 = this.f80834g;
        if (fM74147b == f3) {
            return;
        }
        if (fM74147b != -1.0f && f3 != -1.0f) {
            if (Math.abs(fM74147b - this.f80834g) < ((!this.f80828a.m74150e() || this.f80828a.m74149d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM74147b == -1.0f && this.f80828a.m74148c() < 30) {
            return;
        }
        this.f80834g = fM74147b;
        m74255q(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX INFO: renamed from: q */
    private void m74255q(boolean z2) {
        Surface surface;
        float f3;
        if (Util.f80617a < 30 || (surface = this.f80832e) == null || this.f80837j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f80831d) {
            float f4 = this.f80834g;
            if (f4 != -1.0f) {
                f3 = f4 * this.f80836i;
            } else {
                f3 = 0.0f;
            }
        } else {
            f3 = 0.0f;
        }
        if (z2 || this.f80835h != f3) {
            this.f80835h = f3;
            Api30.m74265a(surface, f3);
        }
    }

    /* JADX INFO: renamed from: b */
    public long m74256b(long j3) {
        long j4;
        if (this.f80843p == -1 || !this.f80828a.m74150e()) {
            j4 = j3;
        } else {
            long jM74146a = this.f80844q + ((long) ((this.f80828a.m74146a() * (this.f80840m - this.f80843p)) / this.f80836i));
            if (m74249c(j3, jM74146a)) {
                j4 = jM74146a;
            } else {
                m74252m();
                j4 = j3;
            }
        }
        this.f80841n = this.f80840m;
        this.f80842o = j4;
        VSyncSampler vSyncSampler = this.f80830c;
        if (vSyncSampler == null || this.f80838k == C16907C.TIME_UNSET) {
            return j4;
        }
        long j5 = vSyncSampler.f80849b;
        return j5 == C16907C.TIME_UNSET ? j4 : m74251e(j4, j5, this.f80838k) - this.f80839l;
    }

    /* JADX INFO: renamed from: f */
    public void m74257f(float f3) {
        this.f80833f = f3;
        this.f80828a.m74152g();
        m74254p();
    }

    /* JADX INFO: renamed from: g */
    public void m74258g(long j3) {
        long j4 = this.f80841n;
        if (j4 != -1) {
            this.f80843p = j4;
            this.f80844q = this.f80842o;
        }
        this.f80840m++;
        this.f80828a.m74151f(j3 * 1000);
        m74254p();
    }

    /* JADX INFO: renamed from: h */
    public void m74259h(float f3) {
        this.f80836i = f3;
        m74252m();
        m74255q(false);
    }

    /* JADX INFO: renamed from: i */
    public void m74260i() {
        m74252m();
    }

    /* JADX INFO: renamed from: j */
    public void m74261j() {
        this.f80831d = true;
        m74252m();
        if (this.f80829b != null) {
            ((VSyncSampler) Assertions.m73586e(this.f80830c)).m74273a();
            this.f80829b.mo74267b(new DisplayHelper.Listener() { // from class: com.google.android.exoplayer2.video.b
                @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper.Listener
                /* JADX INFO: renamed from: a */
                public final void mo74268a(Display display) {
                    this.f80866a.m74253o(display);
                }
            });
        }
        m74255q(false);
    }

    /* JADX INFO: renamed from: k */
    public void m74262k() {
        this.f80831d = false;
        DisplayHelper displayHelper = this.f80829b;
        if (displayHelper != null) {
            displayHelper.mo74266a();
            ((VSyncSampler) Assertions.m73586e(this.f80830c)).m74274d();
        }
        m74250d();
    }

    /* JADX INFO: renamed from: l */
    public void m74263l(Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.f80832e == surface) {
            return;
        }
        m74250d();
        this.f80832e = surface;
        m74255q(true);
    }

    /* JADX INFO: renamed from: n */
    public void m74264n(int i3) {
        if (this.f80837j == i3) {
            return;
        }
        this.f80837j = i3;
        m74255q(true);
    }
}
