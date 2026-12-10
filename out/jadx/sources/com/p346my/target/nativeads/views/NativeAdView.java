package com.p346my.target.nativeads.views;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17795f9;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.C17692R;
import com.p346my.target.C17881ka;
import com.p346my.target.C17888l0;
import com.p346my.target.common.NavigationType;
import com.p346my.target.common.views.StarsRatingView;
import com.p346my.target.nativeads.banners.NativePromoBanner;
import com.p346my.target.nativeads.banners.NativePromoCard;
import com.p346my.target.nativeads.constants.NativeAdColor;
import com.p346my.target.nativeads.factories.NativeViewsFactory;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class NativeAdView extends ViewGroup {

    @NonNull
    private final TextView advertTextView;
    private final int advertisingLabelLeftMargin;

    @NonNull
    private final TextView ageTextView;

    @Nullable
    private PromoCardRecyclerView.PromoCardAdapter cardAdapter;

    @NonNull
    private final LinearLayout centerLayout;

    @NonNull
    private final Button ctaButton;
    private final int ctaHeight;

    @NonNull
    private final TextView descriptionTextView;

    @NonNull
    private final TextView disclaimerTextView;

    @NonNull
    private final IconAdView iconAdView;
    private final int iconDimensions;
    private final int innerMargins;

    @Nullable
    private MediaAdView mediaAdView;

    @Nullable
    private PromoCardRecyclerView promoCardRecyclerView;
    private final int ratingHeight;

    @NonNull
    private final LinearLayout ratingLayout;

    @NonNull
    private final StarsRatingView ratingView;
    private final int smallMargin;

    @NonNull
    private final TextView titleTextView;

    @NonNull
    private final LinearLayout topLayout;

    @NonNull
    private final TextView urlTextView;
    private final boolean useExtendedCard;

    @NonNull
    private final TextView votesTextView;

    public NativeAdView(@NonNull Context context) {
        this(context, null);
    }

    public NativeAdView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NativeAdView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, false, -1.0f, -1);
    }

    public NativeAdView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3, boolean z2, float f3, int i4) {
        View view;
        super(context, attributeSet, i3);
        this.useExtendedCard = z2;
        C17888l0 c17888l0 = new C17888l0(context);
        this.ageTextView = c17888l0;
        TextView textView = new TextView(context);
        this.advertTextView = textView;
        IconAdView iconAdView = NativeViewsFactory.getIconAdView(context);
        this.iconAdView = iconAdView;
        TextView textView2 = new TextView(context);
        this.titleTextView = textView2;
        TextView textView3 = new TextView(context);
        this.urlTextView = textView3;
        TextView textView4 = new TextView(context);
        this.descriptionTextView = textView4;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.ratingView = starsRatingView;
        TextView textView5 = new TextView(context);
        this.votesTextView = textView5;
        TextView textView6 = new TextView(context);
        this.disclaimerTextView = textView6;
        Button button = new Button(context);
        this.ctaButton = button;
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        LinearLayout linearLayout = new LinearLayout(context);
        this.centerLayout = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.topLayout = linearLayout2;
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.ratingLayout = linearLayout3;
        setId(C17692R.id.nativeads_ad_view);
        textView.setId(C17692R.id.nativeads_advertising);
        textView2.setId(C17692R.id.nativeads_title);
        textView4.setId(C17692R.id.nativeads_description);
        starsRatingView.setId(C17692R.id.nativeads_rating);
        textView3.setId(C17692R.id.nativeads_domain);
        textView6.setId(C17692R.id.nativeads_disclaimer);
        button.setId(C17692R.id.nativeads_call_to_action);
        iconAdView.setId(C17692R.id.nativeads_icon);
        c17888l0.setId(C17692R.id.nativeads_age_restrictions);
        textView5.setId(C17692R.id.nativeads_votes);
        starsRatingView.setId(C17692R.id.nativeads_rating);
        C17881ka.m117172b(textView5, "votes_text");
        int iM117183b = c17881kaM117180e.m117183b(4);
        setPadding(iM117183b, iM117183b, iM117183b, c17881kaM117180e.m117183b(8));
        this.smallMargin = c17881kaM117180e.m117183b(8);
        this.advertisingLabelLeftMargin = c17881kaM117180e.m117183b(9);
        this.iconDimensions = c17881kaM117180e.m117183b(54);
        this.ratingHeight = c17881kaM117180e.m117183b(12);
        int iM117183b2 = c17881kaM117180e.m117183b(10);
        this.ctaHeight = c17881kaM117180e.m117183b(40);
        this.innerMargins = c17881kaM117180e.m117183b(4);
        c17888l0.setId(C17692R.id.nativeads_age_restrictions);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(1, -13421773);
        int iM117183b3 = c17881kaM117180e.m117183b(2);
        c17888l0.setBackgroundDrawable(gradientDrawable);
        c17888l0.setGravity(17);
        c17888l0.setPadding(iM117183b3, 0, 0, 0);
        button.setPadding(iM117183b2, 0, iM117183b2, 0);
        button.setMaxEms(8);
        button.setLines(1);
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setTransformationMethod(null);
        C17881ka.m117161a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{0, 0});
        gradientDrawable2.setStroke(c17881kaM117180e.m117182a(1.5f), NativeAdColor.STANDARD_BLUE);
        gradientDrawable2.setCornerRadius(c17881kaM117180e.m117183b(1));
        GradientDrawable gradientDrawable3 = new GradientDrawable(orientation, new int[]{NativeAdColor.BACKGROUND_TOUCH, NativeAdColor.BACKGROUND_TOUCH});
        gradientDrawable3.setStroke(c17881kaM117180e.m117182a(1.5f), NativeAdColor.STANDARD_BLUE);
        gradientDrawable3.setCornerRadius(c17881kaM117180e.m117183b(1));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable3);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable2);
        button.setBackgroundDrawable(stateListDrawable);
        setClickable(true);
        Context context2 = getContext();
        if (z2) {
            PromoCardRecyclerView promoCardRecyclerView = NativeViewsFactory.getPromoCardRecyclerView(f3, i4, context2);
            this.promoCardRecyclerView = promoCardRecyclerView;
            promoCardRecyclerView.setId(C17692R.id.nativeads_media_view);
            view = this.promoCardRecyclerView;
        } else {
            MediaAdView mediaAdView = NativeViewsFactory.getMediaAdView(context2);
            this.mediaAdView = mediaAdView;
            mediaAdView.setId(C17692R.id.nativeads_media_view);
            view = this.mediaAdView;
        }
        addView(view);
        addView(iconAdView);
        addView(button);
        addView(linearLayout);
        addView(linearLayout2);
        linearLayout2.addView(c17888l0);
        linearLayout2.addView(textView);
        linearLayout.addView(textView2);
        linearLayout.addView(textView3);
        linearLayout.addView(linearLayout3);
        linearLayout3.addView(starsRatingView);
        linearLayout3.addView(textView5);
        addView(textView4);
        addView(textView6);
        updateDefaultParams();
        AbstractC17795f9.m116799e();
    }

    private void setText(@Nullable String str, @NonNull TextView textView) {
        int i3;
        if (TextUtils.isEmpty(str)) {
            i3 = 8;
        } else {
            textView.setText(str);
            i3 = 0;
        }
        textView.setVisibility(i3);
    }

    private void updateDefaultParams() {
        this.ageTextView.setTextColor(NativeAdColor.STANDARD_GREY);
        this.ageTextView.setBackgroundColor(0);
        this.ageTextView.setLines(1);
        TextView textView = this.ageTextView;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.ageTextView.setTextSize(2, 10.0f);
        this.advertTextView.setTextSize(2, 12.0f);
        this.advertTextView.setTextColor(NativeAdColor.STANDARD_GREY);
        this.advertTextView.setLines(1);
        this.advertTextView.setEllipsize(truncateAt);
        this.advertTextView.setPadding(this.advertisingLabelLeftMargin, 0, 0, 0);
        this.titleTextView.setTextColor(-16777216);
        this.titleTextView.setTextSize(2, 16.0f);
        this.titleTextView.setTypeface(null, 1);
        this.titleTextView.setLines(1);
        this.titleTextView.setEllipsize(truncateAt);
        this.urlTextView.setTextColor(NativeAdColor.STANDARD_GREY);
        this.urlTextView.setTextSize(2, 14.0f);
        this.urlTextView.setLines(1);
        this.urlTextView.setIncludeFontPadding(false);
        this.urlTextView.setEllipsize(truncateAt);
        this.descriptionTextView.setTextColor(-16777216);
        this.descriptionTextView.setTextSize(2, 15.0f);
        this.descriptionTextView.setMaxLines(3);
        this.descriptionTextView.setEllipsize(truncateAt);
        this.votesTextView.setTextColor(NativeAdColor.STANDARD_GREY);
        this.votesTextView.setTextSize(2, 12.0f);
        this.votesTextView.setLines(1);
        this.votesTextView.setEllipsize(truncateAt);
        this.votesTextView.setPadding(this.innerMargins, 0, 0, 0);
        this.disclaimerTextView.setTextColor(NativeAdColor.STANDARD_GREY);
        this.disclaimerTextView.setTextSize(2, 12.0f);
        this.disclaimerTextView.setMaxLines(2);
        this.disclaimerTextView.setEllipsize(truncateAt);
        this.ctaButton.setTextColor(NativeAdColor.STANDARD_BLUE);
        this.ctaButton.setLines(1);
        this.ctaButton.setTextSize(2, 16.0f);
        this.ctaButton.setEllipsize(truncateAt);
        this.ratingView.setStarSize(this.ratingHeight);
        this.centerLayout.setOrientation(1);
        this.topLayout.setOrientation(0);
        this.topLayout.setGravity(16);
        this.ratingLayout.setOrientation(0);
        this.ratingLayout.setGravity(16);
    }

    @NonNull
    private PromoCardRecyclerView.PromoCardAdapter useAdapter(@NonNull List<NativePromoCard> list) {
        if (this.cardAdapter == null) {
            this.cardAdapter = new PromoCardRecyclerView.PromoCardAdapter() { // from class: com.my.target.nativeads.views.NativeAdView.1
                @Override // com.my.target.nativeads.views.PromoCardRecyclerView.PromoCardAdapter
                @NonNull
                public PromoCardView getPromoCardView() {
                    return NativeViewsFactory.getNativeAdCardView(NativeAdView.this.getContext());
                }
            };
        }
        this.cardAdapter.setCards(list);
        return this.cardAdapter;
    }

    @NonNull
    public TextView getAdvertisingTextView() {
        return this.advertTextView;
    }

    @NonNull
    public TextView getAgeRestrictionTextView() {
        return this.ageTextView;
    }

    @NonNull
    public Button getCtaButtonView() {
        return this.ctaButton;
    }

    @NonNull
    public TextView getDescriptionTextView() {
        return this.descriptionTextView;
    }

    @NonNull
    public TextView getDisclaimerTextView() {
        return this.disclaimerTextView;
    }

    @NonNull
    public TextView getDomainOrCategoryTextView() {
        return this.urlTextView;
    }

    @NonNull
    public IconAdView getIconImageView() {
        return this.iconAdView;
    }

    @Nullable
    public MediaAdView getMediaAdView() {
        return this.mediaAdView;
    }

    @Nullable
    public PromoCardRecyclerView getPromoCardRecyclerView() {
        return this.promoCardRecyclerView;
    }

    @NonNull
    public StarsRatingView getStarsRatingView() {
        return this.ratingView;
    }

    @NonNull
    public TextView getTitleTextView() {
        return this.titleTextView;
    }

    @NonNull
    public TextView getVotesTextView() {
        return this.votesTextView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        PromoCardRecyclerView promoCardRecyclerView;
        int paddingLeft = getPaddingLeft();
        C17881ka.m117176c(this.topLayout, getPaddingTop(), paddingLeft);
        int iM117158a = C17881ka.m117158a(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight());
        int bottom = this.topLayout.getBottom() + this.innerMargins;
        C17881ka.m117176c(this.iconAdView, ((iM117158a - this.iconAdView.getMeasuredHeight()) / 2) + bottom, paddingLeft);
        C17881ka.m117176c(this.centerLayout, ((iM117158a - this.centerLayout.getMeasuredHeight()) / 2) + bottom, C17881ka.m117158a(this.iconAdView.getRight() + this.innerMargins, paddingLeft));
        int i7 = bottom + iM117158a;
        int bottom2 = this.smallMargin + i7;
        if (this.useExtendedCard && (promoCardRecyclerView = this.promoCardRecyclerView) != null) {
            C17881ka.m117176c(promoCardRecyclerView, i7 + this.innerMargins, paddingLeft);
            return;
        }
        C17881ka.m117176c(this.mediaAdView, bottom2, paddingLeft);
        int iM117158a2 = C17881ka.m117158a(this.descriptionTextView.getMeasuredHeight(), this.ctaButton.getMeasuredHeight());
        MediaAdView mediaAdView = this.mediaAdView;
        if (mediaAdView != null) {
            bottom2 = mediaAdView.getBottom();
        }
        int paddingBottom = bottom2 + getPaddingBottom();
        int measuredHeight = ((iM117158a2 - this.descriptionTextView.getMeasuredHeight()) / 2) + paddingBottom;
        int measuredHeight2 = ((iM117158a2 - this.ctaButton.getMeasuredHeight()) / 2) + paddingBottom;
        C17881ka.m117176c(this.descriptionTextView, measuredHeight, paddingLeft);
        C17881ka.m117170b(this.ctaButton, measuredHeight2, getMeasuredWidth() - getPaddingRight());
        C17881ka.m117176c(this.disclaimerTextView, paddingBottom + iM117158a2 + this.smallMargin, paddingLeft);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int measuredHeight;
        int paddingBottom;
        PromoCardRecyclerView promoCardRecyclerView;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        C17881ka.m117162a(this.topLayout, paddingLeft - this.advertisingLabelLeftMargin, paddingTop, Integer.MIN_VALUE);
        this.iconAdView.measure(View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE));
        C17881ka.m117162a(this.centerLayout, (paddingLeft - this.iconAdView.getMeasuredWidth()) - this.innerMargins, (paddingTop - this.topLayout.getMeasuredHeight()) - this.smallMargin, Integer.MIN_VALUE);
        if (!this.useExtendedCard || (promoCardRecyclerView = this.promoCardRecyclerView) == null) {
            MediaAdView mediaAdView = this.mediaAdView;
            if (mediaAdView != null) {
                mediaAdView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE));
                this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.ctaHeight, 1073741824));
                C17881ka.m117162a(this.descriptionTextView, (paddingLeft - this.ctaButton.getMeasuredWidth()) - this.innerMargins, paddingTop, Integer.MIN_VALUE);
                C17881ka.m117162a(this.disclaimerTextView, paddingLeft, paddingTop, Integer.MIN_VALUE);
                size2 = this.topLayout.getMeasuredHeight() + this.innerMargins + C17881ka.m117158a(this.centerLayout.getMeasuredHeight(), this.iconAdView.getMeasuredHeight()) + this.mediaAdView.getMeasuredHeight() + this.smallMargin + getPaddingBottom() + C17881ka.m117158a(this.descriptionTextView.getMeasuredHeight(), this.ctaButton.getMeasuredHeight()) + getPaddingTop() + getPaddingBottom();
                int measuredHeight2 = this.disclaimerTextView.getVisibility() == 0 ? this.disclaimerTextView.getMeasuredHeight() : 0;
                if (measuredHeight2 > 0) {
                    measuredHeight = size2 + measuredHeight2;
                    paddingBottom = this.smallMargin;
                }
            }
            setMeasuredDimension(size, size2);
        }
        promoCardRecyclerView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE));
        measuredHeight = this.topLayout.getMeasuredHeight() + this.innerMargins + C17881ka.m117158a(this.centerLayout.getMeasuredHeight(), this.iconAdView.getMeasuredHeight()) + this.promoCardRecyclerView.getMeasuredHeight() + getPaddingTop();
        paddingBottom = getPaddingBottom();
        size2 = measuredHeight + paddingBottom;
        setMeasuredDimension(size, size2);
    }

    public void setupView(@Nullable NativePromoBanner nativePromoBanner) {
        if (nativePromoBanner == null) {
            return;
        }
        AbstractC17864ja.m117087a("NativeAdView: Setup banner");
        if (nativePromoBanner.getIcon() != null) {
            this.iconAdView.setVisibility(0);
        } else {
            this.iconAdView.setVisibility(8);
        }
        if (!this.useExtendedCard || this.promoCardRecyclerView == null) {
            setText(nativePromoBanner.getCtaText(), this.ctaButton);
        } else {
            this.ctaButton.setVisibility(8);
            this.disclaimerTextView.setVisibility(8);
            this.promoCardRecyclerView.setPromoCardAdapter(useAdapter(nativePromoBanner.getCards()));
        }
        if (NavigationType.WEB.equals(nativePromoBanner.getNavigationType())) {
            if (!this.useExtendedCard) {
                this.ratingView.setVisibility(8);
                this.votesTextView.setVisibility(8);
                setText(nativePromoBanner.getDomain(), this.urlTextView);
            }
        } else if ("store".equals(nativePromoBanner.getNavigationType())) {
            String category = nativePromoBanner.getCategory();
            String subCategory = nativePromoBanner.getSubCategory();
            String str = "";
            if (!TextUtils.isEmpty(category)) {
                str = "" + category;
                if (!TextUtils.isEmpty(subCategory)) {
                    str = str + ", ";
                }
            }
            if (!TextUtils.isEmpty(subCategory)) {
                str = str + subCategory;
            }
            C17881ka.m117172b(this.urlTextView, "category_text");
            setText(str, this.urlTextView);
            if (nativePromoBanner.getRating() > 0.0f && nativePromoBanner.getRating() <= 5.0f) {
                this.ratingView.setVisibility(0);
                if (nativePromoBanner.getVotes() > 0) {
                    setText(String.valueOf(nativePromoBanner.getVotes()), this.votesTextView);
                } else {
                    this.votesTextView.setVisibility(8);
                }
                this.ratingView.setRating(nativePromoBanner.getRating());
            }
        }
        setText(nativePromoBanner.getDisclaimer(), this.disclaimerTextView);
        setText(nativePromoBanner.getTitle(), this.titleTextView);
        setText(nativePromoBanner.getDescription(), this.descriptionTextView);
        setText(nativePromoBanner.getAdvertisingLabel(), this.advertTextView);
        setText(nativePromoBanner.getAgeRestrictions(), this.ageTextView);
    }
}
