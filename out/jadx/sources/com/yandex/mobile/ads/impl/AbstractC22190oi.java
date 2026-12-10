package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oi */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC22190oi<T> extends kj1<T> {

    /* JADX INFO: renamed from: v */
    private static final int f156335v = (int) TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: s */
    @NotNull
    private final Context f156336s;

    /* JADX INFO: renamed from: t */
    @NotNull
    private final a<T> f156337t;

    /* JADX INFO: renamed from: u */
    @NotNull
    private final ak1 f156338u;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oi$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface a<T> extends kk1.InterfaceC21939b<T>, kk1.InterfaceC21938a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC22190oi(@NotNull Context context, int i3, @NotNull String url, @NotNull a<T> listener) {
        super(i3, url, listener);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(listener, "listener");
        this.f156336s = context;
        this.f156337t = listener;
        m138261q();
        m138242a(new C22468sx(1.0f, f156335v, 0));
        this.f156338u = ak1.f149974b;
    }

    /* JADX INFO: renamed from: a */
    protected final void m139468a(@Nullable Integer num) {
        Context context = this.f156336s;
        Intrinsics.m151744j(context, "context");
        int i3 = C21643g2.f152612e;
        C21643g2.a.m136537a(context).m136535a(mo135524w(), num);
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: a */
    protected final void mo134638a(T t2) {
        this.f156337t.mo133680a(t2);
    }

    /* JADX INFO: renamed from: a */
    protected final void m139469a(@NotNull Map<String, String> headers) {
        Intrinsics.m151744j(headers, "headers");
        String strM138112a = kb0.m138112a(headers, rd0.f157664b0);
        if (strM138112a != null) {
            vq1.C22648a c22648a = vq1.f160230a;
            Context context = this.f156336s;
            c22648a.getClass();
            vq1.C22648a.m142217a(context).mo142216a(strM138112a);
        }
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: b */
    protected sa2 mo134657b(@NotNull sa2 volleyError) {
        Intrinsics.m151744j(volleyError, "volleyError");
        d71 d71Var = volleyError.f158277b;
        m139468a(d71Var != null ? Integer.valueOf(d71Var.f151316a) : null);
        Intrinsics.m151743i(volleyError, "parseNetworkError(...)");
        return volleyError;
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    protected ak1 mo135524w() {
        return this.f156338u;
    }
}
