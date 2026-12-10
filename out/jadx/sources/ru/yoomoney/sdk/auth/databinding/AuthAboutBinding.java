package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonInverseView;
import ru.yoomoney.sdk.gui.widget.headline.HeadlineSecondaryLargeView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle1View;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_tag.ItemImageTagView;

/* JADX INFO: loaded from: classes14.dex */
public final class AuthAboutBinding implements ViewBinding {

    @NonNull
    public final TopBarDefault appBar;

    @NonNull
    public final HeadlineSecondaryLargeView appLinks;

    @NonNull
    public final Group appLinksGroup;

    @NonNull
    public final PrimaryButtonInverseView bannerButton;

    @NonNull
    public final CardView bannerCard;

    @NonNull
    public final HeadlineSecondaryLargeView headlineLinks;

    @NonNull
    public final HeadlineSecondaryLargeView headlineMore;

    @NonNull
    public final ConstraintLayout parent;

    @NonNull
    private final CoordinatorLayout rootView;

    @NonNull
    public final TextBodyView textBlock;

    @NonNull
    public final TextBodyView textBlockMore;

    @NonNull
    public final TextTitle1View title;

    @NonNull
    public final ItemImageTagView yoomoneyAppLink;

    @NonNull
    public final ItemIconView yoomoneyLink;

    private AuthAboutBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TopBarDefault topBarDefault, @NonNull HeadlineSecondaryLargeView headlineSecondaryLargeView, @NonNull Group group, @NonNull PrimaryButtonInverseView primaryButtonInverseView, @NonNull CardView cardView, @NonNull HeadlineSecondaryLargeView headlineSecondaryLargeView2, @NonNull HeadlineSecondaryLargeView headlineSecondaryLargeView3, @NonNull ConstraintLayout constraintLayout, @NonNull TextBodyView textBodyView, @NonNull TextBodyView textBodyView2, @NonNull TextTitle1View textTitle1View, @NonNull ItemImageTagView itemImageTagView, @NonNull ItemIconView itemIconView) {
        this.rootView = coordinatorLayout;
        this.appBar = topBarDefault;
        this.appLinks = headlineSecondaryLargeView;
        this.appLinksGroup = group;
        this.bannerButton = primaryButtonInverseView;
        this.bannerCard = cardView;
        this.headlineLinks = headlineSecondaryLargeView2;
        this.headlineMore = headlineSecondaryLargeView3;
        this.parent = constraintLayout;
        this.textBlock = textBodyView;
        this.textBlockMore = textBodyView2;
        this.title = textTitle1View;
        this.yoomoneyAppLink = itemImageTagView;
        this.yoomoneyLink = itemIconView;
    }

    @NonNull
    public static AuthAboutBinding bind(@NonNull View view) {
        int i3 = C26106R.id.app_bar;
        TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
        if (topBarDefault != null) {
            i3 = C26106R.id.app_links;
            HeadlineSecondaryLargeView headlineSecondaryLargeView = (HeadlineSecondaryLargeView) ViewBindings.m41259a(view, i3);
            if (headlineSecondaryLargeView != null) {
                i3 = C26106R.id.app_links_group;
                Group group = (Group) ViewBindings.m41259a(view, i3);
                if (group != null) {
                    i3 = C26106R.id.banner_button;
                    PrimaryButtonInverseView primaryButtonInverseView = (PrimaryButtonInverseView) ViewBindings.m41259a(view, i3);
                    if (primaryButtonInverseView != null) {
                        i3 = C26106R.id.banner_card;
                        CardView cardView = (CardView) ViewBindings.m41259a(view, i3);
                        if (cardView != null) {
                            i3 = C26106R.id.headline_links;
                            HeadlineSecondaryLargeView headlineSecondaryLargeView2 = (HeadlineSecondaryLargeView) ViewBindings.m41259a(view, i3);
                            if (headlineSecondaryLargeView2 != null) {
                                i3 = C26106R.id.headline_more;
                                HeadlineSecondaryLargeView headlineSecondaryLargeView3 = (HeadlineSecondaryLargeView) ViewBindings.m41259a(view, i3);
                                if (headlineSecondaryLargeView3 != null) {
                                    i3 = C26106R.id.parent;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(view, i3);
                                    if (constraintLayout != null) {
                                        i3 = C26106R.id.text_block;
                                        TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(view, i3);
                                        if (textBodyView != null) {
                                            i3 = C26106R.id.text_block_more;
                                            TextBodyView textBodyView2 = (TextBodyView) ViewBindings.m41259a(view, i3);
                                            if (textBodyView2 != null) {
                                                i3 = C26106R.id.title;
                                                TextTitle1View textTitle1View = (TextTitle1View) ViewBindings.m41259a(view, i3);
                                                if (textTitle1View != null) {
                                                    i3 = C26106R.id.yoomoney_app_link;
                                                    ItemImageTagView itemImageTagView = (ItemImageTagView) ViewBindings.m41259a(view, i3);
                                                    if (itemImageTagView != null) {
                                                        i3 = C26106R.id.yoomoney_link;
                                                        ItemIconView itemIconView = (ItemIconView) ViewBindings.m41259a(view, i3);
                                                        if (itemIconView != null) {
                                                            return new AuthAboutBinding((CoordinatorLayout) view, topBarDefault, headlineSecondaryLargeView, group, primaryButtonInverseView, cardView, headlineSecondaryLargeView2, headlineSecondaryLargeView3, constraintLayout, textBodyView, textBodyView2, textTitle1View, itemImageTagView, itemIconView);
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
    public static AuthAboutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AuthAboutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.auth_about, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
