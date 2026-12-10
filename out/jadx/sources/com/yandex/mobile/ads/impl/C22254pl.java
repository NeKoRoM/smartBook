package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pl */
/* JADX INFO: loaded from: classes3.dex */
public final class C22254pl implements vi0 {
    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        View viewM142611c = uiElements.m142611c();
        TextView textViewM142614f = uiElements.m142614f();
        ImageView imageViewM142615g = uiElements.m142615g();
        if (textViewM142614f == null || textViewM142614f.getVisibility() != 8 || imageViewM142615g == null || imageViewM142615g.getVisibility() != 8 || viewM142611c == null) {
            return;
        }
        viewM142611c.setBackground(null);
    }
}
