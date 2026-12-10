package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentFontsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f116050a;

    /* JADX INFO: renamed from: b */
    public final ImageView f116051b;

    /* JADX INFO: renamed from: c */
    public final ImageView f116052c;

    /* JADX INFO: renamed from: d */
    public final LinearLayout f116053d;

    /* JADX INFO: renamed from: e */
    public final ImageView f116054e;

    /* JADX INFO: renamed from: f */
    public final ImageView f116055f;

    /* JADX INFO: renamed from: g */
    public final RecyclerView f116056g;

    private FragmentFontsBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, ImageView imageView3, ImageView imageView4, RecyclerView recyclerView) {
        this.f116050a = linearLayout;
        this.f116051b = imageView;
        this.f116052c = imageView2;
        this.f116053d = linearLayout2;
        this.f116054e = imageView3;
        this.f116055f = imageView4;
        this.f116056g = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentFontsBinding m107208a(View view) {
        int i3 = R.id.f115358g;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f115361h;
            ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView2 != null) {
                i3 = R.id.f115364i;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                if (linearLayout != null) {
                    i3 = R.id.f115367j;
                    ImageView imageView3 = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView3 != null) {
                        i3 = R.id.f115370k;
                        ImageView imageView4 = (ImageView) ViewBindings.m41259a(view, i3);
                        if (imageView4 != null) {
                            i3 = R.id.f115391t0;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                            if (recyclerView != null) {
                                return new FragmentFontsBinding((LinearLayout) view, imageView, imageView2, linearLayout, imageView3, imageView4, recyclerView);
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
    public LinearLayout getRoot() {
        return this.f116050a;
    }
}
