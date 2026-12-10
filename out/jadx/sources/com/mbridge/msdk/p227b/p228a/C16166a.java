package com.mbridge.msdk.p227b.p228a;

import com.mbridge.msdk.out.PreloadListener;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.mbridge.msdk.b.a.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C16166a implements PreloadListener {

    /* JADX INFO: renamed from: a */
    WeakReference<PreloadListener> f121685a;

    /* JADX INFO: renamed from: b */
    private int f121686b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f121687c = false;

    public C16166a(PreloadListener preloadListener) {
        if (preloadListener != null) {
            this.f121685a = new WeakReference<>(preloadListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111246a(boolean z2) {
        this.f121687c = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m111247a() {
        return this.f121687c;
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadFaild(String str) {
        WeakReference<PreloadListener> weakReference = this.f121685a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f121685a.get().onPreloadFaild(str);
    }

    @Override // com.mbridge.msdk.out.PreloadListener
    public final void onPreloadSucceed() {
        WeakReference<PreloadListener> weakReference = this.f121685a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f121685a.get().onPreloadSucceed();
    }
}
