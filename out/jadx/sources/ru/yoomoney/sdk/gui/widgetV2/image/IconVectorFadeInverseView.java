package ru.yoomoney.sdk.gui.widgetV2.image;

import android.content.Context;
import android.content.res.ColorStateList;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.utils.color.ColorStateSetKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorFadeInverseView;", "Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorView;", "Landroid/content/res/ColorStateList;", "getImageColor", "()Landroid/content/res/ColorStateList;", "imageColor", "getBackgroundColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class IconVectorFadeInverseView extends IconVectorView {
    @Override // ru.yoomoney.sdk.gui.widgetV2.image.IconVectorView, ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    @NotNull
    /* JADX INFO: renamed from: getBackgroundColor */
    protected ColorStateList getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return ColorStateSetKt.m166244d(context);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.IconVectorView, ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    @NotNull
    protected ColorStateList getImageColor() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return ColorStateSetKt.m166245e(context);
    }
}
