package com.applovin.impl;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.applovin.impl.hl */
/* JADX INFO: loaded from: classes8.dex */
public class C4441hl {

    /* JADX INFO: renamed from: a */
    private final WeakHashMap f54972a = new WeakHashMap();

    /* JADX INFO: renamed from: b */
    private final Object f54973b = new Object();

    /* JADX INFO: renamed from: c */
    private final Handler f54974c = new Handler();

    /* JADX INFO: renamed from: d */
    private boolean f54975d = false;

    /* JADX INFO: renamed from: e */
    private final WeakReference f54976e;

    /* JADX INFO: renamed from: f */
    private final ViewTreeObserver.OnPreDrawListener f54977f;

    /* JADX INFO: renamed from: g */
    private a f54978g;

    /* JADX INFO: renamed from: com.applovin.impl.hl$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo48575a(int i3, int i4);
    }

    public C4441hl(View view) {
        this.f54976e = new WeakReference(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            this.f54977f = null;
            return;
        }
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.applovin.impl.ay
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f53207b.m48568b();
            }
        };
        this.f54977f = onPreDrawListener;
        viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
    }

    /* JADX INFO: renamed from: a */
    private boolean m48565a(View view) {
        return (view == null || view.getVisibility() != 0 || view.getParent() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ boolean m48568b() {
        m48570d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m48569c() {
        synchronized (this.f54973b) {
            try {
                this.f54975d = false;
                int iMin = -1;
                int iMax = -1;
                for (Map.Entry entry : this.f54972a.entrySet()) {
                    if (m48565a((View) entry.getKey())) {
                        Integer num = (Integer) entry.getValue();
                        if (iMin == -1 && iMax == -1) {
                            iMin = num.intValue();
                            iMax = num.intValue();
                        } else {
                            iMin = Math.min(iMin, ((Integer) entry.getValue()).intValue());
                            iMax = Math.max(iMax, ((Integer) entry.getValue()).intValue());
                        }
                    }
                }
                a aVar = this.f54978g;
                if (aVar != null) {
                    aVar.mo48575a(iMin, iMax);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m48570d() {
        if (this.f54975d) {
            return;
        }
        this.f54975d = true;
        this.f54974c.postDelayed(new Runnable() { // from class: com.applovin.impl.cy
            @Override // java.lang.Runnable
            public final void run() {
                this.f53763b.m48569c();
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: a */
    public void m48571a() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        this.f54978g = null;
        View view = (View) this.f54976e.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (onPreDrawListener = this.f54977f) != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.f54976e.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48572a(View view, int i3) {
        synchronized (this.f54973b) {
            this.f54972a.put(view, Integer.valueOf(i3));
            m48570d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48573a(a aVar) {
        this.f54978g = aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m48574b(View view) {
        synchronized (this.f54973b) {
            this.f54972a.remove(view);
        }
    }
}
