package com.unity3d.scar.adapter.common;

import android.app.Activity;
import android.content.Context;
import com.unity3d.scar.adapter.common.scarads.IScarFullScreenAd;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import com.unity3d.scar.adapter.common.signals.ISignalCollectionListener;
import com.unity3d.scar.adapter.common.signals.ISignalsCollector;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ScarAdapterBase implements IScarAdapter {

    /* JADX INFO: renamed from: a */
    protected ISignalsCollector f131330a;

    /* JADX INFO: renamed from: b */
    protected Map f131331b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    protected IScarFullScreenAd f131332c;

    /* JADX INFO: renamed from: d */
    protected IAdsErrorHandler f131333d;

    public ScarAdapterBase(IAdsErrorHandler iAdsErrorHandler) {
        this.f131333d = iAdsErrorHandler;
    }

    @Override // com.unity3d.scar.adapter.common.IScarAdapter
    /* JADX INFO: renamed from: a */
    public void mo119755a(Context context, boolean z2, ISignalCollectionListener iSignalCollectionListener) {
        this.f131330a.mo119772a(context, z2, iSignalCollectionListener);
    }

    @Override // com.unity3d.scar.adapter.common.IScarAdapter
    /* JADX INFO: renamed from: b */
    public void mo119756b(Context context, String str, UnityAdFormat unityAdFormat, ISignalCollectionListener iSignalCollectionListener) {
        this.f131330a.mo119773b(context, str, unityAdFormat, iSignalCollectionListener);
    }

    @Override // com.unity3d.scar.adapter.common.IScarAdapter
    /* JADX INFO: renamed from: c */
    public void mo119757c(final Activity activity, String str, String str2) {
        IScarFullScreenAd iScarFullScreenAd = (IScarFullScreenAd) this.f131331b.get(str2);
        if (iScarFullScreenAd != null) {
            this.f131332c = iScarFullScreenAd;
            Utils.m119761a(new Runnable() { // from class: com.unity3d.scar.adapter.common.ScarAdapterBase.1
                @Override // java.lang.Runnable
                public void run() {
                    ScarAdapterBase.this.f131332c.show(activity);
                }
            });
            return;
        }
        this.f131333d.handleError(GMAAdsError.m119752f(str2, str, "Could not find ad for placement '" + str2 + "'."));
    }
}
