package com.yandex.mobile.ads.impl;

import android.graphics.RectF;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yi */
/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class C22842yi {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final pt1 f161442a = new pt1();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ot1 m143255a(@NotNull RectF viewSize, @NotNull mf0 imageValue) {
        List<ot1> listM142561c;
        Intrinsics.m151744j(viewSize, "viewRect");
        Intrinsics.m151744j(imageValue, "imageValue");
        RectF imageSize = new RectF(0.0f, 0.0f, imageValue.m138871f(), imageValue.m138866a());
        wt1 wt1VarM138869d = imageValue.m138869d();
        Object first = 0;
        if (wt1VarM138869d == null || (listM142561c = wt1VarM138869d.m142561c()) == null) {
            return null;
        }
        Iterator<T> it = listM142561c.iterator();
        if (it.hasNext()) {
            first = it.next();
            while (it.hasNext()) {
                ot1 second = (ot1) it.next();
                first = (ot1) first;
                this.f161442a.getClass();
                Intrinsics.m151744j(first, "first");
                Intrinsics.m151744j(second, "second");
                Intrinsics.m151744j(imageSize, "imageSize");
                Intrinsics.m151744j(viewSize, "viewSize");
                float fM140870a = st1.m140870a(first, viewSize, imageSize);
                float fM140870a2 = st1.m140870a(second, viewSize, imageSize);
                if (fM140870a != Float.MAX_VALUE) {
                    if (fM140870a == fM140870a2) {
                        if (first.m139536a() > second.m139536a()) {
                        }
                    } else if (fM140870a > fM140870a2) {
                    }
                }
                first = second;
            }
        }
        return (ot1) first;
    }
}
