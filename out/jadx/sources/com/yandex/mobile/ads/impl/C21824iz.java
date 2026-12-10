package com.yandex.mobile.ads.impl;

import android.R;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ProgressBar;
import com.yandex.div.core.AbstractC18874e;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivCustom;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.iz */
/* JADX INFO: loaded from: classes2.dex */
public final class C21824iz implements DivCustomViewAdapter {
    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final void bindView(@NotNull View view, @NotNull DivCustom div, @NotNull Div2View divView) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(divView, "divView");
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public final View createView(@NotNull DivCustom div, @NotNull Div2View divView) throws JSONException {
        int color;
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(divView, "divView");
        String string = null;
        ProgressBar progressBar = new ProgressBar(divView.getContext(), null, R.attr.progressBarStyleHorizontal);
        JSONObject jSONObject = div.customProps;
        if (jSONObject == null || !jSONObject.has("progress_color")) {
            string = "#000000";
        } else {
            JSONObject jSONObject2 = div.customProps;
            if (jSONObject2 != null) {
                string = jSONObject2.getString("progress_color");
            }
        }
        try {
            color = Color.parseColor(string);
        } catch (Throwable unused) {
            color = -16777216;
        }
        Drawable drawable = progressBar.getContext().getDrawable(C21220R.drawable.monetization_ads_internal_circular_close_progress);
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        }
        progressBar.setProgressDrawable(drawable);
        return progressBar;
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final boolean isCustomTypeSupported(@NotNull String type) {
        Intrinsics.m151744j(type, "type");
        return Intrinsics.m151739e(type, "close_progress_view");
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public /* bridge */ /* synthetic */ DivPreloader.PreloadReference preload(@NotNull DivCustom divCustom, @NotNull DivPreloader.Callback callback) {
        return AbstractC18874e.m120351a(this, divCustom, callback);
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final void release(@NotNull View view, @NotNull DivCustom div) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
    }
}
