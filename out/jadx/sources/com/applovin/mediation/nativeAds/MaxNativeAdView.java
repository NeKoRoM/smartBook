package com.applovin.mediation.nativeAds;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.applovin.impl.C4471ie;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.mediation.ads.C4641b;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.nativeAd.AppLovinStarRatingView;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.C5388R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@SuppressLint({"ViewConstructor"})
public class MaxNativeAdView extends FrameLayout {
    public static final String MEDIUM_TEMPLATE_1 = "medium_template_1";

    /* JADX INFO: renamed from: a */
    private final View f61007a;

    /* JADX INFO: renamed from: b */
    private final TextView f61008b;

    /* JADX INFO: renamed from: c */
    private final TextView f61009c;

    /* JADX INFO: renamed from: d */
    private final TextView f61010d;

    /* JADX INFO: renamed from: f */
    private final Button f61011f;

    /* JADX INFO: renamed from: g */
    private final ImageView f61012g;

    /* JADX INFO: renamed from: h */
    private final FrameLayout f61013h;

    /* JADX INFO: renamed from: i */
    private final ViewGroup f61014i;

    /* JADX INFO: renamed from: j */
    private final FrameLayout f61015j;

    /* JADX INFO: renamed from: k */
    private final ViewGroup f61016k;

    /* JADX INFO: renamed from: l */
    private final ViewGroup f61017l;

    /* JADX INFO: renamed from: m */
    private final FrameLayout f61018m;

    /* JADX INFO: renamed from: n */
    private C4641b f61019n;

    /* JADX INFO: renamed from: com.applovin.mediation.nativeAds.MaxNativeAdView$a */
    /* JADX INFO: loaded from: classes13.dex */
    class ViewTreeObserverOnPreDrawListenerC5377a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WeakReference f61020a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f61021b;

        ViewTreeObserverOnPreDrawListenerC5377a(WeakReference weakReference, ViewGroup viewGroup) {
            this.f61020a = weakReference;
            this.f61021b = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f61020a.get();
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                C5018j.f58287u0.m52003I();
                if (C5030n.m52216a()) {
                    C5018j.f58287u0.m52003I().m52234k("MaxNativeAdView", "Failed to remove onPreDrawListener since the view tree observer is not alive.");
                }
            } else {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            this.f61020a.clear();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f61021b.getLayoutParams();
            layoutParams.height = ((View) this.f61021b.getParent()).getWidth();
            this.f61021b.setLayoutParams(layoutParams);
            return true;
        }
    }

    public MaxNativeAdView(MaxNativeAd maxNativeAd, Activity activity) {
        this(maxNativeAd, (String) null, activity);
    }

    public MaxNativeAdView(@Nullable MaxNativeAd maxNativeAd, MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        super(context);
        boolean z2 = maxNativeAdViewBinder.templateType != null;
        MaxAdFormat format = maxNativeAd != null ? maxNativeAd.getFormat() : MaxAdFormat.NATIVE;
        View view = maxNativeAdViewBinder.mainView;
        if (view != null) {
            this.f61007a = view;
        } else {
            this.f61007a = LayoutInflater.from(context).inflate(z2 ? m54577a(maxNativeAdViewBinder.templateType, format) : maxNativeAdViewBinder.layoutResourceId, (ViewGroup) this, false);
        }
        addView(this.f61007a);
        this.f61008b = (TextView) findViewById(maxNativeAdViewBinder.titleTextViewId);
        this.f61009c = (TextView) findViewById(maxNativeAdViewBinder.advertiserTextViewId);
        this.f61010d = (TextView) findViewById(maxNativeAdViewBinder.bodyTextViewId);
        this.f61011f = (Button) findViewById(maxNativeAdViewBinder.callToActionButtonId);
        this.f61012g = (ImageView) findViewById(maxNativeAdViewBinder.iconImageViewId);
        this.f61013h = (FrameLayout) findViewById(maxNativeAdViewBinder.iconContentViewId);
        this.f61014i = (ViewGroup) findViewById(maxNativeAdViewBinder.optionsContentViewGroupId);
        this.f61015j = (FrameLayout) findViewById(maxNativeAdViewBinder.optionsContentFrameLayoutId);
        this.f61016k = (ViewGroup) findViewById(maxNativeAdViewBinder.starRatingContentViewGroupId);
        this.f61017l = (ViewGroup) findViewById(maxNativeAdViewBinder.mediaContentViewGroupId);
        this.f61018m = (FrameLayout) findViewById(maxNativeAdViewBinder.mediaContentFrameLayoutId);
        if (maxNativeAd != null) {
            m54579a(maxNativeAd);
        }
    }

    @Deprecated
    public MaxNativeAdView(@Nullable MaxNativeAd maxNativeAd, @Nullable String str, Activity activity) {
        this(maxNativeAd, str, activity.getApplicationContext());
    }

    public MaxNativeAdView(@Nullable MaxNativeAd maxNativeAd, @Nullable String str, Context context) {
        this(maxNativeAd, new MaxNativeAdViewBinder.Builder(-1).setTemplateType(str).setTitleTextViewId(C5388R.id.applovin_native_title_text_view).setAdvertiserTextViewId(C5388R.id.applovin_native_advertiser_text_view).setBodyTextViewId(C5388R.id.applovin_native_body_text_view).setCallToActionButtonId(C5388R.id.applovin_native_cta_button).setIconImageViewId(C5388R.id.applovin_native_icon_image_view).setIconContentViewId(C5388R.id.applovin_native_icon_view).setOptionsContentViewGroupId(C5388R.id.applovin_native_options_view).setOptionsContentFrameLayoutId(C5388R.id.applovin_native_options_view).setStarRatingContentViewGroupId(C5388R.id.applovin_native_star_rating_view).setMediaContentViewGroupId(C5388R.id.applovin_native_media_content_view).setMediaContentFrameLayoutId(C5388R.id.applovin_native_media_content_view).build(), context);
    }

    public MaxNativeAdView(MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        this((MaxNativeAd) null, maxNativeAdViewBinder, context);
    }

    public MaxNativeAdView(String str, Context context) {
        this((MaxNativeAd) null, str, context);
    }

    /* JADX INFO: renamed from: a */
    private int m54577a(String str, MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.NATIVE) {
            if ("small_template_1".equalsIgnoreCase(str)) {
                return C5388R.layout.max_native_ad_small_template_1;
            }
            if (MEDIUM_TEMPLATE_1.equalsIgnoreCase(str)) {
                return C5388R.layout.max_native_ad_medium_template_1;
            }
            throw new IllegalArgumentException("Attempting to render MAX native ad with invalid format: " + str);
        }
        if (maxAdFormat == MaxAdFormat.BANNER) {
            if ("vertical_banner_template".equals(str)) {
                return C5388R.layout.max_native_ad_vertical_banner_view;
            }
            if ("media_banner_template".equals(str) || "no_body_banner_template".equals(str)) {
                return C5388R.layout.max_native_ad_media_banner_view;
            }
            return "vertical_media_banner_template".equals(str) ? C5388R.layout.max_native_ad_vertical_media_banner_view : C5388R.layout.max_native_ad_banner_view;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return "vertical_leader_template".equals(str) ? C5388R.layout.max_native_ad_vertical_leader_view : C5388R.layout.max_native_ad_leader_view;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return C5388R.layout.max_native_ad_mrec_view;
        }
        throw new IllegalArgumentException("Unsupported ad format: " + maxAdFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m54578a() {
        setSelected(true);
    }

    /* JADX INFO: renamed from: a */
    private void m54579a(MaxNativeAd maxNativeAd) {
        if (this.f61008b == null) {
            C5030n.m52225j("MaxNativeAdView", "Rendering template ad view without title text view");
        } else if (StringUtils.isValidString(maxNativeAd.getTitle())) {
            this.f61008b.setText(maxNativeAd.getTitle());
        } else {
            this.f61008b.setVisibility(8);
        }
        if (this.f61009c != null) {
            if (StringUtils.isValidString(maxNativeAd.getAdvertiser())) {
                this.f61009c.setText(maxNativeAd.getAdvertiser());
            } else {
                this.f61009c.setVisibility(8);
            }
        }
        if (this.f61010d != null) {
            if (StringUtils.isValidString(maxNativeAd.getBody())) {
                this.f61010d.setText(maxNativeAd.getBody());
            } else if (maxNativeAd.getFormat() == MaxAdFormat.NATIVE || maxNativeAd.getFormat() == MaxAdFormat.MREC) {
                this.f61010d.setVisibility(8);
            } else {
                this.f61010d.setVisibility(4);
            }
        }
        if (this.f61011f != null) {
            if (StringUtils.isValidString(maxNativeAd.getCallToAction())) {
                this.f61011f.setText(maxNativeAd.getCallToAction());
            } else if (maxNativeAd.getFormat() == MaxAdFormat.NATIVE || maxNativeAd.getFormat() == MaxAdFormat.MREC) {
                this.f61011f.setVisibility(8);
            } else {
                this.f61011f.setVisibility(4);
            }
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        View iconView = maxNativeAd.getIconView();
        FrameLayout frameLayout = this.f61013h;
        if (frameLayout != null) {
            if (icon == null || this.f61012g == null) {
                if (iconView != null) {
                    iconView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.f61013h.removeAllViews();
                    this.f61013h.addView(iconView);
                } else {
                    frameLayout.setVisibility(8);
                }
            } else if (icon.getDrawable() != null) {
                this.f61012g.setImageDrawable(icon.getDrawable());
            } else if (icon.getUri() == null || !StringUtils.isValidString(icon.getUri().toString())) {
                this.f61013h.setVisibility(8);
            } else {
                ImageViewUtils.setAndDownscaleImageUri(this.f61012g, icon.getUri());
            }
        }
        View optionsView = maxNativeAd.getOptionsView();
        FrameLayout frameLayout2 = this.f61015j;
        if (frameLayout2 != null && optionsView != null) {
            optionsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f61015j.addView(optionsView);
            this.f61015j.bringToFront();
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        View mediaView = maxNativeAd.getMediaView();
        if (this.f61018m != null) {
            if (mediaView != null) {
                mediaView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f61018m.addView(mediaView);
            } else if (maxNativeAd.getFormat() == MaxAdFormat.LEADER) {
                this.f61018m.setVisibility(8);
            }
        }
        if (this.f61016k != null) {
            Double starRating = maxNativeAd.getStarRating();
            if (starRating != null) {
                this.f61016k.removeAllViews();
                AppLovinStarRatingView appLovinStarRatingView = new AppLovinStarRatingView(starRating, getContext());
                appLovinStarRatingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f61016k.addView(appLovinStarRatingView);
            } else {
                this.f61016k.setVisibility(8);
            }
        }
        m54581b();
        postDelayed(new Runnable() { // from class: com.applovin.mediation.nativeAds.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f61037b.m54578a();
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: b */
    private void m54581b() {
        ViewGroup viewGroup = (ViewGroup) findViewById(C5388R.id.applovin_native_inner_parent_layout);
        if (viewGroup == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC5377a(new WeakReference(viewTreeObserver), viewGroup));
        }
    }

    @Nullable
    public C4641b getAdViewTracker() {
        return this.f61019n;
    }

    public TextView getAdvertiserTextView() {
        return this.f61009c;
    }

    public TextView getBodyTextView() {
        return this.f61010d;
    }

    public Button getCallToActionButton() {
        return this.f61011f;
    }

    public List<View> getClickableViews() {
        ArrayList arrayList = new ArrayList(5);
        TextView textView = this.f61008b;
        if (textView != null) {
            arrayList.add(textView);
        }
        TextView textView2 = this.f61009c;
        if (textView2 != null) {
            arrayList.add(textView2);
        }
        TextView textView3 = this.f61010d;
        if (textView3 != null) {
            arrayList.add(textView3);
        }
        Button button = this.f61011f;
        if (button != null) {
            arrayList.add(button);
        }
        ImageView imageView = this.f61012g;
        if (imageView != null) {
            arrayList.add(imageView);
        }
        return arrayList;
    }

    @Deprecated
    public FrameLayout getIconContentView() {
        return this.f61013h;
    }

    public ImageView getIconImageView() {
        return this.f61012g;
    }

    public View getMainView() {
        return this.f61007a;
    }

    @Deprecated
    public FrameLayout getMediaContentView() {
        return this.f61018m;
    }

    public ViewGroup getMediaContentViewGroup() {
        ViewGroup viewGroup = this.f61017l;
        return viewGroup != null ? viewGroup : this.f61018m;
    }

    @Deprecated
    public FrameLayout getOptionsContentView() {
        return this.f61015j;
    }

    public ViewGroup getOptionsContentViewGroup() {
        ViewGroup viewGroup = this.f61014i;
        return viewGroup != null ? viewGroup : this.f61015j;
    }

    public ViewGroup getStarRatingContentViewGroup() {
        return this.f61016k;
    }

    public TextView getTitleTextView() {
        return this.f61008b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4641b c4641b = this.f61019n;
        if (c4641b != null) {
            c4641b.m49912c();
        }
        if (isHardwareAccelerated()) {
            return;
        }
        C5030n.m52225j("MaxNativeAdView", "Attached to non-hardware accelerated window: some native ad views require hardware accelerated Activities to render properly.");
    }

    public void recycle() {
        setOnClickListener(null);
        C4641b c4641b = this.f61019n;
        if (c4641b != null) {
            c4641b.m49910a();
            this.f61019n = null;
        }
        View view = this.f61007a;
        if (view == null || view.getParent() == this) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.f61007a.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            removeView(viewGroup);
        }
        addView(this.f61007a);
    }

    public void render(C4471ie c4471ie, AbstractC4640a.a aVar, C5018j c5018j) {
        recycle();
        if (!c4471ie.m48810s0().get() || !c4471ie.m48808q0().get()) {
            this.f61019n = new C4641b(c4471ie, this, aVar, c5018j);
        }
        final MaxNativeAd nativeAd = c4471ie.getNativeAd();
        if (c4471ie.m48811t0() && nativeAd.isContainerClickable()) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("MaxNativeAdView", "Enabling container click");
            }
            setOnClickListener(new View.OnClickListener() { // from class: com.applovin.mediation.nativeAds.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nativeAd.performClick();
                }
            });
        }
        if (StringUtils.isValidString(c4471ie.m48809r0())) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("MaxNativeAdView", "Rendering template ad view");
            }
            m54579a(nativeAd);
            return;
        }
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("MaxNativeAdView", "Rendering custom ad view");
        }
        renderCustomNativeAdView(nativeAd);
    }

    public void renderCustomNativeAdView(MaxNativeAd maxNativeAd) {
        TextView textView = this.f61008b;
        if (textView != null) {
            textView.setText(maxNativeAd.getTitle());
        }
        TextView textView2 = this.f61010d;
        if (textView2 != null) {
            textView2.setText(maxNativeAd.getBody());
        }
        TextView textView3 = this.f61009c;
        if (textView3 != null) {
            textView3.setText(maxNativeAd.getAdvertiser());
        }
        Button button = this.f61011f;
        if (button != null) {
            button.setText(maxNativeAd.getCallToAction());
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        ImageView imageView = this.f61012g;
        if (imageView != null) {
            if (icon == null) {
                imageView.setImageDrawable(null);
            } else if (icon.getDrawable() != null) {
                this.f61012g.setImageDrawable(icon.getDrawable());
            } else if (icon.getUri() != null) {
                ImageViewUtils.setAndDownscaleImageUri(this.f61012g, icon.getUri());
            } else {
                this.f61012g.setImageDrawable(null);
            }
        }
        View mediaView = maxNativeAd.getMediaView();
        ViewGroup viewGroup = this.f61017l;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            if (mediaView != null) {
                ViewParent parent = mediaView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeAllViews();
                }
                mediaView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f61017l.addView(mediaView);
            }
        }
        View optionsView = maxNativeAd.getOptionsView();
        ViewGroup viewGroup2 = this.f61014i;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            if (optionsView != null) {
                ViewParent parent2 = optionsView.getParent();
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeAllViews();
                }
                optionsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f61014i.addView(optionsView);
                this.f61014i.bringToFront();
            }
        }
        ViewGroup viewGroup3 = this.f61016k;
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
            Double starRating = maxNativeAd.getStarRating();
            if (starRating != null) {
                AppLovinStarRatingView appLovinStarRatingView = new AppLovinStarRatingView(starRating, getContext());
                appLovinStarRatingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f61016k.addView(appLovinStarRatingView);
            }
        }
    }
}
