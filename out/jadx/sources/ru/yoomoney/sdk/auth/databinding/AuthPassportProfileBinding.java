package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.p464ui.FormSelectView;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;
import ru.yoomoney.sdk.gui.widget.headline.HeadlineSecondaryLargeView;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthPassportProfileBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final ImageView avatar;

    @NonNull
    public final ScrollView contentContainer;

    @NonNull
    public final FormSelectView email;

    @NonNull
    public final EmptyStateLargeView errorContainer;

    @NonNull
    public final FormSelectView name;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    public final FormSelectView password;

    @NonNull
    public final HeadlineSecondaryLargeView personalData;

    @NonNull
    public final FormSelectView phone;

    @NonNull
    public final ProgressBar progressContainer;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final HeadlineSecondaryLargeView security;

    @NonNull
    public final RecyclerView socialAccountRecyclerView;

    @NonNull
    public final HeadlineSecondaryLargeView socialAccountsTitle;

    @NonNull
    public final StateFlipViewGroup stateFlipper;

    private AuthPassportProfileBinding(@NonNull LinearLayout linearLayout, @NonNull TopBarDefault topBarDefault, @NonNull ImageView imageView, @NonNull ScrollView scrollView, @NonNull FormSelectView formSelectView, @NonNull EmptyStateLargeView emptyStateLargeView, @NonNull FormSelectView formSelectView2, @NonNull LinearLayout linearLayout2, @NonNull FormSelectView formSelectView3, @NonNull HeadlineSecondaryLargeView headlineSecondaryLargeView, @NonNull FormSelectView formSelectView4, @NonNull ProgressBar progressBar, @NonNull HeadlineSecondaryLargeView headlineSecondaryLargeView2, @NonNull RecyclerView recyclerView, @NonNull HeadlineSecondaryLargeView headlineSecondaryLargeView3, @NonNull StateFlipViewGroup stateFlipViewGroup) {
        this.rootView = linearLayout;
        this.appBar = topBarDefault;
        this.avatar = imageView;
        this.contentContainer = scrollView;
        this.email = formSelectView;
        this.errorContainer = emptyStateLargeView;
        this.name = formSelectView2;
        this.parent = linearLayout2;
        this.password = formSelectView3;
        this.personalData = headlineSecondaryLargeView;
        this.phone = formSelectView4;
        this.progressContainer = progressBar;
        this.security = headlineSecondaryLargeView2;
        this.socialAccountRecyclerView = recyclerView;
        this.socialAccountsTitle = headlineSecondaryLargeView3;
        this.stateFlipper = stateFlipViewGroup;
    }

    @NonNull
    public static AuthPassportProfileBinding bind(@NonNull View view) {
        int i3 = C26106R.id.appBar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.avatar;
            ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView != null) {
                i3 = C26106R.id.content_container;
                ScrollView scrollView = (ScrollView) ViewBindings.m41259a(view, i3);
                if (scrollView != null) {
                    i3 = C26106R.id.email;
                    FormSelectView formSelectView = (FormSelectView) ViewBindings.m41259a(view, i3);
                    if (formSelectView != null) {
                        i3 = C26106R.id.error_container;
                        EmptyStateLargeView emptyStateLargeView = (EmptyStateLargeView) ViewBindings.m41259a(view, i3);
                        if (emptyStateLargeView != null) {
                            i3 = C26106R.id.name;
                            FormSelectView formSelectView2 = (FormSelectView) ViewBindings.m41259a(view, i3);
                            if (formSelectView2 != null) {
                                LinearLayout linearLayout = (LinearLayout) view;
                                i3 = C26106R.id.password;
                                FormSelectView formSelectView3 = (FormSelectView) ViewBindings.m41259a(view, i3);
                                if (formSelectView3 != null) {
                                    i3 = C26106R.id.personal_data;
                                    HeadlineSecondaryLargeView headlineSecondaryLargeView = (HeadlineSecondaryLargeView) ViewBindings.m41259a(view, i3);
                                    if (headlineSecondaryLargeView != null) {
                                        i3 = C26106R.id.phone;
                                        FormSelectView formSelectView4 = (FormSelectView) ViewBindings.m41259a(view, i3);
                                        if (formSelectView4 != null) {
                                            i3 = C26106R.id.progress_container;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                            if (progressBar != null) {
                                                i3 = C26106R.id.security;
                                                HeadlineSecondaryLargeView headlineSecondaryLargeView2 = (HeadlineSecondaryLargeView) ViewBindings.m41259a(view, i3);
                                                if (headlineSecondaryLargeView2 != null) {
                                                    i3 = C26106R.id.social_account_recycler_view;
                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                                                    if (recyclerView != null) {
                                                        i3 = C26106R.id.socialAccountsTitle;
                                                        HeadlineSecondaryLargeView headlineSecondaryLargeView3 = (HeadlineSecondaryLargeView) ViewBindings.m41259a(view, i3);
                                                        if (headlineSecondaryLargeView3 != null) {
                                                            i3 = C26106R.id.stateFlipper;
                                                            StateFlipViewGroup stateFlipViewGroup = (StateFlipViewGroup) ViewBindings.m41259a(view, i3);
                                                            if (stateFlipViewGroup != null) {
                                                                return new AuthPassportProfileBinding(linearLayout, topBarDefault, imageView, scrollView, formSelectView, emptyStateLargeView, formSelectView2, linearLayout, formSelectView3, headlineSecondaryLargeView, formSelectView4, progressBar, headlineSecondaryLargeView2, recyclerView, headlineSecondaryLargeView3, stateFlipViewGroup);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static AuthPassportProfileBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthPassportProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_passport_profile, viewGroup, false);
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
