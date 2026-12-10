package com.json;

import com.json.lifecycle.C13703b;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.xe */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/xe;", "Lcom/ironsource/g4;", "Lcom/ironsource/ij;", "observer", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14250xe implements InterfaceC13503g4 {
    @Override // com.json.InterfaceC13503g4
    /* JADX INFO: renamed from: a */
    public void mo94597a(@NotNull InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        C13703b.m95887d().m95897a(observer);
    }

    @Override // com.json.InterfaceC13503g4
    /* JADX INFO: renamed from: b */
    public void mo94598b(@NotNull InterfaceC13592ij observer) {
        Intrinsics.m151744j(observer, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        C13703b.m95887d().m95899b(observer);
    }
}
