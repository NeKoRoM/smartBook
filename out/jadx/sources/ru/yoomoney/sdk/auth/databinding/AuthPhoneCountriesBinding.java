package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.gui.widget.headline.HeadlinePrimaryLargeView;

/* JADX INFO: loaded from: classes11.dex */
public final class AuthPhoneCountriesBinding implements ViewBinding {

    @NonNull
    public final HeadlinePrimaryLargeView header;

    @NonNull
    public final RecyclerView list;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    private final LinearLayout rootView;

    private AuthPhoneCountriesBinding(@NonNull LinearLayout linearLayout, @NonNull HeadlinePrimaryLargeView headlinePrimaryLargeView, @NonNull RecyclerView recyclerView, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.header = headlinePrimaryLargeView;
        this.list = recyclerView;
        this.parent = linearLayout2;
    }

    @NonNull
    public static AuthPhoneCountriesBinding bind(@NonNull View view) {
        int i3 = C26106R.id.header;
        HeadlinePrimaryLargeView headlinePrimaryLargeView = (HeadlinePrimaryLargeView) ViewBindings.m41259a(view, i3);
        if (headlinePrimaryLargeView != null) {
            i3 = C26106R.id.list;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
            if (recyclerView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new AuthPhoneCountriesBinding(linearLayout, headlinePrimaryLargeView, recyclerView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthPhoneCountriesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthPhoneCountriesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_phone_countries, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
