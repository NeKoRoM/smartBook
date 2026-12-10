package com.yandex.mobile.ads.impl;

import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class u00 implements vi0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C22061me<?> f159052a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22313qe f159053b;

    public u00(@Nullable C22061me<?> c22061me, @NotNull C22313qe clickConfigurator) {
        Intrinsics.m151744j(clickConfigurator, "clickConfigurator");
        this.f159052a = c22061me;
        this.f159053b = clickConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142614f = uiElements.m142614f();
        C22061me<?> c22061me = this.f159052a;
        Object objM138847d = c22061me != null ? c22061me.m138847d() : null;
        if (textViewM142614f != null) {
            if (!(objM138847d instanceof String)) {
                textViewM142614f.setVisibility(8);
                return;
            }
            textViewM142614f.setText((CharSequence) objM138847d);
            textViewM142614f.setVisibility(0);
            this.f159053b.m140040a(textViewM142614f, this.f159052a);
        }
    }
}
