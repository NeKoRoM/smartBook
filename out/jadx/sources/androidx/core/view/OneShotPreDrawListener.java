package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes7.dex */
public final class OneShotPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b */
    private final View f35960b;

    /* JADX INFO: renamed from: c */
    private ViewTreeObserver f35961c;

    /* JADX INFO: renamed from: d */
    private final Runnable f35962d;

    private OneShotPreDrawListener(View view, Runnable runnable) {
        this.f35960b = view;
        this.f35961c = view.getViewTreeObserver();
        this.f35962d = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static OneShotPreDrawListener m27830a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        OneShotPreDrawListener oneShotPreDrawListener = new OneShotPreDrawListener(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(oneShotPreDrawListener);
        view.addOnAttachStateChangeListener(oneShotPreDrawListener);
        return oneShotPreDrawListener;
    }

    /* JADX INFO: renamed from: b */
    public void m27831b() {
        if (this.f35961c.isAlive()) {
            this.f35961c.removeOnPreDrawListener(this);
        } else {
            this.f35960b.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f35960b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m27831b();
        this.f35962d.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f35961c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m27831b();
    }
}
