package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xy */
/* JADX INFO: loaded from: classes9.dex */
public final class C22792xy {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static File m142886a(@NotNull Context context, @NotNull String cacheDirName) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(cacheDirName, "cacheDirName");
        return new File(context.getCacheDir().getPath() + File.separator + cacheDirName);
    }
}
