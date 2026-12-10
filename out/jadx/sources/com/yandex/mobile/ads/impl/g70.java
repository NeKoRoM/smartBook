package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g70 extends w82<ImageView, e70> {

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hf0 f152703c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g70(@NotNull ImageView view, @NotNull hf0 imageProvider) {
        super(view);
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        this.f152703c = imageProvider;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, e70 e70Var) {
        ImageView view2 = (ImageView) view;
        e70 feedbackValue = e70Var;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(feedbackValue, "feedbackValue");
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, e70 e70Var) {
        ImageView view2 = (ImageView) view;
        e70 feedbackValue = e70Var;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(feedbackValue, "feedbackValue");
        mf0 mf0VarM135713a = feedbackValue.m135713a();
        if (mf0VarM135713a == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            view2.setForeground(null);
        }
        view2.setBackground(null);
        Bitmap bitmapMo136987a = this.f152703c.mo136987a(mf0VarM135713a);
        if (bitmapMo136987a == null) {
            view2.setImageDrawable(ContextCompat.getDrawable(view2.getContext(), C21220R.drawable.monetization_ads_internal_default_adtune_feedback_icon));
        } else {
            view2.setImageBitmap(bitmapMo136987a);
        }
    }
}
