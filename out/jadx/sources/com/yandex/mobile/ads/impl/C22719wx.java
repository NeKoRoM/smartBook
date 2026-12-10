package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wx */
/* JADX INFO: loaded from: classes3.dex */
public final class C22719wx implements InterfaceC22342qw {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160673a;

    public C22719wx(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f160673a = context;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22342qw
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22061me<?> mo134639a() {
        CharSequence text = this.f160673a.getResources().getText(C21220R.string.monetization_ads_internal_instream_sponsored_social);
        Intrinsics.m151743i(text, "getText(...)");
        return new C22061me<>("sponsored", "string", text, null, false, true);
    }
}
