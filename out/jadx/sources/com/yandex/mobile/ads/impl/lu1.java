package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class lu1 implements InterfaceC22548ua {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final mu1 f155236a;

    public lu1(@NotNull mu1 socialAdInfo) {
        Intrinsics.m151744j(socialAdInfo, "socialAdInfo");
        this.f155236a = socialAdInfo;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142622n = uiElements.m142622n();
        if (textViewM142622n != null) {
            textViewM142622n.setText(C21220R.string.monetization_ads_internal_instream_sponsored_social);
            textViewM142622n.setVisibility(0);
            textViewM142622n.setOnClickListener(new ku1(this.f155236a, new n12(new m12())));
        }
        ImageView imageViewM142621m = uiElements.m142621m();
        if (imageViewM142621m != null) {
            imageViewM142621m.setImageDrawable(ContextCompat.getDrawable(imageViewM142621m.getContext(), C21220R.drawable.monetization_ads_instream_internal_advertiser_social));
            imageViewM142621m.setVisibility(0);
            imageViewM142621m.setOnClickListener(new ku1(this.f155236a, new n12(new m12())));
        }
    }
}
