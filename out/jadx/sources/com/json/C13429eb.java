package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.eb */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\u0010\u000b\u001a\u00060\tj\u0002`\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/eb;", "", "", "a", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "Lcom/ironsource/j3;", "Lcom/ironsource/j3;", "analytics", "", "Lcom/unity3d/ironsourceads/internal/load/AdRequestAdId;", "adRequestAdId", "Lcom/ironsource/oo;", "adRequestProviderName", "<init>", "(Lcom/ironsource/j3;Ljava/lang/String;Lcom/ironsource/oo;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13429eb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13612j3 analytics;

    public C13429eb(@NotNull InterfaceC13612j3 analytics, @NotNull String adRequestAdId, @NotNull InterfaceC13882oo adRequestProviderName) {
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(adRequestAdId, "adRequestAdId");
        Intrinsics.m151744j(adRequestProviderName, "adRequestProviderName");
        this.analytics = analytics;
        analytics.mo93625a(new C13465f3.Provider(adRequestProviderName.value()), new C13465f3.AdIdentifier(adRequestAdId));
    }

    /* JADX INFO: renamed from: a */
    public final void m94384a() {
        InterfaceC13347c3.c.INSTANCE.m93819a().mo93795a(this.analytics);
    }

    /* JADX INFO: renamed from: a */
    public final void m94385a(@NotNull IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        InterfaceC13347c3.c.INSTANCE.m93820a(new C13465f3.ErrorCode(error.getErrorCode()), new C13465f3.ErrorReason(error.getErrorMessage()), new C13465f3.Duration(0L)).mo93795a(this.analytics);
    }
}
