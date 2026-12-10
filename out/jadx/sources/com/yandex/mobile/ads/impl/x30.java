package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x30 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final y92 f160731a;

    public /* synthetic */ x30() {
        this(new y92());
    }

    public x30(@NotNull y92 viewableChecker) {
        Intrinsics.m151744j(viewableChecker, "viewableChecker");
        this.f160731a = viewableChecker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final <T extends View & y92.InterfaceC22821a> w30 m142604a(@NotNull T view) {
        int iM142367a;
        Intrinsics.m151744j(view, "view");
        this.f160731a.getClass();
        RectF rectF = null;
        if (y92.m143116a(view)) {
            iM142367a = w92.m142367a(view);
            Rect rect = new Rect();
            if (view.getLocalVisibleRect(rect)) {
                rect.offset(view.getLeft(), view.getTop());
            } else {
                rect = null;
            }
            Context context = view.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            if (rect != null) {
                float fM142365a = w92.m142365a(context, rect.left);
                float fM142365a2 = w92.m142365a(context, rect.top);
                float fM142365a3 = w92.m142365a(context, rect.right);
                float fM142365a4 = w92.m142365a(context, rect.bottom);
                float f3 = fM142365a4 - fM142365a2;
                if (fM142365a3 - fM142365a > 0.0f && f3 > 0.0f) {
                    rectF = new RectF(fM142365a, fM142365a2, fM142365a3, fM142365a4);
                }
            }
        } else {
            iM142367a = 0;
        }
        return new w30(iM142367a, rectF);
    }
}
