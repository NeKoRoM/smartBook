package com.unity3d.scar.adapter.v2300.signals;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.unity3d.scar.adapter.common.signals.ISignalCallbackListener;

/* JADX INFO: loaded from: classes2.dex */
public class QueryInfoCallback extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: a */
    private String f131489a;

    /* JADX INFO: renamed from: b */
    private ISignalCallbackListener f131490b;

    public QueryInfoCallback(String str, ISignalCallbackListener iSignalCallbackListener) {
        this.f131489a = str;
        this.f131490b = iSignalCallbackListener;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onFailure(String str) {
        this.f131490b.onFailure(str);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onSuccess(QueryInfo queryInfo) {
        this.f131490b.mo119771a(this.f131489a, queryInfo.getQuery(), queryInfo);
    }
}
