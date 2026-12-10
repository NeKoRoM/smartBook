package ru.sberbank.mobile.clickstream.inputhandler.processor;

import android.view.View;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsLifecycleCallback;

/* JADX INFO: loaded from: classes11.dex */
public final class SberbankAnalyticsViewAttachedWatcher implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b */
    private final SberbankAnalyticsLifecycleCallback[] f187936b;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        for (SberbankAnalyticsLifecycleCallback sberbankAnalyticsLifecycleCallback : this.f187936b) {
            sberbankAnalyticsLifecycleCallback.mo165768a(view);
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
