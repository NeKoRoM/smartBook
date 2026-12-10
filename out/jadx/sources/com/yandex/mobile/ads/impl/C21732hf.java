package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hf */
/* JADX INFO: loaded from: classes8.dex */
public final class C21732hf {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Collection<String> f153191a;

    public /* synthetic */ C21732hf() {
        this(CollectionsKt.m151042n());
    }

    @JvmOverloads
    public C21732hf(@NotNull Collection<String> supportedAssetNames) {
        Intrinsics.m151744j(supportedAssetNames, "supportedAssetNames");
        this.f153191a = supportedAssetNames;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final e21 m136986a(@NotNull View view, @NotNull iz0 viewProvider) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(viewProvider, "viewProvider");
        e21.C21516a c21516a = new e21.C21516a(view, z21.f161762c, MapsKt.m151206k());
        e21.C21516a c21516aM135668e = c21516a.m135655a(viewProvider.mo135278h(view)).m135661b(viewProvider.mo135271a(view)).m135664c(viewProvider.mo135275e(view)).m135667d(viewProvider.mo135284n(view)).m135653a(viewProvider.mo135277g(view)).m135660b(viewProvider.mo135282l(view)).m135663c(viewProvider.mo135285o(view)).m135656a(viewProvider.mo135273c(view)).m135652a(viewProvider.mo135272b(view)).m135654a(viewProvider.mo135281k(view)).m135668e(viewProvider.mo135274d(view));
        View viewMo135279i = viewProvider.mo135279i(view);
        if (!(viewMo135279i instanceof bh1)) {
            viewMo135279i = null;
        }
        c21516aM135668e.m135651a(viewMo135279i).m135671f(viewProvider.mo135286p(view)).m135672g(viewProvider.mo135283m(view)).m135673h(viewProvider.mo135280j(view)).m135674i(viewProvider.mo135276f(view));
        for (String str : this.f153191a) {
            View viewMo135270a = viewProvider.mo135270a(view, str);
            if (viewMo135270a != null) {
                c21516a.m135658a(viewMo135270a, str);
            }
        }
        return new e21(c21516a, 0);
    }
}
