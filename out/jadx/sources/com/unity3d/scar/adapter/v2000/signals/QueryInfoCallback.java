package com.unity3d.scar.adapter.v2000.signals;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.unity3d.scar.adapter.common.signals.ISignalCallbackListener;

/* JADX INFO: loaded from: classes9.dex */
public class QueryInfoCallback extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: a */
    private String f131399a;

    /* JADX INFO: renamed from: b */
    private ISignalCallbackListener f131400b;

    public QueryInfoCallback(String str, ISignalCallbackListener iSignalCallbackListener) {
        this.f131399a = str;
        this.f131400b = iSignalCallbackListener;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onFailure(String str) {
        this.f131400b.onFailure(str);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onSuccess(QueryInfo queryInfo) {
        this.f131400b.mo119771a(this.f131399a, queryInfo.getQuery(), queryInfo);
    }
}
