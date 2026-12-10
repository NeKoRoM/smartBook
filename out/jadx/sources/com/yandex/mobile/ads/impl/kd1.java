package com.yandex.mobile.ads.impl;

import android.os.Build;
import android.widget.PopupMenu;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class kd1 {
    /* JADX INFO: renamed from: a */
    public static void m138172a(@NotNull PopupMenu obj) {
        Object obj2;
        Intrinsics.m151744j(obj, "popupMenu");
        if (Build.VERSION.SDK_INT >= 29) {
            obj.setForceShowIcon(true);
            return;
        }
        Intrinsics.m151744j(obj, "obj");
        Intrinsics.m151744j("mPopup", "fieldName");
        try {
            Field declaredField = obj.getClass().getDeclaredField("mPopup");
            declaredField.setAccessible(true);
            obj2 = declaredField.get(obj);
            try {
                declaredField.setAccessible(false);
            } catch (Throwable unused) {
                Object[] args = {"mPopup"};
                int i3 = dl0.f151601b;
                Intrinsics.m151744j(args, "args");
            }
        } catch (Throwable unused2) {
            obj2 = null;
        }
        if (obj2 == null) {
            return;
        }
        try {
            obj2.getClass().getMethod("setForceShowIcon", Boolean.TYPE).invoke(obj2, Boolean.TRUE);
        } catch (Exception unused3) {
            int i4 = dl0.f151601b;
            Intrinsics.m151744j(new Object[0], "args");
        }
    }
}
