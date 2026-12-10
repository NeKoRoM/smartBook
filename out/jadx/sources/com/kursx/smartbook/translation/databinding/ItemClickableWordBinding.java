package com.kursx.smartbook.translation.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.translation.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemClickableWordBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f120229a;

    /* JADX INFO: renamed from: b */
    public final ProgressBar f120230b;

    /* JADX INFO: renamed from: c */
    public final TextView f120231c;

    private ItemClickableWordBinding(LinearLayout linearLayout, ProgressBar progressBar, TextView textView) {
        this.f120229a = linearLayout;
        this.f120230b = progressBar;
        this.f120231c = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemClickableWordBinding m110236a(View view) {
        int i3 = R.id.f119755H;
        ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
        if (progressBar != null) {
            i3 = R.id.f119807i0;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                return new ItemClickableWordBinding((LinearLayout) view, progressBar, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f120229a;
    }
}
