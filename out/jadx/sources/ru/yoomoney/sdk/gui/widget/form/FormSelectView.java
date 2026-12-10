package ru.yoomoney.sdk.gui.widget.form;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.ImageViewCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextCaption1View;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J\u0012\u0010+\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR&\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u00158F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b\u001d\u0010\u001eR*\u0010\u000f\u001a\u0004\u0018\u00010\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u00158F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001aR\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000e\u001a\u0004\b$\u0010%¨\u0006."}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/form/FormSelectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "arrow", "Landroidx/appcompat/widget/AppCompatImageView;", "getArrow", "()Landroidx/appcompat/widget/AppCompatImageView;", "arrow$delegate", "Lkotlin/Lazy;", "value", "iconTintColor", "getIconTintColor", "()I", "setIconTintColor", "(I)V", "", "title", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "titleView", "Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "getTitleView", "()Lru/yoomoney/sdk/gui/widget/text/TextCaption1View;", "titleView$delegate", "getValue", "setValue", "valueView", "Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "getValueView", "()Lru/yoomoney/sdk/gui/widget/text/TextBodyView;", "valueView$delegate", "setEnabled", "", "enabled", "", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class FormSelectView extends ConstraintLayout {

    /* JADX INFO: renamed from: arrow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy arrow;

    @ColorInt
    private int iconTintColor;

    @Nullable
    private CharSequence title;

    /* JADX INFO: renamed from: titleView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy titleView;

    @Nullable
    private CharSequence value;

    /* JADX INFO: renamed from: valueView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy valueView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormSelectView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.titleView = LazyKt.m150666b(new Function0<TextCaption1View>() { // from class: ru.yoomoney.sdk.gui.widget.form.FormSelectView$titleView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextCaption1View invoke() {
                return (TextCaption1View) this.f190446g.findViewById(R.id.f189904j0);
            }
        });
        this.valueView = LazyKt.m150666b(new Function0<TextBodyView>() { // from class: ru.yoomoney.sdk.gui.widget.form.FormSelectView$valueView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextBodyView invoke() {
                return (TextBodyView) this.f190447g.findViewById(R.id.f189912n0);
            }
        });
        this.arrow = LazyKt.m150666b(new Function0<AppCompatImageView>() { // from class: ru.yoomoney.sdk.gui.widget.form.FormSelectView$arrow$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AppCompatImageView invoke() {
                return (AppCompatImageView) this.f190445g.findViewById(R.id.f189893e);
            }
        });
        this.iconTintColor = GuiContextExtensions.m166265e(context, R.attr.f189788f);
        View.inflate(context, R.layout.f189934g, this);
        setMinHeight(ViewExtensions.m166274d(this, R.dimen.f189827f));
        setBackground(AppCompatResources.m875b(context, R.drawable.f189845d));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f189982D2, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…istItem, defStyleAttr, 0)");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.f190110e3));
        setValue(typedArrayObtainStyledAttributes.getString(R.styleable.f190120g3));
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f190047Q2, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ FormSelectView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    private final AppCompatImageView getArrow() {
        Object value = this.arrow.getValue();
        Intrinsics.m151743i(value, "<get-arrow>(...)");
        return (AppCompatImageView) value;
    }

    private final TextCaption1View getTitleView() {
        Object value = this.titleView.getValue();
        Intrinsics.m151743i(value, "<get-titleView>(...)");
        return (TextCaption1View) value;
    }

    private final TextBodyView getValueView() {
        Object value = this.valueView.getValue();
        Intrinsics.m151743i(value, "<get-valueView>(...)");
        return (TextBodyView) value;
    }

    public final int getIconTintColor() {
        return this.iconTintColor;
    }

    @Nullable
    public final CharSequence getTitle() {
        return getTitleView().getText();
    }

    @Nullable
    public final CharSequence getValue() {
        return getValueView().getText();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        ViewExtensions.m166278h(getArrow(), enabled && hasOnClickListeners());
        getValueView().setEnabled(enabled);
    }

    public final void setIconTintColor(int i3) {
        this.iconTintColor = i3;
        ImageViewCompat.m28682c(getArrow(), ColorStateList.valueOf(i3));
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l2) {
        super.setOnClickListener(l2);
        ViewExtensions.m166278h(getArrow(), l2 != null && isEnabled());
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.title = charSequence;
        getTitleView().setText(charSequence);
    }

    public final void setValue(@Nullable CharSequence charSequence) {
        this.value = charSequence;
        getValueView().setText(charSequence);
    }
}
