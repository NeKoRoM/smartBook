package com.kursx.smartbook.translation.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.translation.R;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemTextAiBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ScrollView f120260a;

    /* JADX INFO: renamed from: b */
    public final LinearLayout f120261b;

    /* JADX INFO: renamed from: c */
    public final ProgressBar f120262c;

    /* JADX INFO: renamed from: d */
    public final TextView f120263d;

    private ItemTextAiBinding(ScrollView scrollView, LinearLayout linearLayout, ProgressBar progressBar, TextView textView) {
        this.f120260a = scrollView;
        this.f120261b = linearLayout;
        this.f120262c = progressBar;
        this.f120263d = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemTextAiBinding m110246a(View view) {
        int i3 = R.id.f119832v;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
        if (linearLayout != null) {
            i3 = R.id.f119755H;
            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
            if (progressBar != null) {
                i3 = R.id.f119775R;
                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                if (textView != null) {
                    return new ItemTextAiBinding((ScrollView) view, linearLayout, progressBar, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.f120260a;
    }
}
