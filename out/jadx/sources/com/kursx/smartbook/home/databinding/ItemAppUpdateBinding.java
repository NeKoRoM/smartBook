package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemAppUpdateBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CardView f109951a;

    /* JADX INFO: renamed from: b */
    public final ProgressBar f109952b;

    /* JADX INFO: renamed from: c */
    public final TextView f109953c;

    /* JADX INFO: renamed from: d */
    public final TextView f109954d;

    /* JADX INFO: renamed from: e */
    public final TextView f109955e;

    private ItemAppUpdateBinding(CardView cardView, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
        this.f109951a = cardView;
        this.f109952b = progressBar;
        this.f109953c = textView;
        this.f109954d = textView2;
        this.f109955e = textView3;
    }

    /* JADX INFO: renamed from: a */
    public static ItemAppUpdateBinding m103249a(View view) {
        int i3 = R.id.f109722A;
        ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
        if (progressBar != null) {
            i3 = R.id.f109731J;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f109736O;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f109740S;
                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView3 != null) {
                        return new ItemAppUpdateBinding((CardView) view, progressBar, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.f109951a;
    }
}
