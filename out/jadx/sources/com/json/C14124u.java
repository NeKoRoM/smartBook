package com.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.u */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/u;", "Lcom/ironsource/dl;", "Lcom/ironsource/t;", "Lcom/ironsource/y1;", "input", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14124u implements InterfaceC13402dl<C14087t, C14274y1> {
    @Override // com.json.InterfaceC13402dl
    @NotNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C14274y1 mo94304a(@NotNull C14087t input) {
        Intrinsics.m151744j(input, "input");
        return new C14274y1(input.getRecordType(), input.getAdvertiserBundleId(), input.getNetworkInstanceId(), input.getAdProvider(), input.getAdInstanceId());
    }
}
