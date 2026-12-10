package com.yandex.mobile.ads.impl;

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
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.video.PlaceholderSurface;

/* JADX INFO: loaded from: classes9.dex */
public final class v62 {

    /* JADX INFO: renamed from: a */
    private final n70 f159772a = new n70();

    /* JADX INFO: renamed from: b */
    @Nullable
    private final InterfaceC22611b f159773b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final ChoreographerFrameCallbackC22614e f159774c;

    /* JADX INFO: renamed from: d */
    private boolean f159775d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private Surface f159776e;

    /* JADX INFO: renamed from: f */
    private float f159777f;

    /* JADX INFO: renamed from: g */
    private float f159778g;

    /* JADX INFO: renamed from: h */
    private float f159779h;

    /* JADX INFO: renamed from: i */
    private float f159780i;

    /* JADX INFO: renamed from: j */
    private int f159781j;

    /* JADX INFO: renamed from: k */
    private long f159782k;

    /* JADX INFO: renamed from: l */
    private long f159783l;

    /* JADX INFO: renamed from: m */
    private long f159784m;

    /* JADX INFO: renamed from: n */
    private long f159785n;

    /* JADX INFO: renamed from: o */
    private long f159786o;

    /* JADX INFO: renamed from: p */
    private long f159787p;

    /* JADX INFO: renamed from: q */
    private long f159788q;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v62$a */
    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static final class C22610a {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m141932a(Surface surface, float f3) {
            try {
                surface.setFrameRate(f3, f3 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e3) {
                oo0.m139502a("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v62$b */
    /* JADX INFO: loaded from: classes2.dex */
    interface InterfaceC22611b {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v62$b$a */
        /* JADX INFO: loaded from: classes10.dex */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo135997a(@Nullable Display display);
        }

        /* JADX INFO: renamed from: a */
        void mo141933a();

        /* JADX INFO: renamed from: a */
        void mo141934a(a aVar);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v62$c */
    /* JADX INFO: loaded from: classes.dex */
    private static final class C22612c implements InterfaceC22611b {

        /* JADX INFO: renamed from: a */
        private final WindowManager f159789a;

        private C22612c(WindowManager windowManager) {
            this.f159789a = windowManager;
        }

        @Override // com.yandex.mobile.ads.impl.v62.InterfaceC22611b
        /* JADX INFO: renamed from: a */
        public final void mo141933a() {
        }

        @Override // com.yandex.mobile.ads.impl.v62.InterfaceC22611b
        /* JADX INFO: renamed from: a */
        public final void mo141934a(InterfaceC22611b.a aVar) {
            aVar.mo135997a(this.f159789a.getDefaultDisplay());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v62$d */
    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class C22613d implements InterfaceC22611b, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        private final DisplayManager f159790a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private InterfaceC22611b.a f159791b;

        private C22613d(DisplayManager displayManager) {
            this.f159790a = displayManager;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public static C22613d m141935a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
            if (displayManager != null) {
                return new C22613d(displayManager);
            }
            return null;
        }

        @Override // com.yandex.mobile.ads.impl.v62.InterfaceC22611b
        /* JADX INFO: renamed from: a */
        public final void mo141933a() {
            this.f159790a.unregisterDisplayListener(this);
            this.f159791b = null;
        }

        @Override // com.yandex.mobile.ads.impl.v62.InterfaceC22611b
        /* JADX INFO: renamed from: a */
        public final void mo141934a(InterfaceC22611b.a aVar) {
            this.f159791b = aVar;
            this.f159790a.registerDisplayListener(this, u12.m141289a((Handler.Callback) null));
            aVar.mo135997a(this.f159790a.getDisplay(0));
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i3) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i3) {
            InterfaceC22611b.a aVar = this.f159791b;
            if (aVar == null || i3 != 0) {
                return;
            }
            aVar.mo135997a(this.f159790a.getDisplay(0));
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i3) {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v62$e */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class ChoreographerFrameCallbackC22614e implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f */
        private static final ChoreographerFrameCallbackC22614e f159792f = new ChoreographerFrameCallbackC22614e();

        /* JADX INFO: renamed from: b */
        public volatile long f159793b = C16907C.TIME_UNSET;

        /* JADX INFO: renamed from: c */
        private final Handler f159794c;

        /* JADX INFO: renamed from: d */
        private Choreographer f159795d;

        /* JADX INFO: renamed from: e */
        private int f159796e;

        private ChoreographerFrameCallbackC22614e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            handlerThread.start();
            Handler handlerM141290a = u12.m141290a(handlerThread.getLooper(), (Handler.Callback) this);
            this.f159794c = handlerM141290a;
            handlerM141290a.sendEmptyMessage(0);
        }

        /* JADX INFO: renamed from: a */
        public static ChoreographerFrameCallbackC22614e m141937a() {
            return f159792f;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j3) {
            this.f159793b = j3;
            Choreographer choreographer = this.f159795d;
            choreographer.getClass();
            choreographer.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                try {
                    this.f159795d = Choreographer.getInstance();
                } catch (RuntimeException e3) {
                    oo0.m139504b("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e3);
                }
                return true;
            }
            if (i3 == 1) {
                Choreographer choreographer = this.f159795d;
                if (choreographer != null) {
                    int i4 = this.f159796e + 1;
                    this.f159796e = i4;
                    if (i4 == 1) {
                        choreographer.postFrameCallback(this);
                    }
                }
                return true;
            }
            if (i3 != 2) {
                return false;
            }
            Choreographer choreographer2 = this.f159795d;
            if (choreographer2 != null) {
                int i5 = this.f159796e - 1;
                this.f159796e = i5;
                if (i5 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.f159793b = C16907C.TIME_UNSET;
                }
            }
            return true;
        }
    }

    public v62(@Nullable Context context) {
        InterfaceC22611b interfaceC22611bM141918a = m141918a(context);
        this.f159773b = interfaceC22611bM141918a;
        this.f159774c = interfaceC22611bM141918a != null ? ChoreographerFrameCallbackC22614e.m141937a() : null;
        this.f159782k = C16907C.TIME_UNSET;
        this.f159783l = C16907C.TIME_UNSET;
        this.f159777f = -1.0f;
        this.f159780i = 1.0f;
        this.f159781j = 0;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static InterfaceC22611b m141918a(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        InterfaceC22611b interfaceC22611bM141935a = u12.f159069a >= 17 ? C22613d.m141935a(applicationContext) : null;
        if (interfaceC22611bM141935a == null) {
            WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
            if (windowManager == null) {
                return null;
            }
            interfaceC22611bM141935a = new C22612c(windowManager);
        }
        return interfaceC22611bM141935a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m141919a(@Nullable Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f159782k = refreshRate;
            this.f159783l = (refreshRate * 80) / 100;
        } else {
            oo0.m139506d("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f159782k = C16907C.TIME_UNSET;
            this.f159783l = C16907C.TIME_UNSET;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX INFO: renamed from: a */
    private void m141921a(boolean z2) {
        Surface surface;
        float f3;
        if (u12.f159069a < 30 || (surface = this.f159776e) == null || this.f159781j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f159775d) {
            float f4 = this.f159778g;
            if (f4 != -1.0f) {
                f3 = f4 * this.f159780i;
            } else {
                f3 = 0.0f;
            }
        } else {
            f3 = 0.0f;
        }
        if (z2 || this.f159779h != f3) {
            this.f159779h = f3;
            C22610a.m141932a(surface, f3);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m141922d() {
        if (u12.f159069a < 30 || this.f159776e == null) {
            return;
        }
        float fM139043b = this.f159772a.m139046e() ? this.f159772a.m139043b() : this.f159777f;
        float f3 = this.f159778g;
        if (fM139043b == f3) {
            return;
        }
        if (fM139043b != -1.0f && f3 != -1.0f) {
            if (Math.abs(fM139043b - this.f159778g) < ((!this.f159772a.m139046e() || this.f159772a.m139045d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM139043b == -1.0f && this.f159772a.m139044c() < 30) {
            return;
        }
        this.f159778g = fM139043b;
        m141921a(false);
    }

    /* JADX INFO: renamed from: a */
    public final long m141923a(long j3) {
        long j4;
        if (this.f159787p != -1 && this.f159772a.m139046e()) {
            long jM139041a = this.f159788q + ((long) (((this.f159784m - this.f159787p) * this.f159772a.m139041a()) / this.f159780i));
            if (Math.abs(j3 - jM139041a) <= 20000000) {
                j3 = jM139041a;
            } else {
                this.f159784m = 0L;
                this.f159787p = -1L;
                this.f159785n = -1L;
            }
        }
        this.f159785n = this.f159784m;
        this.f159786o = j3;
        ChoreographerFrameCallbackC22614e choreographerFrameCallbackC22614e = this.f159774c;
        if (choreographerFrameCallbackC22614e == null || this.f159782k == C16907C.TIME_UNSET) {
            return j3;
        }
        long j5 = choreographerFrameCallbackC22614e.f159793b;
        if (j5 == C16907C.TIME_UNSET) {
            return j3;
        }
        long j6 = this.f159782k;
        long j7 = (((j3 - j5) / j6) * j6) + j5;
        if (j3 <= j7) {
            j4 = j7 - j6;
        } else {
            j4 = j7;
            j7 = j6 + j7;
        }
        if (j7 - j3 >= j3 - j4) {
            j7 = j4;
        }
        return j7 - this.f159783l;
    }

    /* JADX INFO: renamed from: a */
    public final void m141924a() {
        this.f159784m = 0L;
        this.f159787p = -1L;
        this.f159785n = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final void m141925a(float f3) {
        this.f159777f = f3;
        this.f159772a.m139047f();
        m141922d();
    }

    /* JADX INFO: renamed from: a */
    public final void m141926a(int i3) {
        if (this.f159781j == i3) {
            return;
        }
        this.f159781j = i3;
        m141921a(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m141927a(@Nullable Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        Surface surface2 = this.f159776e;
        if (surface2 == surface) {
            return;
        }
        if (u12.f159069a >= 30 && surface2 != null && this.f159781j != Integer.MIN_VALUE && this.f159779h != 0.0f) {
            this.f159779h = 0.0f;
            C22610a.m141932a(surface2, 0.0f);
        }
        this.f159776e = surface;
        m141921a(true);
    }

    /* JADX INFO: renamed from: b */
    public final void m141928b() {
        this.f159775d = true;
        this.f159784m = 0L;
        this.f159787p = -1L;
        this.f159785n = -1L;
        if (this.f159773b != null) {
            ChoreographerFrameCallbackC22614e choreographerFrameCallbackC22614e = this.f159774c;
            choreographerFrameCallbackC22614e.getClass();
            choreographerFrameCallbackC22614e.f159794c.sendEmptyMessage(1);
            this.f159773b.mo141934a(new InterfaceC22611b.a() { // from class: com.yandex.mobile.ads.impl.ev2
                @Override // com.yandex.mobile.ads.impl.v62.InterfaceC22611b.a
                /* JADX INFO: renamed from: a */
                public final void mo135997a(Display display) {
                    this.f152154a.m141919a(display);
                }
            });
        }
        m141921a(false);
    }

    /* JADX INFO: renamed from: b */
    public final void m141929b(float f3) {
        this.f159780i = f3;
        this.f159784m = 0L;
        this.f159787p = -1L;
        this.f159785n = -1L;
        m141921a(false);
    }

    /* JADX INFO: renamed from: b */
    public final void m141930b(long j3) {
        long j4 = this.f159785n;
        if (j4 != -1) {
            this.f159787p = j4;
            this.f159788q = this.f159786o;
        }
        this.f159784m++;
        this.f159772a.m139042a(j3 * 1000);
        m141922d();
    }

    /* JADX INFO: renamed from: c */
    public final void m141931c() {
        Surface surface;
        this.f159775d = false;
        InterfaceC22611b interfaceC22611b = this.f159773b;
        if (interfaceC22611b != null) {
            interfaceC22611b.mo141933a();
            ChoreographerFrameCallbackC22614e choreographerFrameCallbackC22614e = this.f159774c;
            choreographerFrameCallbackC22614e.getClass();
            choreographerFrameCallbackC22614e.f159794c.sendEmptyMessage(2);
        }
        if (u12.f159069a < 30 || (surface = this.f159776e) == null || this.f159781j == Integer.MIN_VALUE || this.f159779h == 0.0f) {
            return;
        }
        this.f159779h = 0.0f;
        C22610a.m141932a(surface, 0.0f);
    }
}
