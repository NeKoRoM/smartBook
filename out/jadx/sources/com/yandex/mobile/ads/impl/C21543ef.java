package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ef */
/* JADX INFO: loaded from: classes14.dex */
public final class C21543ef {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final of0 f151929a;

    public /* synthetic */ C21543ef() {
        this(new of0());
    }

    public C21543ef(@NotNull of0 imageValueValidator) {
        Intrinsics.m151744j(imageValueValidator, "imageValueValidator");
        this.f151929a = imageValueValidator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m135784a(@NotNull List assets, @NotNull Map images) {
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(images, "images");
        ArrayList arrayList = new ArrayList();
        Iterator it = assets.iterator();
        while (it.hasNext()) {
            C22061me c22061me = (C22061me) it.next();
            Object objM138847d = c22061me.m138847d();
            String strM138846c = c22061me.m138846c();
            if (Intrinsics.m151739e("image", strM138846c) && (objM138847d instanceof mf0)) {
                this.f151929a.getClass();
                if (of0.m139428a((mf0) objM138847d, images)) {
                    arrayList.add(c22061me);
                }
            } else {
                if (Intrinsics.m151739e(C14170v8.h.f104142I0, strM138846c) && (objM138847d instanceof ms0)) {
                    ms0 ms0Var = (ms0) objM138847d;
                    if (ms0Var.m138961a() != null) {
                        Intrinsics.m151742h(objM138847d, "null cannot be cast to non-null type com.monetization.ads.network.model.MediaValue");
                        List<mf0> listM138961a = ms0Var.m138961a();
                        mf0 mf0Var = listM138961a != null ? (mf0) CollectionsKt.m151152w0(listM138961a) : null;
                        u32 u32VarM138963c = ms0Var.m138963c();
                        fq0 fq0VarM138962b = ms0Var.m138962b();
                        if (u32VarM138963c == null && fq0VarM138962b == null) {
                            if (mf0Var != null) {
                                this.f151929a.getClass();
                                if (of0.m139428a(mf0Var, images)) {
                                }
                            }
                        }
                        arrayList.add(c22061me);
                    }
                }
                arrayList.add(c22061me);
            }
        }
        return arrayList;
    }
}
