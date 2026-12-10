package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class wk0 {
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static vk0 m142459a(@NotNull a51 nativeValidator, @NotNull List showNotices) {
        int iIntValue;
        Integer num;
        Intrinsics.m151744j(nativeValidator, "nativeValidator");
        Intrinsics.m151744j(showNotices, "showNotices");
        if (showNotices.isEmpty()) {
            iIntValue = 50;
        } else {
            Iterator it = showNotices.iterator();
            if (it.hasNext()) {
                Integer numValueOf = Integer.valueOf(((kr1) it.next()).m138309d());
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((kr1) it.next()).m138309d());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 50;
            }
        }
        return new vk0(nativeValidator, iIntValue);
    }
}
