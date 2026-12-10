package com.p346my.target.instreamads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17825h5;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC17887l;
import com.p346my.target.AbstractC17985q;
import com.p346my.target.C17736c3;
import com.p346my.target.C17757d5;
import com.p346my.target.C17770e1;
import com.p346my.target.C17808g5;
import com.p346my.target.C17821h1;
import com.p346my.target.C17904m;
import com.p346my.target.C18118y2;
import com.p346my.target.C18134z2;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.ShareButtonData;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class InstreamAudioAd extends BaseAd {
    private static final int DEFAULT_LOADING_TIMEOUT_SECONDS = 10;
    private static final int MIN_LOADING_TIMEOUT_SECONDS = 5;

    @NonNull
    private final MenuFactory adChoicesMenuFactory;
    private float audioDuration;

    @NonNull
    private final Context context;

    @Nullable
    private C18118y2 engine;

    @Nullable
    private InstreamAudioAdListener listener;
    private int loadingTimeoutSeconds;

    @Nullable
    private float[] midpoints;

    @Nullable
    private InstreamAudioAdPlayer player;

    @Nullable
    private C17736c3 section;

    @Nullable
    private float[] userMidpoints;
    private float volume;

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

    /* JADX INFO: loaded from: classes5.dex */
    public static final class InstreamAudioAdBanner {

        @Nullable
        public final ImageData adChoicesIcon;

        @Nullable
        public final String adText;

        @NonNull
        public final String advertisingLabel;
        public final boolean allowPause;
        public final boolean allowSeek;
        public final boolean allowSkip;
        public final boolean allowTrackChange;

        @Nullable
        public final String bundleId;

        @NonNull
        public final List<InstreamAdCompanionBanner> companionBanners;
        public final float duration;
        public final boolean hasAdChoices;

        @NonNull
        public final ArrayList<ShareButtonData> shareButtonDatas;

        private InstreamAudioAdBanner(boolean z2, boolean z3, boolean z4, float f3, @Nullable String str, boolean z5, @NonNull ArrayList<ShareButtonData> arrayList, @NonNull List<InstreamAdCompanionBanner> list, boolean z6, @NonNull String str2, @Nullable ImageData imageData, @Nullable String str3) {
            this.allowSeek = z2;
            this.allowSkip = z3;
            this.allowPause = z5;
            this.allowTrackChange = z4;
            this.duration = f3;
            this.adText = str;
            this.shareButtonDatas = arrayList;
            this.companionBanners = list;
            this.hasAdChoices = z6;
            this.advertisingLabel = str2;
            this.adChoicesIcon = imageData;
            this.bundleId = str3;
        }

        @NonNull
        public static InstreamAudioAdBanner newBanner(@NonNull C17757d5 c17757d5) {
            ImageData imageDataM116544c;
            boolean z2;
            ArrayList arrayList = new ArrayList();
            Iterator<C17770e1> it = c17757d5.getCompanionBanners().iterator();
            while (it.hasNext()) {
                arrayList.add(InstreamAdCompanionBanner.newBanner(it.next()));
            }
            if (c17757d5.getAdChoices() != null) {
                imageDataM116544c = c17757d5.getAdChoices().m116544c();
                z2 = true;
            } else {
                imageDataM116544c = null;
                z2 = false;
            }
            return new InstreamAudioAdBanner(c17757d5.isAllowSeek(), c17757d5.isAllowSkip(), c17757d5.isAllowTrackChange(), c17757d5.getDuration(), c17757d5.getAdText(), c17757d5.isAllowPause(), c17757d5.getShareButtonDatas(), arrayList, z2, c17757d5.getAdvertisingLabel(), imageDataM116544c, c17757d5.getBundleId());
        }

        @NonNull
        public String toString() {
            return "InstreamAudioAdBanner{duration=" + this.duration + ", allowSeek=" + this.allowSeek + ", allowPause=" + this.allowPause + ", allowSkip=" + this.allowSkip + ", allowTrackChange=" + this.allowTrackChange + ", hasAdChoices=" + this.hasAdChoices + ", adChoicesIcon=" + this.adChoicesIcon + ", adText='" + this.adText + "', bundleId='" + this.bundleId + "', shareButtonDatas=" + this.shareButtonDatas + ", companionBanners=" + this.companionBanners + ", advertisingLabel='" + this.advertisingLabel + "'}";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface InstreamAudioAdListener {
        void onBannerComplete(@NonNull InstreamAudioAd instreamAudioAd, @NonNull InstreamAudioAdBanner instreamAudioAdBanner);

        void onBannerShouldClose(@NonNull InstreamAudioAd instreamAudioAd, @NonNull InstreamAudioAdBanner instreamAudioAdBanner);

        void onBannerStart(@NonNull InstreamAudioAd instreamAudioAd, @NonNull InstreamAudioAdBanner instreamAudioAdBanner);

        void onBannerTimeLeftChange(float f3, float f4, @NonNull InstreamAudioAd instreamAudioAd);

        void onComplete(@NonNull String str, @NonNull InstreamAudioAd instreamAudioAd);

        void onError(@NonNull String str, @NonNull InstreamAudioAd instreamAudioAd);

        void onLoad(@NonNull InstreamAudioAd instreamAudioAd);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull InstreamAudioAd instreamAudioAd);
    }

    public InstreamAudioAd(int i3, @NonNull Context context) {
        super(i3, "instreamaudioads");
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        this.adChoicesMenuFactory = new C17821h1();
        AbstractC17864ja.m117090c("Instream audio ad created. Version - 5.22.1");
    }

    public InstreamAudioAd(int i3, @NonNull MenuFactory menuFactory, @NonNull Context context) {
        super(i3, "instreamaudioads");
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        this.adChoicesMenuFactory = menuFactory;
        AbstractC17864ja.m117090c("Instream audio ad created. Version - 5.22.1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable C17736c3 c17736c3, @Nullable IAdLoadingError iAdLoadingError) {
        InstreamAudioAdListener instreamAudioAdListener = this.listener;
        if (instreamAudioAdListener == null) {
            return;
        }
        if (c17736c3 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128504o;
            }
            instreamAudioAdListener.onNoAd(iAdLoadingError, this);
            return;
        }
        if (!c17736c3.m116568d()) {
            InstreamAudioAdListener instreamAudioAdListener2 = this.listener;
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128507r;
            }
            instreamAudioAdListener2.onNoAd(iAdLoadingError, this);
            return;
        }
        this.section = c17736c3;
        C18118y2 c18118y2M118288a = C18118y2.m118288a(this, c17736c3, this.adConfig, this.metricFactory, this.adChoicesMenuFactory);
        this.engine = c18118y2M118288a;
        c18118y2M118288a.m118292a(this.loadingTimeoutSeconds);
        this.engine.m118291a(this.volume);
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.player;
        if (instreamAudioAdPlayer != null) {
            this.engine.m118301a(instreamAudioAdPlayer);
        }
        configureMidpoints(this.audioDuration, this.userMidpoints);
        this.listener.onLoad(this);
    }

    private void start(@NonNull String str) {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 == null) {
            AbstractC17864ja.m117087a("InstreamAudioAd: Unable to start ad – not loaded yet");
        } else if (c18118y2.m118311c() == null) {
            AbstractC17864ja.m117087a("InstreamAudioAd: Unable to start ad – player has not set");
        } else {
            this.engine.m118303a(str);
        }
    }

    public void configureMidpoints(float f3) {
        configureMidpoints(f3, null);
    }

    public void configureMidpoints(float f3, @Nullable float[] fArr) {
        C17808g5 c17808g5M116566a;
        String str;
        if (f3 <= 0.0f) {
            str = "InstreamAudioAd: Midpoints are not configured, duration is not set or <= zero";
        } else {
            if (this.midpoints == null) {
                this.userMidpoints = fArr;
                this.audioDuration = f3;
                C17736c3 c17736c3 = this.section;
                if (c17736c3 == null || (c17808g5M116566a = c17736c3.m116566a(InstreamAdBreakType.MIDROLL)) == null) {
                    return;
                }
                float[] fArrM116921a = AbstractC17825h5.m116921a(c17808g5M116566a, this.userMidpoints, f3);
                this.midpoints = fArrM116921a;
                C18118y2 c18118y2 = this.engine;
                if (c18118y2 != null) {
                    c18118y2.m118305a(fArrM116921a);
                    return;
                }
                return;
            }
            str = "InstreamAudioAd: Midpoints already configured";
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
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118290a();
        }
    }

    @Nullable
    public InstreamAudioAdBanner getCurrentBanner() {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            return c18118y2.m118306b();
        }
        return null;
    }

    @Nullable
    public InstreamAudioAdListener getListener() {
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
    public InstreamAudioAdPlayer getPlayer() {
        return this.player;
    }

    public float getVolume() {
        C18118y2 c18118y2 = this.engine;
        return c18118y2 != null ? c18118y2.m118313d() : this.volume;
    }

    public void handleAdChoicesClick(@NonNull Context context) {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 == null) {
            return;
        }
        c18118y2.m118293a(context);
    }

    public void handleClick() {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118314e();
        }
    }

    public void handleCompanionClick(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner) {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118310b(instreamAdCompanionBanner);
        }
    }

    public void handleCompanionClick(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner, @NonNull Context context) {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118300a(instreamAdCompanionBanner, context);
        }
    }

    public void handleCompanionShow(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner) {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118312c(instreamAdCompanionBanner);
        }
    }

    public void load() {
        if (isLoadCalled()) {
            AbstractC17864ja.m117087a("InstreamAudioAd: Doesn't support multiple load");
            handleResult(null, C17904m.f128509t);
        } else {
            C18134z2.m118388a(this.adConfig, this.metricFactory, this.loadingTimeoutSeconds).m117189a(new AbstractC17887l.b() { // from class: l1.b
                @Override // com.p346my.target.AbstractC17887l.b
                /* JADX INFO: renamed from: a */
                public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                    this.f183067a.handleResult((C17736c3) abstractC17985q, c17904m);
                }
            }).mo117190a(this.metricFactory.m117904a(), this.context);
        }
    }

    public void pause() {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118315f();
        }
    }

    public void resume() {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118317h();
        }
    }

    public void setListener(@Nullable InstreamAudioAdListener instreamAudioAdListener) {
        this.listener = instreamAudioAdListener;
    }

    public void setLoadingTimeout(int i3) {
        if (i3 < 5) {
            AbstractC17864ja.m117087a("InstreamAudioAd: Unable to set ad loading timeout < 5, set to 5 seconds");
            this.loadingTimeoutSeconds = 5;
        } else {
            AbstractC17864ja.m117087a("InstreamAudioAd: Ad loading timeout set to " + i3 + " seconds");
            this.loadingTimeoutSeconds = i3;
        }
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118292a(this.loadingTimeoutSeconds);
        }
    }

    public void setPlayer(@Nullable InstreamAudioAdPlayer instreamAudioAdPlayer) {
        this.player = instreamAudioAdPlayer;
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118301a(instreamAudioAdPlayer);
        }
    }

    public void setVolume(float f3) {
        if (Float.compare(f3, 0.0f) < 0 || Float.compare(f3, 1.0f) > 0) {
            AbstractC17864ja.m117087a("InstreamAudioAd: Unable to set volume" + f3 + ", volume must be in range [0..1]");
            return;
        }
        this.volume = f3;
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118291a(f3);
        }
    }

    public void skip() {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118318i();
        }
    }

    public void skipBanner() {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118319j();
        }
    }

    public void startMidroll(float f3) {
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 == null) {
            AbstractC17864ja.m117087a("InstreamAudioAd: Unable to start ad – not loaded yet");
        } else if (c18118y2.m118311c() == null) {
            AbstractC17864ja.m117087a("InstreamAudioAd: Unable to start ad – player has not set");
        } else {
            this.engine.m118307b(f3);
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
        C18118y2 c18118y2 = this.engine;
        if (c18118y2 != null) {
            c18118y2.m118320k();
        }
    }
}
