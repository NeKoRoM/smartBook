package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dg */
/* JADX INFO: loaded from: classes9.dex */
public class C19935Dg implements InterfaceC19960Eg {

    /* JADX INFO: renamed from: a */
    private final boolean f144984a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20849n2 f144985b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19978F9 f144986c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C21144y0 f144987d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20606e2 f144988e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final Handler f144989f;

    public C19935Dg(C20849n2 c20849n2, C19978F9 c19978f9, @NonNull Handler handler) {
        this(c20849n2, c19978f9, handler, c19978f9.m130301v());
    }

    private C19935Dg(@NonNull C20849n2 c20849n2, @NonNull C19978F9 c19978f9, @NonNull Handler handler, boolean z2) {
        this(c20849n2, c19978f9, handler, z2, new C21144y0(z2), new C20606e2());
    }

    @VisibleForTesting
    C19935Dg(@NonNull C20849n2 c20849n2, C19978F9 c19978f9, @NonNull Handler handler, boolean z2, @NonNull C21144y0 c21144y0, @NonNull C20606e2 c20606e2) {
        this.f144985b = c20849n2;
        this.f144986c = c19978f9;
        this.f144984a = z2;
        this.f144987d = c21144y0;
        this.f144988e = c20606e2;
        this.f144989f = handler;
    }

    /* JADX INFO: renamed from: a */
    public void m130174a() {
        if (this.f144984a) {
            return;
        }
        this.f144985b.m132638a(new ResultReceiverC20010Gg(this.f144989f, this));
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130175a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            this.f144987d.m133406a(deferredDeeplinkListener);
            this.f144986c.m130303x();
        } catch (Throwable th) {
            this.f144986c.m130303x();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130176a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            this.f144987d.m133407a(deferredDeeplinkParametersListener);
            this.f144986c.m130303x();
        } catch (Throwable th) {
            this.f144986c.m130303x();
            throw th;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19960Eg
    /* JADX INFO: renamed from: a */
    public void mo130177a(@Nullable C19985Fg c19985Fg) {
        String str = c19985Fg == null ? null : c19985Fg.f145174a;
        if (this.f144984a) {
            return;
        }
        synchronized (this) {
            this.f144987d.m133408a(this.f144988e.m131994a(str));
        }
    }
}
