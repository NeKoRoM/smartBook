package com.kursx.smartbook.reader.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.reader.R;

/* JADX INFO: loaded from: classes8.dex */
public final class DialogBackBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CardView f113319a;

    /* JADX INFO: renamed from: b */
    public final CardView f113320b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView f113321c;

    private DialogBackBinding(CardView cardView, CardView cardView2, RecyclerView recyclerView) {
        this.f113319a = cardView;
        this.f113320b = cardView2;
        this.f113321c = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public static DialogBackBinding m105416a(View view) {
        CardView cardView = (CardView) view;
        int i3 = R.id.f112849u;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
        if (recyclerView != null) {
            return new DialogBackBinding(cardView, cardView, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.f113319a;
    }
}
