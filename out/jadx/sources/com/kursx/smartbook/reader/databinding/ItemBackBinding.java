package com.kursx.smartbook.reader.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.reader.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ItemBackBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f113327a;

    /* JADX INFO: renamed from: b */
    public final ImageView f113328b;

    /* JADX INFO: renamed from: c */
    public final TextView f113329c;

    private ItemBackBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.f113327a = constraintLayout;
        this.f113328b = imageView;
        this.f113329c = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemBackBinding m105422a(View view) {
        int i3 = R.id.f112848t;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f112836j0;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                return new ItemBackBinding((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f113327a;
    }
}
