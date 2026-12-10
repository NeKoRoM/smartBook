package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C27163a implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f192265a;

    /* JADX INFO: renamed from: b */
    public final ImageView f192266b;

    /* JADX INFO: renamed from: c */
    public final ConstraintLayout f192267c;

    /* JADX INFO: renamed from: d */
    public final ImageView f192268d;

    /* JADX INFO: renamed from: e */
    public final TextView f192269e;

    public C27163a(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ImageView imageView2, TextView textView) {
        this.f192265a = constraintLayout;
        this.f192266b = imageView;
        this.f192267c = constraintLayout2;
        this.f192268d = imageView2;
        this.f192269e = textView;
    }

    /* JADX INFO: renamed from: a */
    public static C27163a m166978a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.f191442x, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i3 = R.id.f191334g;
        ImageView imageView = (ImageView) ViewBindings.m41259a(viewInflate, i3);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            i3 = R.id.f191307Z;
            ImageView imageView2 = (ImageView) ViewBindings.m41259a(viewInflate, i3);
            if (imageView2 != null) {
                i3 = R.id.f191327e0;
                TextView textView = (TextView) ViewBindings.m41259a(viewInflate, i3);
                if (textView != null) {
                    return new C27163a(constraintLayout, imageView, constraintLayout, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192265a;
    }
}
