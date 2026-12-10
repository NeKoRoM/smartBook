package com.kursx.smartbook.news.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.news.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentNewsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f111501a;

    /* JADX INFO: renamed from: b */
    public final ImageView f111502b;

    /* JADX INFO: renamed from: c */
    public final ImageView f111503c;

    /* JADX INFO: renamed from: d */
    public final ViewPager f111504d;

    /* JADX INFO: renamed from: e */
    public final ImageView f111505e;

    /* JADX INFO: renamed from: f */
    public final Button f111506f;

    /* JADX INFO: renamed from: g */
    public final TextView f111507g;

    private FragmentNewsBinding(MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, ViewPager viewPager, ImageView imageView3, Button button, TextView textView) {
        this.f111501a = materialCardView;
        this.f111502b = imageView;
        this.f111503c = imageView2;
        this.f111504d = viewPager;
        this.f111505e = imageView3;
        this.f111506f = button;
        this.f111507g = textView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentNewsBinding m104181a(View view) {
        int i3 = R.id.f111319a;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f111320b;
            ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView2 != null) {
                i3 = R.id.f111321c;
                ViewPager viewPager = (ViewPager) ViewBindings.m41259a(view, i3);
                if (viewPager != null) {
                    i3 = R.id.f111322d;
                    ImageView imageView3 = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView3 != null) {
                        i3 = R.id.f111325g;
                        Button button = (Button) ViewBindings.m41259a(view, i3);
                        if (button != null) {
                            i3 = R.id.f111326h;
                            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView != null) {
                                return new FragmentNewsBinding((MaterialCardView) view, imageView, imageView2, viewPager, imageView3, button, textView);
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
        return this.f111501a;
    }
}
