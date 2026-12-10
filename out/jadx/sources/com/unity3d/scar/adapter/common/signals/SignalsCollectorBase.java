package com.unity3d.scar.adapter.common.signals;

import android.content.Context;
import com.unity3d.scar.adapter.common.DispatchGroup;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SignalsCollectorBase implements ISignalsCollector {

    /* JADX INFO: renamed from: com.unity3d.scar.adapter.common.signals.SignalsCollectorBase$1 */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class C186231 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f131352a;

        static {
            int[] iArr = new int[UnityAdFormat.values().length];
            f131352a = iArr;
            try {
                iArr[UnityAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131352a[UnityAdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131352a[UnityAdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class GMAScarDispatchCompleted implements Runnable {

        /* JADX INFO: renamed from: b */
        private ISignalCollectionListener f131353b;

        /* JADX INFO: renamed from: c */
        private SignalsResult f131354c;

        public GMAScarDispatchCompleted(ISignalCollectionListener iSignalCollectionListener, SignalsResult signalsResult) {
            this.f131353b = iSignalCollectionListener;
            this.f131354c = signalsResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map mapM119780c = this.f131354c.m119780c();
            if (mapM119780c.size() > 0) {
                this.f131353b.onSignalsCollected(new JSONObject(mapM119780c).toString());
            } else if (this.f131354c.m119779b() == null) {
                this.f131353b.onSignalsCollected("");
            } else {
                this.f131353b.onSignalsCollectionFailed(this.f131354c.m119779b());
            }
        }
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: a */
    public void mo119772a(Context context, boolean z2, ISignalCollectionListener iSignalCollectionListener) {
        DispatchGroup dispatchGroup = new DispatchGroup();
        SignalsResult signalsResult = new SignalsResult();
        dispatchGroup.m119744a();
        mo119774c(context, UnityAdFormat.INTERSTITIAL, dispatchGroup, signalsResult);
        dispatchGroup.m119744a();
        mo119774c(context, UnityAdFormat.REWARDED, dispatchGroup, signalsResult);
        if (z2) {
            dispatchGroup.m119744a();
            mo119774c(context, UnityAdFormat.BANNER, dispatchGroup, signalsResult);
        }
        dispatchGroup.m119746c(new GMAScarDispatchCompleted(iSignalCollectionListener, signalsResult));
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: b */
    public void mo119773b(Context context, String str, UnityAdFormat unityAdFormat, ISignalCollectionListener iSignalCollectionListener) {
        DispatchGroup dispatchGroup = new DispatchGroup();
        SignalsResult signalsResult = new SignalsResult();
        dispatchGroup.m119744a();
        mo119775d(context, str, unityAdFormat, dispatchGroup, signalsResult);
        dispatchGroup.m119746c(new GMAScarDispatchCompleted(iSignalCollectionListener, signalsResult));
    }

    /* JADX INFO: renamed from: e */
    public String m119776e(UnityAdFormat unityAdFormat) {
        int i3 = C186231.f131352a[unityAdFormat.ordinal()];
        if (i3 == 1) {
            return "gmaScarBiddingBannerSignal";
        }
        if (i3 != 2) {
            return i3 != 3 ? "" : "gmaScarBiddingRewardedSignal";
        }
        return "gmaScarBiddingInterstitialSignal";
    }

    /* JADX INFO: renamed from: f */
    public void m119777f(String str, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        signalsResult.m119781d(String.format("Operation Not supported: %s.", str));
        dispatchGroup.m119745b();
    }
}
