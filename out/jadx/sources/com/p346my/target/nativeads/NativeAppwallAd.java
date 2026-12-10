package com.p346my.target.nativeads;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC17985q;
import com.p346my.target.C17723b7;
import com.p346my.target.C17740c7;
import com.p346my.target.C17779ea;
import com.p346my.target.C17793f7;
import com.p346my.target.C17904m;
import com.p346my.target.C17954o2;
import com.p346my.target.C17959o7;
import com.p346my.target.C18116y0;
import com.p346my.target.C18138z6;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.banners.NativeAppwallBanner;
import com.p346my.target.nativeads.views.AppwallAdView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class NativeAppwallAd extends BaseAd {
    private static final String DEFAULT_TITLE = "Apps";
    private static final int DEFAULT_TITLE_BACKGROUND_COLOR = -12232093;
    private static final int DEFAULT_TITLE_SUPPLEMENTARY_COLOR = -13220531;
    private static final int DEFAULT_TITLE_TEXT_COLOR = -1;

    @NonNull
    private final ArrayList<NativeAppwallBanner> banners;

    @NonNull
    private final HashMap<NativeAppwallBanner, C18138z6> bannersMap;

    @NonNull
    private final C18116y0 clickHandler;

    @NonNull
    private final Context context;

    @Nullable
    private C17723b7 engine;
    private boolean hideStatusBarInDialog;

    @Nullable
    private AppwallAdListener listener;

    @Nullable
    private C17793f7 section;

    @NonNull
    private String title;
    private int titleBackgroundColor;
    private int titleSupplementaryColor;
    private int titleTextColor;

    @Nullable
    private WeakReference<AppwallAdView> viewWeakReference;

    /* JADX INFO: loaded from: classes7.dex */
    public interface AppwallAdListener {
        void onClick(@NonNull NativeAppwallBanner nativeAppwallBanner, @NonNull NativeAppwallAd nativeAppwallAd);

        void onDismiss(@NonNull NativeAppwallAd nativeAppwallAd);

        void onDisplay(@NonNull NativeAppwallAd nativeAppwallAd);

        void onLoad(@NonNull NativeAppwallAd nativeAppwallAd);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull NativeAppwallAd nativeAppwallAd);
    }

    public NativeAppwallAd(int i3, @NonNull Context context) {
        super(i3, "appwall");
        this.clickHandler = C18116y0.m118265a();
        this.bannersMap = new HashMap<>();
        this.banners = new ArrayList<>();
        this.title = DEFAULT_TITLE;
        this.titleBackgroundColor = DEFAULT_TITLE_BACKGROUND_COLOR;
        this.titleSupplementaryColor = DEFAULT_TITLE_SUPPLEMENTARY_COLOR;
        this.titleTextColor = -1;
        this.hideStatusBarInDialog = false;
        this.context = context;
        this.adConfig.setCachePolicy(0);
        AbstractC17864ja.m117090c("Native appwall ad created. Version - 5.22.1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable C17793f7 c17793f7, @Nullable IAdLoadingError iAdLoadingError) {
        AppwallAdListener appwallAdListener = this.listener;
        if (appwallAdListener == null) {
            return;
        }
        if (c17793f7 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128498i;
            }
            appwallAdListener.onNoAd(iAdLoadingError, this);
            return;
        }
        this.section = c17793f7;
        for (C18138z6 c18138z6 : c17793f7.m116771c()) {
            NativeAppwallBanner nativeAppwallBannerNewBanner = NativeAppwallBanner.newBanner(c18138z6);
            this.banners.add(nativeAppwallBannerNewBanner);
            this.bannersMap.put(nativeAppwallBannerNewBanner, c18138z6);
        }
        this.listener.onLoad(this);
    }

    public static void loadImageToView(@NonNull ImageData imageData, @NonNull ImageView imageView) {
        C17954o2.m117514b(imageData, imageView);
    }

    public void destroy() {
        unregisterAppwallAdView();
        C17723b7 c17723b7 = this.engine;
        if (c17723b7 != null) {
            c17723b7.m116504a();
            this.engine = null;
        }
        this.listener = null;
    }

    public void dismiss() {
        C17723b7 c17723b7 = this.engine;
        if (c17723b7 != null) {
            c17723b7.m116509b();
        }
    }

    @NonNull
    public ArrayList<NativeAppwallBanner> getBanners() {
        return this.banners;
    }

    public long getCachePeriod() {
        return this.adConfig.getCachePeriod();
    }

    @Nullable
    public AppwallAdListener getListener() {
        return this.listener;
    }

    @NonNull
    public String getTitle() {
        return this.title;
    }

    public int getTitleBackgroundColor() {
        return this.titleBackgroundColor;
    }

    public int getTitleSupplementaryColor() {
        return this.titleSupplementaryColor;
    }

    public int getTitleTextColor() {
        return this.titleTextColor;
    }

    public void handleBannerClick(NativeAppwallBanner nativeAppwallBanner) {
        C18138z6 c18138z6 = this.bannersMap.get(nativeAppwallBanner);
        if (c18138z6 == null) {
            AbstractC17864ja.m117087a("NativeAppwallAd: Unable to handle banner click - no internal banner for id " + nativeAppwallBanner.getId());
            return;
        }
        this.clickHandler.m118268a(c18138z6, 1, this.context);
        if (this.section != null) {
            nativeAppwallBanner.setHasNotification(false);
            C17959o7.m117552a(this.section, this.adConfig).m117555a(c18138z6, false, this.context);
        }
        AppwallAdListener appwallAdListener = this.listener;
        if (appwallAdListener != null) {
            appwallAdListener.onClick(nativeAppwallBanner, this);
        }
    }

    public void handleBannerShow(@NonNull NativeAppwallBanner nativeAppwallBanner) {
        C18138z6 c18138z6 = this.bannersMap.get(nativeAppwallBanner);
        if (c18138z6 != null) {
            C17779ea.m116730a(c18138z6.getStatHolder().m116690b("playbackStarted"), this.context);
            return;
        }
        AbstractC17864ja.m117087a("NativeAppwallAd: Unable to handle banner show - no internal banner for id " + nativeAppwallBanner.getId());
    }

    public void handleBannersShow(@NonNull List<NativeAppwallBanner> list) {
        ArrayList arrayList = new ArrayList();
        for (NativeAppwallBanner nativeAppwallBanner : list) {
            C18138z6 c18138z6 = this.bannersMap.get(nativeAppwallBanner);
            if (c18138z6 != null) {
                AbstractC17864ja.m117087a("NativeAppwallAd: Ad shown, banner Id = " + nativeAppwallBanner.getId());
                arrayList.addAll(c18138z6.getStatHolder().m116690b("playbackStarted"));
            } else {
                AbstractC17864ja.m117087a("NativeAppwallAd: Unable to handle banner show - no internal banner for id " + nativeAppwallBanner.getId());
            }
        }
        if (arrayList.size() > 0) {
            C17779ea.m116730a(arrayList, this.context);
        }
    }

    public boolean hasNotifications() {
        Iterator<NativeAppwallBanner> it = this.bannersMap.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().isHasNotification()) {
                return true;
            }
        }
        return false;
    }

    public boolean isAutoLoadImages() {
        int cachePolicy = this.adConfig.getCachePolicy();
        return cachePolicy == 0 || cachePolicy == 1;
    }

    public boolean isHideStatusBarInDialog() {
        return this.hideStatusBarInDialog;
    }

    public void load() {
        if (isLoadCalled()) {
            AbstractC17864ja.m117087a("NativeAppwallAd: Appwall ad doesn't support multiple load");
            handleResult(null, C17904m.f128509t);
        } else {
            C17740c7.m116602a(this.adConfig, this.metricFactory).m117189a(new C17740c7.b() { // from class: com.my.target.nativeads.c
                @Override // com.p346my.target.AbstractC17887l.b
                /* JADX INFO: renamed from: a */
                public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                    this.f128669a.handleResult((C17793f7) abstractC17985q, c17904m);
                }
            }).mo117190a(this.metricFactory.m117904a(), this.context);
        }
    }

    @Nullable
    public String prepareBannerClickLink(NativeAppwallBanner nativeAppwallBanner) {
        C18138z6 c18138z6 = this.bannersMap.get(nativeAppwallBanner);
        if (c18138z6 != null) {
            C17779ea.m116730a(c18138z6.getStatHolder().m116690b("click"), this.context);
            C17793f7 c17793f7 = this.section;
            if (c17793f7 != null) {
                C17959o7.m117552a(c17793f7, this.adConfig).m117555a(c18138z6, false, this.context);
            }
            return c18138z6.getTrackingLink();
        }
        AbstractC17864ja.m117087a("NativeAppwallAd: Unable to handle banner click - no internal banner for id " + nativeAppwallBanner.getId());
        return null;
    }

    public void registerAppwallAdView(@NonNull AppwallAdView appwallAdView) {
        unregisterAppwallAdView();
        this.viewWeakReference = new WeakReference<>(appwallAdView);
        appwallAdView.setAppwallAdViewListener(new AppwallAdView.AppwallAdViewListener() { // from class: com.my.target.nativeads.NativeAppwallAd.1
            @Override // com.my.target.nativeads.views.AppwallAdView.AppwallAdViewListener
            public void onBannerClick(@NonNull NativeAppwallBanner nativeAppwallBanner) {
                AppwallAdView appwallAdView2;
                NativeAppwallAd.this.handleBannerClick(nativeAppwallBanner);
                WeakReference weakReference = NativeAppwallAd.this.viewWeakReference;
                if (weakReference == null || (appwallAdView2 = (AppwallAdView) weakReference.get()) == null) {
                    return;
                }
                appwallAdView2.notifyDataSetChanged();
            }

            @Override // com.my.target.nativeads.views.AppwallAdView.AppwallAdViewListener
            public void onBannersShow(@NonNull List<NativeAppwallBanner> list) {
                NativeAppwallAd.this.handleBannersShow(list);
            }
        });
    }

    public void setAutoLoadImages(boolean z2) {
        this.adConfig.setCachePolicy(0);
    }

    public void setCachePeriod(long j3) {
        this.adConfig.setCachePeriod(j3);
    }

    public void setHideStatusBarInDialog(boolean z2) {
        this.hideStatusBarInDialog = z2;
    }

    public void setListener(@Nullable AppwallAdListener appwallAdListener) {
        this.listener = appwallAdListener;
    }

    public void setTitle(@NonNull String str) {
        this.title = str;
    }

    public void setTitleBackgroundColor(int i3) {
        this.titleBackgroundColor = i3;
    }

    public void setTitleSupplementaryColor(int i3) {
        this.titleSupplementaryColor = i3;
    }

    public void setTitleTextColor(int i3) {
        this.titleTextColor = i3;
    }

    public void show() {
        if (this.section == null || this.banners.size() <= 0) {
            AbstractC17864ja.m117090c("Native appwall ad show - no ad");
            return;
        }
        if (this.engine == null) {
            this.engine = C17723b7.m116503a(this);
        }
        this.engine.m116506a(this.context);
    }

    public void unregisterAppwallAdView() {
        WeakReference<AppwallAdView> weakReference = this.viewWeakReference;
        if (weakReference != null) {
            AppwallAdView appwallAdView = weakReference.get();
            if (appwallAdView != null) {
                appwallAdView.setAppwallAdViewListener(null);
            }
            this.viewWeakReference.clear();
            this.viewWeakReference = null;
        }
    }
}
