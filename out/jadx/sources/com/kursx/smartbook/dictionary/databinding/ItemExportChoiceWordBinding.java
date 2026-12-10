package com.kursx.smartbook.dictionary.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.dictionary.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ItemExportChoiceWordBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f108839a;

    /* JADX INFO: renamed from: b */
    public final ImageView f108840b;

    /* JADX INFO: renamed from: c */
    public final TextView f108841c;

    /* JADX INFO: renamed from: d */
    public final TextView f108842d;

    /* JADX INFO: renamed from: e */
    public final TextView f108843e;

    private ItemExportChoiceWordBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.f108839a = constraintLayout;
        this.f108840b = imageView;
        this.f108841c = textView;
        this.f108842d = textView2;
        this.f108843e = textView3;
    }

    /* JADX INFO: renamed from: a */
    public static ItemExportChoiceWordBinding m102317a(View view) {
        int i3 = R.id.f108629B;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f108648U;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f108649V;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f108650W;
                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView3 != null) {
                        return new ItemExportChoiceWordBinding((ConstraintLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f108839a;
    }
}
