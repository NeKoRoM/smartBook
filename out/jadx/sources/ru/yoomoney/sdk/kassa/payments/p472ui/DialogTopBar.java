package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.transition.TransitionManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.kassa.payments.databinding.C27163a;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001c\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002J$\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R(\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006&"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/DialogTopBar;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "Landroid/view/View;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onBackButton", "", "withAnimation", "Lru/yoomoney/sdk/kassa/payments/databinding/a;", "binding", "Lru/yoomoney/sdk/kassa/payments/databinding/a;", "Landroid/widget/ImageView;", "backButton", "Landroid/widget/ImageView;", "getBackButton", "()Landroid/widget/ImageView;", "logo", "getLogo", "", "value", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "isLogoVisible", "()Z", "setLogoVisible", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class DialogTopBar extends FrameLayout {

    @NotNull
    private final ImageView backButton;

    @NotNull
    private final C27163a binding;

    @NotNull
    private final ImageView logo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DialogTopBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DialogTopBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DialogTopBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        C27163a c27163aM166978a = C27163a.m166978a(LayoutInflater.from(context), this);
        Intrinsics.m151743i(c27163aM166978a, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = c27163aM166978a;
        ImageView imageView = c27163aM166978a.f192266b;
        Intrinsics.m151743i(imageView, "binding.backButton");
        this.backButton = imageView;
        ImageView imageView2 = c27163aM166978a.f192268d;
        Intrinsics.m151743i(imageView2, "binding.logo");
        this.logo = imageView2;
        int primaryColor = InMemoryColorSchemeRepository.INSTANCE.getColorScheme().getPrimaryColor();
        ImageView imageView3 = c27163aM166978a.f192266b;
        Drawable drawable = imageView3.getDrawable();
        Intrinsics.m151743i(drawable, "binding.backButton.drawable");
        imageView3.setImageDrawable(DrawableExtensions.m166259a(drawable, primaryColor));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.text});
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.obtainStyledAttributes(attrs, set)");
        setTitle(typedArrayObtainStyledAttributes.getText(0));
    }

    public /* synthetic */ DialogTopBar(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    @NotNull
    public final ImageView getBackButton() {
        return this.backButton;
    }

    @NotNull
    public final ImageView getLogo() {
        return this.logo;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.binding.f192269e.getText();
    }

    public final boolean isLogoVisible() {
        ImageView imageView = this.binding.f192268d;
        Intrinsics.m151743i(imageView, "binding.logo");
        return imageView.getVisibility() == 0;
    }

    public final void onBackButton(@Nullable final Function1<? super View, Unit> listener) {
        ImageView imageView = this.binding.f192266b;
        Intrinsics.m151743i(imageView, "binding.backButton");
        imageView.setVisibility(listener != null ? 0 : 8);
        this.binding.f192266b.setOnClickListener(listener != null ? new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke(view);
            }
        } : null);
    }

    public final void onBackButton(@Nullable final Function1<? super View, Unit> listener, boolean withAnimation) {
        ImageView imageView = this.binding.f192266b;
        Intrinsics.m151743i(imageView, "binding.backButton");
        imageView.setVisibility(listener != null ? 0 : 8);
        if (withAnimation) {
            TransitionManager.m41040a(this.binding.f192267c);
        }
        this.binding.f192266b.setOnClickListener(listener != null ? new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke(view);
            }
        } : null);
    }

    public final void setLogoVisible(boolean z2) {
        ImageView imageView = this.binding.f192268d;
        Intrinsics.m151743i(imageView, "binding.logo");
        imageView.setVisibility(z2 ? 0 : 8);
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.binding.f192269e.setText(charSequence);
    }
}
