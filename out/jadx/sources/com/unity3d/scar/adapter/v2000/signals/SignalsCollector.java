package com.unity3d.scar.adapter.v2000.signals;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.DispatchGroup;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import com.unity3d.scar.adapter.common.signals.ISignalsCollector;
import com.unity3d.scar.adapter.common.signals.SignalCallbackListener;
import com.unity3d.scar.adapter.common.signals.SignalsCollectorBase;
import com.unity3d.scar.adapter.common.signals.SignalsResult;
import com.unity3d.scar.adapter.common.signals.SignalsStorage;

/* JADX INFO: loaded from: classes10.dex */
public class SignalsCollector extends SignalsCollectorBase implements ISignalsCollector {

    /* JADX INFO: renamed from: a */
    private SignalsStorage f131401a;

    /* JADX INFO: renamed from: com.unity3d.scar.adapter.v2000.signals.SignalsCollector$1 */
    static /* synthetic */ class C186331 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f131402a;

        static {
            int[] iArr = new int[UnityAdFormat.values().length];
            f131402a = iArr;
            try {
                iArr[UnityAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131402a[UnityAdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131402a[UnityAdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SignalsCollector(SignalsStorage signalsStorage) {
        this.f131401a = signalsStorage;
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: c */
    public void mo119774c(Context context, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        m119777f("GMA v2000 - SCAR signal retrieval without a placementId not relevant", dispatchGroup, signalsResult);
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalsCollector
    /* JADX INFO: renamed from: d */
    public void mo119775d(Context context, String str, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        QueryInfo.generate(context, m119803g(unityAdFormat), new AdRequest.Builder().build(), new QueryInfoCallback(str, new SignalCallbackListener(dispatchGroup, this.f131401a, signalsResult)));
    }

    /* JADX INFO: renamed from: g */
    public AdFormat m119803g(UnityAdFormat unityAdFormat) {
        int i3 = C186331.f131402a[unityAdFormat.ordinal()];
        if (i3 == 1) {
            return AdFormat.BANNER;
        }
        if (i3 != 2) {
            return i3 != 3 ? AdFormat.BANNER : AdFormat.REWARDED;
        }
        return AdFormat.INTERSTITIAL;
    }
}
