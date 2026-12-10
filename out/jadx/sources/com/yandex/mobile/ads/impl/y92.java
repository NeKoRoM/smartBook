package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class y92 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y92$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC22821a {
        /* JADX INFO: renamed from: b */
        boolean mo133885b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static boolean m143116a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        return ((InterfaceC22821a) view).mo133885b() && view.hasWindowFocus() && !w92.m142375d(view);
    }
}
