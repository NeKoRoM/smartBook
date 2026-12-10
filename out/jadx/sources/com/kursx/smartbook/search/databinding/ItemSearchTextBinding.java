package com.kursx.smartbook.search.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.search.R;

/* JADX INFO: loaded from: classes.dex */
public final class ItemSearchTextBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f114369a;

    /* JADX INFO: renamed from: b */
    public final TextView f114370b;

    private ItemSearchTextBinding(LinearLayout linearLayout, TextView textView) {
        this.f114369a = linearLayout;
        this.f114370b = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemSearchTextBinding m105984a(View view) {
        int i3 = R.id.f114291h;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            return new ItemSearchTextBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f114369a;
    }
}
