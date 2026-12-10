package ru.yoomoney.sdk.gui.widgetV2.image;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.color.ColorStateSetKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\t\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorFadeView;", "Lru/yoomoney/sdk/gui/widgetV2/image/IconVectorView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroid/content/res/ColorStateList;", "getBackgroundColor", "()Landroid/content/res/ColorStateList;", "imageColor", "getImageColor", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class IconVectorFadeView extends IconVectorView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public IconVectorFadeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconVectorFadeView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
    }

    public /* synthetic */ IconVectorFadeView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189804v : i3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.IconVectorView, ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    @NotNull
    /* JADX INFO: renamed from: getBackgroundColor */
    protected ColorStateList getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return ColorStateSetKt.m166243c(context);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.image.IconVectorView, ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView
    @NotNull
    protected ColorStateList getImageColor() {
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        return ColorStateSetKt.m166246f(context);
    }
}
