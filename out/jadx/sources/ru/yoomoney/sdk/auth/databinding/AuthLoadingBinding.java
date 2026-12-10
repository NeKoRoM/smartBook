package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;

/* JADX INFO: loaded from: classes12.dex */
public final class AuthLoadingBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final EmptyStateLargeView errorContainer;

    @NonNull
    public final ProgressBar progressContainer;

    @NonNull
    public final FrameLayout root;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final StateFlipViewGroup stateFlipper;

    private AuthLoadingBinding(@NonNull FrameLayout frameLayout, @NonNull TopBarDefault topBarDefault, @NonNull EmptyStateLargeView emptyStateLargeView, @NonNull ProgressBar progressBar, @NonNull FrameLayout frameLayout2, @NonNull StateFlipViewGroup stateFlipViewGroup) {
        this.rootView = frameLayout;
        this.appBar = topBarDefault;
        this.errorContainer = emptyStateLargeView;
        this.progressContainer = progressBar;
        this.root = frameLayout2;
        this.stateFlipper = stateFlipViewGroup;
    }

    @NonNull
    public static AuthLoadingBinding bind(@NonNull View view) {
        int i3 = C26106R.id.appBar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.error_container;
            EmptyStateLargeView emptyStateLargeView = (EmptyStateLargeView) ViewBindings.m41259a(view, i3);
            if (emptyStateLargeView != null) {
                i3 = C26106R.id.progress_container;
                ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                if (progressBar != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    i3 = C26106R.id.stateFlipper;
                    StateFlipViewGroup stateFlipViewGroup = (StateFlipViewGroup) ViewBindings.m41259a(view, i3);
                    if (stateFlipViewGroup != null) {
                        return new AuthLoadingBinding(frameLayout, topBarDefault, emptyStateLargeView, progressBar, frameLayout, stateFlipViewGroup);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthLoadingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthLoadingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_loading, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
