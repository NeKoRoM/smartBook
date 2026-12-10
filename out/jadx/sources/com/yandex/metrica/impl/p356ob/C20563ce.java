package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ce */
/* JADX INFO: loaded from: classes4.dex */
public final class C20563ce {
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m131886a(@NotNull Context context, @NotNull String str) {
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Throwable unused) {
        }
    }
}
