package com.yandex.mobile.ads.impl;

import android.widget.TextView;
import com.monetization.ads.fullscreen.template.view.ExtendedTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class ib2 implements vi0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C22061me<?> f153711a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22313qe f153712b;

    public ib2(@Nullable C22061me<?> c22061me, @NotNull C22313qe assetClickConfigurator) {
        Intrinsics.m151744j(assetClickConfigurator, "assetClickConfigurator");
        this.f153711a = c22061me;
        this.f153712b = assetClickConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142625q = uiElements.m142625q();
        C22061me<?> c22061me = this.f153711a;
        Object objM138847d = c22061me != null ? c22061me.m138847d() : null;
        if (!(textViewM142625q instanceof ExtendedTextView) || !(objM138847d instanceof String)) {
            if (textViewM142625q == null) {
                return;
            }
            textViewM142625q.setVisibility(8);
            return;
        }
        m70 m70Var = new m70(uiElements.m142609a());
        ExtendedTextView extendedTextView = (ExtendedTextView) textViewM142625q;
        extendedTextView.setText((CharSequence) objM138847d);
        extendedTextView.setVisibility(0);
        extendedTextView.setAutoSizeTextType(1);
        extendedTextView.setMeasureSpecProvider(m70Var);
        this.f153712b.m140040a(textViewM142625q, this.f153711a);
    }
}
