package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class s21 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static Float m140605a(@Nullable String str) {
        if (str != null) {
            try {
                return Float.valueOf(Float.parseFloat(str));
            } catch (NumberFormatException unused) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
                Intrinsics.m151743i(String.format("Could not parse rating value. Rating value is %s", Arrays.copyOf(new Object[]{str}, 1)), "format(...)");
                Object[] args = new Object[0];
                int i3 = dl0.f151601b;
                Intrinsics.m151744j(args, "args");
            }
        }
        return null;
    }
}
