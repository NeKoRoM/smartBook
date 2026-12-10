package com.unity3d.scar.adapter.common.signals;

import android.content.Context;
import com.unity3d.scar.adapter.common.DispatchGroup;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;

/* JADX INFO: loaded from: classes8.dex */
public interface ISignalsCollector {
    /* JADX INFO: renamed from: a */
    void mo119772a(Context context, boolean z2, ISignalCollectionListener iSignalCollectionListener);

    /* JADX INFO: renamed from: b */
    void mo119773b(Context context, String str, UnityAdFormat unityAdFormat, ISignalCollectionListener iSignalCollectionListener);

    /* JADX INFO: renamed from: c */
    void mo119774c(Context context, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult);

    /* JADX INFO: renamed from: d */
    void mo119775d(Context context, String str, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult);
}
