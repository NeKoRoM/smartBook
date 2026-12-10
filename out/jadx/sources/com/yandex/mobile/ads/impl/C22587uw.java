package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uw */
/* JADX INFO: loaded from: classes3.dex */
public final class C22587uw implements InterfaceC22342qw {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159623a;

    public C22587uw(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f159623a = context;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22342qw
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22061me<?> mo134639a() {
        CharSequence text = this.f159623a.getResources().getText(C21220R.string.monetization_ads_internal_instream_call_to_action);
        Intrinsics.m151743i(text, "getText(...)");
        return new C22061me<>("call_to_action", "string", text, null, true, true);
    }
}
