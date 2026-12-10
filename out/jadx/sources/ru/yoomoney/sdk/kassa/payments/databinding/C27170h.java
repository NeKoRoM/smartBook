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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.h */
/* JADX INFO: loaded from: classes.dex */
public final class C27170h implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f192320a;

    /* JADX INFO: renamed from: b */
    public final TextView f192321b;

    /* JADX INFO: renamed from: c */
    public final TextView f192322c;

    public C27170h(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.f192320a = constraintLayout;
        this.f192321b = textView;
        this.f192322c = textView2;
    }

    /* JADX INFO: renamed from: a */
    public static C27170h m166979a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.f191412G, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i3 = R.id.f191310a;
        TextView textView = (TextView) ViewBindings.m41259a(viewInflate, i3);
        if (textView != null) {
            i3 = R.id.f191318c;
            if (((ImageView) ViewBindings.m41259a(viewInflate, i3)) != null) {
                i3 = R.id.f191311a0;
                TextView textView2 = (TextView) ViewBindings.m41259a(viewInflate, i3);
                if (textView2 != null) {
                    return new C27170h((ConstraintLayout) viewInflate, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192320a;
    }
}
