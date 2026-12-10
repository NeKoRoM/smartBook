package com.kursx.smartbook.chapters.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.chapters.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemChapterBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f106844a;

    /* JADX INFO: renamed from: b */
    public final ImageView f106845b;

    /* JADX INFO: renamed from: c */
    public final ImageView f106846c;

    /* JADX INFO: renamed from: d */
    public final Barrier f106847d;

    /* JADX INFO: renamed from: e */
    public final ImageView f106848e;

    /* JADX INFO: renamed from: f */
    public final TextView f106849f;

    /* JADX INFO: renamed from: g */
    public final TextView f106850g;

    private ItemChapterBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, Barrier barrier, ImageView imageView3, TextView textView, TextView textView2) {
        this.f106844a = constraintLayout;
        this.f106845b = imageView;
        this.f106846c = imageView2;
        this.f106847d = barrier;
        this.f106848e = imageView3;
        this.f106849f = textView;
        this.f106850g = textView2;
    }

    /* JADX INFO: renamed from: a */
    public static ItemChapterBinding m100870a(View view) {
        int i3 = R.id.f106762e;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f106770m;
            ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView2 != null) {
                i3 = R.id.f106780w;
                Barrier barrier = (Barrier) ViewBindings.m41259a(view, i3);
                if (barrier != null) {
                    i3 = R.id.f106782y;
                    ImageView imageView3 = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView3 != null) {
                        i3 = R.id.f106750F;
                        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView != null) {
                            i3 = R.id.f106752H;
                            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView2 != null) {
                                return new ItemChapterBinding((ConstraintLayout) view, imageView, imageView2, barrier, imageView3, textView, textView2);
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
    public ConstraintLayout getRoot() {
        return this.f106844a;
    }
}
