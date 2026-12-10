package com.yandex.mobile.ads.impl;

import android.os.Build;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zm0 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final aq1 m143594a(@NotNull tn1 customCertificatesProvider) {
        Intrinsics.m151744j(customCertificatesProvider, "customCertificatesProvider");
        return Build.VERSION.SDK_INT >= 24 ? C22052mc.m138827a(customCertificatesProvider) : new cq1(customCertificatesProvider);
    }
}
