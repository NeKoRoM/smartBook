package com.unity3d.scar.adapter.common.signals;

import com.unity3d.scar.adapter.common.DispatchGroup;

/* JADX INFO: loaded from: classes.dex */
public class SignalCallbackListener<T> implements ISignalCallbackListener<T> {

    /* JADX INFO: renamed from: a */
    private DispatchGroup f131349a;

    /* JADX INFO: renamed from: b */
    private SignalsStorage f131350b;

    /* JADX INFO: renamed from: c */
    private SignalsResult f131351c;

    public SignalCallbackListener(DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        this(dispatchGroup, null, signalsResult);
    }

    public SignalCallbackListener(DispatchGroup dispatchGroup, SignalsStorage signalsStorage, SignalsResult signalsResult) {
        this.f131349a = dispatchGroup;
        this.f131350b = signalsStorage;
        this.f131351c = signalsResult;
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalCallbackListener
    /* JADX INFO: renamed from: a */
    public void mo119771a(String str, String str2, Object obj) {
        this.f131351c.m119778a(str, str2);
        SignalsStorage signalsStorage = this.f131350b;
        if (signalsStorage != null) {
            signalsStorage.m119783b(str, obj);
        }
        this.f131349a.m119745b();
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalCallbackListener
    public void onFailure(String str) {
        this.f131351c.m119781d(str);
        this.f131349a.m119745b();
    }
}
