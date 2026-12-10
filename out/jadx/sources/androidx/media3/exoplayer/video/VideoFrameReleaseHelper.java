package androidx.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class VideoFrameReleaseHelper {

    /* JADX INFO: renamed from: a */
    private final FixedFrameRateEstimator f43765a = new FixedFrameRateEstimator();

    /* JADX INFO: renamed from: b */
    private final DisplayHelper f43766b;

    /* JADX INFO: renamed from: c */
    private final VSyncSampler f43767c;

    /* JADX INFO: renamed from: d */
    private boolean f43768d;

    /* JADX INFO: renamed from: e */
    private Surface f43769e;

    /* JADX INFO: renamed from: f */
    private float f43770f;

    /* JADX INFO: renamed from: g */
    private float f43771g;

    /* JADX INFO: renamed from: h */
    private float f43772h;

    /* JADX INFO: renamed from: i */
    private float f43773i;

    /* JADX INFO: renamed from: j */
    private int f43774j;

    /* JADX INFO: renamed from: k */
    private long f43775k;

    /* JADX INFO: renamed from: l */
    private long f43776l;

    /* JADX INFO: renamed from: m */
    private long f43777m;

    /* JADX INFO: renamed from: n */
    private long f43778n;

    /* JADX INFO: renamed from: o */
    private long f43779o;

    /* JADX INFO: renamed from: p */
    private long f43780p;

    /* JADX INFO: renamed from: q */
    private long f43781q;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static final class Api17 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m37048a(@Nullable Surface surface) {
            return surface instanceof PlaceholderSurface;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static final class Api30 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m37049a(Surface surface, float f3) {
            try {
                surface.setFrameRate(f3, f3 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e3) {
                Log.m32762d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface DisplayHelper {

        /* JADX INFO: loaded from: classes13.dex */
        public interface Listener {
            /* JADX INFO: renamed from: a */
            void mo37052a(Display display);
        }

        /* JADX INFO: renamed from: a */
        void mo37050a();

        /* JADX INFO: renamed from: b */
        void mo37051b(Listener listener);
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class DisplayHelperV16 implements DisplayHelper {

        /* JADX INFO: renamed from: a */
        private final WindowManager f43782a;

        private DisplayHelperV16(WindowManager windowManager) {
            this.f43782a = windowManager;
        }

        /* JADX INFO: renamed from: c */
        public static DisplayHelper m37053c(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new DisplayHelperV16(windowManager);
            }
            return null;
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: a */
        public void mo37050a() {
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: b */
        public void mo37051b(DisplayHelper.Listener listener) {
            listener.mo37052a(this.f43782a.getDefaultDisplay());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static final class DisplayHelperV17 implements DisplayHelper, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        private final DisplayManager f43783a;

        /* JADX INFO: renamed from: b */
        private DisplayHelper.Listener f43784b;

        private DisplayHelperV17(DisplayManager displayManager) {
            this.f43783a = displayManager;
        }

        /* JADX INFO: renamed from: c */
        private Display m37054c() {
            return this.f43783a.getDisplay(0);
        }

        /* JADX INFO: renamed from: d */
        public static DisplayHelper m37055d(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
            if (displayManager != null) {
                return new DisplayHelperV17(displayManager);
            }
            return null;
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: a */
        public void mo37050a() {
            this.f43783a.unregisterDisplayListener(this);
            this.f43784b = null;
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameReleaseHelper.DisplayHelper
        /* JADX INFO: renamed from: b */
        public void mo37051b(DisplayHelper.Listener listener) {
            this.f43784b = listener;
            this.f43783a.registerDisplayListener(this, Util.m33032v());
            listener.mo37052a(m37054c());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i3) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i3) {
            DisplayHelper.Listener listener = this.f43784b;
            if (listener == null || i3 != 0) {
                return;
            }
            listener.mo37052a(m37054c());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i3) {
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: h */
        private static final VSyncSampler f43785h = new VSyncSampler();

        /* JADX INFO: renamed from: b */
        public volatile long f43786b = C16907C.TIME_UNSET;

        /* JADX INFO: renamed from: c */
        private final Handler f43787c;

        /* JADX INFO: renamed from: d */
        private final HandlerThread f43788d;

        /* JADX INFO: renamed from: f */
        private Choreographer f43789f;

        /* JADX INFO: renamed from: g */
        private int f43790g;

        private VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f43788d = handlerThread;
            handlerThread.start();
            Handler handlerM33030u = Util.m33030u(handlerThread.getLooper(), this);
            this.f43787c = handlerM33030u;
            handlerM33030u.sendEmptyMessage(0);
        }

        /* JADX INFO: renamed from: b */
        private void m37056b() {
            Choreographer choreographer = this.f43789f;
            if (choreographer != null) {
                int i3 = this.f43790g + 1;
                this.f43790g = i3;
                if (i3 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private void m37057c() {
            try {
                this.f43789f = Choreographer.getInstance();
            } catch (RuntimeException e3) {
                Log.m32768j("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e3);
            }
        }

        /* JADX INFO: renamed from: d */
        public static VSyncSampler m37058d() {
            return f43785h;
        }

        /* JADX INFO: renamed from: f */
        private void m37059f() {
            Choreographer choreographer = this.f43789f;
            if (choreographer != null) {
                int i3 = this.f43790g - 1;
                this.f43790g = i3;
                if (i3 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f43786b = C16907C.TIME_UNSET;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m37060a() {
            this.f43787c.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j3) {
            this.f43786b = j3;
            ((Choreographer) Assertions.m32644e(this.f43789f)).postFrameCallbackDelayed(this, 500L);
        }

        /* JADX INFO: renamed from: e */
        public void m37061e() {
            this.f43787c.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                m37057c();
                return true;
            }
            if (i3 == 1) {
                m37056b();
                return true;
            }
            if (i3 != 2) {
                return false;
            }
            m37059f();
            return true;
        }
    }

    public VideoFrameReleaseHelper(Context context) {
        DisplayHelper displayHelperM37034f = m37034f(context);
        this.f43766b = displayHelperM37034f;
        this.f43767c = displayHelperM37034f != null ? VSyncSampler.m37058d() : null;
        this.f43775k = C16907C.TIME_UNSET;
        this.f43776l = C16907C.TIME_UNSET;
        this.f43770f = -1.0f;
        this.f43773i = 1.0f;
        this.f43774j = 0;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m37031c(long j3, long j4) {
        return Math.abs(j3 - j4) <= 20000000;
    }

    /* JADX INFO: renamed from: d */
    private void m37032d() {
        Surface surface;
        if (Util.f39943a < 30 || (surface = this.f43769e) == null || this.f43774j == Integer.MIN_VALUE || this.f43772h == 0.0f) {
            return;
        }
        this.f43772h = 0.0f;
        Api30.m37049a(surface, 0.0f);
    }

    /* JADX INFO: renamed from: e */
    private static long m37033e(long j3, long j4, long j5) {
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

    /* JADX INFO: renamed from: f */
    private static DisplayHelper m37034f(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        DisplayHelper displayHelperM37055d = Util.f39943a >= 17 ? DisplayHelperV17.m37055d(applicationContext) : null;
        return displayHelperM37055d == null ? DisplayHelperV16.m37053c(applicationContext) : displayHelperM37055d;
    }

    /* JADX INFO: renamed from: n */
    private void m37035n() {
        this.f43777m = 0L;
        this.f43780p = -1L;
        this.f43778n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m37036p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f43775k = refreshRate;
            this.f43776l = (refreshRate * 80) / 100;
        } else {
            Log.m32767i("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f43775k = C16907C.TIME_UNSET;
            this.f43776l = C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m37037q() {
        if (Util.f39943a < 30 || this.f43769e == null) {
            return;
        }
        float fM36948b = this.f43765a.m36951e() ? this.f43765a.m36948b() : this.f43770f;
        float f3 = this.f43771g;
        if (fM36948b == f3) {
            return;
        }
        if (fM36948b != -1.0f && f3 != -1.0f) {
            if (Math.abs(fM36948b - this.f43771g) < ((!this.f43765a.m36951e() || this.f43765a.m36950d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM36948b == -1.0f && this.f43765a.m36949c() < 30) {
            return;
        }
        this.f43771g = fM36948b;
        m37038r(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX INFO: renamed from: r */
    private void m37038r(boolean z2) {
        Surface surface;
        float f3;
        if (Util.f39943a < 30 || (surface = this.f43769e) == null || this.f43774j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f43768d) {
            float f4 = this.f43771g;
            if (f4 != -1.0f) {
                f3 = f4 * this.f43773i;
            } else {
                f3 = 0.0f;
            }
        } else {
            f3 = 0.0f;
        }
        if (z2 || this.f43772h != f3) {
            this.f43772h = f3;
            Api30.m37049a(surface, f3);
        }
    }

    /* JADX INFO: renamed from: b */
    public long m37039b(long j3) {
        long j4;
        if (this.f43780p == -1 || !this.f43765a.m36951e()) {
            j4 = j3;
        } else {
            long jM36947a = this.f43781q + ((long) ((this.f43765a.m36947a() * (this.f43777m - this.f43780p)) / this.f43773i));
            if (m37031c(j3, jM36947a)) {
                j4 = jM36947a;
            } else {
                m37035n();
                j4 = j3;
            }
        }
        this.f43778n = this.f43777m;
        this.f43779o = j4;
        VSyncSampler vSyncSampler = this.f43767c;
        if (vSyncSampler == null || this.f43775k == C16907C.TIME_UNSET) {
            return j4;
        }
        long j5 = vSyncSampler.f43786b;
        return j5 == C16907C.TIME_UNSET ? j4 : m37033e(j4, j5, this.f43775k) - this.f43776l;
    }

    /* JADX INFO: renamed from: g */
    public void m37040g(float f3) {
        this.f43770f = f3;
        this.f43765a.m36953g();
        m37037q();
    }

    /* JADX INFO: renamed from: h */
    public void m37041h(long j3) {
        long j4 = this.f43778n;
        if (j4 != -1) {
            this.f43780p = j4;
            this.f43781q = this.f43779o;
        }
        this.f43777m++;
        this.f43765a.m36952f(j3 * 1000);
        m37037q();
    }

    /* JADX INFO: renamed from: i */
    public void m37042i(float f3) {
        this.f43773i = f3;
        m37035n();
        m37038r(false);
    }

    /* JADX INFO: renamed from: j */
    public void m37043j() {
        m37035n();
    }

    /* JADX INFO: renamed from: k */
    public void m37044k() {
        this.f43768d = true;
        m37035n();
        if (this.f43766b != null) {
            ((VSyncSampler) Assertions.m32644e(this.f43767c)).m37060a();
            this.f43766b.mo37051b(new DisplayHelper.Listener() { // from class: androidx.media3.exoplayer.video.g
                @Override // androidx.media3.exoplayer.video.VideoFrameReleaseHelper.DisplayHelper.Listener
                /* JADX INFO: renamed from: a */
                public final void mo37052a(Display display) {
                    this.f43797a.m37036p(display);
                }
            });
        }
        m37038r(false);
    }

    /* JADX INFO: renamed from: l */
    public void m37045l() {
        this.f43768d = false;
        DisplayHelper displayHelper = this.f43766b;
        if (displayHelper != null) {
            displayHelper.mo37050a();
            ((VSyncSampler) Assertions.m32644e(this.f43767c)).m37061e();
        }
        m37032d();
    }

    /* JADX INFO: renamed from: m */
    public void m37046m(Surface surface) {
        if (Util.f39943a >= 17 && Api17.m37048a(surface)) {
            surface = null;
        }
        if (this.f43769e == surface) {
            return;
        }
        m37032d();
        this.f43769e = surface;
        m37038r(true);
    }

    /* JADX INFO: renamed from: o */
    public void m37047o(int i3) {
        if (this.f43774j == i3) {
            return;
        }
        this.f43774j = i3;
        m37038r(true);
    }
}
