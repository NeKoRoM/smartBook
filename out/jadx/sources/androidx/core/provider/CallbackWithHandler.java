package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;

/* JADX INFO: loaded from: classes8.dex */
class CallbackWithHandler {

    /* JADX INFO: renamed from: a */
    private final FontsContractCompat.FontRequestCallback f35708a;

    /* JADX INFO: renamed from: b */
    private final Handler f35709b;

    CallbackWithHandler(FontsContractCompat.FontRequestCallback fontRequestCallback, Handler handler) {
        this.f35708a = fontRequestCallback;
        this.f35709b = handler;
    }

    /* JADX INFO: renamed from: a */
    private void m27489a(final int i3) {
        final FontsContractCompat.FontRequestCallback fontRequestCallback = this.f35708a;
        this.f35709b.post(new Runnable() { // from class: androidx.core.provider.CallbackWithHandler.2
            @Override // java.lang.Runnable
            public void run() {
                fontRequestCallback.mo27129a(i3);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private void m27490c(final Typeface typeface) {
        final FontsContractCompat.FontRequestCallback fontRequestCallback = this.f35708a;
        this.f35709b.post(new Runnable() { // from class: androidx.core.provider.CallbackWithHandler.1
            @Override // java.lang.Runnable
            public void run() {
                fontRequestCallback.mo27130b(typeface);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    void m27491b(FontRequestWorker.TypefaceResult typefaceResult) {
        if (typefaceResult.m27527a()) {
            m27490c(typefaceResult.f35739a);
        } else {
            m27489a(typefaceResult.f35740b);
        }
    }
}
