package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ItemPushesBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f109995a;

    /* JADX INFO: renamed from: b */
    public final ImageView f109996b;

    /* JADX INFO: renamed from: c */
    public final SwitchCompat f109997c;

    private ItemPushesBinding(LinearLayout linearLayout, ImageView imageView, SwitchCompat switchCompat) {
        this.f109995a = linearLayout;
        this.f109996b = imageView;
        this.f109997c = switchCompat;
    }

    /* JADX INFO: renamed from: a */
    public static ItemPushesBinding m103262a(View view) {
        int i3 = R.id.f109755l;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f109735N;
            SwitchCompat switchCompat = (SwitchCompat) ViewBindings.m41259a(view, i3);
            if (switchCompat != null) {
                return new ItemPushesBinding((LinearLayout) view, imageView, switchCompat);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f109995a;
    }
}
