package ru.yoomoney.sdk.gui.widgetV2.list.item_link_large;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.TextViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubTitle;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\r\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u001b\u0010 \u001a\u00020\u001c8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u001fR+\u0010(\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010,\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R*\u00102\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R(\u00108\u001a\u0004\u0018\u0001032\b\u0010-\u001a\u0004\u0018\u0001038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010;\u001a\u0004\u0018\u0001032\b\u0010-\u001a\u0004\u0018\u0001038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u00105\"\u0004\b:\u00107R(\u0010>\u001a\u0004\u0018\u0001032\b\u0010-\u001a\u0004\u0018\u0001038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00105\"\u0004\b=\u00107¨\u0006?"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_link_large/ItemLinkLargeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasTitle;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasSubTitle;", "", "enabled", "", "setEnabled", "(Z)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "c", "getSubTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "subTitleView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLinkView", "linkView", "Landroid/widget/FrameLayout;", "f", "getIconContainer", "()Landroid/widget/FrameLayout;", "iconContainer", "<set-?>", "g", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "h", "getSubtitleAppearance", "setSubtitleAppearance", "subtitleAppearance", "value", "i", "I", "getTitleMaxLines", "setTitleMaxLines", "titleMaxLines", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "getSubTitle", "setSubTitle", "subTitle", "getLink", "setLink", "link", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemLinkLargeView extends ConstraintLayout implements HasTitle, HasSubTitle {

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ KProperty[] f191012j = {Reflection.m151771f(new MutablePropertyReference1Impl(ItemLinkLargeView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemLinkLargeView.class, "subtitleAppearance", "getSubtitleAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy titleView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy subTitleView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy linkView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy iconContainer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final TextAppearanceProperty subtitleAppearance;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int titleMaxLines;

    private final TextBodyView getLinkView() {
        Object value = this.linkView.getValue();
        Intrinsics.m151743i(value, "<get-linkView>(...)");
        return (TextBodyView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextCaption1View getSubTitleView() {
        Object value = this.subTitleView.getValue();
        Intrinsics.m151743i(value, "<get-subTitleView>(...)");
        return (TextCaption1View) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getTitleView() {
        Object value = this.titleView.getValue();
        Intrinsics.m151743i(value, "<get-titleView>(...)");
        return (TextBodyView) value;
    }

    @NotNull
    protected final FrameLayout getIconContainer() {
        Object value = this.iconContainer.getValue();
        Intrinsics.m151743i(value, "<get-iconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public final CharSequence getLink() {
        return getLinkView().getText();
    }

    @Nullable
    public CharSequence getSubTitle() {
        return getSubTitleView().getText();
    }

    public int getSubtitleAppearance() {
        return this.subtitleAppearance.getValue(this, f191012j[1]).intValue();
    }

    @Nullable
    public CharSequence getTitle() {
        return getTitleView().getText();
    }

    public int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f191012j[0]).intValue();
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        getLinkView().setMaxWidth(View.MeasureSpec.getSize(widthMeasureSpec) / 3);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        getLinkView().setEnabled(enabled);
        float f3 = enabled ? 1.0f : 0.3f;
        getTitleView().setAlpha(f3);
        getSubTitleView().setAlpha(f3);
    }

    public final void setLink(@Nullable CharSequence charSequence) {
        TextViewExtensions.m166268a(getLinkView(), charSequence);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubTitle
    public void setSubTitle(@Nullable CharSequence charSequence) {
        TextViewExtensions.m166268a(getSubTitleView(), charSequence);
    }

    public void setSubtitleAppearance(int i3) {
        this.subtitleAppearance.m166283b(this, f191012j[1], i3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitle(@Nullable CharSequence charSequence) {
        getTitleView().setText(charSequence);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f191012j[0], i3);
    }

    public final void setTitleMaxLines(int i3) {
        this.titleMaxLines = i3;
        TextBodyView titleView = getTitleView();
        if (i3 <= 0) {
            i3 = Integer.MAX_VALUE;
        }
        titleView.setMaxLines(i3);
    }
}
