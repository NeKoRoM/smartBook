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
import com.p346my.target.nativeads.banners.NativeBanner;
import com.p346my.target.nativeads.constants.NativeAdColor;

/* JADX INFO: loaded from: classes10.dex */
public class NativeBannerAdView extends ViewGroup {
    private final int adChoicesHeight;

    @NonNull
    private final TextView advertTextView;
    private final int advertisingLabelLeftMargin;

    @NonNull
    private final TextView ageTextView;

    @NonNull
    private final LinearLayout centerLayout;

    @NonNull
    private final Button ctaButton;
    private final int ctaHeight;

    @NonNull
    private final TextView disclaimerTextView;

    @NonNull
    private final IconAdView iconAdView;
    private final int iconDimensions;
    private final int innerMargins;

    @NonNull
    private final StarsRatingView ratingView;
    private final int smallMargin;

    @NonNull
    private final TextView titleTextView;

    @NonNull
    private final LinearLayout topLayout;

    @NonNull
    private final TextView urlTextView;

    @NonNull
    private final TextView votesTextView;

    public NativeBannerAdView(@NonNull Context context) {
        this(context, null);
    }

    public NativeBannerAdView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NativeBannerAdView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        C17888l0 c17888l0 = new C17888l0(context);
        this.ageTextView = c17888l0;
        TextView textView = new TextView(context);
        this.advertTextView = textView;
        IconAdView iconAdView = new IconAdView(context);
        this.iconAdView = iconAdView;
        TextView textView2 = new TextView(context);
        this.titleTextView = textView2;
        TextView textView3 = new TextView(context);
        this.urlTextView = textView3;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.ratingView = starsRatingView;
        TextView textView4 = new TextView(context);
        this.votesTextView = textView4;
        TextView textView5 = new TextView(context);
        this.disclaimerTextView = textView5;
        Button button = new Button(context);
        this.ctaButton = button;
        LinearLayout linearLayout = new LinearLayout(context);
        this.centerLayout = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.topLayout = linearLayout2;
        LinearLayout linearLayout3 = new LinearLayout(context);
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        setId(C17692R.id.nativeads_ad_view);
        c17888l0.setId(C17692R.id.nativeads_age_restrictions);
        textView.setId(C17692R.id.nativeads_advertising);
        iconAdView.setId(C17692R.id.nativeads_icon);
        textView2.setId(C17692R.id.nativeads_title);
        textView3.setId(C17692R.id.nativeads_domain);
        starsRatingView.setId(C17692R.id.nativeads_rating);
        textView4.setId(C17692R.id.nativeads_votes);
        textView5.setId(C17692R.id.nativeads_disclaimer);
        button.setId(C17692R.id.nativeads_call_to_action);
        C17881ka.m117172b(textView4, "votes_text");
        int iM117183b = c17881kaM117180e.m117183b(4);
        setPadding(iM117183b, iM117183b, iM117183b, iM117183b);
        this.smallMargin = c17881kaM117180e.m117183b(2);
        int iM117183b2 = c17881kaM117180e.m117183b(4);
        this.advertisingLabelLeftMargin = iM117183b2;
        this.iconDimensions = c17881kaM117180e.m117183b(54);
        this.adChoicesHeight = c17881kaM117180e.m117183b(20);
        int iM117183b3 = c17881kaM117180e.m117183b(12);
        int iM117183b4 = c17881kaM117180e.m117183b(10);
        this.ctaHeight = c17881kaM117180e.m117183b(40);
        this.innerMargins = c17881kaM117180e.m117183b(4);
        button.setPadding(iM117183b4, 0, iM117183b4, 0);
        button.setTransformationMethod(null);
        button.setMaxEms(8);
        button.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        button.setEllipsize(truncateAt);
        button.setTextColor(NativeAdColor.STANDARD_BLUE);
        button.setTextSize(2, 16.0f);
        C17881ka.m117161a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{0, 0});
        gradientDrawable.setStroke(c17881kaM117180e.m117182a(1.5f), NativeAdColor.STANDARD_BLUE);
        gradientDrawable.setCornerRadius(c17881kaM117180e.m117183b(2));
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{NativeAdColor.BACKGROUND_TOUCH, NativeAdColor.BACKGROUND_TOUCH});
        gradientDrawable2.setStroke(c17881kaM117180e.m117182a(1.5f), NativeAdColor.STANDARD_BLUE);
        gradientDrawable2.setCornerRadius(c17881kaM117180e.m117183b(2));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        button.setBackground(stateListDrawable);
        setClickable(true);
        c17888l0.setTextColor(NativeAdColor.STANDARD_GREY);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(0);
        gradientDrawable3.setStroke(1, -13421773);
        int iM117183b5 = c17881kaM117180e.m117183b(2);
        c17888l0.setBackgroundDrawable(gradientDrawable3);
        c17888l0.setGravity(17);
        c17888l0.setPadding(iM117183b5, 0, 0, 0);
        c17888l0.setBackgroundColor(0);
        c17888l0.setMaxEms(10);
        c17888l0.setLines(1);
        c17888l0.setTextSize(2, 10.0f);
        textView.setTextSize(2, 10.0f);
        textView.setTextColor(NativeAdColor.STANDARD_GREY);
        textView.setLines(1);
        textView.setEllipsize(truncateAt);
        textView.setPadding(iM117183b2, 0, 0, 0);
        textView2.setTextColor(-16777216);
        textView2.setTextSize(2, 16.0f);
        textView2.setTypeface(null, 1);
        textView2.setMaxLines(2);
        textView2.setEllipsize(truncateAt);
        textView3.setTextColor(NativeAdColor.STANDARD_GREY);
        textView3.setTextSize(2, 14.0f);
        textView3.setLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setIncludeFontPadding(false);
        textView4.setTextColor(NativeAdColor.STANDARD_GREY);
        textView4.setTextSize(2, 12.0f);
        textView4.setLines(1);
        textView4.setEllipsize(truncateAt);
        textView4.setPadding(c17881kaM117180e.m117183b(4), 0, 0, 0);
        textView5.setTextColor(NativeAdColor.STANDARD_GREY);
        textView5.setTextSize(2, 12.0f);
        textView5.setMaxLines(2);
        textView5.setEllipsize(truncateAt);
        starsRatingView.setStarSize(iM117183b3);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        addView(iconAdView);
        addView(button);
        addView(linearLayout);
        addView(linearLayout2);
        linearLayout2.addView(c17888l0);
        linearLayout2.addView(textView);
        linearLayout.addView(textView2);
        linearLayout.addView(linearLayout3);
        linearLayout.addView(textView5);
        linearLayout3.addView(textView3);
        linearLayout3.addView(starsRatingView);
        linearLayout3.addView(textView4);
        AbstractC17795f9.m116800f();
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
    public TextView getDisclaimerTextView() {
        return this.disclaimerTextView;
    }

    @NonNull
    public TextView getDomainTextView() {
        return this.urlTextView;
    }

    @NonNull
    public IconAdView getIconImageView() {
        return this.iconAdView;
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
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        C17881ka.m117176c(this.topLayout, paddingTop, paddingLeft);
        int iM117158a = C17881ka.m117158a(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight(), this.ctaButton.getMeasuredHeight());
        int bottom = this.topLayout.getBottom() + this.innerMargins;
        int iM117158a2 = ((C17881ka.m117158a(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight()) - this.ctaButton.getMeasuredHeight()) / 2) + this.topLayout.getMeasuredHeight();
        int i7 = this.adChoicesHeight;
        if (iM117158a2 < i7) {
            bottom = paddingTop + i7;
        }
        C17881ka.m117176c(this.iconAdView, ((iM117158a - this.iconAdView.getMeasuredHeight()) / 2) + bottom, paddingLeft);
        C17881ka.m117170b(this.ctaButton, ((iM117158a - this.ctaButton.getMeasuredHeight()) / 2) + bottom, getMeasuredWidth() - getPaddingRight());
        C17881ka.m117176c(this.centerLayout, bottom + ((iM117158a - this.centerLayout.getMeasuredHeight()) / 2), C17881ka.m117158a(this.iconAdView.getRight() + this.innerMargins, paddingLeft));
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        C17881ka.m117162a(this.topLayout, paddingLeft - this.advertisingLabelLeftMargin, paddingTop, Integer.MIN_VALUE);
        this.iconAdView.measure(View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE));
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.ctaHeight, 1073741824));
        C17881ka.m117162a(this.centerLayout, ((paddingLeft - this.iconAdView.getMeasuredWidth()) - this.ctaButton.getMeasuredWidth()) - (this.innerMargins * 2), (paddingTop - this.topLayout.getMeasuredHeight()) - this.smallMargin, Integer.MIN_VALUE);
        int measuredHeight = this.topLayout.getMeasuredHeight() + this.innerMargins;
        int iM117158a = ((C17881ka.m117158a(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight()) - this.ctaButton.getMeasuredHeight()) / 2) + this.topLayout.getMeasuredHeight();
        int i5 = this.adChoicesHeight;
        if (iM117158a < i5) {
            measuredHeight = i5;
        }
        setMeasuredDimension(size, measuredHeight + C17881ka.m117158a(this.centerLayout.getMeasuredHeight(), this.iconAdView.getMeasuredHeight(), this.ctaButton.getMeasuredHeight()) + getPaddingTop() + getPaddingBottom());
    }

    public void setupView(@Nullable NativeBanner nativeBanner) {
        View view;
        if (nativeBanner == null) {
            return;
        }
        AbstractC17864ja.m117087a("NativeBannerAdView: Setup banner");
        if (nativeBanner.getIcon() != null) {
            this.iconAdView.setVisibility(0);
        } else {
            this.iconAdView.setVisibility(8);
        }
        if (!NavigationType.WEB.equals(nativeBanner.getNavigationType())) {
            if ("store".equals(nativeBanner.getNavigationType())) {
                if (nativeBanner.getRating() <= 0.0f || nativeBanner.getRating() > 5.0f) {
                    view = this.ratingView;
                } else {
                    this.ratingView.setRating(nativeBanner.getRating());
                    this.ratingView.setVisibility(0);
                    setText(String.valueOf(nativeBanner.getVotes()), this.votesTextView);
                    this.urlTextView.setVisibility(8);
                    if (nativeBanner.getVotes() > 0) {
                        this.votesTextView.setVisibility(0);
                    } else {
                        this.votesTextView.setVisibility(8);
                    }
                    C17881ka.m117172b(this.votesTextView, "votes_text");
                }
            }
            setText(nativeBanner.getTitle(), this.titleTextView);
            setText(nativeBanner.getAdvertisingLabel(), this.advertTextView);
            setText(nativeBanner.getCtaText(), this.ctaButton);
            setText(nativeBanner.getAgeRestrictions(), this.ageTextView);
            setText(nativeBanner.getDisclaimer(), this.disclaimerTextView);
        }
        setText(nativeBanner.getDomain(), this.urlTextView);
        this.ratingView.setVisibility(8);
        view = this.votesTextView;
        view.setVisibility(8);
        setText(nativeBanner.getTitle(), this.titleTextView);
        setText(nativeBanner.getAdvertisingLabel(), this.advertTextView);
        setText(nativeBanner.getCtaText(), this.ctaButton);
        setText(nativeBanner.getAgeRestrictions(), this.ageTextView);
        setText(nativeBanner.getDisclaimer(), this.disclaimerTextView);
    }
}
