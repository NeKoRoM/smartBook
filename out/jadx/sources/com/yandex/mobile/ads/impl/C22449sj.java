package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sj */
/* JADX INFO: loaded from: classes7.dex */
public final class C22449sj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nr0 f158376a;

    public C22449sj(@NotNull nr0 referenceMediaFileInfo) {
        Intrinsics.m151744j(referenceMediaFileInfo, "referenceMediaFileInfo");
        this.f158376a = referenceMediaFileInfo;
    }

    /* JADX INFO: renamed from: a */
    public final int m140752a(@NotNull mr0 mediaFile) {
        Intrinsics.m151744j(mediaFile, "mediaFile");
        int iM138943b = mediaFile.m138943b();
        if (iM138943b != 0) {
            return iM138943b;
        }
        return (int) (((mediaFile.m138945d() * mediaFile.m138949h()) / (this.f158376a.m139217b() * this.f158376a.m139218c())) * this.f158376a.m139216a());
    }
}
