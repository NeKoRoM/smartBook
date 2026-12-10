package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.PrimaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.SecondaryButtonView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;
import ru.yoomoney.sdk.gui.widget.state_screen.EmptyStateLargeView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentAuxTokenIssueBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final ImageView avatar;

    @NonNull
    public final ImageView close;

    @NonNull
    public final ConstraintLayout contentContainer;

    @NonNull
    public final EmptyStateLargeView errorContainer;

    @NonNull
    public final PrimaryButtonView primaryAction;

    @NonNull
    public final ProgressBar progressContainer;

    @NonNull
    public final FrameLayout root;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final SecondaryButtonView secondaryAction;

    @NonNull
    public final StateFlipViewGroup stateFlipper;

    @NonNull
    public final TextBodyView subtitle;

    @NonNull
    public final TextTitle1View title;

    @NonNull
    public final TextView userName;

    private FragmentAuxTokenIssueBinding(@NonNull FrameLayout frameLayout, @NonNull TopBarDefault topBarDefault, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout, @NonNull EmptyStateLargeView emptyStateLargeView, @NonNull PrimaryButtonView primaryButtonView, @NonNull ProgressBar progressBar, @NonNull FrameLayout frameLayout2, @NonNull SecondaryButtonView secondaryButtonView, @NonNull StateFlipViewGroup stateFlipViewGroup, @NonNull TextBodyView textBodyView, @NonNull TextTitle1View textTitle1View, @NonNull TextView textView) {
        this.rootView = frameLayout;
        this.appBar = topBarDefault;
        this.avatar = imageView;
        this.close = imageView2;
        this.contentContainer = constraintLayout;
        this.errorContainer = emptyStateLargeView;
        this.primaryAction = primaryButtonView;
        this.progressContainer = progressBar;
        this.root = frameLayout2;
        this.secondaryAction = secondaryButtonView;
        this.stateFlipper = stateFlipViewGroup;
        this.subtitle = textBodyView;
        this.title = textTitle1View;
        this.userName = textView;
    }

    @NonNull
    public static FragmentAuxTokenIssueBinding bind(@NonNull View view) {
        int i3 = C26106R.id.appBar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.avatar;
            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView != null) {
                i3 = C26106R.id.close;
                ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                if (imageView2 != null) {
                    i3 = C26106R.id.content_container;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                    if (constraintLayout != null) {
                        i3 = C26106R.id.error_container;
                        EmptyStateLargeView emptyStateLargeView = (EmptyStateLargeView) ViewBindings.m41259a(view, i3);
                        if (emptyStateLargeView != null) {
                            i3 = C26106R.id.primaryAction;
                            PrimaryButtonView primaryButtonView = (PrimaryButtonView) ViewBindings.m41259a(view, i3);
                            if (primaryButtonView != null) {
                                i3 = C26106R.id.progress_container;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                if (progressBar != null) {
                                    FrameLayout frameLayout = (FrameLayout) view;
                                    i3 = C26106R.id.secondaryAction;
                                    SecondaryButtonView secondaryButtonView = (SecondaryButtonView) ViewBindings.m41259a(view, i3);
                                    if (secondaryButtonView != null) {
                                        i3 = C26106R.id.stateFlipper;
                                        StateFlipViewGroup stateFlipViewGroup = (StateFlipViewGroup) ViewBindings.m41259a(view, i3);
                                        if (stateFlipViewGroup != null) {
                                            i3 = C26106R.id.subtitle;
                                            TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                                            if (textBodyView != null) {
                                                i3 = C26106R.id.title;
                                                TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
                                                if (textTitle1View != null) {
                                                    i3 = C26106R.id.userName;
                                                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                                                    if (textView != null) {
                                                        return new FragmentAuxTokenIssueBinding(frameLayout, topBarDefault, imageView, imageView2, constraintLayout, emptyStateLargeView, primaryButtonView, progressBar, frameLayout, secondaryButtonView, stateFlipViewGroup, textBodyView, textTitle1View, textView);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static FragmentAuxTokenIssueBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentAuxTokenIssueBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.fragment_aux_token_issue, viewGroup, false);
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
