package com.mbridge.msdk.foundation.same.p260g;

import android.webkit.DownloadListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.g.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C16417a implements DownloadListener {

    /* JADX INFO: renamed from: a */
    private String f123193a;

    /* JADX INFO: renamed from: b */
    private CampaignEx f123194b;

    public C16417a() {
    }

    public C16417a(CampaignEx campaignEx) {
        this.f123194b = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m112558a(String str) {
        this.f123193a = str;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j3) {
    }
}
