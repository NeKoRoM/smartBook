package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class z40 implements vi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hf0 f161794a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C22061me<?> f161795b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22313qe f161796c;

    public z40(@NotNull hf0 imageProvider, @Nullable C22061me<?> c22061me, @NotNull C22313qe clickConfigurator) {
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(clickConfigurator, "clickConfigurator");
        this.f161794a = imageProvider;
        this.f161795b = c22061me;
        this.f161796c = clickConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        ImageView imageViewM142615g = uiElements.m142615g();
        if (imageViewM142615g != null) {
            C22061me<?> c22061me = this.f161795b;
            Unit unit = null;
            Object objM138847d = c22061me != null ? c22061me.m138847d() : null;
            mf0 mf0Var = objM138847d instanceof mf0 ? (mf0) objM138847d : null;
            if (mf0Var != null) {
                imageViewM142615g.setImageBitmap(this.f161794a.mo136987a(mf0Var));
                imageViewM142615g.setVisibility(0);
                unit = Unit.f175455a;
            }
            if (unit == null) {
                imageViewM142615g.setVisibility(8);
            }
            this.f161796c.m140040a(imageViewM142615g, this.f161795b);
        }
    }
}
