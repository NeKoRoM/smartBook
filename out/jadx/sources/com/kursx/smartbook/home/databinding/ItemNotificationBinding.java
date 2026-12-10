package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ItemNotificationBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CardView f109992a;

    /* JADX INFO: renamed from: b */
    public final AppCompatImageView f109993b;

    /* JADX INFO: renamed from: c */
    public final TextView f109994c;

    private ItemNotificationBinding(CardView cardView, AppCompatImageView appCompatImageView, TextView textView) {
        this.f109992a = cardView;
        this.f109993b = appCompatImageView;
        this.f109994c = textView;
    }

    /* JADX INFO: renamed from: a */
    public static ItemNotificationBinding m103260a(View view) {
        int i3 = R.id.f109755l;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
        if (appCompatImageView != null) {
            i3 = R.id.f109736O;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                return new ItemNotificationBinding((CardView) view, appCompatImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.f109992a;
    }
}
