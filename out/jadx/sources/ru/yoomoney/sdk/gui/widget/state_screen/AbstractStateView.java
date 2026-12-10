package ru.yoomoney.sdk.gui.widget.state_screen;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widgetV2.image.AbstractIconImageView;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001eH\u0014R(\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0012\u0010\u0019\u001a\u00020\u001aX¤\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/state_screen/AbstractStateView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "Landroid/graphics/drawable/Drawable;", "icon", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/content/res/ColorStateList;", "iconBackgroundTint", "getIconBackgroundTint", "()Landroid/content/res/ColorStateList;", "setIconBackgroundTint", "(Landroid/content/res/ColorStateList;)V", "iconTint", "getIconTint", "setIconTint", "iconView", "Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "getIconView", "()Lru/yoomoney/sdk/gui/widgetV2/image/AbstractIconImageView;", "inflate", "", "onViewInflated", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class AbstractStateView extends ConstraintLayout {

    @Nullable
    private Drawable icon;

    @Nullable
    private ColorStateList iconBackgroundTint;

    @Nullable
    private ColorStateList iconTint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractStateView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        inflate();
        onViewInflated();
    }

    @Nullable
    public final Drawable getIcon() {
        return this.icon;
    }

    @Nullable
    public final ColorStateList getIconBackgroundTint() {
        return this.iconBackgroundTint;
    }

    @Nullable
    public final ColorStateList getIconTint() {
        return this.iconTint;
    }

    @NotNull
    protected abstract AbstractIconImageView getIconView();

    protected void inflate() {
    }

    protected void onViewInflated() {
    }

    public final void setIcon(@Nullable Drawable drawable) {
        Unit unit;
        this.icon = drawable;
        AbstractIconImageView iconView = getIconView();
        if (drawable != null) {
            ViewExtensions.m166279i(iconView);
            iconView.setImage(drawable);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(iconView);
        }
    }

    public final void setIconBackgroundTint(@Nullable ColorStateList colorStateList) {
        this.iconBackgroundTint = colorStateList;
        getIconView().setBackgroundTintColor(colorStateList);
    }

    public final void setIconTint(@Nullable ColorStateList colorStateList) {
        this.iconTint = colorStateList;
        getIconView().setImageTintColor(colorStateList);
    }
}
