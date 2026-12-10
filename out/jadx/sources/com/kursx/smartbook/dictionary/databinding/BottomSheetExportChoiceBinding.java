package com.kursx.smartbook.dictionary.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.dictionary.R;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetExportChoiceBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f108803a;

    /* JADX INFO: renamed from: b */
    public final ImageView f108804b;

    /* JADX INFO: renamed from: c */
    public final Button f108805c;

    /* JADX INFO: renamed from: d */
    public final ImageView f108806d;

    /* JADX INFO: renamed from: e */
    public final ImageView f108807e;

    /* JADX INFO: renamed from: f */
    public final RecyclerView f108808f;

    /* JADX INFO: renamed from: g */
    public final TextView f108809g;

    /* JADX INFO: renamed from: h */
    public final TextView f108810h;

    /* JADX INFO: renamed from: i */
    public final ConstraintLayout f108811i;

    private BottomSheetExportChoiceBinding(MaterialCardView materialCardView, ImageView imageView, Button button, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, TextView textView, TextView textView2, ConstraintLayout constraintLayout) {
        this.f108803a = materialCardView;
        this.f108804b = imageView;
        this.f108805c = button;
        this.f108806d = imageView2;
        this.f108807e = imageView3;
        this.f108808f = recyclerView;
        this.f108809g = textView;
        this.f108810h = textView2;
        this.f108811i = constraintLayout;
    }

    /* JADX INFO: renamed from: a */
    public static BottomSheetExportChoiceBinding m102307a(View view) {
        int i3 = R.id.f108654c;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f108672u;
            Button button = (Button) ViewBindings.m41259a(view, i3);
            if (button != null) {
                i3 = R.id.f108673v;
                ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView2 != null) {
                    i3 = R.id.f108677z;
                    ImageView imageView3 = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView3 != null) {
                        i3 = R.id.f108638K;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                        if (recyclerView != null) {
                            i3 = R.id.f108640M;
                            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView != null) {
                                i3 = R.id.f108644Q;
                                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView2 != null) {
                                    i3 = R.id.f108646S;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                                    if (constraintLayout != null) {
                                        return new BottomSheetExportChoiceBinding((MaterialCardView) view, imageView, button, imageView2, imageView3, recyclerView, textView, textView2, constraintLayout);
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
        return this.f108803a;
    }
}
