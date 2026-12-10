package com.json;

import com.json.mediationsdk.IronSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.zh */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0010¢\u0006\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/zh;", "Lcom/ironsource/b1;", "", "adUnitId", "Lcom/ironsource/ts;", "testSuiteLoadAdConfig", "<init>", "(Ljava/lang/String;Lcom/ironsource/ts;)V", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14327zh extends C13309b1 {
    public C14327zh() {
        this("", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14327zh(@NotNull String adUnitId, @Nullable C14116ts c14116ts) {
        super(IronSource.AD_UNIT.INTERSTITIAL, adUnitId, null, c14116ts, 4, null);
        Intrinsics.m151744j(adUnitId, "adUnitId");
    }
}
