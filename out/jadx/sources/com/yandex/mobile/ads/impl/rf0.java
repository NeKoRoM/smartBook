package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class rf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final of0 f157699a = new of0();

    /* JADX INFO: renamed from: a */
    public final void m140299a(@NotNull List<? extends C22061me<?>> assets, @NotNull Map<String, Bitmap> images) {
        List<mf0> listM138961a;
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(images, "images");
        for (C22061me<?> c22061me : assets) {
            Object objM138847d = c22061me.m138847d();
            if (Intrinsics.m151739e(c22061me.m138846c(), C14170v8.h.f104142I0) && (objM138847d instanceof ms0) && (listM138961a = ((ms0) objM138847d).m138961a()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM138961a) {
                    this.f157699a.getClass();
                    if (of0.m139428a((mf0) obj, images)) {
                        arrayList.add(obj);
                    }
                }
                listM138961a.retainAll(arrayList);
            }
        }
    }
}
