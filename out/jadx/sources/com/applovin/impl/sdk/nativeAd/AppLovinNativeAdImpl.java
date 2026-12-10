package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4875qg;
import com.applovin.impl.AbstractC5140tp;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.AbstractC5363zq;
import com.applovin.impl.C4186aq;
import com.applovin.impl.C4224br;
import com.applovin.impl.C4795og;
import com.applovin.impl.C4932s;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5136tl;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C5056e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AppLovinNativeAdImpl extends AppLovinAdBase implements AppLovinNativeAd, View.OnClickListener, AppLovinTouchToClickListener.OnClickListener {
    private static final String AD_RESPONSE_TYPE_APPLOVIN = "applovin";
    private static final String AD_RESPONSE_TYPE_ORTB = "ortb";
    private static final String AD_RESPONSE_TYPE_UNDEFINED = "undefined";
    private static final String DEFAULT_APPLOVIN_PRIVACY_URL = "https://www.applovin.com/privacy/";
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private static final String TAG = "AppLovinNativeAd";
    private static final int VIEWABLE_MRC100_PERCENTAGE = 100;
    private static final int VIEWABLE_MRC50_PERCENTAGE = 50;
    private static final int VIEWABLE_MRC_REQUIRED_SECONDS = 1;
    private static final int VIEWABLE_VIDEO_MRC_REQUIRED_SECONDS = 2;
    private final C4795og adEventTracker;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final Uri clickDestinationBackupUri;
    private final Uri clickDestinationUri;
    private final List<C5056e> clickTrackingRequests;
    private final List<String> clickTrackingUrls;
    private AppLovinNativeAdEventListener eventListener;
    private Uri iconUri;
    private final List<C5056e> impressionRequests;
    private final AtomicBoolean impressionTracked;
    private final List<String> jsTrackers;
    private float mainImageAspectRatio;
    private Uri mainImageUri;
    private AppLovinMediaView mediaView;
    private ViewGroup nativeAdView;
    private final ViewOnAttachStateChangeListenerC5034b onAttachStateChangeHandler;
    private AppLovinOptionsView optionsView;
    private Uri privacyDestinationUri;
    private Uri privacyIconUri;
    private final List<View> registeredViews;
    private final Double starRating;
    private final String tag;
    private final String title;
    private final C4186aq vastAd;

    @Nullable
    private View videoView;
    private final C5035c viewableMRC100Callback;
    private C4224br viewableMRC100Tracker;
    private final C5035c viewableMRC50Callback;
    private C4224br viewableMRC50Tracker;

    @Nullable
    private C5035c viewableVideoMRC50Callback;

    @Nullable
    private C4224br viewableVideoMRC50Tracker;

    /* JADX INFO: loaded from: classes6.dex */
    public static class Builder {
        private final JSONObject adObject;
        private String advertiser;
        private String body;
        private String callToAction;
        private Uri clickDestinationBackupUri;
        private Uri clickDestinationUri;
        private List<C5056e> clickTrackingRequests;
        private List<String> clickTrackingUrls;
        private final JSONObject fullResponse;
        private Uri iconUri;
        private List<C5056e> impressionRequests;
        private List<String> jsTrackers;
        private float mainImageAspectRatio;
        private Uri mainImageUri;
        private Uri privacyDestinationUri;
        private Uri privacyIconUri;
        private final C5018j sdk;
        private Double starRating;
        private String title;
        private C4186aq vastAd;
        private List<C5056e> viewableMRC100Requests;
        private List<C5056e> viewableMRC50Requests;
        private List<C5056e> viewableVideo50Requests;

        public Builder(JSONObject jSONObject, JSONObject jSONObject2, C5018j c5018j) {
            this.adObject = jSONObject;
            this.fullResponse = jSONObject2;
            this.sdk = c5018j;
        }

        public AppLovinNativeAdImpl build() {
            return new AppLovinNativeAdImpl(this, null);
        }

        public Builder setAdvertiser(String str) {
            this.advertiser = str;
            return this;
        }

        public Builder setBody(String str) {
            this.body = str;
            return this;
        }

        public Builder setCallToAction(String str) {
            this.callToAction = str;
            return this;
        }

        public Builder setClickDestinationBackupUri(Uri uri) {
            this.clickDestinationBackupUri = uri;
            return this;
        }

        public Builder setClickDestinationUri(Uri uri) {
            this.clickDestinationUri = uri;
            return this;
        }

        public Builder setClickTrackingRequests(List<C5056e> list) {
            this.clickTrackingRequests = list;
            return this;
        }

        public Builder setClickTrackingUrls(List<String> list) {
            this.clickTrackingUrls = list;
            return this;
        }

        public Builder setIconUri(Uri uri) {
            this.iconUri = uri;
            return this;
        }

        public Builder setImpressionRequests(List<C5056e> list) {
            this.impressionRequests = list;
            return this;
        }

        public Builder setJsTrackers(List<String> list) {
            this.jsTrackers = list;
            return this;
        }

        public Builder setMainImageUri(Uri uri) {
            this.mainImageUri = uri;
            return this;
        }

        public Builder setPrivacyDestinationUri(Uri uri) {
            this.privacyDestinationUri = uri;
            return this;
        }

        public Builder setPrivacyIconUri(Uri uri) {
            this.privacyIconUri = uri;
            return this;
        }

        public Builder setStarRating(Double d3) {
            this.starRating = d3;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setVastAd(C4186aq c4186aq) {
            this.vastAd = c4186aq;
            return this;
        }

        public Builder setViewableMRC100Requests(List<C5056e> list) {
            this.viewableMRC100Requests = list;
            return this;
        }

        public Builder setViewableMRC50Requests(List<C5056e> list) {
            this.viewableMRC50Requests = list;
            return this;
        }

        public Builder setViewableVideo50Requests(List<C5056e> list) {
            this.viewableVideo50Requests = list;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$a */
    /* JADX INFO: loaded from: classes3.dex */
    class C5033a implements ArrayService.DirectDownloadListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Uri f58425a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Uri f58426b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Context f58427c;

        C5033a(Uri uri, Uri uri2, Context context) {
            this.f58425a = uri;
            this.f58426b = uri2;
            this.f58427c = context;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDismissed() {
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDisplayed() {
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            AppLovinNativeAdImpl.this.launchUri(this.f58425a, this.f58426b, this.f58427c);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static class ViewOnAttachStateChangeListenerC5034b implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        private final AppLovinNativeAdImpl f58429a;

        public ViewOnAttachStateChangeListenerC5034b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.f58429a = appLovinNativeAdImpl;
        }

        /* JADX INFO: renamed from: a */
        public AppLovinNativeAdImpl m52240a() {
            return this.f58429a;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m52241a(Object obj) {
            return obj instanceof ViewOnAttachStateChangeListenerC5034b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ViewOnAttachStateChangeListenerC5034b)) {
                return false;
            }
            ViewOnAttachStateChangeListenerC5034b viewOnAttachStateChangeListenerC5034b = (ViewOnAttachStateChangeListenerC5034b) obj;
            if (!viewOnAttachStateChangeListenerC5034b.m52241a(this)) {
                return false;
            }
            AppLovinNativeAdImpl appLovinNativeAdImplM52240a = m52240a();
            AppLovinNativeAdImpl appLovinNativeAdImplM52240a2 = viewOnAttachStateChangeListenerC5034b.m52240a();
            return appLovinNativeAdImplM52240a != null ? appLovinNativeAdImplM52240a.equals(appLovinNativeAdImplM52240a2) : appLovinNativeAdImplM52240a2 == null;
        }

        public int hashCode() {
            AppLovinNativeAdImpl appLovinNativeAdImplM52240a = m52240a();
            return (appLovinNativeAdImplM52240a == null ? 43 : appLovinNativeAdImplM52240a.hashCode()) + 59;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f58429a.maybeHandleOnAttachedToWindow(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        public String toString() {
            return "AppLovinNativeAdImpl.OnAttachStateChangeHandler(ad=" + m52240a() + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$c */
    /* JADX INFO: loaded from: classes5.dex */
    private class C5035c implements C4224br.a {

        /* JADX INFO: renamed from: a */
        private final List f58430a;

        public C5035c(List list) {
            this.f58430a = list;
        }

        /* JADX INFO: renamed from: a */
        public List m52242a() {
            return this.f58430a;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m52243a(Object obj) {
            return obj instanceof C5035c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C5035c)) {
                return false;
            }
            C5035c c5035c = (C5035c) obj;
            if (!c5035c.m52243a(this)) {
                return false;
            }
            List listM52242a = m52242a();
            List listM52242a2 = c5035c.m52242a();
            return listM52242a != null ? listM52242a.equals(listM52242a2) : listM52242a2 == null;
        }

        public int hashCode() {
            List listM52242a = m52242a();
            return (listM52242a == null ? 43 : listM52242a.hashCode()) + 59;
        }

        @Override // com.applovin.impl.C4224br.a
        public void onLogVisibilityImpression() {
            Iterator it = this.f58430a.iterator();
            while (it.hasNext()) {
                ((AppLovinAdBase) AppLovinNativeAdImpl.this).sdk.m52024X().dispatchPostbackRequest((C5056e) it.next(), null);
            }
        }

        public String toString() {
            return "AppLovinNativeAdImpl.VisibilityCallback(requests=" + m52242a() + ")";
        }
    }

    private AppLovinNativeAdImpl(Builder builder) {
        super(builder.adObject, builder.fullResponse, builder.sdk);
        this.impressionTracked = new AtomicBoolean();
        this.registeredViews = new ArrayList();
        this.onAttachStateChangeHandler = new ViewOnAttachStateChangeListenerC5034b(this);
        this.adEventTracker = new C4795og(this);
        this.title = builder.title;
        this.advertiser = builder.advertiser;
        this.body = builder.body;
        this.callToAction = builder.callToAction;
        this.iconUri = builder.iconUri;
        this.mainImageUri = builder.mainImageUri;
        this.mainImageAspectRatio = builder.mainImageAspectRatio;
        this.privacyIconUri = builder.privacyIconUri;
        C4186aq c4186aq = builder.vastAd;
        this.vastAd = c4186aq;
        this.clickDestinationUri = builder.clickDestinationUri;
        this.clickDestinationBackupUri = builder.clickDestinationBackupUri;
        this.clickTrackingUrls = builder.clickTrackingUrls;
        this.jsTrackers = builder.jsTrackers;
        this.clickTrackingRequests = builder.clickTrackingRequests;
        this.impressionRequests = builder.impressionRequests;
        Double d3 = builder.starRating;
        this.starRating = (d3 == null || d3.doubleValue() < 3.0d) ? null : d3;
        if (builder.privacyDestinationUri != null) {
            this.privacyDestinationUri = builder.privacyDestinationUri;
        } else if (!isDspAd() || getSdk().m52070k0().m53594c()) {
            this.privacyDestinationUri = Uri.parse(DEFAULT_APPLOVIN_PRIVACY_URL);
        }
        this.viewableMRC50Callback = new C5035c(builder.viewableMRC50Requests);
        this.viewableMRC100Callback = new C5035c(builder.viewableMRC100Requests);
        if (c4186aq != null && c4186aq.hasVideoUrl()) {
            this.viewableVideoMRC50Callback = new C5035c(builder.viewableVideo50Requests);
        }
        this.tag = "AppLovinNativeAd:" + getAdIdNumber();
    }

    /* synthetic */ AppLovinNativeAdImpl(Builder builder, C5033a c5033a) {
        this(builder);
    }

    private List<C4932s> getDirectClickTrackingPostbacks() {
        List<C4932s> listM54212a;
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.nativeAd.c
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return this.f58464a.lambda$getDirectClickTrackingPostbacks$1((C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            listM54212a = AbstractC5325yp.m54212a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), getClCode(), getStringFromAdObject("click_tracking_url", null), this.sdk);
        }
        return listM54212a;
    }

    private List<String> getPrivacySandboxClickAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
    }

    private List<String> getPrivacySandboxImpressionAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
    }

    private void handleNativeAdClick(Uri uri, @Nullable Uri uri2, Context context) {
        if (this.clickTrackingRequests.size() > 0) {
            Iterator<C5056e> it = this.clickTrackingRequests.iterator();
            while (it.hasNext()) {
                this.sdk.m52024X().dispatchPostbackRequest(it.next(), null);
            }
        } else {
            Iterator<String> it2 = this.clickTrackingUrls.iterator();
            while (it2.hasNext()) {
                this.sdk.m52024X().dispatchPostbackAsync(it2.next(), null);
            }
        }
        AbstractC4358fc.m47881b(this.eventListener, this);
        if (isDirectDownloadEnabled()) {
            this.sdk.m52073n().startDirectInstallOrDownloadProcess(this, null, new C5033a(uri, uri2, context));
        } else {
            launchUri(uri, uri2, context);
        }
    }

    private boolean isDspAd() {
        return AD_RESPONSE_TYPE_ORTB.equalsIgnoreCase(getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getDirectClickTrackingPostbacks$1(C5136tl c5136tl) {
        return AbstractC5325yp.m54212a(c5136tl.m52675a("click_tracking_urls", new JSONObject()), getClCode(), c5136tl.m52671a("click_tracking_url", (String) null), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle lambda$getDirectDownloadParameters$4(C5136tl c5136tl) {
        return JsonUtils.toBundle(c5136tl.m52675a("ah_parameters", (JSONObject) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$2(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            try {
                URL url = new URL(JsonUtils.getString(jSONObject, "url", null));
                String string = JsonUtils.getString(jSONObject, "vendor_key", null);
                String string2 = JsonUtils.getString(jSONObject, "parameters", null);
                if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                }
            } catch (Throwable th) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52228a(this.tag, "Failed to parse OMID verification script resource", th);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$3(Function function, C5136tl c5136tl) {
        return (List) function.apply(c5136tl.m52673a("omid_verification_script_resources", (JSONArray) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unregisterViewsForInteraction$0() {
        for (View view : this.registeredViews) {
            view.setOnTouchListener(null);
            view.setOnClickListener(null);
        }
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52227a(this.tag, "Unregistered views: " + this.registeredViews);
        }
        this.registeredViews.clear();
        C4224br c4224br = this.viewableMRC50Tracker;
        if (c4224br != null) {
            c4224br.m46737b();
        }
        C4224br c4224br2 = this.viewableMRC100Tracker;
        if (c4224br2 != null) {
            c4224br2.m46737b();
        }
        C4224br c4224br3 = this.viewableVideoMRC50Tracker;
        if (c4224br3 != null) {
            c4224br3.m46737b();
        }
        ViewGroup viewGroup = this.nativeAdView;
        if (viewGroup != null) {
            viewGroup.removeOnAttachStateChangeListener(this.onAttachStateChangeHandler);
            this.nativeAdView = null;
        }
        AppLovinMediaView appLovinMediaView = this.mediaView;
        if (appLovinMediaView != null) {
            appLovinMediaView.destroy();
        }
        AppLovinOptionsView appLovinOptionsView = this.optionsView;
        if (appLovinOptionsView != null) {
            appLovinOptionsView.destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchUri(Uri uri, @Nullable Uri uri2, Context context) {
        if (AbstractC5140tp.m52723a(uri, context, this.sdk)) {
            this.sdk.m52003I();
            if (C5030n.m52216a()) {
                this.sdk.m52003I().m52227a(this.tag, "Opening URL: " + uri);
                return;
            }
            return;
        }
        if (AbstractC5140tp.m52723a(uri2, context, this.sdk)) {
            this.sdk.m52003I();
            if (C5030n.m52216a()) {
                this.sdk.m52003I().m52227a(this.tag, "Opening backup URL: " + uri2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandleOnAttachedToWindow(View view) {
        if (this.impressionTracked.compareAndSet(false, true)) {
            C4224br c4224br = new C4224br(this.nativeAdView, this.sdk, this.viewableMRC50Callback);
            this.viewableMRC50Tracker = c4224br;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c4224br.m46735a(0, 50.0f, 50.0f, timeUnit.toMillis(1L), this.nativeAdView);
            C4224br c4224br2 = new C4224br(this.nativeAdView, this.sdk, this.viewableMRC100Callback);
            this.viewableMRC100Tracker = c4224br2;
            c4224br2.m46735a(0, 100.0f, 100.0f, timeUnit.toMillis(1L), this.nativeAdView);
            C4186aq c4186aq = this.vastAd;
            if (c4186aq != null && c4186aq.hasVideoUrl()) {
                C4224br c4224br3 = new C4224br(this.nativeAdView, this.sdk, this.viewableVideoMRC50Callback);
                this.viewableVideoMRC50Tracker = c4224br3;
                c4224br3.m46735a(0, 50.0f, 50.0f, timeUnit.toMillis(2L), this.videoView);
            }
            List<String> list = this.jsTrackers;
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    this.sdk.m52078p0().m50930b(it.next());
                }
            }
            Iterator<C5056e> it2 = this.impressionRequests.iterator();
            while (it2.hasNext()) {
                this.sdk.m52024X().dispatchPostbackRequest(it2.next(), null);
            }
            this.adEventTracker.m49559a(view);
            this.adEventTracker.m49567g();
            if (this.sdk.m52025Y() != null) {
                this.sdk.m52025Y().m52428b(getPrivacySandboxImpressionAttributionUrls());
            }
        }
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void destroy() {
        unregisterViewsForInteraction();
        this.eventListener = null;
        this.adEventTracker.m49566f();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public C4795og getAdEventTracker() {
        return this.adEventTracker;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1L);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getAdvertiser() {
        return this.advertiser;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getBody() {
        return this.body;
    }

    @Nullable
    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getCallToAction() {
        return this.callToAction;
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        C5136tl c5136tl = this.synchronizedAdObject;
        return c5136tl != null ? (Bundle) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.nativeAd.e
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AppLovinNativeAdImpl.lambda$getDirectDownloadParameters$4((C5136tl) obj);
            }
        }) : JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", null));
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    @Nullable
    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", null);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Uri getIconUri() {
        return this.iconUri;
    }

    public float getMainImageAspectRatio() {
        return this.mainImageAspectRatio;
    }

    public Uri getMainImageUri() {
        return this.mainImageUri;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinMediaView getMediaView() {
        return this.mediaView;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    @Nullable
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        List<VerificationScriptResource> list;
        if (this.sdk.m52022V().m50692e()) {
            return Collections.singletonList(VerificationScriptResource.createVerificationScriptResourceWithParameters(AbstractC4875qg.m50857c(), AbstractC4875qg.m50856b(), AbstractC4875qg.m50854a()));
        }
        final Function function = new Function() { // from class: com.applovin.impl.sdk.nativeAd.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return this.f58466a.lambda$getOpenMeasurementVerificationScriptResources$2((JSONArray) obj);
            }
        };
        C5136tl c5136tl = this.synchronizedAdObject;
        if (c5136tl != null) {
            return (List) c5136tl.m52670a(new Function() { // from class: com.applovin.impl.sdk.nativeAd.g
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AppLovinNativeAdImpl.lambda$getOpenMeasurementVerificationScriptResources$3(function, (C5136tl) obj);
                }
            });
        }
        synchronized (this.adObjectLock) {
            list = (List) function.apply(getJsonArrayFromAdObject("omid_verification_script_resources", null));
        }
        return list;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinOptionsView getOptionsView() {
        return this.optionsView;
    }

    public Uri getPrivacyDestinationUri() {
        return this.privacyDestinationUri;
    }

    public Uri getPrivacyIconUri() {
        return this.privacyIconUri;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Double getStarRating() {
        return this.starRating;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return getStringFromAdObject("type", "undefined");
    }

    public C4186aq getVastAd() {
        return this.vastAd;
    }

    protected void handleNativeAdClick(Uri uri, @Nullable Uri uri2, MotionEvent motionEvent, Context context) {
        if (this.sdk.m52025Y() != null) {
            this.sdk.m52025Y().m52429b(getPrivacySandboxClickAttributionUrls(), motionEvent);
        }
        handleNativeAdClick(uri, uri2, context);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC4546kg
    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.m52022V().m50692e()) {
            return true;
        }
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52227a(this.tag, "Handle view clicked");
        }
        this.sdk.m52067j().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (!((Boolean) this.sdk.m52027a(C5097sj.f58728B)).booleanValue() || (context = AbstractC5363zq.m54533a(this.nativeAdView, this.sdk)) == null) {
            context = view.getContext();
        }
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, context);
    }

    @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
    public void onClick(View view, MotionEvent motionEvent) {
        Context context;
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52227a(this.tag, "Handle view clicked");
        }
        this.sdk.m52067j().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (!((Boolean) this.sdk.m52027a(C5097sj.f58728B)).booleanValue() || (context = AbstractC5363zq.m54533a(this.nativeAdView, this.sdk)) == null) {
            context = view.getContext();
        }
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, motionEvent, context);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void registerViewsForInteraction(List<View> list, ViewGroup viewGroup) {
        this.nativeAdView = viewGroup;
        if (AbstractC5340z3.m54351e() && this.nativeAdView.isAttachedToWindow()) {
            maybeHandleOnAttachedToWindow(this.nativeAdView);
        } else if (AbstractC5340z3.m54351e() || this.nativeAdView.getParent() == null) {
            this.nativeAdView.addOnAttachStateChangeListener(this.onAttachStateChangeHandler);
        } else {
            maybeHandleOnAttachedToWindow(this.nativeAdView);
        }
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52227a(this.tag, "Registered ad view for impressions: " + this.nativeAdView);
        }
        if (this.clickDestinationUri == null && this.clickDestinationBackupUri == null) {
            this.sdk.m52003I();
            if (C5030n.m52216a()) {
                this.sdk.m52003I().m52227a(this.tag, "Skipping click registration - no click URLs provided");
                return;
            }
            return;
        }
        for (View view : list) {
            if (view.hasOnClickListeners()) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52234k(this.tag, "View has an onClickListener already - " + view);
                }
            }
            if (!view.isClickable()) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52234k(this.tag, "View is not clickable - " + view);
                }
            }
            if (!view.isEnabled()) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52230b(this.tag, "View is not enabled - " + view);
                }
            }
            if (view instanceof Button) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52227a(this.tag, "Registering click for button: " + view);
                }
            } else {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52227a(this.tag, "Registering click for view: " + view);
                }
            }
            if (((Boolean) this.sdk.m52027a(C5097sj.f58782I2)).booleanValue()) {
                view.setOnTouchListener(new AppLovinTouchToClickListener(this.sdk, C5097sj.f58999m0, viewGroup.getContext(), this));
            } else {
                view.setOnClickListener(this);
            }
            this.registeredViews.add(view);
        }
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52227a(this.tag, "Registered views: " + this.registeredViews);
        }
    }

    public void setEventListener(AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        this.eventListener = appLovinNativeAdEventListener;
    }

    public void setIconUri(Uri uri) {
        this.iconUri = uri;
    }

    public void setMainImageAspectRatio(float f3) {
        this.mainImageAspectRatio = f3;
    }

    public void setMainImageUri(Uri uri) {
        this.mainImageUri = uri;
    }

    public void setPrivacyIconUri(Uri uri) {
        this.privacyIconUri = uri;
    }

    public void setUpNativeAdViewComponents() {
        C4186aq c4186aq = this.vastAd;
        if (c4186aq == null || !c4186aq.hasVideoUrl()) {
            this.mediaView = new AppLovinMediaView(this, this.sdk, C5018j.m51984m());
        } else {
            try {
                this.mediaView = new AppLovinVastMediaView(this, this.sdk, C5018j.m51984m());
            } catch (Throwable th) {
                this.sdk.m52003I();
                if (C5030n.m52216a()) {
                    this.sdk.m52003I().m52232d(this.tag, "Failed to create ExoPlayer VAST media view. Falling back to static image for media view.", th);
                }
                this.sdk.m51997D().m49517a(TAG, "createExoPlayerVASTMediaView", th);
                this.mediaView = new AppLovinMediaView(this, this.sdk, C5018j.m51984m());
            }
        }
        if (this.privacyDestinationUri != null) {
            this.optionsView = new AppLovinOptionsView(this, this.sdk, C5018j.m51984m());
            return;
        }
        this.sdk.m52003I();
        if (C5030n.m52216a()) {
            this.sdk.m52003I().m52227a(this.tag, "Privacy icon will not render because no native ad privacy URL is provided.");
        }
    }

    public void setVideoView(@Nullable View view) {
        this.videoView = view;
    }

    @NonNull
    public String toString() {
        return "AppLovinNativeAd{adIdNumber=" + getAdIdNumber() + " - " + getTitle() + "}";
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void unregisterViewsForInteraction() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f58465b.lambda$unregisterViewsForInteraction$0();
            }
        });
    }
}
