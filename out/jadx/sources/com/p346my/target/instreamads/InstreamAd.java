package com.p346my.target.instreamads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17786f0;
import com.p346my.target.AbstractC17825h5;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC17887l;
import com.p346my.target.AbstractC17985q;
import com.p346my.target.C17770e1;
import com.p346my.target.C17821h1;
import com.p346my.target.C17829h9;
import com.p346my.target.C17857j3;
import com.p346my.target.C17904m;
import com.p346my.target.C17908m3;
import com.p346my.target.C17925n3;
import com.p346my.target.C17972p3;
import com.p346my.target.C17988q2;
import com.p346my.target.C17989q3;
import com.p346my.target.C18004r2;
import com.p346my.target.C18046ta;
import com.p346my.target.C18054u2;
import com.p346my.target.C18102x2;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.ShoppableAdsItem;
import com.p346my.target.common.models.videomotion.Disclaimer;
import com.p346my.target.common.models.videomotion.Header;
import com.p346my.target.common.models.videomotion.VideoMotionData;
import com.p346my.target.common.models.videomotion.VideoMotionItem;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class InstreamAd extends BaseAd {
    private static final int DEFAULT_LOADING_TIMEOUT_SECONDS = 10;
    private static final int MIN_LOADING_TIMEOUT_SECONDS = 5;

    @NonNull
    private final MenuFactory adChoicesMenuFactory;

    @NonNull
    private final Context context;

    @Nullable
    private C17988q2 engine;
    private boolean isFullscreen;

    @Nullable
    private InstreamAdListener listener;
    private int loadingTimeoutSeconds;

    @Nullable
    private float[] midpoints;

    @Nullable
    private InstreamAdPlayer player;

    @Nullable
    private C18054u2 section;

    @Nullable
    private float[] userMidpoints;
    private float videoDuration;

    @Nullable
    private InstreamAdVideoMotionPlayer videoMotionPlayer;
    private float volume;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class InstreamAdBanner {

        @Nullable
        public final ImageData adChoicesIcon;

        @NonNull
        public final String advertisingLabel;

        @NonNull
        public final String ageRestrictions;
        public final boolean allowClose;
        public final float allowCloseDelay;
        public final boolean allowPause;

        @Nullable
        public final String bundleId;

        @NonNull
        public final List<InstreamAdCompanionBanner> companionBanners;

        @Nullable
        public final String ctaText;

        @NonNull
        public final String disclaimer;
        public final float duration;
        public final boolean hasAdChoices;
        public final boolean hasShoppable;

        /* JADX INFO: renamed from: id */
        @NonNull
        public final String f128293id;

        @Nullable
        public final List<ShoppableAdsItem> shoppableAdsItems;
        public final int videoHeight;
        public final int videoWidth;

        private InstreamAdBanner(@NonNull String str, boolean z2, float f3, float f4, int i3, int i4, @Nullable String str2, boolean z3, boolean z4, @NonNull List<InstreamAdCompanionBanner> list, boolean z5, @NonNull String str3, @Nullable ImageData imageData, @Nullable List<ShoppableAdsItem> list2, @Nullable String str4, @NonNull String str5, @NonNull String str6) {
            this.f128293id = str;
            this.allowClose = z2;
            this.allowCloseDelay = f3;
            this.duration = f4;
            this.videoHeight = i4;
            this.videoWidth = i3;
            this.ctaText = str2;
            this.allowPause = z3;
            this.hasShoppable = z4;
            this.companionBanners = list;
            this.hasAdChoices = z5;
            this.advertisingLabel = str3;
            this.adChoicesIcon = imageData;
            this.shoppableAdsItems = list2;
            this.bundleId = str4;
            this.disclaimer = str5;
            this.ageRestrictions = str6;
        }

        @NonNull
        public static InstreamAdBanner newBanner(@NonNull AbstractC17786f0 abstractC17786f0) {
            ImageData imageDataM116544c;
            boolean z2;
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < abstractC17786f0.getCompanionBanners().size(); i3++) {
                arrayList.add(InstreamAdCompanionBanner.newBanner(abstractC17786f0.getCompanionBanners().get(i3)));
            }
            if (abstractC17786f0.getAdChoices() != null) {
                imageDataM116544c = abstractC17786f0.getAdChoices().m116544c();
                z2 = true;
            } else {
                imageDataM116544c = null;
                z2 = false;
            }
            C17829h9 shoppableAdsData = abstractC17786f0.getShoppableAdsData();
            return new InstreamAdBanner(abstractC17786f0.getId(), abstractC17786f0.isAllowClose(), abstractC17786f0.getAllowCloseDelay(), abstractC17786f0.getDuration(), abstractC17786f0.getWidth(), abstractC17786f0.getHeight(), abstractC17786f0.getCtaText(), abstractC17786f0.isAllowPause(), abstractC17786f0.getShoppableBanner() != null, arrayList, z2, abstractC17786f0.getAdvertisingLabel(), imageDataM116544c, shoppableAdsData != null ? new ArrayList(shoppableAdsData.m116944a()) : null, abstractC17786f0.getBundleId(), abstractC17786f0.getDisclaimer(), abstractC17786f0.getAgeRestrictions());
        }

        @NonNull
        public String toString() {
            return "InstreamAdBanner{duration=" + this.duration + ", allowClose=" + this.allowClose + ", allowCloseDelay=" + this.allowCloseDelay + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", hasAdChoices=" + this.hasAdChoices + ", allowPause=" + this.allowPause + ", hasShoppable=" + this.hasShoppable + ", id='" + this.f128293id + "', advertisingLabel='" + this.advertisingLabel + "', companionBanners=" + this.companionBanners + ", ctaText='" + this.ctaText + "', bundleId='" + this.bundleId + "', disclaimer='" + this.disclaimer + "', ageRestrictions='" + this.ageRestrictions + "', adChoicesIcon=" + this.adChoicesIcon + ", shoppableAdsItems=" + this.shoppableAdsItems + '}';
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class InstreamAdCompanionBanner {

        @Nullable
        public final String adSlotID;

        @Nullable
        public final String apiFramework;
        public final int assetHeight;
        public final int assetWidth;

        @Nullable
        public final String bundleId;
        public final int expandedHeight;
        public final int expandedWidth;
        public final int height;

        @Nullable
        public final String htmlResource;

        @Nullable
        public final String iframeResource;
        public final boolean isClickable;

        @Nullable
        public final String required;

        @Nullable
        public final String staticResource;
        public final int width;

        private InstreamAdCompanionBanner(int i3, int i4, int i5, int i6, int i7, int i8, boolean z2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
            this.width = i3;
            this.height = i4;
            this.assetWidth = i5;
            this.assetHeight = i6;
            this.expandedWidth = i7;
            this.expandedHeight = i8;
            this.isClickable = z2;
            this.staticResource = str;
            this.iframeResource = str2;
            this.htmlResource = str3;
            this.apiFramework = str4;
            this.adSlotID = str5;
            this.required = str6;
            this.bundleId = str7;
        }

        @NonNull
        public static InstreamAdCompanionBanner newBanner(@NonNull C17770e1 c17770e1) {
            return new InstreamAdCompanionBanner(c17770e1.getWidth(), c17770e1.getHeight(), c17770e1.getAssetWidth(), c17770e1.getAssetHeight(), c17770e1.getExpandedWidth(), c17770e1.getExpandedHeight(), !TextUtils.isEmpty(c17770e1.getTrackingLink()), c17770e1.getStaticResource(), c17770e1.getIframeResource(), c17770e1.getHtmlResource(), c17770e1.getApiFramework(), c17770e1.getAdSlotID(), c17770e1.getRequired(), c17770e1.getBundleId());
        }

        @NonNull
        public String toString() {
            return "InstreamAdCompanionBanner{width=" + this.width + ", height=" + this.height + ", assetWidth=" + this.assetWidth + ", assetHeight=" + this.assetHeight + ", expandedWidth=" + this.expandedWidth + ", expandedHeight=" + this.expandedHeight + ", isClickable=" + this.isClickable + ", staticResource='" + this.staticResource + "', iframeResource='" + this.iframeResource + "', htmlResource='" + this.htmlResource + "', apiFramework='" + this.apiFramework + "', adSlotID='" + this.adSlotID + "', required='" + this.required + "', bundleId='" + this.bundleId + "'}";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface InstreamAdListener {
        void onBannerComplete(@NonNull InstreamAd instreamAd, @NonNull InstreamAdBanner instreamAdBanner);

        void onBannerPause(@NonNull InstreamAd instreamAd, @NonNull InstreamAdBanner instreamAdBanner);

        void onBannerResume(@NonNull InstreamAd instreamAd, @NonNull InstreamAdBanner instreamAdBanner);

        void onBannerShouldClose();

        void onBannerStart(@NonNull InstreamAd instreamAd, @NonNull InstreamAdBanner instreamAdBanner);

        void onBannerTimeLeftChange(float f3, float f4, @NonNull InstreamAd instreamAd);

        void onComplete(@NonNull String str, @NonNull InstreamAd instreamAd);

        void onError(@NonNull String str, @NonNull InstreamAd instreamAd);

        void onLoad(@NonNull InstreamAd instreamAd);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull InstreamAd instreamAd);

        void onVideoMotionBannerComplete(@NonNull InstreamAd instreamAd, @NonNull InstreamAdVideoMotionBanner instreamAdVideoMotionBanner);

        void onVideoMotionBannerShouldClose(@NonNull InstreamAd instreamAd, @NonNull InstreamAdVideoMotionBanner instreamAdVideoMotionBanner);

        void onVideoMotionBannerStart(@NonNull InstreamAd instreamAd, @NonNull InstreamAdVideoMotionBanner instreamAdVideoMotionBanner);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class InstreamAdVideoMotionBanner {

        @Nullable
        public final ImageData adChoicesIcon;
        public final boolean allowClose;
        public final float allowCloseDelay;

        @Nullable
        public final String bundleId;
        public final float duration;
        public final boolean hasAdChoices;

        /* JADX INFO: renamed from: id */
        @NonNull
        public final String f128294id;

        @NonNull
        public final VideoMotionData videoMotionData;

        private InstreamAdVideoMotionBanner(@NonNull String str, boolean z2, float f3, float f4, boolean z3, @Nullable ImageData imageData, @NonNull VideoMotionData videoMotionData, @Nullable String str2) {
            this.f128294id = str;
            this.allowClose = z2;
            this.allowCloseDelay = f3;
            this.duration = f4;
            this.hasAdChoices = z3;
            this.adChoicesIcon = imageData;
            this.videoMotionData = videoMotionData;
            this.bundleId = str2;
        }

        @Nullable
        public static InstreamAdVideoMotionBanner newBanner(@NonNull C18046ta c18046ta) {
            ImageData imageDataM116544c;
            boolean z2;
            if (c18046ta.getAdChoices() != null) {
                imageDataM116544c = c18046ta.getAdChoices().m116544c();
                z2 = true;
            } else {
                imageDataM116544c = null;
                z2 = false;
            }
            C17972p3 internalVideoMotionData = c18046ta.getInternalVideoMotionData();
            if (internalVideoMotionData == null) {
                AbstractC17864ja.m117087a("InstreamAdVideoMotionBanner: internalVideoMotionData is null");
                return null;
            }
            C17925n3 c17925n3 = internalVideoMotionData.f128803a;
            Header header = new Header(c17925n3.f128563a, c17925n3.f128564b, c17925n3.f128565c, c17925n3.f128566d, c17925n3.f128567e);
            List<C17989q3> list = internalVideoMotionData.f128804b;
            ArrayList arrayList = new ArrayList();
            for (C17989q3 c17989q3 : list) {
                arrayList.add(new VideoMotionItem(c17989q3.f128886a, c17989q3.f128892g, c17989q3.f128893h, c17989q3.f128887b, c17989q3.f128888c, c17989q3.f128889d, c17989q3.f128890e));
            }
            C17908m3 c17908m3 = internalVideoMotionData.f128805c;
            return new InstreamAdVideoMotionBanner(c18046ta.getId(), c18046ta.isAllowClose(), c18046ta.getAllowCloseDelay(), c18046ta.getDuration(), z2, imageDataM116544c, new VideoMotionData(header, arrayList, c17908m3 != null ? new Disclaimer(c17908m3.f128526a) : null), c18046ta.getBundleId());
        }

        @NonNull
        public String toString() {
            return "InstreamAdVideoMotionBanner{duration=" + this.duration + ", allowClose=" + this.allowClose + ", allowCloseDelay=" + this.allowCloseDelay + ", hasAdChoices=" + this.hasAdChoices + ", id='" + this.f128294id + "', videoMotionData=" + this.videoMotionData + ", adChoicesIcon=" + this.adChoicesIcon + ", bundleId='" + this.bundleId + "'}";
        }
    }

    public InstreamAd(int i3, @NonNull Context context) {
        super(i3, "instreamads");
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        this.adChoicesMenuFactory = new C17821h1();
        AbstractC17864ja.m117090c("Instream ad created. Version - 5.22.1");
    }

    public InstreamAd(int i3, @NonNull MenuFactory menuFactory, @NonNull Context context) {
        super(i3, "instreamads");
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        this.adChoicesMenuFactory = menuFactory;
        AbstractC17864ja.m117090c("Instream ad created. Version - 5.22.1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable C18054u2 c18054u2, @Nullable IAdLoadingError iAdLoadingError) {
        InstreamAdListener instreamAdListener = this.listener;
        if (instreamAdListener == null) {
            return;
        }
        if (c18054u2 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128504o;
            }
            instreamAdListener.onNoAd(iAdLoadingError, this);
            return;
        }
        if (!c18054u2.m118000d()) {
            InstreamAdListener instreamAdListener2 = this.listener;
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128507r;
            }
            instreamAdListener2.onNoAd(iAdLoadingError, this);
            return;
        }
        this.section = c18054u2;
        C17988q2 c17988q2M117618a = C17988q2.m117618a(this, c18054u2, this.adConfig, this.metricFactory, this.adChoicesMenuFactory);
        this.engine = c17988q2M117618a;
        c17988q2M117618a.m117623a(this.loadingTimeoutSeconds);
        this.engine.m117622a(this.volume);
        InstreamAdPlayer instreamAdPlayer = this.player;
        if (instreamAdPlayer != null) {
            this.engine.m117626a(instreamAdPlayer);
        }
        InstreamAdVideoMotionPlayer instreamAdVideoMotionPlayer = this.videoMotionPlayer;
        if (instreamAdVideoMotionPlayer != null) {
            this.engine.m117627a(instreamAdVideoMotionPlayer);
        }
        configureMidpoints(this.videoDuration, this.userMidpoints);
        this.listener.onLoad(this);
    }

    private void start(@NonNull String str) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 == null) {
            AbstractC17864ja.m117087a("InstreamAd: Unable to start ad - not loaded yet");
        } else if (c17988q2.m117648c() == null) {
            AbstractC17864ja.m117087a("InstreamAd: Unable to start ad - player has not set");
        } else {
            this.engine.m117650c(str);
        }
    }

    public void configureMidpoints(float f3) {
        configureMidpoints(f3, null);
    }

    public void configureMidpoints(float f3, @Nullable float[] fArr) {
        C17857j3 c17857j3M117998a;
        String str;
        if (f3 <= 0.0f) {
            str = "InstreamAd: Midpoints are not configured, duration is not set or <= zero";
        } else {
            if (this.midpoints == null) {
                this.userMidpoints = fArr;
                this.videoDuration = f3;
                C18054u2 c18054u2 = this.section;
                if (c18054u2 == null || (c17857j3M117998a = c18054u2.m117998a(InstreamAdBreakType.MIDROLL)) == null) {
                    return;
                }
                float[] fArrM116923a = AbstractC17825h5.m116923a(c17857j3M117998a, this.userMidpoints, f3);
                this.midpoints = fArrM116923a;
                C17988q2 c17988q2 = this.engine;
                if (c17988q2 != null) {
                    c17988q2.m117638a(fArrM116923a);
                    return;
                }
                return;
            }
            str = "InstreamAd: Midpoints already configured";
        }
        AbstractC17864ja.m117087a(str);
    }

    public void configureMidpointsPercents(float f3, @Nullable float[] fArr) {
        if (fArr == null) {
            configureMidpoints(f3);
        } else {
            configureMidpoints(f3, AbstractC17825h5.m116919a(f3, fArr));
        }
    }

    public void destroy() {
        this.listener = null;
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117621a();
        }
    }

    @Nullable
    public InstreamAdListener getListener() {
        return this.listener;
    }

    public int getLoadingTimeout() {
        return this.loadingTimeoutSeconds;
    }

    @NonNull
    public float[] getMidPoints() {
        float[] fArr = this.midpoints;
        return fArr == null ? new float[0] : (float[]) fArr.clone();
    }

    @Nullable
    public InstreamAdPlayer getPlayer() {
        return this.player;
    }

    @Nullable
    public View getShoppableView(Context context) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 == null) {
            return null;
        }
        return c17988q2.m117619a(context);
    }

    public int getVideoQuality() {
        return this.adConfig.getVideoQuality();
    }

    @NonNull
    public List<String> getVideoSectionNames() {
        if (this.section == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<C17857j3> arrayListM117999c = this.section.m117999c();
        if (arrayListM117999c.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        for (C17857j3 c17857j3 : arrayListM117999c) {
            if (c17857j3.mo116565a() > 0 || c17857j3.m117048i()) {
                arrayList.add(c17857j3.m117047h());
            }
        }
        return arrayList;
    }

    public float getVolume() {
        C17988q2 c17988q2 = this.engine;
        return c17988q2 != null ? c17988q2.m117651d() : this.volume;
    }

    public void handleAdChoicesClick(@NonNull Context context) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 == null) {
            return;
        }
        c17988q2.m117641b(context);
    }

    public void handleClick() {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117652e();
        }
    }

    public void handleCompanionClick(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117642b(instreamAdCompanionBanner);
        }
    }

    public void handleCompanionClick(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner, @NonNull Context context) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117625a(instreamAdCompanionBanner, context);
        }
    }

    public void handleCompanionShow(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117649c(instreamAdCompanionBanner);
        }
    }

    public boolean isFullscreen() {
        return this.isFullscreen;
    }

    public boolean isShoppablePresented() {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            return c17988q2.m117653f();
        }
        return false;
    }

    public void load() {
        if (isLoadCalled()) {
            AbstractC17864ja.m117087a("InstreamAd: Doesn't support multiple load");
            handleResult(null, C17904m.f128509t);
        } else {
            C18004r2.m117720a(this.adConfig, this.metricFactory, this.loadingTimeoutSeconds).m117189a(new AbstractC17887l.b() { // from class: l1.a
                @Override // com.p346my.target.AbstractC17887l.b
                /* JADX INFO: renamed from: a */
                public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                    this.f183066a.handleResult((C18054u2) abstractC17985q, c17904m);
                }
            }).mo117190a(this.metricFactory.m117904a(), this.context);
        }
    }

    public void pause() {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117654g();
        }
    }

    public void resume() {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117656i();
        }
    }

    public void setFullscreen(boolean z2) {
        this.isFullscreen = z2;
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117637a(z2);
        }
    }

    public void setListener(@Nullable InstreamAdListener instreamAdListener) {
        this.listener = instreamAdListener;
    }

    public void setLoadingTimeout(int i3) {
        if (i3 < 5) {
            AbstractC17864ja.m117087a("InstreamAd: Unable to set ad loading timeout < 5, set to 5 seconds");
            this.loadingTimeoutSeconds = 5;
        } else {
            AbstractC17864ja.m117087a("InstreamAd: Ad loading timeout set to " + i3 + " seconds");
            this.loadingTimeoutSeconds = i3;
        }
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117623a(this.loadingTimeoutSeconds);
        }
    }

    public void setPlayer(@Nullable InstreamAdPlayer instreamAdPlayer) {
        this.player = instreamAdPlayer;
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117626a(instreamAdPlayer);
        }
    }

    public void setShoppablePresented(boolean z2) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117647b(z2);
        }
    }

    public void setVideoMotionPlayer(@Nullable InstreamAdVideoMotionPlayer instreamAdVideoMotionPlayer) {
        if (instreamAdVideoMotionPlayer == null) {
            return;
        }
        this.videoMotionPlayer = instreamAdVideoMotionPlayer;
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117627a(instreamAdVideoMotionPlayer);
        }
    }

    public void setVideoQuality(int i3) {
        this.adConfig.setVideoQuality(i3);
    }

    public void setVolume(float f3) {
        if (Float.compare(f3, 0.0f) < 0 || Float.compare(f3, 1.0f) > 0) {
            AbstractC17864ja.m117087a("InstreamAd: Unable to set volume" + f3 + ", volume must be in range [0..1]");
            return;
        }
        this.volume = f3;
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117622a(f3);
        }
    }

    public void shoppableAdsItemClick(@NonNull String str) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117634a(str);
        }
    }

    public void shoppableAdsItemShow(@NonNull String str) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117646b(str);
        }
    }

    public void skip() {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117657j();
        }
    }

    public void skipBanner() {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117658k();
        }
    }

    public void startMidroll(float f3) {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 == null) {
            AbstractC17864ja.m117087a("InstreamAd: Unable to start ad: not loaded yet");
        } else if (c17988q2.m117648c() == null) {
            AbstractC17864ja.m117087a("InstreamAd: Unable to start ad: player has not set");
        } else {
            this.engine.m117640b(f3);
        }
    }

    public void startPauseroll() {
        start(InstreamAdBreakType.PAUSEROLL);
    }

    public void startPostroll() {
        start(InstreamAdBreakType.POSTROLL);
    }

    public void startPreroll() {
        start(InstreamAdBreakType.PREROLL);
    }

    public void stop() {
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117659l();
        }
    }

    public void swapPlayer(@Nullable InstreamAdPlayer instreamAdPlayer) {
        this.player = instreamAdPlayer;
        C17988q2 c17988q2 = this.engine;
        if (c17988q2 != null) {
            c17988q2.m117643b(instreamAdPlayer);
        }
    }

    public void useDefaultPlayer() {
        useDefaultPlayer(true);
    }

    public void useDefaultPlayer(boolean z2) {
        C18102x2 c18102x2 = new C18102x2(this.context);
        c18102x2.setUseExoPlayer(z2);
        setPlayer(c18102x2);
    }
}
