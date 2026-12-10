package com.kursx.smartbook.store.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.shared.view.RoundedCornerLayout;
import com.kursx.smartbook.store.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentStoreVideoBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f119350a;

    /* JADX INFO: renamed from: b */
    public final CardView f119351b;

    /* JADX INFO: renamed from: c */
    public final ImageView f119352c;

    /* JADX INFO: renamed from: d */
    public final TextView f119353d;

    /* JADX INFO: renamed from: e */
    public final ImageView f119354e;

    /* JADX INFO: renamed from: f */
    public final RoundedCornerLayout f119355f;

    /* JADX INFO: renamed from: g */
    public final ProgressBar f119356g;

    /* JADX INFO: renamed from: h */
    public final TextView f119357h;

    /* JADX INFO: renamed from: i */
    public final VideoView f119358i;

    private FragmentStoreVideoBinding(MaterialCardView materialCardView, CardView cardView, ImageView imageView, TextView textView, ImageView imageView2, RoundedCornerLayout roundedCornerLayout, ProgressBar progressBar, TextView textView2, VideoView videoView) {
        this.f119350a = materialCardView;
        this.f119351b = cardView;
        this.f119352c = imageView;
        this.f119353d = textView;
        this.f119354e = imageView2;
        this.f119355f = roundedCornerLayout;
        this.f119356g = progressBar;
        this.f119357h = textView2;
        this.f119358i = videoView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentStoreVideoBinding m109551a(View view) {
        int i3 = R.id.f119045f;
        CardView cardView = (CardView) ViewBindings.m41259a(view, i3);
        if (cardView != null) {
            i3 = R.id.f119048i;
            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView != null) {
                i3 = R.id.f119049j;
                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                if (textView != null) {
                    i3 = R.id.f119050k;
                    ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView2 != null) {
                        i3 = R.id.f119051l;
                        RoundedCornerLayout roundedCornerLayout = (RoundedCornerLayout) ViewBindings.m41259a(view, i3);
                        if (roundedCornerLayout != null) {
                            i3 = R.id.f119059t;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                            if (progressBar != null) {
                                i3 = R.id.f119065z;
                                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView2 != null) {
                                    i3 = R.id.f119039D;
                                    VideoView videoView = (VideoView) ViewBindings.m41259a(view, i3);
                                    if (videoView != null) {
                                        return new FragmentStoreVideoBinding((MaterialCardView) view, cardView, imageView, textView, imageView2, roundedCornerLayout, progressBar, textView2, videoView);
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
        return this.f119350a;
    }
}
