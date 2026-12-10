package com.applovin.impl;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.applovin.impl.br */
/* JADX INFO: loaded from: classes.dex */
public class C4224br {

    /* JADX INFO: renamed from: a */
    private final C5030n f53472a;

    /* JADX INFO: renamed from: e */
    private final Runnable f53476e;

    /* JADX INFO: renamed from: f */
    private final ViewTreeObserver.OnPreDrawListener f53477f;

    /* JADX INFO: renamed from: g */
    private final WeakReference f53478g;

    /* JADX INFO: renamed from: h */
    private final long f53479h;

    /* JADX INFO: renamed from: k */
    private int f53482k;

    /* JADX INFO: renamed from: l */
    private float f53483l;

    /* JADX INFO: renamed from: m */
    private float f53484m;

    /* JADX INFO: renamed from: n */
    private long f53485n;

    /* JADX INFO: renamed from: b */
    private final Object f53473b = new Object();

    /* JADX INFO: renamed from: c */
    private final Rect f53474c = new Rect();

    /* JADX INFO: renamed from: i */
    private WeakReference f53480i = new WeakReference(null);

    /* JADX INFO: renamed from: j */
    private WeakReference f53481j = new WeakReference(null);

    /* JADX INFO: renamed from: o */
    private long f53486o = Long.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    private final Handler f53475d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.applovin.impl.br$a */
    public interface a {
        void onLogVisibilityImpression();
    }

    public C4224br(final View view, C5018j c5018j, a aVar) {
        this.f53472a = c5018j.m52003I();
        this.f53479h = ((Long) c5018j.m52027a(C5097sj.f58767G1)).longValue();
        this.f53478g = new WeakReference(view);
        final WeakReference weakReference = new WeakReference(aVar);
        this.f53476e = new Runnable() { // from class: com.applovin.impl.gu
            @Override // java.lang.Runnable
            public final void run() {
                this.f54803b.m46728a(weakReference);
            }
        };
        this.f53477f = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.hu
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f55013b.m46729a(view);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private void m46726a() {
        this.f53475d.postDelayed(this.f53476e, this.f53479h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46728a(WeakReference weakReference) {
        View view = (View) this.f53478g.get();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View view2 = (View) this.f53481j.get();
        if (viewGroup == null || view2 == null) {
            return;
        }
        if (!m46730a(viewGroup, view2)) {
            m46726a();
            return;
        }
        if (C5030n.m52216a()) {
            this.f53472a.m52227a("VisibilityTracker", "View met visibility requirements. Logging visibility impression..");
        }
        m46737b();
        a aVar = (a) weakReference.get();
        if (aVar != null) {
            aVar.onLogVisibilityImpression();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean m46729a(View view) {
        m46726a();
        m46731b(view);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m46730a(View view, View view2) {
        if (!m46732b(view, view2)) {
            return false;
        }
        if (this.f53486o == Long.MIN_VALUE) {
            this.f53486o = SystemClock.uptimeMillis();
        }
        return SystemClock.uptimeMillis() - this.f53486o >= this.f53485n;
    }

    /* JADX INFO: renamed from: b */
    private void m46731b(View view) {
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f53480i.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f53477f);
        } else if (view != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnPreDrawListener(this.f53477f);
            } else if (C5030n.m52216a()) {
                this.f53472a.m52227a("VisibilityTracker", "Could not remove on pre-draw listener. View tree observer is not alive.");
            }
        } else if (C5030n.m52216a()) {
            this.f53472a.m52227a("VisibilityTracker", "Could not remove on pre-draw listener. Root view is null.");
        }
        this.f53480i.clear();
    }

    /* JADX INFO: renamed from: b */
    private boolean m46732b(View view, View view2) {
        if (view2 == null || view2.getVisibility() != 0 || view.getParent() == null || view2.getWidth() <= 0 || view2.getHeight() <= 0 || !view2.getGlobalVisibleRect(this.f53474c)) {
            return false;
        }
        long jPxToDp = AppLovinSdkUtils.pxToDp(view2.getContext(), this.f53474c.width()) * AppLovinSdkUtils.pxToDp(view2.getContext(), this.f53474c.height());
        if (jPxToDp < this.f53482k) {
            return false;
        }
        if ((jPxToDp / (AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getWidth()) * AppLovinSdkUtils.pxToDp(view2.getContext(), view2.getHeight()))) * 100.0f < this.f53483l) {
            return false;
        }
        return (((float) ((long) (this.f53474c.width() * this.f53474c.height()))) / ((float) ((long) (view2.getWidth() * view2.getHeight())))) * 100.0f >= this.f53484m;
    }

    /* JADX INFO: renamed from: c */
    private void m46734c(View view) {
        View viewM54542b = AbstractC5363zq.m54542b((View) this.f53478g.get());
        if (viewM54542b == null) {
            viewM54542b = AbstractC5363zq.m54542b(view);
        }
        if (viewM54542b == null) {
            if (C5030n.m52216a()) {
                this.f53472a.m52227a("VisibilityTracker", "Unable to set view tree observer due to no root view.");
                return;
            }
            return;
        }
        ViewTreeObserver viewTreeObserver = viewM54542b.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f53480i = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnPreDrawListener(this.f53477f);
        } else if (C5030n.m52216a()) {
            this.f53472a.m52234k("VisibilityTracker", "Unable to set view tree observer since the view tree observer is not alive.");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46735a(int i3, float f3, float f4, long j3, View view) {
        synchronized (this.f53473b) {
            try {
                if (C5030n.m52216a()) {
                    this.f53472a.m52227a("VisibilityTracker", "Tracking visibility for " + view);
                }
                m46737b();
                WeakReference weakReference = new WeakReference(view);
                this.f53481j = weakReference;
                this.f53482k = i3;
                this.f53483l = f3;
                this.f53484m = f4;
                this.f53485n = j3;
                m46734c((View) weakReference.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46736a(AbstractC4618me abstractC4618me) {
        View viewM48806o0;
        if (abstractC4618me instanceof C4397ge) {
            viewM48806o0 = abstractC4618me.m48009y();
        } else if (!(abstractC4618me instanceof C4471ie)) {
            return;
        } else {
            viewM48806o0 = ((C4471ie) abstractC4618me).m48806o0();
        }
        m46735a(abstractC4618me.m49738g0(), abstractC4618me.m49740i0(), abstractC4618me.m49741j0(), abstractC4618me.m49742k0(), viewM48806o0);
    }

    /* JADX INFO: renamed from: b */
    public void m46737b() {
        synchronized (this.f53473b) {
            this.f53475d.removeMessages(0);
            m46731b((View) this.f53478g.get());
            this.f53486o = Long.MIN_VALUE;
            this.f53481j.clear();
        }
    }
}
