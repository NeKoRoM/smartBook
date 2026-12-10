package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C27171i implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f192323a;

    /* JADX INFO: renamed from: b */
    public final C27164b f192324b;

    /* JADX INFO: renamed from: c */
    public final ImageView f192325c;

    /* JADX INFO: renamed from: d */
    public final ImageView f192326d;

    /* JADX INFO: renamed from: e */
    public final TextView f192327e;

    /* JADX INFO: renamed from: f */
    public final TextView f192328f;

    public C27171i(ConstraintLayout constraintLayout, C27164b c27164b, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        this.f192323a = constraintLayout;
        this.f192324b = c27164b;
        this.f192325c = imageView;
        this.f192326d = imageView2;
        this.f192327e = textView;
        this.f192328f = textView2;
    }

    /* JADX INFO: renamed from: a */
    public static C27171i m166980a(View view) {
        int i3 = R.id.f191265L;
        View viewM41259a = ViewBindings.m41259a(view, i3);
        if (viewM41259a != null) {
            C27164b c27164b = new C27164b(viewM41259a);
            i3 = R.id.f191289T;
            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView != null) {
                i3 = R.id.f191319c0;
                ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView2 != null) {
                    i3 = R.id.f191339h0;
                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView != null) {
                        i3 = R.id.f191404z0;
                        TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView2 != null) {
                            return new C27171i((ConstraintLayout) view, c27164b, imageView, imageView2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192323a;
    }
}
