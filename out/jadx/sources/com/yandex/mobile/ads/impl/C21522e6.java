package com.yandex.mobile.ads.impl;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e6 */
/* JADX INFO: loaded from: classes12.dex */
public final class C21522e6 implements InterfaceC22414rz {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qs1 f151842a;

    public C21522e6(@NotNull qs1 skipAdController) {
        Intrinsics.m151744j(skipAdController, "skipAdController");
        this.f151842a = skipAdController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22414rz
    /* JADX INFO: renamed from: a */
    public final boolean mo135700a(@NotNull Uri uri) {
        Intrinsics.m151744j(uri, "uri");
        if (!Intrinsics.m151739e(uri.getHost(), "showNextAd")) {
            return false;
        }
        this.f151842a.mo134721a();
        return true;
    }
}
