package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.r */
/* JADX INFO: loaded from: classes13.dex */
public final class C27180r implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f192352a;

    /* JADX INFO: renamed from: b */
    public final TextView f192353b;

    /* JADX INFO: renamed from: c */
    public final ImageView f192354c;

    /* JADX INFO: renamed from: d */
    public final TextView f192355d;

    /* JADX INFO: renamed from: e */
    public final TextView f192356e;

    public C27180r(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, TextView textView3) {
        this.f192352a = constraintLayout;
        this.f192353b = textView;
        this.f192354c = imageView;
        this.f192355d = textView2;
        this.f192356e = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192352a;
    }
}
