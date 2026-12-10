package com.kursx.smartbook.dictionary.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.dictionary.R;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes4.dex */
public final class DialogOrderAndFiltersBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f108812a;

    /* JADX INFO: renamed from: b */
    public final ImageView f108813b;

    /* JADX INFO: renamed from: c */
    public final TextView f108814c;

    /* JADX INFO: renamed from: d */
    public final TextView f108815d;

    /* JADX INFO: renamed from: e */
    public final LinearLayout f108816e;

    /* JADX INFO: renamed from: f */
    public final DropDown f108817f;

    /* JADX INFO: renamed from: g */
    public final RecyclerView f108818g;

    /* JADX INFO: renamed from: h */
    public final TextView f108819h;

    /* JADX INFO: renamed from: i */
    public final ConstraintLayout f108820i;

    private DialogOrderAndFiltersBinding(MaterialCardView materialCardView, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout, DropDown dropDown, RecyclerView recyclerView, TextView textView3, ConstraintLayout constraintLayout) {
        this.f108812a = materialCardView;
        this.f108813b = imageView;
        this.f108814c = textView;
        this.f108815d = textView2;
        this.f108816e = linearLayout;
        this.f108817f = dropDown;
        this.f108818g = recyclerView;
        this.f108819h = textView3;
        this.f108820i = constraintLayout;
    }

    /* JADX INFO: renamed from: a */
    public static DialogOrderAndFiltersBinding m102309a(View view) {
        int i3 = R.id.f108654c;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f108660i;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f108662k;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f108663l;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                    if (linearLayout != null) {
                        i3 = R.id.f108671t;
                        DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
                        if (dropDown != null) {
                            i3 = R.id.f108637J;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                            if (recyclerView != null) {
                                i3 = R.id.f108644Q;
                                TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView3 != null) {
                                    i3 = R.id.f108646S;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                                    if (constraintLayout != null) {
                                        return new DialogOrderAndFiltersBinding((MaterialCardView) view, imageView, textView, textView2, linearLayout, dropDown, recyclerView, textView3, constraintLayout);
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
    public MaterialCardView getRoot() {
        return this.f108812a;
    }
}
