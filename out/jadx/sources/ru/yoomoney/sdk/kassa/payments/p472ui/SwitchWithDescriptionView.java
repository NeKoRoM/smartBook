package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.databinding.C27177o;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR(\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006'"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/SwitchWithDescriptionView;", "Landroid/widget/FrameLayout;", "Lru/yoomoney/sdk/kassa/payments/databinding/o;", "binding", "Lru/yoomoney/sdk/kassa/payments/databinding/o;", "Lru/yoomoney/sdk/kassa/payments/ui/ItemSwitchView;", "switchView", "Lru/yoomoney/sdk/kassa/payments/ui/ItemSwitchView;", "getSwitchView", "()Lru/yoomoney/sdk/kassa/payments/ui/ItemSwitchView;", "", "value", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "getDescription", "setDescription", "description", "", "isChecked", "()Z", "setChecked", "(Z)V", "Landroid/text/method/MovementMethod;", "getMovementMethod", "()Landroid/text/method/MovementMethod;", "setMovementMethod", "(Landroid/text/method/MovementMethod;)V", "movementMethod", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public class SwitchWithDescriptionView extends FrameLayout {

    @NotNull
    private final C27177o binding;

    @NotNull
    private final ItemSwitchView switchView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwitchWithDescriptionView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwitchWithDescriptionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwitchWithDescriptionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        C27177o c27177oM166982a = C27177o.m166982a(LayoutInflater.from(context), this);
        Intrinsics.m151743i(c27177oM166982a, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = c27177oM166982a;
        ItemSwitchView itemSwitchView = c27177oM166982a.f192344c;
        Intrinsics.m151743i(itemSwitchView, "binding.switchView");
        this.switchView = itemSwitchView;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f191586H2, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…defStyleAttr, 0\n        )");
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.f191598K2);
        if (text != null) {
            setTitle(text);
        }
        setChecked(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f191594J2, false));
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R.styleable.f191590I2);
        if (text2 != null) {
            setDescription(text2);
        }
    }

    public /* synthetic */ SwitchWithDescriptionView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    @Nullable
    public final CharSequence getDescription() {
        return this.binding.f192343b.getText();
    }

    @NotNull
    public final MovementMethod getMovementMethod() {
        MovementMethod movementMethod = this.binding.f192344c.getMovementMethod();
        Intrinsics.m151743i(movementMethod, "binding.switchView.movementMethod");
        return movementMethod;
    }

    @NotNull
    public final ItemSwitchView getSwitchView() {
        return this.switchView;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.binding.f192344c.getText();
    }

    public final boolean isChecked() {
        return this.binding.f192344c.isChecked();
    }

    public final void setChecked(boolean z2) {
        this.binding.f192344c.setChecked(z2);
    }

    public final void setDescription(@Nullable CharSequence charSequence) {
        this.binding.f192343b.setText(charSequence);
    }

    public final void setMovementMethod(@NotNull MovementMethod value) {
        Intrinsics.m151744j(value, "value");
        this.binding.f192344c.setMovementMethod(value);
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.binding.f192344c.setText(charSequence);
    }
}
