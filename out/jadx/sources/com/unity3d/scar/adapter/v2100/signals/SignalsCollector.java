package com.unity3d.scar.adapter.v2100.signals;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.DispatchGroup;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import com.unity3d.scar.adapter.common.signals.ISignalsCollector;
import com.unity3d.scar.adapter.common.signals.SignalCallbackListener;
import com.unity3d.scar.adapter.common.signals.SignalsCollectorBase;
import com.unity3d.scar.adapter.common.signals.SignalsResult;
import com.unity3d.scar.adapter.v2100.requests.AdRequestFactory;

/* JADX INFO: loaded from: classes.dex */
public class SignalsCollector extends SignalsCollectorBase implements ISignalsCollector {

    /* JADX INFO: renamed from: a */
    private AdRequestFactory f131446a;

    /* JADX INFO: renamed from: com.unity3d.scar.adapter.v2100.signals.SignalsCollector$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C186431 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f131447a;

        static {
            int[] iArr = new int[UnityAdFormat.values().length];
            f131447a = iArr;
            try {
                iArr[UnityAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131447a[UnityAdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131447a[UnityAdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SignalsCollector(AdRequestFactory adRequestFactory) {
        this.f131446a = adRequestFactory;
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: c */
    public void mo119774c(Context context, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        mo119775d(context, m119776e(unityAdFormat), unityAdFormat, dispatchGroup, signalsResult);
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: d */
    public void mo119775d(Context context, String str, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        QueryInfo.generate(context, m119826g(unityAdFormat), this.f131446a.m119806a(), new QueryInfoCallback(str, new SignalCallbackListener(dispatchGroup, signalsResult)));
    }

    /* JADX INFO: renamed from: g */
    public AdFormat m119826g(UnityAdFormat unityAdFormat) {
        int i3 = C186431.f131447a[unityAdFormat.ordinal()];
        if (i3 == 1) {
            return AdFormat.BANNER;
        }
        if (i3 != 2) {
            return i3 != 3 ? AdFormat.UNKNOWN : AdFormat.REWARDED;
        }
        return AdFormat.INTERSTITIAL;
    }
}
