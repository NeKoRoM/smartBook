package com.monetization.ads.mediation.banner;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.yandex.mobile.ads.impl.a92;
import com.yandex.mobile.ads.impl.dl0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.monetization.ads.mediation.banner.e */
/* JADX INFO: loaded from: classes10.dex */
public final class ViewTreeObserverOnPreDrawListenerC17675e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ View f127732a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C17674d.a f127733b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C17674d f127734c;

    ViewTreeObserverOnPreDrawListenerC17675e(C17674d c17674d, View view, C17674d.a aVar) {
        this.f127732a = view;
        this.f127733b = aVar;
        this.f127734c = c17674d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m116372a(C17674d this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        a92.m133872a(C17674d.m116367a(this$0), false);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        dl0.m135499d(new Object[0]);
        if (!this.f127732a.isShown()) {
            return true;
        }
        this.f127732a.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f127733b.mo116364a();
        Handler handler = this.f127734c.f127730b;
        final C17674d c17674d = this.f127734c;
        handler.postDelayed(new Runnable() { // from class: com.monetization.ads.mediation.banner.g
            @Override // java.lang.Runnable
            public final void run() {
                ViewTreeObserverOnPreDrawListenerC17675e.m116372a(c17674d);
            }
        }, 50L);
        return true;
    }
}
