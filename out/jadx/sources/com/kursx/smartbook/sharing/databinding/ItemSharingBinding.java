package com.kursx.smartbook.sharing.databinding;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.sharing.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ItemSharingBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CardView f118563a;

    /* JADX INFO: renamed from: b */
    public final AppCompatImageView f118564b;

    /* JADX INFO: renamed from: c */
    public final TextView f118565c;

    /* JADX INFO: renamed from: d */
    public final TextView f118566d;

    /* JADX INFO: renamed from: e */
    public final ProgressBar f118567e;

    private ItemSharingBinding(CardView cardView, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, ProgressBar progressBar) {
        this.f118563a = cardView;
        this.f118564b = appCompatImageView;
        this.f118565c = textView;
        this.f118566d = textView2;
        this.f118567e = progressBar;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSharingBinding m109108a(View view) {
        int i3 = R.id.f118458c;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
        if (appCompatImageView != null) {
            i3 = R.id.f118459d;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f118461f;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f118462g;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                    if (progressBar != null) {
                        return new ItemSharingBinding((CardView) view, appCompatImageView, textView, textView2, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.f118563a;
    }
}
