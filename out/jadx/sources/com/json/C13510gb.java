package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.gb */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/gb;", "Lcom/ironsource/tk;", "", "start", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "Lcom/ironsource/y6;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/y6;", "adLoadTaskListener", "Lcom/ironsource/j3;", "c", "Lcom/ironsource/j3;", "analytics", "<init>", "(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/y6;Lcom/ironsource/j3;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13510gb implements InterfaceC14108tk {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final IronSourceError error;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C14279y6 adLoadTaskListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13612j3 analytics;

    public C13510gb(@NotNull IronSourceError error, @NotNull C14279y6 adLoadTaskListener, @NotNull InterfaceC13612j3 analytics) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.m151744j(analytics, "analytics");
        this.error = error;
        this.adLoadTaskListener = adLoadTaskListener;
        this.analytics = analytics;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final IronSourceError getError() {
        return this.error;
    }

    @Override // com.json.InterfaceC14108tk
    public void start() {
        InterfaceC13347c3.c.Companion companion = InterfaceC13347c3.c.INSTANCE;
        companion.m93819a().mo93795a(this.analytics);
        companion.m93820a(new C13465f3.ErrorCode(this.error.getErrorCode()), new C13465f3.ErrorReason(this.error.getErrorMessage()), new C13465f3.Duration(0L)).mo93795a(this.analytics);
        this.adLoadTaskListener.onAdLoadFailed(this.error);
    }
}
