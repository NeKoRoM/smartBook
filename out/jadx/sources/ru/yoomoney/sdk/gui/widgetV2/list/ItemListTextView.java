package ru.yoomoney.sdk.gui.widgetV2.list;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R(\u0010-\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/ItemListTextView;", "Landroid/widget/LinearLayout;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasTitle;", "", "enabled", "", "setEnabled", "(Z)V", "", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "iconView", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "f", "I", "enableColor", "g", "disableColor", "Landroid/graphics/drawable/Drawable;", "h", "Lkotlin/Lazy;", "getEnableIcon", "()Landroid/graphics/drawable/Drawable;", "enableIcon", "i", "getDisableIcon", "disableIcon", "", "value", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ItemListTextView extends LinearLayout implements HasTitle {

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ KProperty[] f190762j = {Reflection.m151771f(new MutablePropertyReference1Impl(ItemListTextView.class, "titleAppearance", "getTitleAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ImageView iconView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextBodyView titleView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int enableColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int disableColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy enableIcon;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy disableIcon;

    private final Drawable getDisableIcon() {
        return (Drawable) this.disableIcon.getValue();
    }

    private final Drawable getEnableIcon() {
        return (Drawable) this.enableIcon.getValue();
    }

    @Nullable
    public CharSequence getTitle() {
        return this.titleView.getText();
    }

    public int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190762j[0]).intValue();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.titleView.setTextColor(enabled ? this.enableColor : this.disableColor);
        this.iconView.setImageDrawable(enabled ? getEnableIcon() : getDisableIcon());
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitle(@Nullable CharSequence charSequence) {
        this.titleView.setText(charSequence);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190762j[0], i3);
    }
}
