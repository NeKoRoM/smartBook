package com.unity3d.scar.adapter.v2100.signals;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.unity3d.scar.adapter.common.signals.ISignalCallbackListener;

/* JADX INFO: loaded from: classes10.dex */
public class QueryInfoCallback extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: a */
    private String f131444a;

    /* JADX INFO: renamed from: b */
    private ISignalCallbackListener f131445b;

    public QueryInfoCallback(String str, ISignalCallbackListener iSignalCallbackListener) {
        this.f131444a = str;
        this.f131445b = iSignalCallbackListener;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onFailure(String str) {
        this.f131445b.onFailure(str);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onSuccess(QueryInfo queryInfo) {
        this.f131445b.mo119771a(this.f131444a, queryInfo.getQuery(), queryInfo);
    }
}
