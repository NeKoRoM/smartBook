package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k9 */
/* JADX INFO: loaded from: classes9.dex */
public final class C21915k9 {
    @JvmStatic
    @ChecksSdkIntAtLeast
    /* JADX INFO: renamed from: a */
    public static final boolean m138103a(int i3) {
        return Build.VERSION.SDK_INT >= i3;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m138104a(@Nullable Context context) {
        return (context == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
    }
}
