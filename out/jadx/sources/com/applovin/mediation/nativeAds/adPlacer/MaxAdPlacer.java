package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.C4285dd;
import com.applovin.impl.C4471ie;
import com.applovin.impl.C5312yc;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
public class MaxAdPlacer implements C4285dd.a {

    /* JADX INFO: renamed from: a */
    private AppLovinSdkUtils.Size f61038a;

    /* JADX INFO: renamed from: b */
    private MaxNativeAdViewBinder f61039b;

    /* JADX INFO: renamed from: c */
    private final C5312yc f61040c;

    /* JADX INFO: renamed from: d */
    private final C4285dd f61041d;

    /* JADX INFO: renamed from: e */
    private Listener f61042e;
    protected final C5030n logger;
    protected final C5018j sdk;

    public interface Listener {
        void onAdClicked(MaxAd maxAd);

        void onAdLoaded(int i3);

        void onAdRemoved(int i3);

        void onAdRevenuePaid(MaxAd maxAd);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        this.f61038a = AppLovinSdkUtils.Size.ZERO;
        C5018j c5018jM54599a = appLovinSdk.m54599a();
        this.sdk = c5018jM54599a;
        C5030n c5030nM52003I = c5018jM54599a.m52003I();
        this.logger = c5030nM52003I;
        this.f61040c = new C5312yc(maxAdPlacerSettings);
        this.f61041d = new C4285dd(maxAdPlacerSettings, context, this);
        if (C5030n.m52216a()) {
            c5030nM52003I.m52227a("MaxAdPlacer", "Initializing ad placer with settings: " + maxAdPlacerSettings);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m54584a() {
        int iM54141c;
        while (this.f61041d.m47290d() && (iM54141c = this.f61040c.m54141c()) != -1) {
            if (C5030n.m52216a()) {
                this.logger.m52227a("MaxAdPlacer", "Placing ad at position: " + iM54141c);
            }
            this.f61040c.m54136a(this.f61041d.m47288b(), iM54141c);
            Listener listener = this.f61042e;
            if (listener != null) {
                listener.onAdLoaded(iM54141c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m54585a(int i3) {
        if (C5030n.m52216a()) {
            this.logger.m52227a("MaxAdPlacer", "Removing item at position: " + i3);
        }
        this.f61040c.m54149i(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m54586a(int i3, Collection collection) {
        if (C5030n.m52216a()) {
            this.logger.m52227a("MaxAdPlacer", "Clearing trailing ads after position " + i3);
        }
        this.f61040c.m54137a(collection);
    }

    /* JADX INFO: renamed from: a */
    private void m54588a(Collection collection, Runnable runnable) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.f61041d.m47286a(this.f61040c.m54134a(((Integer) it.next()).intValue()));
        }
        runnable.run();
        if (collection.isEmpty()) {
            return;
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a("MaxAdPlacer", "Removed " + collection.size() + " ads from stream: " + collection);
        }
        if (this.f61042e != null) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                this.f61042e.onAdRemoved(((Integer) it2.next()).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m54589b() {
        if (C5030n.m52216a()) {
            this.logger.m52227a("MaxAdPlacer", "Clearing all cached ads");
        }
        this.f61040c.m54135a();
        this.f61041d.m47285a();
    }

    public void clearAds() {
        m54588a(this.f61040c.m54139b(), new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f61063b.m54589b();
            }
        });
    }

    public Collection<Integer> clearTrailingAds(final int i3) {
        final Collection<Integer> collectionM54145e = this.f61040c.m54145e(i3);
        if (!collectionM54145e.isEmpty()) {
            m54588a(collectionM54145e, new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61064b.m54586a(i3, collectionM54145e);
                }
            });
        }
        return collectionM54145e;
    }

    public void destroy() {
        if (C5030n.m52216a()) {
            this.logger.m52227a("MaxAdPlacer", "Destroying ad placer");
        }
        clearAds();
        this.f61041d.m47289c();
    }

    public long getAdItemId(int i3) {
        if (isFilledPosition(i3)) {
            return -System.identityHashCode(this.f61040c.m54134a(i3));
        }
        return 0L;
    }

    public AppLovinSdkUtils.Size getAdSize(int i3, int i4) {
        if (isFilledPosition(i3)) {
            AppLovinSdkUtils.Size size = this.f61038a;
            boolean z2 = size != AppLovinSdkUtils.Size.ZERO;
            int iMin = Math.min(z2 ? size.getWidth() : 360, i4);
            C4471ie c4471ie = (C4471ie) this.f61040c.m54134a(i3);
            if ("small_template_1".equalsIgnoreCase(c4471ie.m48809r0())) {
                return new AppLovinSdkUtils.Size(iMin, z2 ? this.f61038a.getHeight() : 120);
            }
            if (MaxNativeAdView.MEDIUM_TEMPLATE_1.equalsIgnoreCase(c4471ie.m48809r0())) {
                return new AppLovinSdkUtils.Size(iMin, (int) (((double) iMin) / (z2 ? ((double) this.f61038a.getWidth()) / ((double) this.f61038a.getHeight()) : 1.2d)));
            }
            if (z2) {
                return this.f61038a;
            }
            if (c4471ie.m48806o0() != null) {
                View mainView = c4471ie.m48806o0().getMainView();
                return new AppLovinSdkUtils.Size(mainView.getMeasuredWidth(), mainView.getMeasuredHeight());
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public int getAdjustedCount(int i3) {
        return this.f61040c.m54138b(i3);
    }

    public int getAdjustedPosition(int i3) {
        return this.f61040c.m54142c(i3);
    }

    public int getOriginalPosition(int i3) {
        return this.f61040c.m54144d(i3);
    }

    public void insertItem(int i3) {
        if (C5030n.m52216a()) {
            this.logger.m52227a("MaxAdPlacer", "Inserting item at position: " + i3);
        }
        this.f61040c.m54146f(i3);
    }

    public boolean isAdPosition(int i3) {
        return this.f61040c.m54147g(i3);
    }

    public boolean isFilledPosition(int i3) {
        return this.f61040c.m54148h(i3);
    }

    public void loadAds() {
    }

    public void moveItem(int i3, int i4) {
        this.f61040c.m54140b(i3, i4);
    }

    @Override // com.applovin.impl.C4285dd.a
    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.f61042e;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // com.applovin.impl.C4285dd.a
    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.f61042e;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.impl.C4285dd.a
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        if (C5030n.m52216a()) {
            this.logger.m52230b("MaxAdPlacer", "Native ad failed to load: " + maxError);
        }
    }

    @Override // com.applovin.impl.C4285dd.a
    public void onNativeAdLoaded() {
    }

    public void removeItem(final int i3) {
        m54588a(isFilledPosition(i3) ? Collections.singletonList(Integer.valueOf(i3)) : Collections.emptyList(), new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f61061b.m54585a(i3);
            }
        });
    }

    public void renderAd(int i3, ViewGroup viewGroup) {
        MaxAd maxAdM54134a = this.f61040c.m54134a(i3);
        if (maxAdM54134a == null) {
            if (C5030n.m52216a()) {
                this.logger.m52227a("MaxAdPlacer", "An ad is not available for position: " + i3);
                return;
            }
            return;
        }
        MaxNativeAdView maxNativeAdViewM48806o0 = ((C4471ie) maxAdM54134a).m48806o0();
        if (maxNativeAdViewM48806o0 == null) {
            if (this.f61039b == null) {
                if (C5030n.m52216a()) {
                    this.logger.m52230b("MaxAdPlacer", "Unable to render ad at position: " + i3 + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
                    return;
                }
                return;
            }
            maxNativeAdViewM48806o0 = new MaxNativeAdView(this.f61039b, viewGroup.getContext());
            if (this.f61041d.m47287a(maxNativeAdViewM48806o0, maxAdM54134a)) {
                if (C5030n.m52216a()) {
                    this.logger.m52227a("MaxAdPlacer", "Rendered ad at position: " + i3);
                }
            } else if (C5030n.m52216a()) {
                this.logger.m52230b("MaxAdPlacer", "Unable to render ad at position: " + i3);
            }
        } else if (C5030n.m52216a()) {
            this.logger.m52227a("MaxAdPlacer", "Using pre-rendered ad at position: " + i3);
        }
        for (int childCount = viewGroup.getChildCount(); childCount >= 0; childCount--) {
            if (viewGroup.getChildAt(childCount) instanceof MaxNativeAdView) {
                viewGroup.removeViewAt(childCount);
            }
        }
        if (maxNativeAdViewM48806o0.getParent() != null) {
            ((ViewGroup) maxNativeAdViewM48806o0.getParent()).removeView(maxNativeAdViewM48806o0);
        }
        viewGroup.addView(maxNativeAdViewM48806o0, -1, -1);
    }

    public void setAdSize(int i3, int i4) {
        this.f61038a = new AppLovinSdkUtils.Size(i3, i4);
    }

    public void setListener(Listener listener) {
        this.f61042e = listener;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.f61039b = maxNativeAdViewBinder;
    }

    public void updateFillablePositions(int i3, int i4) {
        this.f61040c.m54143c(i3, i4);
        if (i3 == -1 || i4 == -1) {
            return;
        }
        m54584a();
    }
}
