package com.yandex.mobile.ads.impl;

import android.webkit.WebView;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class sb2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ff1 f158290a;

    public sb2(@NotNull ff1 processNameProvider) {
        Intrinsics.m151744j(processNameProvider, "processNameProvider");
        this.f158290a = processNameProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m140677a() {
        String strM136169a = this.f158290a.m136169a();
        String strY0 = strM136169a != null ? StringsKt.m158012Y0(strM136169a, StringUtils.PROCESS_POSTFIX_DELIMITER, "") : null;
        if (strY0 == null || strY0.length() <= 0) {
            return;
        }
        try {
            WebView.setDataDirectorySuffix(strY0);
        } catch (Throwable unused) {
        }
    }
}
