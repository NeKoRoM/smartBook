package com.kursx.smartbook.onyx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/onyx/EInkImpl;", "Lcom/kursx/smartbook/onyx/EInkApi;", "Lcom/kursx/smartbook/onyx/OnyxApi;", "onyxApi", "<init>", "(Lcom/kursx/smartbook/onyx/OnyxApi;)V", "a", "Lcom/kursx/smartbook/onyx/OnyxApi;", "", "()Z", "isEInk", "onyx_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EInkImpl implements EInkApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OnyxApi onyxApi;

    public EInkImpl(OnyxApi onyxApi) {
        Intrinsics.m151744j(onyxApi, "onyxApi");
        this.onyxApi = onyxApi;
    }

    @Override // com.kursx.smartbook.onyx.EInkApi
    /* JADX INFO: renamed from: a */
    public boolean mo104684a() {
        return this.onyxApi.mo104685a();
    }
}
