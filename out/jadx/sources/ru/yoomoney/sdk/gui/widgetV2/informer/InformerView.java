package ru.yoomoney.sdk.gui.widgetV2.informer;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.utils.properties.TextAppearanceProperty;
import ru.yoomoney.sdk.gui.widget.BaseCardView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR.\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR+\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010.\u001a\u0004\u0018\u00010'2\b\u0010\u0016\u001a\u0004\u0018\u00010'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u00106\u001a\u0004\u0018\u00010/2\b\u0010\u0016\u001a\u0004\u0018\u00010/8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R.\u0010:\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0018\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010\u001cR+\u0010>\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010!\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R.\u0010F\u001a\u0004\u0018\u00010?2\b\u0010\u0016\u001a\u0004\u0018\u00010?8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006G"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/informer/InformerView;", "Lru/yoomoney/sdk/gui/widget/BaseCardView;", "", "enabled", "", "setEnabled", "(Z)V", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", C13832nb.f102296q, "Lkotlin/Lazy;", "getMessageView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "messageView", "Landroidx/appcompat/widget/AppCompatImageView;", "o", "getLeftIconView", "()Landroidx/appcompat/widget/AppCompatImageView;", "leftIconView", TtmlNode.TAG_P, "getActionView", "actionView", "", "value", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/CharSequence;", "getMessage", "()Ljava/lang/CharSequence;", "setMessage", "(Ljava/lang/CharSequence;)V", PglCryptUtils.KEY_MESSAGE, "", "<set-?>", "r", "Lru/yoomoney/sdk/gui/utils/properties/TextAppearanceProperty;", "getMessageAppearance", "()I", "setMessageAppearance", "(I)V", "messageAppearance", "Landroid/graphics/drawable/Drawable;", "s", "Landroid/graphics/drawable/Drawable;", "getLeftIcon", "()Landroid/graphics/drawable/Drawable;", "setLeftIcon", "(Landroid/graphics/drawable/Drawable;)V", "leftIcon", "Landroid/content/res/ColorStateList;", "t", "Landroid/content/res/ColorStateList;", "getLeftIconTint", "()Landroid/content/res/ColorStateList;", "setLeftIconTint", "(Landroid/content/res/ColorStateList;)V", "leftIconTint", "u", "getAction", "setAction", "action", "v", "getActionAppearance", "setActionAppearance", "actionAppearance", "Landroid/view/View$OnClickListener;", "w", "Landroid/view/View$OnClickListener;", "getActionClickListener", "()Landroid/view/View$OnClickListener;", "setActionClickListener", "(Landroid/view/View$OnClickListener;)V", "actionClickListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class InformerView extends BaseCardView {

    /* JADX INFO: renamed from: x */
    static final /* synthetic */ KProperty[] f190730x = {Reflection.m151771f(new MutablePropertyReference1Impl(InformerView.class, "messageAppearance", "getMessageAppearance()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(InformerView.class, "actionAppearance", "getActionAppearance()I", 0))};

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy messageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy leftIconView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy actionView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private CharSequence message;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final TextAppearanceProperty messageAppearance;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Drawable leftIcon;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private ColorStateList leftIconTint;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private CharSequence action;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final TextAppearanceProperty actionAppearance;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private View.OnClickListener actionClickListener;

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getActionView() {
        Object value = this.actionView.getValue();
        Intrinsics.m151743i(value, "<get-actionView>(...)");
        return (TextBodyView) value;
    }

    private final AppCompatImageView getLeftIconView() {
        Object value = this.leftIconView.getValue();
        Intrinsics.m151743i(value, "<get-leftIconView>(...)");
        return (AppCompatImageView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextBodyView getMessageView() {
        Object value = this.messageView.getValue();
        Intrinsics.m151743i(value, "<get-messageView>(...)");
        return (TextBodyView) value;
    }

    @Nullable
    public final CharSequence getAction() {
        return this.action;
    }

    public final int getActionAppearance() {
        return this.actionAppearance.getValue(this, f190730x[1]).intValue();
    }

    @Nullable
    public final View.OnClickListener getActionClickListener() {
        return this.actionClickListener;
    }

    @Nullable
    public final Drawable getLeftIcon() {
        return this.leftIcon;
    }

    @Nullable
    public final ColorStateList getLeftIconTint() {
        return this.leftIconTint;
    }

    @Nullable
    public final CharSequence getMessage() {
        return this.message;
    }

    public final int getMessageAppearance() {
        return this.messageAppearance.getValue(this, f190730x[0]).intValue();
    }

    public final void setAction(@Nullable CharSequence charSequence) {
        Unit unit;
        this.action = charSequence;
        TextBodyView actionView = getActionView();
        if (charSequence != null) {
            ViewExtensions.m166279i(actionView);
            actionView.setText(charSequence);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(actionView);
        }
    }

    public final void setActionAppearance(int i3) {
        this.actionAppearance.m166283b(this, f190730x[1], i3);
    }

    public final void setActionClickListener(@Nullable View.OnClickListener onClickListener) {
        getActionView().setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        getLeftIconView().setEnabled(enabled);
        getMessageView().setEnabled(enabled);
        getActionView().setEnabled(enabled);
    }

    public final void setLeftIcon(@Nullable Drawable drawable) {
        Unit unit;
        this.leftIcon = drawable;
        AppCompatImageView leftIconView = getLeftIconView();
        if (drawable != null) {
            ViewExtensions.m166279i(leftIconView);
            DrawableExtensions.m166260b(drawable, this.leftIconTint);
            leftIconView.setImageDrawable(drawable);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(leftIconView);
        }
    }

    public final void setLeftIconTint(@Nullable ColorStateList colorStateList) {
        this.leftIconTint = colorStateList;
        Drawable drawable = this.leftIcon;
        if (drawable != null) {
            DrawableExtensions.m166260b(drawable, colorStateList);
        }
    }

    public final void setMessage(@Nullable CharSequence charSequence) {
        this.message = charSequence;
        getMessageView().setText(charSequence);
    }

    public final void setMessageAppearance(int i3) {
        this.messageAppearance.m166283b(this, f190730x[0], i3);
    }
}
