package com.kursx.smartbook.dictionary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.dictionary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemExportChoiceGroupBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f108834a;

    /* JADX INFO: renamed from: b */
    public final TextView f108835b;

    /* JADX INFO: renamed from: c */
    public final ConstraintLayout f108836c;

    /* JADX INFO: renamed from: d */
    public final ImageView f108837d;

    /* JADX INFO: renamed from: e */
    public final RecyclerView f108838e;

    private ItemExportChoiceGroupBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, ImageView imageView, RecyclerView recyclerView) {
        this.f108834a = constraintLayout;
        this.f108835b = textView;
        this.f108836c = constraintLayout2;
        this.f108837d = imageView;
        this.f108838e = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemExportChoiceGroupBinding m102314a(View view) {
        int i3 = R.id.f108674w;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f108675x;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
            if (constraintLayout != null) {
                i3 = R.id.f108628A;
                ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView != null) {
                    i3 = R.id.f108638K;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                    if (recyclerView != null) {
                        return new ItemExportChoiceGroupBinding((ConstraintLayout) view, textView, constraintLayout, imageView, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    /* JADX INFO: renamed from: c */
    public static ItemExportChoiceGroupBinding m102315c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.f108682e, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return m102314a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f108834a;
    }
}
