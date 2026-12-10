package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.x9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/x9;", "Lcom/ironsource/su;", "Lcom/ironsource/x;", "instanceToShow", "", "c", C13467f5.f100128o, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Lcom/ironsource/on;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/on;", "outcomeReporter", "Lcom/ironsource/nu;", "e", "Lcom/ironsource/nu;", "waterfallInstances", "Lcom/ironsource/p2;", "adTools", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/on;Lcom/ironsource/nu;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14245x9 extends AbstractC14081su {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13881on outcomeReporter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final WaterfallInstances waterfallInstances;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14245x9(@NotNull C13897p2 adTools, @NotNull InterfaceC13881on outcomeReporter, @NotNull WaterfallInstances waterfallInstances) {
        super(adTools, outcomeReporter);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(outcomeReporter, "outcomeReporter");
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
        this.outcomeReporter = outcomeReporter;
        this.waterfallInstances = waterfallInstances;
    }

    @Override // com.json.AbstractC14081su
    /* JADX INFO: renamed from: a */
    public void mo94489a() {
    }

    @Override // com.json.AbstractC14081su
    /* JADX INFO: renamed from: a */
    public void mo94490a(@NotNull AbstractC14235x instance) {
        Intrinsics.m151744j(instance, "instance");
    }

    @Override // com.json.AbstractC14081su
    /* JADX INFO: renamed from: b */
    public void mo94491b(@NotNull AbstractC14235x instance) {
        Intrinsics.m151744j(instance, "instance");
        this.outcomeReporter.mo95998a(this.waterfallInstances.m97173b(), instance);
    }

    @Override // com.json.AbstractC14081su
    /* JADX INFO: renamed from: c */
    public void mo94492c(@NotNull AbstractC14235x instanceToShow) {
        Intrinsics.m151744j(instanceToShow, "instanceToShow");
    }
}
