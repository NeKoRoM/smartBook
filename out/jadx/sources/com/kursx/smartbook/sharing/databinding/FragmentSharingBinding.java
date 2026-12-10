package com.kursx.smartbook.sharing.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.sharing.R;

/* JADX INFO: loaded from: classes12.dex */
public final class FragmentSharingBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f118552a;

    /* JADX INFO: renamed from: b */
    public final ImageView f118553b;

    /* JADX INFO: renamed from: c */
    public final TextView f118554c;

    /* JADX INFO: renamed from: d */
    public final RecyclerView f118555d;

    /* JADX INFO: renamed from: e */
    public final LinearLayout f118556e;

    /* JADX INFO: renamed from: f */
    public final ImageView f118557f;

    /* JADX INFO: renamed from: g */
    public final TextView f118558g;

    /* JADX INFO: renamed from: h */
    public final ImageView f118559h;

    /* JADX INFO: renamed from: i */
    public final TextView f118560i;

    /* JADX INFO: renamed from: j */
    public final TextView f118561j;

    /* JADX INFO: renamed from: k */
    public final CardView f118562k;

    private FragmentSharingBinding(MaterialCardView materialCardView, ImageView imageView, TextView textView, RecyclerView recyclerView, LinearLayout linearLayout, ImageView imageView2, TextView textView2, ImageView imageView3, TextView textView3, TextView textView4, CardView cardView) {
        this.f118552a = materialCardView;
        this.f118553b = imageView;
        this.f118554c = textView;
        this.f118555d = recyclerView;
        this.f118556e = linearLayout;
        this.f118557f = imageView2;
        this.f118558g = textView2;
        this.f118559h = imageView3;
        this.f118560i = textView3;
        this.f118561j = textView4;
        this.f118562k = cardView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentSharingBinding m109106a(View view) {
        int i3 = R.id.f118456a;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f118457b;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f118460e;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                if (recyclerView != null) {
                    i3 = R.id.f118463h;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                    if (linearLayout != null) {
                        i3 = R.id.f118464i;
                        ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                        if (imageView2 != null) {
                            i3 = R.id.f118465j;
                            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView2 != null) {
                                i3 = R.id.f118466k;
                                ImageView imageView3 = (ImageView) ViewBindings.m41259a(view, i3);
                                if (imageView3 != null) {
                                    i3 = R.id.f118467l;
                                    TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView3 != null) {
                                        i3 = R.id.f118468m;
                                        TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                                        if (textView4 != null) {
                                            i3 = R.id.f118469n;
                                            CardView cardView = (CardView) ViewBindings.m41259a(view, i3);
                                            if (cardView != null) {
                                                return new FragmentSharingBinding((MaterialCardView) view, imageView, textView, recyclerView, linearLayout, imageView2, textView2, imageView3, textView3, textView4, cardView);
                                            }
                                        }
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
        return this.f118552a;
    }
}
