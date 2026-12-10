package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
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
public final class AuthYandexAcquireWebviewBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final EmptyStateLargeView errorContainer;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    public final ProgressBar progressContainer;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final StateFlipViewGroup stateFlipper;

    @NonNull
    public final WebView webview;

    private AuthYandexAcquireWebviewBinding(@NonNull LinearLayout linearLayout, @NonNull TopBarDefault topBarDefault, @NonNull EmptyStateLargeView emptyStateLargeView, @NonNull LinearLayout linearLayout2, @NonNull ProgressBar progressBar, @NonNull StateFlipViewGroup stateFlipViewGroup, @NonNull WebView webView) {
        this.rootView = linearLayout;
        this.appBar = topBarDefault;
        this.errorContainer = emptyStateLargeView;
        this.parent = linearLayout2;
        this.progressContainer = progressBar;
        this.stateFlipper = stateFlipViewGroup;
        this.webview = webView;
    }

    @NonNull
    public static AuthYandexAcquireWebviewBinding bind(@NonNull View view) {
        int i3 = C26106R.id.appBar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.error_container;
            EmptyStateLargeView emptyStateLargeView = (EmptyStateLargeView) ViewBindings.m41259a(view, i3);
            if (emptyStateLargeView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i3 = C26106R.id.progress_container;
                ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                if (progressBar != null) {
                    i3 = C26106R.id.stateFlipper;
                    StateFlipViewGroup stateFlipViewGroup = (StateFlipViewGroup) ViewBindings.m41259a(view, i3);
                    if (stateFlipViewGroup != null) {
                        i3 = C26106R.id.webview;
                        WebView webView = (WebView) ViewBindings.m41259a(view, i3);
                        if (webView != null) {
                            return new AuthYandexAcquireWebviewBinding(linearLayout, topBarDefault, emptyStateLargeView, linearLayout, progressBar, stateFlipViewGroup, webView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthYandexAcquireWebviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthYandexAcquireWebviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_yandex_acquire_webview, viewGroup, false);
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
