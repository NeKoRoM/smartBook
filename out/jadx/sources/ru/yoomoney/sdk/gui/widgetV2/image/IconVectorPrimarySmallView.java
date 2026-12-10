package ru.yoomoney.sdk.gui.widgetV2.image;

import android.content.Context;
import android.content.res.ColorStateList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.utils.color.ColorStateSetKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorPrimarySmallView;", "Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorSmallView;", "Landroid/content/res/ColorStateList;", "getImageTintColor", "()Landroid/content/res/ColorStateList;", "imageTintColor", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class IconVectorPrimarySmallView extends IconVectorSmallView {
    @Override // ru.yoomoney.sdk.gui.widgetV2.image.IconVectorSmallView
    @NotNull
    protected ColorStateList getImageTintColor() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return ColorStateSetKt.m166251k(context);
    }
}
