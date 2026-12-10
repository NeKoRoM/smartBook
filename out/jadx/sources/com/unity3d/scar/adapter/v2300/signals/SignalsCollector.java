package com.unity3d.scar.adapter.v2300.signals;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.DispatchGroup;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import com.unity3d.scar.adapter.common.signals.ISignalsCollector;
import com.unity3d.scar.adapter.common.signals.SignalCallbackListener;
import com.unity3d.scar.adapter.common.signals.SignalsCollectorBase;
import com.unity3d.scar.adapter.common.signals.SignalsResult;
import com.unity3d.scar.adapter.v2300.requests.AdRequestFactory;

/* JADX INFO: loaded from: classes.dex */
public class SignalsCollector extends SignalsCollectorBase implements ISignalsCollector {

    /* JADX INFO: renamed from: a */
    private AdRequestFactory f131491a;

    /* JADX INFO: renamed from: com.unity3d.scar.adapter.v2300.signals.SignalsCollector$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C186531 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f131492a;

        static {
            int[] iArr = new int[UnityAdFormat.values().length];
            f131492a = iArr;
            try {
                iArr[UnityAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131492a[UnityAdFormat.REWARDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public SignalsCollector(AdRequestFactory adRequestFactory) {
        this.f131491a = adRequestFactory;
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: c */
    public void mo119774c(Context context, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        mo119775d(context, m119776e(unityAdFormat), unityAdFormat, dispatchGroup, signalsResult);
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: d */
    public void mo119775d(Context context, String str, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        QueryInfo.generate(context, m119849g(unityAdFormat), this.f131491a.m119829a(), new QueryInfoCallback(str, new SignalCallbackListener(dispatchGroup, signalsResult)));
    }

    /* JADX INFO: renamed from: g */
    public AdFormat m119849g(UnityAdFormat unityAdFormat) {
        int i3 = C186531.f131492a[unityAdFormat.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? AdFormat.INTERSTITIAL : AdFormat.REWARDED;
        }
        return AdFormat.BANNER;
    }
}
