package com.kursx.smartbook.search.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.search.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ItemSearchChapterBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f114367a;

    /* JADX INFO: renamed from: b */
    public final TextView f114368b;

    private ItemSearchChapterBinding(LinearLayout linearLayout, TextView textView) {
        this.f114367a = linearLayout;
        this.f114368b = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSearchChapterBinding m105982a(View view) {
        int i3 = R.id.f114285b;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            return new ItemSearchChapterBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f114367a;
    }
}
