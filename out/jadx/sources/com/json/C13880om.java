package com.json;

import com.json.sdk.IronSourceNetwork;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.om */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/om;", "Lcom/ironsource/nm;", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "Lcom/ironsource/pm;", "loadParams", "", "a", "", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13880om implements InterfaceC13843nm {
    @Override // com.json.InterfaceC13843nm
    @NotNull
    /* JADX INFO: renamed from: a */
    public String mo97143a() {
        String version = IronSourceNetwork.getVersion();
        Intrinsics.m151743i(version, "getVersion()");
        return version;
    }

    @Override // com.json.InterfaceC13843nm
    /* JADX INFO: renamed from: a */
    public void mo97144a(@NotNull C13802mi adInstance, @NotNull C13917pm loadParams) throws Exception {
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(loadParams, "loadParams");
        IronSourceNetwork.loadAd(adInstance, loadParams.m97484a());
    }
}
