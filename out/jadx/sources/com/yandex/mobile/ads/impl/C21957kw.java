package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kw */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C21957kw implements InterfaceC22548ua {
    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142622n = uiElements.m142622n();
        if (textViewM142622n != null) {
            textViewM142622n.setText(C21220R.string.monetization_ads_internal_instream_sponsored_default);
            textViewM142622n.setVisibility(0);
        }
        ImageView imageViewM142621m = uiElements.m142621m();
        if (imageViewM142621m != null) {
            imageViewM142621m.setImageDrawable(ContextCompat.getDrawable(imageViewM142621m.getContext(), C21220R.drawable.monetization_ads_instream_internal_advertiser));
            imageViewM142621m.setVisibility(0);
        }
    }
}
