package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.hd */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/hd;", "Lcom/ironsource/id;", "", "a", "Lcom/ironsource/ld;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "timeoutInMills", "Lcom/ironsource/ld;", "recoveryStrategy", "<init>", "(JLcom/ironsource/ld;)V", "Lcom/ironsource/kd;", "feature", "(Lcom/ironsource/kd;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13549hd implements InterfaceC13586id {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long timeoutInMills;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final EnumC13696ld recoveryStrategy;

    public C13549hd(long j3, @NotNull EnumC13696ld recoveryStrategy) {
        Intrinsics.m151744j(recoveryStrategy, "recoveryStrategy");
        this.timeoutInMills = j3;
        this.recoveryStrategy = recoveryStrategy;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C13549hd(@NotNull C13659kd feature) {
        this(feature.mo94815a(), feature.mo94816b());
        Intrinsics.m151744j(feature, "feature");
    }

    @Override // com.json.InterfaceC13586id
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getTimeoutInMills() {
        return this.timeoutInMills;
    }

    @Override // com.json.InterfaceC13586id
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public EnumC13696ld getRecoveryStrategy() {
        return this.recoveryStrategy;
    }
}
