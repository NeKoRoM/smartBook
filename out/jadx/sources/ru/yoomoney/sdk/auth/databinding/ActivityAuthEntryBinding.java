package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import ru.yoomoney.sdk.auth.C26106R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityAuthEntryBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    private ActivityAuthEntryBinding(@NonNull View view) {
        this.rootView = view;
    }

    @NonNull
    public static ActivityAuthEntryBinding bind(@NonNull View view) {
        if (view != null) {
            return new ActivityAuthEntryBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ActivityAuthEntryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityAuthEntryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.activity_auth_entry, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
