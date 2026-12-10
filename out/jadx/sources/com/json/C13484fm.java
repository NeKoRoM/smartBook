package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.IronSourceNetwork;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.fm */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/fm;", "Lcom/ironsource/em;", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13484fm implements InterfaceC13440em {
    @Override // com.json.InterfaceC13440em
    /* JADX INFO: renamed from: a */
    public void mo94464a(@NotNull C13802mi adInstance) {
        Intrinsics.m151744j(adInstance, "adInstance");
        try {
            IronSourceNetwork.destroyAd(adInstance);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.ADAPTER_API.verbose("destroy ad with identifier: " + adInstance.m96966e() + " failed. error: " + e3.getMessage());
        }
    }
}
