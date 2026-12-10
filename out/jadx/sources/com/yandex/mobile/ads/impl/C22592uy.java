package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.app.Dialog;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uy */
/* JADX INFO: loaded from: classes9.dex */
public final class C22592uy {
    /* JADX INFO: renamed from: a */
    public static final void m141798a(@NotNull Dialog dialog) {
        Intrinsics.m151744j(dialog, "<this>");
        Activity ownerActivity = dialog.getOwnerActivity();
        if (ownerActivity == null || !(ownerActivity.isFinishing() || ownerActivity.isDestroyed())) {
            try {
                dialog.dismiss();
            } catch (Exception unused) {
                Object[] args = new Object[0];
                int i3 = dl0.f151601b;
                Intrinsics.m151744j(args, "args");
            }
        }
    }
}
