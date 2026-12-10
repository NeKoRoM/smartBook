package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.kassa.payments.databinding.C27172j;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.u */
/* JADX INFO: loaded from: classes12.dex */
public final class C27698u extends FrameLayout {

    /* JADX INFO: renamed from: b */
    public final C27172j f193708b;

    /* JADX INFO: renamed from: c */
    public final ImageView f193709c;

    /* JADX INFO: renamed from: d */
    public final TextView f193710d;

    /* JADX INFO: renamed from: f */
    public final TextView f193711f;

    /* JADX INFO: renamed from: g */
    public final View f193712g;

    /* JADX INFO: renamed from: h */
    public final ImageView f193713h;

    /* JADX INFO: renamed from: i */
    public final ImageView f193714i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27698u(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        C27172j c27172jM166981a = C27172j.m166981a(LayoutInflater.from(context), this);
        Intrinsics.m151743i(c27172jM166981a, "inflate(LayoutInflater.from(context), this, true)");
        this.f193708b = c27172jM166981a;
        ImageView imageView = c27172jM166981a.f192331c.f192325c;
        Intrinsics.m151743i(imageView, "binding.item.image");
        this.f193709c = imageView;
        TextView textView = c27172jM166981a.f192331c.f192327e;
        Intrinsics.m151743i(textView, "binding.item.primaryText");
        this.f193710d = textView;
        TextView textView2 = c27172jM166981a.f192331c.f192328f;
        Intrinsics.m151743i(textView2, "binding.item.secondaryText");
        this.f193711f = textView2;
        View root = c27172jM166981a.f192331c.f192324b.getRoot();
        Intrinsics.m151743i(root, "binding.item.divider.root");
        this.f193712g = root;
        ImageView imageView2 = c27172jM166981a.f192330b;
        Intrinsics.m151743i(imageView2, "binding.delete");
        this.f193713h = imageView2;
        ImageView imageView3 = c27172jM166981a.f192331c.f192326d;
        Intrinsics.m151743i(imageView3, "binding.item.options");
        this.f193714i = imageView3;
    }

    @NotNull
    public final View getContentContainer() {
        ConstraintLayout constraintLayout = this.f193708b.f192331c.f192323a;
        Intrinsics.m151743i(constraintLayout, "binding.item.root");
        return constraintLayout;
    }

    @NotNull
    public final ImageView getDelete() {
        return this.f193713h;
    }

    @NotNull
    public final View getDivider() {
        return this.f193712g;
    }

    @NotNull
    public final ImageView getImage() {
        return this.f193709c;
    }

    @NotNull
    public final ImageView getOptions() {
        return this.f193714i;
    }

    @NotNull
    public final TextView getPrimaryText() {
        return this.f193710d;
    }

    @NotNull
    public final TextView getSecondaryText() {
        return this.f193711f;
    }

    @NotNull
    public final View getSwipeMenuContainer() {
        ImageView imageView = this.f193708b.f192330b;
        Intrinsics.m151743i(imageView, "binding.delete");
        return imageView;
    }
}
