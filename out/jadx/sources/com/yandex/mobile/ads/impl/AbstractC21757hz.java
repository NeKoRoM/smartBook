package com.yandex.mobile.ads.impl;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import com.yandex.div.core.AbstractC18874e;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivCustom;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hz */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class AbstractC21757hz implements DivCustomViewAdapter {
    @ColorInt
    /* JADX INFO: renamed from: a */
    private static Integer m137128a(DivCustom divCustom, String str) {
        Object objM150685b;
        JSONObject jSONObject = divCustom.customProps;
        String strOptString = jSONObject != null ? jSONObject.optString(str) : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Integer.valueOf(Color.parseColor(strOptString)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return (Integer) (Result.m150690g(objM150685b) ? null : objM150685b);
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final void bindView(@NotNull View view, @NotNull DivCustom div, @NotNull Div2View divView) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(divView, "divView");
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public final View createView(@NotNull DivCustom div, @NotNull Div2View divView) {
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(divView, "divView");
        ProgressBar progressBar = new ProgressBar(divView.getContext(), null, R.attr.progressBarStyleHorizontal);
        Integer numM137128a = m137128a(div, "progress_color");
        if (numM137128a != null) {
            progressBar.setProgressTintList(ColorStateList.valueOf(numM137128a.intValue()));
        }
        Integer numM137128a2 = m137128a(div, "background_color");
        if (numM137128a2 != null) {
            progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(numM137128a2.intValue()));
        }
        return progressBar;
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public abstract /* synthetic */ boolean isCustomTypeSupported(@NotNull String str);

    @Override // com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public /* bridge */ /* synthetic */ DivPreloader.PreloadReference preload(@NotNull DivCustom divCustom, @NotNull DivPreloader.Callback callback) {
        return AbstractC18874e.m120351a(this, divCustom, callback);
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final void release(@NotNull View view, @NotNull DivCustom divCustom) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divCustom, "divCustom");
    }
}
