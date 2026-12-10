package com.yandex.mobile.ads.impl;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qa */
/* JADX INFO: loaded from: classes.dex */
public final class C22306qa implements yc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<InterfaceC22116na> f157225a = m140009a();

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC22430sa f157226b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qa$a */
    private final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C22306qa.m140010a(C22306qa.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qa$b */
    /* JADX INFO: loaded from: classes3.dex */
    private final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC22430sa interfaceC22430sa = C22306qa.this.f157226b;
            if (interfaceC22430sa != null) {
                interfaceC22430sa.mo137390a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final List<InterfaceC22116na> m140009a() {
        return CollectionsKt.m151045q(new C22490ta("adtuneRendered", new b()), new C22490ta("adtuneClosed", new a()));
    }

    /* JADX INFO: renamed from: a */
    public static final void m140010a(C22306qa c22306qa) {
        InterfaceC22430sa interfaceC22430sa = c22306qa.f157226b;
        if (interfaceC22430sa != null) {
            interfaceC22430sa.mo137392b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.yc0
    /* JADX INFO: renamed from: a */
    public final void mo140012a(int i3) {
        InterfaceC22430sa interfaceC22430sa;
        if (!new C22363ra().m140280a(i3) || (interfaceC22430sa = this.f157226b) == null) {
            return;
        }
        interfaceC22430sa.mo137392b();
    }

    /* JADX INFO: renamed from: a */
    public final void m140013a(@NotNull InterfaceC22430sa adtuneWebViewListener) {
        Intrinsics.m151744j(adtuneWebViewListener, "adtuneWebViewListener");
        this.f157226b = adtuneWebViewListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m140014a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            for (InterfaceC22116na interfaceC22116na : this.f157225a) {
                if (interfaceC22116na.mo139088a(scheme, host)) {
                    interfaceC22116na.mo139087a();
                    return;
                }
            }
            InterfaceC22430sa interfaceC22430sa = this.f157226b;
            if (interfaceC22430sa != null) {
                interfaceC22430sa.mo137391a(url);
            }
        } catch (URISyntaxException unused) {
            dl0.m135501f(new Object[0]);
            InterfaceC22430sa interfaceC22430sa2 = this.f157226b;
            if (interfaceC22430sa2 != null) {
                interfaceC22430sa2.mo137392b();
            }
        }
    }
}
