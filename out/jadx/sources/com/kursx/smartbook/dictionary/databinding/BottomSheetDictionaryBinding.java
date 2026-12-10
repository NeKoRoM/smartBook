package com.kursx.smartbook.dictionary.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.dictionary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class BottomSheetDictionaryBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CardView f108791a;

    /* JADX INFO: renamed from: b */
    public final CardView f108792b;

    /* JADX INFO: renamed from: c */
    public final TextView f108793c;

    /* JADX INFO: renamed from: d */
    public final ImageView f108794d;

    /* JADX INFO: renamed from: e */
    public final RecyclerView f108795e;

    /* JADX INFO: renamed from: f */
    public final TextView f108796f;

    /* JADX INFO: renamed from: g */
    public final CardView f108797g;

    /* JADX INFO: renamed from: h */
    public final ImageView f108798h;

    /* JADX INFO: renamed from: i */
    public final View f108799i;

    /* JADX INFO: renamed from: j */
    public final View f108800j;

    /* JADX INFO: renamed from: k */
    public final TextView f108801k;

    /* JADX INFO: renamed from: l */
    public final SwitchCompat f108802l;

    private BottomSheetDictionaryBinding(CardView cardView, CardView cardView2, TextView textView, ImageView imageView, RecyclerView recyclerView, TextView textView2, CardView cardView3, ImageView imageView2, View view, View view2, TextView textView3, SwitchCompat switchCompat) {
        this.f108791a = cardView;
        this.f108792b = cardView2;
        this.f108793c = textView;
        this.f108794d = imageView;
        this.f108795e = recyclerView;
        this.f108796f = textView2;
        this.f108797g = cardView3;
        this.f108798h = imageView2;
        this.f108799i = view;
        this.f108800j = view2;
        this.f108801k = textView3;
        this.f108802l = switchCompat;
    }

    /* JADX INFO: renamed from: a */
    public static BottomSheetDictionaryBinding m102305a(View view) {
        View viewM41259a;
        View viewM41259a2;
        CardView cardView = (CardView) view;
        int i3 = R.id.f108655d;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f108657f;
            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView != null) {
                i3 = R.id.f108658g;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                if (recyclerView != null) {
                    i3 = R.id.f108659h;
                    TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView2 != null) {
                        i3 = R.id.f108661j;
                        CardView cardView2 = (CardView) ViewBindings.m41259a(view, i3);
                        if (cardView2 != null) {
                            i3 = R.id.f108676y;
                            ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                            if (imageView2 != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f108632E))) != null && (viewM41259a2 = ViewBindings.m41259a(view, (i3 = R.id.f108633F))) != null) {
                                i3 = R.id.f108641N;
                                TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView3 != null) {
                                    i3 = R.id.f108643P;
                                    SwitchCompat switchCompat = (SwitchCompat) ViewBindings.m41259a(view, i3);
                                    if (switchCompat != null) {
                                        return new BottomSheetDictionaryBinding(cardView, cardView, textView, imageView, recyclerView, textView2, cardView2, imageView2, viewM41259a, viewM41259a2, textView3, switchCompat);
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
    public CardView getRoot() {
        return this.f108791a;
    }
}
