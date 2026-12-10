package ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.TextViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.progress.HorizontalProgressBar;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\r\n\u0002\b\u000e\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u0015R+\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R+\u0010&\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R+\u0010*\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R*\u00100\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010!R(\u00106\u001a\u0004\u0018\u0001012\b\u0010+\u001a\u0004\u0018\u0001018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u00109\u001a\u0004\u0018\u0001012\b\u0010+\u001a\u0004\u0018\u0001018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00103\"\u0004\b8\u00105R(\u0010+\u001a\u0004\u0018\u0001012\b\u0010+\u001a\u0004\u0018\u0001018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u00103\"\u0004\b;\u00105R$\u0010>\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!¨\u0006?"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_detail_large/ItemDetailProgressView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "enabled", "", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widget/progress/HorizontalProgressBar;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "getProgressView", "()Lru/yoomoney/sdk/gui/widget/progress/HorizontalProgressBar;", "progressView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "c", "getSubTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "subTitleView", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "f", "getValueView", "valueView", "", "<set-?>", "g", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "h", "getSubtitleAppearance", "setSubtitleAppearance", "subtitleAppearance", "i", "getValueAppearance", "setValueAppearance", "valueAppearance", "value", "j", "I", "getTitleMaxLines", "setTitleMaxLines", "titleMaxLines", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "getSubTitle", "setSubTitle", "subTitle", "getValue", "setValue", "getProgress", "setProgress", NotificationCompat.CATEGORY_PROGRESS, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ItemDetailProgressView extends ConstraintLayout {

    /* JADX INFO: renamed from: k */
    static final /* synthetic */ KProperty[] f190908k = {Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailProgressView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailProgressView.class, "subtitleAppearance", "getSubtitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemDetailProgressView.class, "valueAppearance", "getValueAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy progressView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy subTitleView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy titleView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy valueView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final TextAppearanceProperty subtitleAppearance;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final TextAppearanceProperty valueAppearance;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int titleMaxLines;

    private final HorizontalProgressBar getProgressView() {
        Object value = this.progressView.getValue();
        Intrinsics.m151743i(value, "<get-progressView>(...)");
        return (HorizontalProgressBar) value;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getValueView() {
        Object value = this.valueView.getValue();
        Intrinsics.m151743i(value, "<get-valueView>(...)");
        return (TextBodyView) value;
    }

    public final int getProgress() {
        return getProgressView().getProgress();
    }

    @Nullable
    public final CharSequence getSubTitle() {
        return getSubTitleView().getText();
    }

    public final int getSubtitleAppearance() {
        return this.subtitleAppearance.getValue(this, f190908k[1]).intValue();
    }

    @Nullable
    public final CharSequence getTitle() {
        return getTitleView().getText();
    }

    public final int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190908k[0]).intValue();
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    @Nullable
    public final CharSequence getValue() {
        return getValueView().getText();
    }

    public final int getValueAppearance() {
        return this.valueAppearance.getValue(this, f190908k[2]).intValue();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        float f3 = enabled ? 1.0f : 0.3f;
        getTitleView().setAlpha(f3);
        getSubTitleView().setAlpha(f3);
        getValueView().setAlpha(f3);
        getProgressView().setAlpha(f3);
    }

    public final void setProgress(int i3) {
        getProgressView().setProgress(i3);
    }

    public final void setSubTitle(@Nullable CharSequence charSequence) {
        TextViewExtensions.m166268a(getSubTitleView(), charSequence);
    }

    public final void setSubtitleAppearance(int i3) {
        this.subtitleAppearance.m166283b(this, f190908k[1], i3);
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        getTitleView().setText(charSequence);
    }

    public final void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190908k[0], i3);
    }

    public final void setTitleMaxLines(int i3) {
        getTitleView().setMaxLines(i3 > 0 ? i3 : Integer.MAX_VALUE);
        this.titleMaxLines = i3;
    }

    public final void setValue(@Nullable CharSequence charSequence) {
        TextViewExtensions.m166268a(getValueView(), charSequence);
    }

    public final void setValueAppearance(int i3) {
        this.valueAppearance.m166283b(this, f190908k[2], i3);
    }
}
