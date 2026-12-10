package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class tz1 implements vi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hf0 f159036a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C22061me<?> f159037b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22313qe f159038c;

    public tz1(@NotNull hf0 imageProvider, @Nullable C22061me<?> c22061me, @NotNull C22313qe assetClickConfigurator) {
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(assetClickConfigurator, "assetClickConfigurator");
        this.f159036a = imageProvider;
        this.f159037b = c22061me;
        this.f159038c = assetClickConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        ImageView imageViewM142624p = uiElements.m142624p();
        TextView textViewM142623o = uiElements.m142623o();
        if (imageViewM142624p != null) {
            C22061me<?> c22061me = this.f159037b;
            Object objM138847d = c22061me != null ? c22061me.m138847d() : null;
            mf0 mf0Var = objM138847d instanceof mf0 ? (mf0) objM138847d : null;
            if (mf0Var != null) {
                imageViewM142624p.setImageBitmap(this.f159036a.mo136987a(mf0Var));
                imageViewM142624p.setVisibility(0);
                if (textViewM142623o != null) {
                    textViewM142623o.setVisibility(0);
                }
            }
            this.f159038c.m140040a(imageViewM142624p, this.f159037b);
        }
    }
}
