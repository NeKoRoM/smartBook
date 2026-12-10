package com.p346my.target.nativeads.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.C17881ka;
import com.p346my.target.C17995q9;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.views.StarsRatingView;
import com.p346my.target.nativeads.banners.NativeAppwallBanner;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class AppwallAdTeaserView extends RelativeLayout {

    @Nullable
    private NativeAppwallBanner banner;

    @NonNull
    private final C17995q9 bannerIcon;

    @NonNull
    private final ShapeDrawable coinsBgShape;

    @NonNull
    private final TextView coinsCountView;

    @NonNull
    private final C17995q9 coinsIconView;

    @NonNull
    private final LinearLayout coinsLayout;

    @NonNull
    private final TextView descrView;

    @NonNull
    private final C17995q9 notificationView;

    @NonNull
    private final C17995q9 openImageView;

    @NonNull
    private final StarsRatingView starsRatingView;

    @NonNull
    private final C17995q9 statusIconView;
    private final int textColor;

    @NonNull
    private final TextView titleView;

    @NonNull
    private final C17881ka uiUtils;
    private boolean viewed;

    @NonNull
    private final TextView votesCountView;

    public AppwallAdTeaserView(Context context) {
        super(context);
        this.textColor = Color.rgb(36, 36, 36);
        this.viewed = false;
        this.bannerIcon = new C17995q9(context);
        this.coinsLayout = new LinearLayout(context);
        this.coinsCountView = new TextView(context);
        this.coinsIconView = new C17995q9(context);
        this.openImageView = new C17995q9(context);
        this.statusIconView = new C17995q9(context);
        this.titleView = new TextView(context);
        this.descrView = new TextView(context);
        this.starsRatingView = new StarsRatingView(context);
        this.votesCountView = new TextView(context);
        this.notificationView = new C17995q9(context);
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.uiUtils = c17881kaM117180e;
        float fM117183b = c17881kaM117180e.m117183b(6);
        this.coinsBgShape = new ShapeDrawable(new RoundRectShape(new float[]{fM117183b, fM117183b, fM117183b, fM117183b, fM117183b, fM117183b, fM117183b, fM117183b}, null, null));
        initView();
    }

    private void initView() {
        int iM117183b = this.uiUtils.m117183b(18);
        int iM117183b2 = this.uiUtils.m117183b(14);
        int iM117183b3 = this.uiUtils.m117183b(53);
        int iM117173c = C17881ka.m117173c();
        int iM117173c2 = C17881ka.m117173c();
        int iM117173c3 = C17881ka.m117173c();
        setBackgroundColor(-1);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM117183b3 + iM117183b2 + iM117183b2, iM117183b3 + iM117183b + iM117183b);
        this.bannerIcon.setPadding(iM117183b2, iM117183b, iM117183b2, iM117183b);
        addView(this.bannerIcon, layoutParams);
        int iM117183b4 = this.uiUtils.m117183b(20);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM117183b4, iM117183b4);
        layoutParams2.leftMargin = this.uiUtils.m117183b(57);
        layoutParams2.topMargin = this.uiUtils.m117183b(10);
        this.notificationView.setLayoutParams(layoutParams2);
        addView(this.notificationView);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM117183b3, iM117183b3);
        layoutParams3.addRule(11);
        layoutParams3.rightMargin = iM117183b2;
        layoutParams3.topMargin = iM117183b;
        this.coinsLayout.setBackgroundDrawable(this.coinsBgShape);
        this.coinsLayout.setOrientation(1);
        addView(this.coinsLayout, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        TextView textView = this.coinsCountView;
        Typeface typeface = Typeface.SANS_SERIF;
        textView.setTypeface(typeface);
        this.coinsCountView.setPadding(0, this.uiUtils.m117183b(10), 0, this.uiUtils.m117183b(2));
        this.coinsCountView.setTextSize(2, 13.0f);
        this.coinsCountView.setGravity(49);
        this.coinsLayout.addView(this.coinsCountView, layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(this.uiUtils.m117183b(20), this.uiUtils.m117183b(20));
        layoutParams5.gravity = 1;
        this.coinsLayout.addView(this.coinsIconView, layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(this.uiUtils.m117183b(19), -2);
        layoutParams6.addRule(15);
        layoutParams6.addRule(11);
        layoutParams6.rightMargin = this.uiUtils.m117183b(30);
        addView(this.openImageView, layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(iM117183b3, iM117183b3);
        layoutParams7.addRule(10);
        layoutParams7.addRule(11);
        addView(this.statusIconView, layoutParams7);
        this.titleView.setTypeface(typeface);
        this.titleView.setTextSize(2, 18.0f);
        this.titleView.setTextColor(this.textColor);
        this.titleView.setPadding(0, 0, this.uiUtils.m117183b(67), 0);
        this.titleView.setId(iM117173c3);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams8.leftMargin = this.uiUtils.m117183b(91);
        layoutParams8.rightMargin = this.uiUtils.m117183b(15);
        layoutParams8.topMargin = this.uiUtils.m117183b(13);
        this.titleView.setLayoutParams(layoutParams8);
        addView(this.titleView);
        this.descrView.setTypeface(typeface);
        this.descrView.setTextSize(2, 13.0f);
        this.descrView.setTextColor(this.textColor);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.leftMargin = this.uiUtils.m117183b(91);
        layoutParams9.addRule(3, iM117173c3);
        this.descrView.setId(iM117173c);
        this.descrView.setLayoutParams(layoutParams9);
        addView(this.descrView);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(3, iM117173c);
        layoutParams10.leftMargin = this.uiUtils.m117183b(91);
        layoutParams10.topMargin = this.uiUtils.m117183b(5);
        this.starsRatingView.setPadding(0, 0, 0, this.uiUtils.m117183b(20));
        this.starsRatingView.setStarsPadding(this.uiUtils.m117183b(2));
        this.starsRatingView.setStarSize(this.uiUtils.m117183b(12));
        this.starsRatingView.setId(iM117173c2);
        addView(this.starsRatingView, layoutParams10);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(1, iM117173c2);
        layoutParams11.addRule(3, iM117173c);
        layoutParams11.leftMargin = this.uiUtils.m117183b(9);
        this.votesCountView.setTypeface(typeface);
        this.votesCountView.setPadding(0, this.uiUtils.m117183b(2), 0, 0);
        this.votesCountView.setTextSize(2, 13.0f);
        this.votesCountView.setTextColor(this.textColor);
        this.votesCountView.setGravity(16);
        addView(this.votesCountView, layoutParams11);
    }

    @Nullable
    public NativeAppwallBanner getBanner() {
        return this.banner;
    }

    @NonNull
    public ImageView getBannerIconImageView() {
        return this.bannerIcon;
    }

    @NonNull
    public TextView getCoinsCountTextView() {
        return this.coinsCountView;
    }

    @NonNull
    public ImageView getCoinsIconImageView() {
        return this.coinsIconView;
    }

    @NonNull
    public TextView getDescriptionTextView() {
        return this.descrView;
    }

    @NonNull
    public ImageView getNotificationImageView() {
        return this.notificationView;
    }

    @NonNull
    public ImageView getOpenImageView() {
        return this.openImageView;
    }

    @NonNull
    public StarsRatingView getStarsRatingView() {
        return this.starsRatingView;
    }

    @NonNull
    public ImageView getStatusIconImageView() {
        return this.statusIconView;
    }

    @NonNull
    public TextView getTitleTextView() {
        return this.titleView;
    }

    @NonNull
    public TextView getVotesCountTextView() {
        return this.votesCountView;
    }

    public boolean isViewed() {
        return this.viewed;
    }

    public void removeNotification() {
        removeView(this.notificationView);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:17:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:31:0x0104  */
    /* JADX WARN: Code duplicated, block: B:32:0x0123  */
    /* JADX WARN: Code duplicated, block: B:33:0x0129  */
    public void setNativeAppwallBanner(NativeAppwallBanner nativeAppwallBanner) {
        ImageData statusIcon;
        C17995q9 c17995q9;
        TextView textView;
        int iM117183b;
        this.banner = nativeAppwallBanner;
        this.bannerIcon.setImageData(nativeAppwallBanner.getIcon());
        ImageData bubbleIcon = nativeAppwallBanner.getBubbleIcon();
        this.notificationView.setImageData(bubbleIcon);
        String description = nativeAppwallBanner.getDescription();
        this.titleView.setText(nativeAppwallBanner.getTitle());
        this.descrView.setText(description);
        if (nativeAppwallBanner.isHasNotification()) {
            this.notificationView.setVisibility(0);
            this.notificationView.setImageData(bubbleIcon);
        } else {
            this.notificationView.setVisibility(8);
        }
        if (nativeAppwallBanner.getCoins() <= 0) {
            if (nativeAppwallBanner.isAppInstalled()) {
                this.coinsLayout.setVisibility(8);
                this.openImageView.setVisibility(0);
                this.openImageView.setImageData(nativeAppwallBanner.getGotoAppIcon());
            } else {
                this.coinsLayout.setVisibility(8);
            }
            statusIcon = nativeAppwallBanner.getStatusIcon();
            c17995q9 = this.statusIconView;
            if (statusIcon != null) {
                c17995q9.setVisibility(0);
                this.statusIconView.setImageData(statusIcon);
            } else {
                c17995q9.setVisibility(8);
            }
            if (nativeAppwallBanner.getCoins() != 0 && !nativeAppwallBanner.isAppInstalled()) {
                if (statusIcon != null) {
                    textView = this.descrView;
                    iM117183b = this.uiUtils.m117183b(20);
                }
                if (nativeAppwallBanner.getRating() <= 0.0f) {
                    this.starsRatingView.setVisibility(8);
                    this.votesCountView.setVisibility(8);
                    TextView textView2 = this.descrView;
                    textView2.setPadding(textView2.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.m117183b(20));
                    return;
                }
                this.starsRatingView.setRating(nativeAppwallBanner.getRating());
                this.starsRatingView.setVisibility(0);
                if (nativeAppwallBanner.getVotes() <= 0) {
                    this.votesCountView.setVisibility(8);
                } else {
                    this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
                    this.votesCountView.setVisibility(0);
                }
            }
            textView = this.descrView;
            iM117183b = this.uiUtils.m117183b(70);
            textView.setPadding(0, 0, iM117183b, 0);
            if (nativeAppwallBanner.getRating() <= 0.0f) {
                this.starsRatingView.setVisibility(8);
                this.votesCountView.setVisibility(8);
                TextView textView3 = this.descrView;
                textView3.setPadding(textView3.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.m117183b(20));
                return;
            }
            this.starsRatingView.setRating(nativeAppwallBanner.getRating());
            this.starsRatingView.setVisibility(0);
            if (nativeAppwallBanner.getVotes() <= 0) {
                this.votesCountView.setVisibility(8);
            } else {
                this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
                this.votesCountView.setVisibility(0);
            }
        }
        this.coinsLayout.setVisibility(0);
        this.coinsIconView.setImageData(nativeAppwallBanner.getCoinsIcon());
        this.coinsCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getCoins())));
        this.coinsCountView.setTextColor(nativeAppwallBanner.getCoinsIconTextColor());
        this.coinsBgShape.getPaint().setColor(nativeAppwallBanner.getCoinsIconBgColor());
        this.openImageView.setVisibility(8);
        statusIcon = nativeAppwallBanner.getStatusIcon();
        c17995q9 = this.statusIconView;
        if (statusIcon != null) {
            c17995q9.setVisibility(0);
            this.statusIconView.setImageData(statusIcon);
        } else {
            c17995q9.setVisibility(8);
        }
        if (nativeAppwallBanner.getCoins() != 0) {
            textView = this.descrView;
            iM117183b = this.uiUtils.m117183b(70);
            textView.setPadding(0, 0, iM117183b, 0);
        } else {
            textView = this.descrView;
            iM117183b = this.uiUtils.m117183b(70);
            textView.setPadding(0, 0, iM117183b, 0);
        }
        if (nativeAppwallBanner.getRating() <= 0.0f) {
            this.starsRatingView.setVisibility(8);
            this.votesCountView.setVisibility(8);
            TextView textView4 = this.descrView;
            textView4.setPadding(textView4.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.m117183b(20));
            return;
        }
        this.starsRatingView.setRating(nativeAppwallBanner.getRating());
        this.starsRatingView.setVisibility(0);
        if (nativeAppwallBanner.getVotes() <= 0) {
            this.votesCountView.setVisibility(8);
        } else {
            this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
            this.votesCountView.setVisibility(0);
        }
    }

    public void setViewed(boolean z2) {
        this.viewed = z2;
    }
}
