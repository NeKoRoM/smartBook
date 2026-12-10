package com.kursx.smartbook.translation.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.translation.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemDefinitionGoogleBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f120248a;

    /* JADX INFO: renamed from: b */
    public final RecyclerView f120249b;

    /* JADX INFO: renamed from: c */
    public final TextView f120250c;

    /* JADX INFO: renamed from: d */
    public final TextView f120251d;

    /* JADX INFO: renamed from: e */
    public final LinearLayout f120252e;

    /* JADX INFO: renamed from: f */
    public final TextView f120253f;

    /* JADX INFO: renamed from: g */
    public final ImageView f120254g;

    /* JADX INFO: renamed from: h */
    public final RecyclerView f120255h;

    /* JADX INFO: renamed from: i */
    public final TextView f120256i;

    private ItemDefinitionGoogleBinding(LinearLayout linearLayout, RecyclerView recyclerView, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3, ImageView imageView, RecyclerView recyclerView2, TextView textView4) {
        this.f120248a = linearLayout;
        this.f120249b = recyclerView;
        this.f120250c = textView;
        this.f120251d = textView2;
        this.f120252e = linearLayout2;
        this.f120253f = textView3;
        this.f120254g = imageView;
        this.f120255h = recyclerView2;
        this.f120256i = textView4;
    }

    /* JADX INFO: renamed from: a */
    public static ItemDefinitionGoogleBinding m110241a(View view) {
        int i3 = R.id.f119804h;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
        if (recyclerView != null) {
            i3 = R.id.f119747D;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f119787X;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f119797d0;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                    if (linearLayout != null) {
                        i3 = R.id.f119799e0;
                        TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView3 != null) {
                            i3 = R.id.f119801f0;
                            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                            if (imageView != null) {
                                i3 = R.id.f119803g0;
                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.m41259a(view, i3);
                                if (recyclerView2 != null) {
                                    i3 = R.id.f119805h0;
                                    TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView4 != null) {
                                        return new ItemDefinitionGoogleBinding((LinearLayout) view, recyclerView, textView, textView2, linearLayout, textView3, imageView, recyclerView2, textView4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f120248a;
    }
}
