package com.kursx.smartbook.chapters.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.chapters.R;

/* JADX INFO: loaded from: classes7.dex */
public final class ItemWordCountBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f106852a;

    /* JADX INFO: renamed from: b */
    public final ImageView f106853b;

    /* JADX INFO: renamed from: c */
    public final TextView f106854c;

    /* JADX INFO: renamed from: d */
    public final TextView f106855d;

    /* JADX INFO: renamed from: e */
    public final ProgressBar f106856e;

    /* JADX INFO: renamed from: f */
    public final TextView f106857f;

    /* JADX INFO: renamed from: g */
    public final FrameLayout f106858g;

    private ItemWordCountBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, ProgressBar progressBar, TextView textView3, FrameLayout frameLayout) {
        this.f106852a = constraintLayout;
        this.f106853b = imageView;
        this.f106854c = textView;
        this.f106855d = textView2;
        this.f106856e = progressBar;
        this.f106857f = textView3;
        this.f106858g = frameLayout;
    }

    /* JADX INFO: renamed from: a */
    public static ItemWordCountBinding m100873a(View view) {
        int i3 = R.id.f106761d;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f106774q;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f106783z;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f106747C;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                    if (progressBar != null) {
                        i3 = R.id.f106755K;
                        TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView3 != null) {
                            i3 = R.id.f106756L;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
                            if (frameLayout != null) {
                                return new ItemWordCountBinding((ConstraintLayout) view, imageView, textView, textView2, progressBar, textView3, frameLayout);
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
        return this.f106852a;
    }
}
