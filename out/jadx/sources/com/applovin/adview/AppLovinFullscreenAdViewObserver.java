package com.applovin.adview;

import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.OnLifecycleEvent;
import com.applovin.impl.AbstractC4788o9;
import com.applovin.impl.C4944sb;
import com.applovin.impl.sdk.C5018j;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public class AppLovinFullscreenAdViewObserver implements LifecycleObserver {

    /* JADX INFO: renamed from: a */
    private final C5018j f52465a;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f52466b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c */
    private AbstractC4788o9 f52467c;

    /* JADX INFO: renamed from: d */
    private C4944sb f52468d;

    public AppLovinFullscreenAdViewObserver(Lifecycle lifecycle, C4944sb c4944sb, C5018j c5018j) {
        this.f52468d = c4944sb;
        this.f52465a = c5018j;
        lifecycle.mo31327a(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C4944sb c4944sb = this.f52468d;
        if (c4944sb != null) {
            c4944sb.m51486a();
            this.f52468d = null;
        }
        AbstractC4788o9 abstractC4788o9 = this.f52467c;
        if (abstractC4788o9 != null) {
            abstractC4788o9.mo50417f();
            this.f52467c.mo50430t();
            this.f52467c = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        AbstractC4788o9 abstractC4788o9 = this.f52467c;
        if (abstractC4788o9 != null) {
            abstractC4788o9.mo50431u();
            this.f52467c.mo50434x();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        AbstractC4788o9 abstractC4788o9;
        if (this.f52466b.getAndSet(false) || (abstractC4788o9 = this.f52467c) == null) {
            return;
        }
        abstractC4788o9.mo50432v();
        this.f52467c.mo50404a(0L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        AbstractC4788o9 abstractC4788o9 = this.f52467c;
        if (abstractC4788o9 != null) {
            abstractC4788o9.m50433w();
        }
    }

    public void setPresenter(AbstractC4788o9 abstractC4788o9) {
        this.f52467c = abstractC4788o9;
    }
}
