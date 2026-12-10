package ru.yoomoney.sdk.kassa.payments.p472ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonView;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.databinding.C27178p;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001dB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001eJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010J\u0014\u0010\u0012\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013J\u000e\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/view/ErrorView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "", "setAttributes", "", "title", "setErrorTitle", "text", "setErrorText", "setErrorButtonText", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setErrorButtonListener", "Lkotlin/Function0;", "action", "Landroid/graphics/drawable/Drawable;", "drawable", "setIcon", "Lru/yoomoney/sdk/kassa/payments/databinding/p;", "binding", "Lru/yoomoney/sdk/kassa/payments/databinding/p;", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class ErrorView extends LinearLayoutCompat {

    @NotNull
    private final C27178p binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorView(@NotNull Context context) {
        this(context, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        C27178p c27178pM166983a = C27178p.m166983a(LayoutInflater.from(getContext()), this);
        Intrinsics.m151743i(c27178pM166983a, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = c27178pM166983a;
        setOrientation(1);
        setAttributes(context, attributeSet, i3);
    }

    private final void setAttributes(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.f191753x2, defStyleAttr, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…rorView, defStyleAttr, 0)");
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.f191761z2);
        if (text != null) {
            setErrorText(text);
        }
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R.styleable.f191757y2);
        if (text2 != null) {
            setErrorButtonText(text2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setErrorButtonListener$lambda$0(Function0 action, View view) {
        Intrinsics.m151744j(action, "$action");
        action.invoke();
    }

    public final void setErrorButtonListener(@NotNull View.OnClickListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.binding.f192346b.setOnClickListener(listener);
        FlatButtonView flatButtonView = this.binding.f192346b;
        InMemoryColorSchemeRepository inMemoryColorSchemeRepository = InMemoryColorSchemeRepository.INSTANCE;
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        flatButtonView.setTextColor(inMemoryColorSchemeRepository.typeColorStateList(context));
    }

    public final void setErrorButtonListener(@NotNull final Function0<Unit> action) {
        Intrinsics.m151744j(action, "action");
        this.binding.f192346b.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorView.setErrorButtonListener$lambda$0(action, view);
            }
        });
        FlatButtonView flatButtonView = this.binding.f192346b;
        InMemoryColorSchemeRepository inMemoryColorSchemeRepository = InMemoryColorSchemeRepository.INSTANCE;
        Context context = getContext();
        Intrinsics.m151743i(context, "context");
        flatButtonView.setTextColor(inMemoryColorSchemeRepository.typeColorStateList(context));
    }

    public final void setErrorButtonText(@NotNull CharSequence text) {
        Intrinsics.m151744j(text, "text");
        this.binding.f192346b.setText(text);
        this.binding.f192346b.setVisibility(0);
    }

    public final void setErrorText(@NotNull CharSequence text) {
        Intrinsics.m151744j(text, "text");
        this.binding.f192348d.setText(text);
        this.binding.f192348d.setVisibility(0);
    }

    public final void setErrorTitle(@NotNull CharSequence title) {
        Intrinsics.m151744j(title, "title");
        this.binding.f192349e.setText(title);
        this.binding.f192349e.setVisibility(0);
    }

    public final void setIcon(@NotNull Drawable drawable) {
        Intrinsics.m151744j(drawable, "drawable");
        this.binding.f192347c.setImageDrawable(drawable);
    }
}
