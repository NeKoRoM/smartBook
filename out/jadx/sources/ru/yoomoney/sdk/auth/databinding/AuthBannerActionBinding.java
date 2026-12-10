package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;

/* JADX INFO: loaded from: classes12.dex */
public final class AuthBannerActionBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView bannerImage;

    @NonNull
    public final Guideline guideline;

    @NonNull
    public final TextBodyView informerAction;

    @NonNull
    public final TextBodyView message;

    @NonNull
    public final CardView messageCard;

    @NonNull
    private final CardView rootView;

    private AuthBannerActionBinding(@NonNull CardView cardView, @NonNull AppCompatImageView appCompatImageView, @NonNull Guideline guideline, @NonNull TextBodyView textBodyView, @NonNull TextBodyView textBodyView2, @NonNull CardView cardView2) {
        this.rootView = cardView;
        this.bannerImage = appCompatImageView;
        this.guideline = guideline;
        this.informerAction = textBodyView;
        this.message = textBodyView2;
        this.messageCard = cardView2;
    }

    @NonNull
    public static AuthBannerActionBinding bind(@NonNull View view) {
        int i3 = C26106R.id.banner_image;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(view, i3);
        if (appCompatImageView != null) {
            i3 = C26106R.id.guideline;
            Guideline guideline = (Guideline) ViewBindings.m41259a(view, i3);
            if (guideline != null) {
                i3 = C26106R.id.informer_action;
                TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                if (textBodyView != null) {
                    i3 = C26106R.id.message;
                    TextBodyView textBodyView2 = (TextBodyView) ViewBindings.m41259a(view, i3);
                    if (textBodyView2 != null) {
                        CardView cardView = (CardView) view;
                        return new AuthBannerActionBinding(cardView, appCompatImageView, guideline, textBodyView, textBodyView2, cardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthBannerActionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthBannerActionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_banner_action, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CardView getRoot() {
        return this.rootView;
    }
}
