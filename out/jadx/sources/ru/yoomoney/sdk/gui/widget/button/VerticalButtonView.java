package ru.yoomoney.sdk.gui.widget.button;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.utils.properties.TextValueProperty;
import ru.yoomoney.sdk.gui.widgetV2.image.HasImage;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR.\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R/\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010(\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/button/VerticalButtonView;", "Landroid/widget/LinearLayout;", "", "enabled", "", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/HasImage;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/widgetV2/image/HasImage;", "iconView", "Landroid/graphics/drawable/Drawable;", "value", "c", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "Landroidx/appcompat/widget/AppCompatTextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/appcompat/widget/AppCompatTextView;", "textView", "", "<set-?>", "f", "Lru/yoomoney/sdk/gui/utils/properties/TextValueProperty;", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "text", "", "g", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTextAppearance", "()I", "setTextAppearance", "(I)V", "textAppearance", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class VerticalButtonView extends LinearLayout {

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ KProperty[] f190429h = {Reflection.m151771f(new MutablePropertyReference1Impl(VerticalButtonView.class, "text", "getText()Ljava/lang/CharSequence;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(VerticalButtonView.class, "textAppearance", "getTextAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HasImage iconView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Drawable icon;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AppCompatTextView textView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextValueProperty text;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final TextAppearanceProperty textAppearance;

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    @Nullable
    public final CharSequence getText() {
        return this.text.getValue(this, f190429h[0]);
    }

    public final int getTextAppearance() {
        return this.textAppearance.getValue(this, f190429h[1]).intValue();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        Object obj = this.iconView;
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type android.view.View");
        ((View) obj).setEnabled(enabled);
        this.textView.setEnabled(enabled);
    }

    public final void setIcon(@Nullable Drawable drawable) {
        Unit unit;
        this.icon = drawable;
        HasImage hasImage = this.iconView;
        if (drawable != null) {
            hasImage.setImage(drawable);
            ViewExtensions.m166279i(this);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(this);
        }
    }

    public final void setText(@Nullable CharSequence charSequence) {
        this.text.setValue(this, f190429h[0], charSequence);
    }

    public final void setTextAppearance(int i3) {
        this.textAppearance.m166283b(this, f190429h[1], i3);
    }
}
