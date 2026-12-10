package com.google.firebase.perf.util;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class PreDrawListener implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: b */
    private final Handler f91703b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    private final AtomicReference f91704c;

    /* JADX INFO: renamed from: d */
    private final Runnable f91705d;

    /* JADX INFO: renamed from: f */
    private final Runnable f91706f;

    private PreDrawListener(View view, Runnable runnable, Runnable runnable2) {
        this.f91704c = new AtomicReference(view);
        this.f91705d = runnable;
        this.f91706f = runnable2;
    }

    /* JADX INFO: renamed from: a */
    public static void m86078a(View view, Runnable runnable, Runnable runnable2) {
        view.getViewTreeObserver().addOnPreDrawListener(new PreDrawListener(view, runnable, runnable2));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view = (View) this.f91704c.getAndSet(null);
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f91703b.post(this.f91705d);
        this.f91703b.postAtFrontOfQueue(this.f91706f);
        return true;
    }
}
