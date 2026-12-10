package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ol */
/* JADX INFO: loaded from: classes9.dex */
public final class C22195ol implements vi0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C22061me<?> f156363a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22196om f156364b;

    public C22195ol(@Nullable C22061me<?> c22061me, @NotNull C22196om clickControlConfigurator) {
        Intrinsics.m151744j(clickControlConfigurator, "clickControlConfigurator");
        this.f156363a = c22061me;
        this.f156364b = clickControlConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142613e = uiElements.m142613e();
        ImageView imageViewM142612d = uiElements.m142612d();
        if (textViewM142613e != null) {
            C22061me<?> c22061me = this.f156363a;
            Object objM138847d = c22061me != null ? c22061me.m138847d() : null;
            if (objM138847d instanceof String) {
                textViewM142613e.setVisibility(0);
                textViewM142613e.setText((CharSequence) objM138847d);
            } else {
                textViewM142613e.setVisibility(8);
            }
            this.f156364b.m139493a(textViewM142613e);
        }
        if (imageViewM142612d != null) {
            this.f156364b.m139493a(imageViewM142612d);
        }
    }
}
