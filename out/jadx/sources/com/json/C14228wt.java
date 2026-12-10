package com.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.wt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/wt;", "", "", "lastUpdateTimeInMills", "expirationThresholdInMillis", "", "a", "Lcom/ironsource/k9;", "Lcom/ironsource/k9;", "currentTimeProvider", "<init>", "(Lcom/ironsource/k9;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14228wt {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    public C14228wt(@NotNull InterfaceC13655k9 currentTimeProvider) {
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        this.currentTimeProvider = currentTimeProvider;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m98805a(long lastUpdateTimeInMills, long expirationThresholdInMillis) {
        long jMo95675a = this.currentTimeProvider.mo95675a();
        return expirationThresholdInMillis <= 0 || lastUpdateTimeInMills <= 0 || jMo95675a < lastUpdateTimeInMills || jMo95675a - lastUpdateTimeInMills > expirationThresholdInMillis;
    }
}
