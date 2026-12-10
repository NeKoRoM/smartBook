package ru.yoomoney.sdk.gui.widgetV2.list.item_icon;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.TextViewExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImageWithBadge;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasRightImageWithBadge;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubTitle;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\r\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001b\u0010\u001b\u001a\u00020\u00168DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00168DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR.\u0010'\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010+\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R.\u00103\u001a\u0004\u0018\u00010,2\b\u0010 \u001a\u0004\u0018\u00010,8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u00107\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010\"\u001a\u0004\b5\u0010$\"\u0004\b6\u0010&R.\u0010;\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010\"\u001a\u0004\b9\u0010$\"\u0004\b:\u0010&R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0018\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u0018\u001a\u0004\bC\u0010DR+\u0010N\u001a\u00020F2\u0006\u0010G\u001a\u00020F8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR+\u0010R\u001a\u00020F2\u0006\u0010G\u001a\u00020F8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR*\u0010W\u001a\u00020F2\u0006\u0010 \u001a\u00020F8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010K\"\u0004\bV\u0010MR(\u0010Z\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bX\u0010$\"\u0004\bY\u0010&R(\u0010]\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010$\"\u0004\b\\\u0010&R(\u0010c\u001a\u0004\u0018\u00010^2\b\u0010 \u001a\u0004\u0018\u00010^8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010f\u001a\u0004\u0018\u00010^2\b\u0010 \u001a\u0004\u0018\u00010^8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bd\u0010`\"\u0004\be\u0010b¨\u0006g"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/list/item_icon/ItemDoubleImageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasTitle;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasSubTitle;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasLeftImageWithBadge;", "Lru/yoomoney/sdk/gui/widgetV2/list/item_modifier/HasRightImageWithBadge;", "Lkotlin/Function0;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setRightIconClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setLeftIconClickListener", "", "enabled", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "leftImageView", "c", "rightImageView", "Landroid/widget/FrameLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "getLeftIconContainer", "()Landroid/widget/FrameLayout;", "leftIconContainer", "f", "getRightIconContainer", "rightIconContainer", "Landroid/graphics/drawable/Drawable;", "value", "g", "Landroid/graphics/drawable/Drawable;", "getBadge", "()Landroid/graphics/drawable/Drawable;", "setBadge", "(Landroid/graphics/drawable/Drawable;)V", "badge", "h", "getLeftNotifyBadge", "setLeftNotifyBadge", "leftNotifyBadge", "Landroid/content/res/ColorStateList;", "i", "Landroid/content/res/ColorStateList;", "getRightIconTint", "()Landroid/content/res/ColorStateList;", "setRightIconTint", "(Landroid/content/res/ColorStateList;)V", "rightIconTint", "j", "getRightBadge", "setRightBadge", "rightBadge", CampaignEx.JSON_KEY_AD_K, "getRightNotifyBadge", "setRightNotifyBadge", "rightNotifyBadge", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "l", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "titleView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "m", "getSubTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "subTitleView", "", "<set-?>", C13832nb.f102296q, "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getTitleAppearance", "()I", "setTitleAppearance", "(I)V", "titleAppearance", "o", "getSubtitleAppearance", "setSubtitleAppearance", "subtitleAppearance", TtmlNode.TAG_P, "I", "getTitleMaxLines", "setTitleMaxLines", "titleMaxLines", "getLeftImage", "setLeftImage", "leftImage", "getRightImage", "setRightImage", "rightImage", "", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "getSubTitle", "setSubTitle", "subTitle", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ItemDoubleImageView extends ConstraintLayout implements HasTitle, HasSubTitle, HasLeftImageWithBadge, HasRightImageWithBadge {

    /* JADX INFO: renamed from: q */
    static final /* synthetic */ KProperty[] f190930q = {Reflection.m151771f(new MutablePropertyReference1Impl(ItemDoubleImageView.class, "titleAppearance", "getTitleAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ItemDoubleImageView.class, "subtitleAppearance", "getSubtitleAppearance()I", 0))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private AbstractIconImageView leftImageView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private AbstractIconImageView rightImageView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy leftIconContainer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy rightIconContainer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Drawable badge;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Drawable leftNotifyBadge;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private ColorStateList rightIconTint;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Drawable rightBadge;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Drawable rightNotifyBadge;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy titleView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy subTitleView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final TextAppearanceProperty titleAppearance;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final TextAppearanceProperty subtitleAppearance;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int titleMaxLines;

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
    /* JADX INFO: renamed from: r */
    public static final void m166791r(Function0 listener, View view) {
        Intrinsics.m151744j(listener, "$listener");
        listener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m166792s(Function0 listener, View view) {
        Intrinsics.m151744j(listener, "$listener");
        listener.invoke();
    }

    @Nullable
    public Drawable getBadge() {
        return this.badge;
    }

    @NotNull
    protected final FrameLayout getLeftIconContainer() {
        Object value = this.leftIconContainer.getValue();
        Intrinsics.m151743i(value, "<get-leftIconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public Drawable getLeftImage() {
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        return abstractIconImageView.getImage();
    }

    @Nullable
    public Drawable getLeftNotifyBadge() {
        return this.leftNotifyBadge;
    }

    @Nullable
    public Drawable getRightBadge() {
        return this.rightBadge;
    }

    @NotNull
    protected final FrameLayout getRightIconContainer() {
        Object value = this.rightIconContainer.getValue();
        Intrinsics.m151743i(value, "<get-rightIconContainer>(...)");
        return (FrameLayout) value;
    }

    @Nullable
    public ColorStateList getRightIconTint() {
        return this.rightIconTint;
    }

    @Nullable
    public Drawable getRightImage() {
        AbstractIconImageView abstractIconImageView = this.rightImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("rightImageView");
            abstractIconImageView = null;
        }
        return abstractIconImageView.getImage();
    }

    @Nullable
    public Drawable getRightNotifyBadge() {
        return this.rightNotifyBadge;
    }

    @Nullable
    public CharSequence getSubTitle() {
        return getSubTitleView().getText();
    }

    public int getSubtitleAppearance() {
        return this.subtitleAppearance.getValue(this, f190930q[1]).intValue();
    }

    @Nullable
    public CharSequence getTitle() {
        return getTitleView().getText();
    }

    public int getTitleAppearance() {
        return this.titleAppearance.getValue(this, f190930q[0]).intValue();
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImage
    public void setBadge(@Nullable Drawable drawable) {
        this.badge = drawable;
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setBadge(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        float f3 = enabled ? 1.0f : 0.3f;
        getTitleView().setAlpha(f3);
        getSubTitleView().setAlpha(f3);
    }

    public final void setLeftIconClickListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.m151744j(listener, "listener");
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_icon.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItemDoubleImageView.m166791r(listener, view);
            }
        });
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImage
    public void setLeftImage(@Nullable Drawable drawable) {
        ViewExtensions.m166278h(getLeftIconContainer(), drawable != null);
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setImage(drawable);
    }

    public void setLeftNotifyBadge(@Nullable Drawable drawable) {
        this.leftNotifyBadge = drawable;
        AbstractIconImageView abstractIconImageView = this.leftImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("leftImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setNotifyBadge(drawable);
    }

    public void setRightBadge(@Nullable Drawable drawable) {
        this.rightBadge = drawable;
        AbstractIconImageView abstractIconImageView = this.rightImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("rightImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setBadge(drawable);
    }

    public final void setRightIconClickListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.m151744j(listener, "listener");
        AbstractIconImageView abstractIconImageView = this.rightImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("rightImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.list.item_icon.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItemDoubleImageView.m166792s(listener, view);
            }
        });
    }

    public void setRightIconTint(@Nullable ColorStateList colorStateList) {
        this.rightIconTint = colorStateList;
        AbstractIconImageView abstractIconImageView = this.rightImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("rightImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setImageTintColor(getRightIconTint());
    }

    public void setRightImage(@Nullable Drawable drawable) {
        ViewExtensions.m166278h(getRightIconContainer(), drawable != null);
        AbstractIconImageView abstractIconImageView = this.rightImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("rightImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setImage(drawable);
    }

    public void setRightNotifyBadge(@Nullable Drawable drawable) {
        this.rightNotifyBadge = drawable;
        AbstractIconImageView abstractIconImageView = this.rightImageView;
        if (abstractIconImageView == null) {
            Intrinsics.m151734B("rightImageView");
            abstractIconImageView = null;
        }
        abstractIconImageView.setNotifyBadge(drawable);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubTitle
    public void setSubTitle(@Nullable CharSequence charSequence) {
        TextViewExtensions.m166268a(getSubTitleView(), charSequence);
    }

    public void setSubtitleAppearance(int i3) {
        this.subtitleAppearance.m166283b(this, f190930q[1], i3);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitle(@Nullable CharSequence charSequence) {
        getTitleView().setText(charSequence);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle
    public void setTitleAppearance(int i3) {
        this.titleAppearance.m166283b(this, f190930q[0], i3);
    }

    public final void setTitleMaxLines(int i3) {
        getTitleView().setMaxLines(i3 > 0 ? i3 : Integer.MAX_VALUE);
        this.titleMaxLines = i3;
    }
}
