package com.mbridge.msdk.newreward.function.p296c.p299c;

import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.u */
/* JADX INFO: loaded from: classes4.dex */
public final class C16716u extends AbstractC16713r {
    protected C16716u(C16686b c16686b, C16685a c16685a, AbstractC16697b abstractC16697b) {
        super(c16686b, c16685a, abstractC16697b);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r, com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16711p
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo113977a(int i3, InterfaceC16719x interfaceC16719x) {
        super.mo113977a(i3, interfaceC16719x);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r
    /* JADX INFO: renamed from: a */
    protected final boolean mo113980a() {
        C16685a c16685aMo113982c = super.mo113982c();
        if (c16685aMo113982c == null) {
            return true;
        }
        return c16685aMo113982c.m113850k();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r
    /* JADX INFO: renamed from: b */
    protected final String mo113981b() {
        CampaignEx campaignExM113847h;
        CampaignEx.C16376c rewardTemplateMode;
        if (super.mo113982c() == null || super.mo113982c().m113847h() == null || (campaignExM113847h = super.mo113982c().m113847h()) == null || (rewardTemplateMode = campaignExM113847h.getRewardTemplateMode()) == null) {
            return "";
        }
        return "template_" + rewardTemplateMode.m112256f();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ C16685a mo113982c() {
        return super.mo113982c();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ C16686b mo113983d() {
        return super.mo113983d();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC16696a mo113984e() {
        return super.mo113984e();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r, com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final /* bridge */ /* synthetic */ void onCancelDownload(DownloadMessage<C16686b> downloadMessage) {
        super.onCancelDownload(downloadMessage);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r, com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final /* bridge */ /* synthetic */ void onDownloadComplete(DownloadMessage<C16686b> downloadMessage) {
        super.onDownloadComplete(downloadMessage);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r, com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final /* bridge */ /* synthetic */ void onDownloadError(DownloadMessage<C16686b> downloadMessage, DownloadError downloadError) {
        super.onDownloadError(downloadMessage, downloadError);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r, com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final /* bridge */ /* synthetic */ void onDownloadStart(DownloadMessage<C16686b> downloadMessage) {
        super.onDownloadStart(downloadMessage);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16713r, com.mbridge.msdk.foundation.download.OnProgressStateListener
    public final /* bridge */ /* synthetic */ void onProgress(DownloadMessage<C16686b> downloadMessage, DownloadProgress downloadProgress) {
        super.onProgress(downloadMessage, downloadProgress);
    }
}
