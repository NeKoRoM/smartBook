package ru.yoomoney.sdk.auth.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/auth/view/ValidateTextView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "disableColor", "enableColor", "enableIconColor", "icon", "Landroid/graphics/drawable/Drawable;", "iconView", "Landroid/widget/ImageView;", "value", "", "title", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "titleView", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "setEnabled", "", "enabled", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ValidateTextView extends LinearLayout {
    private final int disableColor;
    private final int enableColor;
    private final int enableIconColor;

    @NotNull
    private final Drawable icon;

    @NotNull
    private final ImageView iconView;

    @NotNull
    private final TextBodyView titleView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidateTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ValidateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.enableColor = ContextCompat.getColor(context, C26106R.color.color_type_primary);
        this.enableIconColor = ColorScheme.INSTANCE.getAccentColor(context);
        int color = ContextCompat.getColor(context, C26106R.color.color_type_secondary);
        this.disableColor = color;
        Drawable drawableM875b = AppCompatResources.m875b(context, C26106R.drawable.ic_apply_m);
        if (drawableM875b == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.icon = drawableM875b;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(DrawableExtensions.m166259a(drawableM875b, color));
        addView(imageView);
        this.iconView = imageView;
        TextBodyView textBodyView = new TextBodyView(context, null, 0, 6, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMarginStart(textBodyView.getResources().getDimensionPixelSize(C26106R.dimen.ym_spaceXS));
        layoutParams.gravity = 16;
        Unit unit = Unit.f175455a;
        addView(textBodyView, layoutParams);
        this.titleView = textBodyView;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C26106R.styleable.ym_ListItem, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…,\n            0\n        )");
        setTitle(typedArrayObtainStyledAttributes.getText(C26106R.styleable.ym_ListItem_ym_title));
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(C26106R.styleable.ym_ListItem_ym_item_enabled, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ ValidateTextView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.titleView.getText();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        Drawable drawable;
        int i3;
        super.setEnabled(enabled);
        this.titleView.setTextColor(enabled ? this.enableColor : this.disableColor);
        if (enabled) {
            drawable = this.icon;
            i3 = this.enableIconColor;
        } else {
            drawable = this.icon;
            i3 = this.disableColor;
        }
        this.iconView.setImageDrawable(DrawableExtensions.m166259a(drawable, i3));
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.titleView.setText(charSequence);
    }
}
