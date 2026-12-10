package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class q10 implements InterfaceC22548ua {
    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142622n = uiElements.m142622n();
        if (textViewM142622n != null) {
            textViewM142622n.setVisibility(8);
        }
        ImageView imageViewM142621m = uiElements.m142621m();
        if (imageViewM142621m == null) {
            return;
        }
        imageViewM142621m.setVisibility(8);
    }
}
