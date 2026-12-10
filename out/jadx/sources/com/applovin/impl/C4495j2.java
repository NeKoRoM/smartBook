package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.applovin.impl.j2 */
/* JADX INFO: loaded from: classes8.dex */
public class C4495j2 {

    /* JADX INFO: renamed from: a */
    private final C5018j f55349a;

    /* JADX INFO: renamed from: b */
    private final C5030n f55350b;

    /* JADX INFO: renamed from: c */
    private final long f55351c;

    /* JADX INFO: renamed from: d */
    private final long f55352d;

    /* JADX INFO: renamed from: e */
    private final int f55353e;

    /* JADX INFO: renamed from: f */
    private final int f55354f;

    /* JADX INFO: renamed from: g */
    private final int f55355g;

    /* JADX INFO: renamed from: k */
    private Handler f55359k;

    /* JADX INFO: renamed from: l */
    private HandlerThread f55360l;

    /* JADX INFO: renamed from: n */
    private c f55362n;

    /* JADX INFO: renamed from: h */
    private WeakReference f55356h = new WeakReference(null);

    /* JADX INFO: renamed from: i */
    private int f55357i = 0;

    /* JADX INFO: renamed from: j */
    private Integer f55358j = null;

    /* JADX INFO: renamed from: m */
    private final Runnable f55361m = new Runnable() { // from class: com.applovin.impl.sy
        @Override // java.lang.Runnable
        public final void run() {
            this.f59135b.m48899a();
        }
    };

    /* JADX INFO: renamed from: com.applovin.impl.j2$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements d {
        a() {
        }

        @Override // com.applovin.impl.C4495j2.d
        /* JADX INFO: renamed from: a */
        public void mo48921a(Bitmap bitmap) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i3 = width / C4495j2.this.f55353e;
                int i4 = height / C4495j2.this.f55353e;
                int i5 = i3 / 2;
                for (int i6 = i4 / 2; i6 < height; i6 += i4) {
                    for (int i7 = i5; i7 < width; i7 += i3) {
                        int pixel = bitmap.getPixel(i7, i6);
                        if (C4495j2.this.m48902a(pixel)) {
                            bitmap.recycle();
                            C4495j2.this.m48912f();
                            C4495j2.this.m48908d();
                            return;
                        }
                        if (C4495j2.this.f55358j == null) {
                            C4495j2.this.f55358j = Integer.valueOf(pixel);
                        }
                    }
                }
                C4495j2.m48909e(C4495j2.this);
                bitmap.recycle();
                C4495j2.this.m48908d();
            } catch (Exception e3) {
                C4495j2.this.f55349a.m51997D().m49517a("BlackViewDetector", "onScreenshotCaptured", e3);
                C4495j2.this.m48913g();
            }
        }

        @Override // com.applovin.impl.C4495j2.d
        /* JADX INFO: renamed from: a */
        public void mo48922a(boolean z2) {
            if (z2) {
                C4495j2.this.m48913g();
            } else {
                C4495j2.this.m48908d();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j2$b */
    /* JADX INFO: loaded from: classes.dex */
    class b implements PixelCopy.OnPixelCopyFinishedListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f55364a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Bitmap f55365b;

        b(d dVar, Bitmap bitmap) {
            this.f55364a = dVar;
            this.f55365b = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i3) {
            if (i3 == 0) {
                this.f55364a.mo48921a(this.f55365b);
                return;
            }
            C5030n unused = C4495j2.this.f55350b;
            if (C5030n.m52216a()) {
                C4495j2.this.f55350b.m52230b("BlackViewDetector", "Failed to capture screenshot with error code: " + i3);
            }
            this.f55364a.mo48922a(true);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.j2$c */
    /* JADX INFO: loaded from: classes2.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo48923a(View view);
    }

    /* JADX INFO: renamed from: com.applovin.impl.j2$d */
    /* JADX INFO: loaded from: classes12.dex */
    private interface d {
        /* JADX INFO: renamed from: a */
        void mo48921a(Bitmap bitmap);

        /* JADX INFO: renamed from: a */
        void mo48922a(boolean z2);
    }

    public C4495j2(C5018j c5018j) {
        this.f55349a = c5018j;
        this.f55350b = c5018j.m52003I();
        this.f55351c = ((Long) c5018j.m52027a(C5097sj.f58862T5)).longValue();
        this.f55352d = ((Long) c5018j.m52027a(C5097sj.f58855S5)).longValue();
        this.f55353e = ((Integer) c5018j.m52027a(C5097sj.f58869U5)).intValue();
        this.f55354f = ((Integer) c5018j.m52027a(C5097sj.f58876V5)).intValue();
        this.f55355g = ((Integer) c5018j.m52027a(C5097sj.f58883W5)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48899a() {
        ActivityManager.MemoryInfo memoryInfoM54200a;
        View view = (View) this.f55356h.get();
        if (view == null) {
            if (C5030n.m52216a()) {
                this.f55350b.m52234k("BlackViewDetector", "Monitored view no longer exists.");
            }
            m48913g();
            return;
        }
        Long l2 = (Long) this.f55349a.m52027a(C5097sj.f58911a6);
        if (l2.longValue() > 0 && (memoryInfoM54200a = AbstractC5325yp.m54200a((ActivityManager) C5018j.m51984m().getSystemService("activity"))) != null && memoryInfoM54200a.availMem < l2.longValue()) {
            if (C5030n.m52216a()) {
                this.f55350b.m52234k("BlackViewDetector", "Cancelling black view detection due to low memory");
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.f55350b.m52227a("BlackViewDetector", "Checking for black view: " + view);
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth != 0 && measuredHeight != 0) {
            m48901a(view, new a());
            return;
        }
        if (C5030n.m52216a()) {
            this.f55350b.m52234k("BlackViewDetector", "Monitored view is not visible due to dimensions (width = " + measuredWidth + ", height = " + measuredHeight + ")");
        }
        m48912f();
        m48908d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m48900a(View view) {
        c cVar = this.f55362n;
        if (cVar != null) {
            cVar.mo48923a(view);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48901a(View view, d dVar) {
        if (Build.VERSION.SDK_INT < 26) {
            if (C5030n.m52216a()) {
                this.f55350b.m52234k("BlackViewDetector", "Unable to capture screenshots on views below API 26");
            }
            dVar.mo48922a(true);
            return;
        }
        Activity activityM50752a = this.f55349a.m52054e().m50752a();
        if (activityM50752a == null) {
            if (C5030n.m52216a()) {
                this.f55350b.m52230b("BlackViewDetector", "Failed to capture screenshot due to no active activity");
            }
            dVar.mo48922a(false);
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        Rect rect = new Rect(i3, i4, i3 + measuredWidth, i4 + measuredHeight);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            PixelCopy.request(activityM50752a.getWindow(), rect, bitmapCreateBitmap, new b(dVar, bitmapCreateBitmap), new Handler());
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f55350b.m52230b("BlackViewDetector", "Failed to capture screenshot due to exception: " + th);
            }
            dVar.mo48922a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x004d  */
    /* JADX INFO: renamed from: a */
    public boolean m48902a(int i3) {
        boolean z2;
        int iRed = Color.red(i3);
        int iGreen = Color.green(i3);
        int iBlue = Color.blue(i3);
        Integer num = this.f55358j;
        if (num != null) {
            int iRed2 = Color.red(num.intValue());
            int iGreen2 = Color.green(this.f55358j.intValue());
            int iBlue2 = Color.blue(this.f55358j.intValue());
            if (Math.abs(iRed - iRed2) > this.f55355g || Math.abs(iGreen - iGreen2) > this.f55355g || Math.abs(iBlue - iBlue2) > this.f55355g) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        int i4 = this.f55354f;
        return iRed > i4 || iGreen > i4 || iBlue > i4 || z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m48905c() {
        this.f55362n = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m48908d() {
        long j3 = this.f55351c;
        if (j3 <= 0) {
            if (this.f55357i == 1) {
                m48910e();
            }
            m48913g();
        } else {
            if (this.f55357i > 1) {
                m48910e();
                m48913g();
                return;
            }
            Handler handler = this.f55359k;
            if (handler != null) {
                handler.postDelayed(this.f55361m, j3);
                return;
            }
            if (C5030n.m52216a()) {
                this.f55350b.m52234k("BlackViewDetector", "Monitoring handler was unexpectedly null");
            }
            m48913g();
        }
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ int m48909e(C4495j2 c4495j2) {
        int i3 = c4495j2.f55357i;
        c4495j2.f55357i = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: e */
    private void m48910e() {
        final View view = (View) this.f55356h.get();
        if (C5030n.m52216a()) {
            this.f55350b.m52234k("BlackViewDetector", "Detected black view: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.qy
            @Override // java.lang.Runnable
            public final void run() {
                this.f57624b.m48900a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m48912f() {
        this.f55357i = 0;
        this.f55358j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m48913g() {
        if (this.f55356h.get() != null) {
            if (C5030n.m52216a()) {
                this.f55350b.m52227a("BlackViewDetector", "Stopped monitoring view: " + this.f55356h.get());
            }
            this.f55356h.clear();
        }
        Handler handler = this.f55359k;
        if (handler != null) {
            handler.removeCallbacks(this.f55361m);
            this.f55359k = null;
        }
        if (this.f55362n != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ry
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57898b.m48905c();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48919a(View view, c cVar) {
        if (((Boolean) this.f55349a.m52027a(C5097sj.f58848R5)).booleanValue()) {
            View view2 = (View) this.f55356h.get();
            if (view2 != null) {
                if (C5030n.m52216a()) {
                    this.f55350b.m52234k("BlackViewDetector", "Monitoring is already in progress for a view: " + view2);
                    return;
                }
                return;
            }
            if (C5030n.m52216a()) {
                this.f55350b.m52227a("BlackViewDetector", "Started monitoring view: " + view);
            }
            try {
                if (this.f55360l == null) {
                    HandlerThread handlerThread = new HandlerThread("AppLovinSdk:black_view_detector");
                    this.f55360l = handlerThread;
                    handlerThread.start();
                } else {
                    this.f55349a.m51997D().m49509a(C4540ka.f55748P, "BlackViewDetector:maybeStartMonitoring() unexpectedly called multiple times");
                    m48913g();
                }
                this.f55362n = cVar;
                this.f55356h = new WeakReference(view);
                m48912f();
                Handler handler = new Handler(this.f55360l.getLooper());
                this.f55359k = handler;
                handler.postDelayed(this.f55361m, this.f55352d);
            } catch (Throwable th) {
                m48913g();
                this.f55349a.m51997D().m49517a("BlackViewDetector", "maybeStartMonitoring", th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m48920b() {
        m48913g();
        HandlerThread handlerThread = this.f55360l;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f55360l = null;
        }
    }
}
