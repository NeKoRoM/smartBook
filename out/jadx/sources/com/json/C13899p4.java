package com.json;

import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.p4 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0007\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/p4;", "Lcom/ironsource/q4;", "", "", "auctionUrls", "methodName", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lcom/ironsource/fh;", "Lcom/ironsource/fh;", "instanceInfo", "Lcom/ironsource/mediationsdk/d;", "Lcom/ironsource/mediationsdk/d;", "auctionDataUtils", "Lcom/ironsource/v4;", "Lcom/ironsource/v4;", "auctionReportUrls", "<init>", "(Lcom/ironsource/fh;Lcom/ironsource/mediationsdk/d;Lcom/ironsource/v4;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13899p4 implements InterfaceC13936q4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InstanceInformation instanceInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13748d auctionDataUtils;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final C14166v4 auctionReportUrls;

    public C13899p4(@NotNull InstanceInformation instanceInfo, @NotNull C13748d auctionDataUtils, @Nullable C14166v4 c14166v4) {
        Intrinsics.m151744j(instanceInfo, "instanceInfo");
        Intrinsics.m151744j(auctionDataUtils, "auctionDataUtils");
        this.instanceInfo = instanceInfo;
        this.auctionDataUtils = auctionDataUtils;
        this.auctionReportUrls = c14166v4;
    }

    /* JADX INFO: renamed from: a */
    private final void m97367a(List<String> auctionUrls, String methodName) {
        Iterator<T> it = auctionUrls.iterator();
        while (it.hasNext()) {
            this.auctionDataUtils.m96252a(methodName, this.instanceInfo.m94685e(), C13748d.m96246b().m96250a((String) it.next(), this.instanceInfo.m94685e(), this.instanceInfo.m94686f(), this.instanceInfo.m94684d(), "", "", "", ""));
        }
    }

    @Override // com.json.InterfaceC13936q4
    /* JADX INFO: renamed from: a */
    public void mo97368a(@NotNull String methodName) {
        List<String> listN;
        Intrinsics.m151744j(methodName, "methodName");
        C14166v4 c14166v4 = this.auctionReportUrls;
        if (c14166v4 == null || (listN = c14166v4.m98629b()) == null) {
            listN = CollectionsKt.m151042n();
        }
        m97367a(listN, methodName);
    }

    @Override // com.json.InterfaceC13936q4
    /* JADX INFO: renamed from: b */
    public void mo97369b(@NotNull String methodName) {
        List<String> listN;
        Intrinsics.m151744j(methodName, "methodName");
        C14166v4 c14166v4 = this.auctionReportUrls;
        if (c14166v4 == null || (listN = c14166v4.m98631c()) == null) {
            listN = CollectionsKt.m151042n();
        }
        m97367a(listN, methodName);
    }

    @Override // com.json.InterfaceC13936q4
    /* JADX INFO: renamed from: c */
    public void mo97370c(@NotNull String methodName) {
        List<String> listN;
        Intrinsics.m151744j(methodName, "methodName");
        C14166v4 c14166v4 = this.auctionReportUrls;
        if (c14166v4 == null || (listN = c14166v4.m98627a()) == null) {
            listN = CollectionsKt.m151042n();
        }
        m97367a(listN, methodName);
    }
}
