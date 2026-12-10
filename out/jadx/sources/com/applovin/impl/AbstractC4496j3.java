package com.applovin.impl;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.applovin.impl.adview.AppLovinWebViewBase;
import com.applovin.impl.sdk.C5030n;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.applovin.impl.j3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4496j3 extends AppLovinWebViewBase {

    /* JADX INFO: renamed from: b */
    private static Boolean f55368b;

    /* JADX INFO: renamed from: a */
    private final AtomicReference f55369a;

    public AbstractC4496j3(Context context) {
        super(context);
        this.f55369a = new AtomicReference();
        if (f55368b == null) {
            try {
                WebView.class.getDeclaredMethod("onTouchEvent", MotionEvent.class);
                f55368b = Boolean.TRUE;
            } catch (NoSuchMethodException unused) {
                C5030n.m52223h("AppLovinSdk", "WebView.onTouchEvent() not implemented");
                f55368b = Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m48924a() {
        return this.f55369a.get() != null;
    }

    @Nullable
    public MotionEvent getAndClearLastClickEvent() {
        return (MotionEvent) this.f55369a.getAndSet(null);
    }

    @Nullable
    public MotionEvent getLastClickEvent() {
        return (MotionEvent) this.f55369a.get();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f55369a.set(MotionEvent.obtain(motionEvent));
        if (f55368b.booleanValue()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }
}
