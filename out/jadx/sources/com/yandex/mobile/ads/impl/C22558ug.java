package com.yandex.mobile.ads.impl;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ug */
/* JADX INFO: loaded from: classes12.dex */
public final class C22558ug {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m141410a(@NotNull RectF viewRect, @NotNull mf0 imageValue) {
        C22693wg c22693wgM142559a;
        ot1 ot1VarM142560b;
        float fWidth;
        int iM139538c;
        Intrinsics.m151744j(viewRect, "viewRect");
        Intrinsics.m151744j(imageValue, "imageValue");
        wt1 wt1VarM138869d = imageValue.m138869d();
        if (wt1VarM138869d == null || (c22693wgM142559a = wt1VarM138869d.m142559a()) == null || (ot1VarM142560b = imageValue.m138869d().m142560b()) == null) {
            return null;
        }
        float fWidth2 = viewRect.width();
        float fHeight = viewRect.height();
        float fM138871f = imageValue.m138871f();
        float fM138866a = imageValue.m138866a();
        float fM139538c = ot1VarM142560b.m139538c();
        float fM139537b = ot1VarM142560b.m139537b();
        if (fWidth2 == 0.0f || fHeight == 0.0f || fM138871f == 0.0f || fM138866a == 0.0f || fM139538c == 0.0f || fM139537b == 0.0f) {
            return null;
        }
        if (viewRect.width() / viewRect.height() > ot1VarM142560b.m139538c() / ot1VarM142560b.m139537b()) {
            fWidth = viewRect.height();
            iM139538c = ot1VarM142560b.m139537b();
        } else {
            fWidth = viewRect.width();
            iM139538c = ot1VarM142560b.m139538c();
        }
        if (fWidth / iM139538c <= 1.0f) {
            if (fWidth2 / fHeight > fM139538c / fM139537b) {
                if (Intrinsics.m151739e(c22693wgM142559a.m142429c(), c22693wgM142559a.m142428b())) {
                    return c22693wgM142559a.m142429c();
                }
                return null;
            }
            if (Intrinsics.m151739e(c22693wgM142559a.m142430d(), c22693wgM142559a.m142427a())) {
                return c22693wgM142559a.m142430d();
            }
            return null;
        }
        if (fWidth2 / fHeight > fM138871f / fM138866a) {
            if (Intrinsics.m151739e(c22693wgM142559a.m142429c(), c22693wgM142559a.m142428b())) {
                return c22693wgM142559a.m142429c();
            }
            return null;
        }
        if (Intrinsics.m151739e(c22693wgM142559a.m142430d(), c22693wgM142559a.m142427a())) {
            return c22693wgM142559a.m142430d();
        }
        return null;
    }
}
