package com.json;

import android.app.Activity;
import com.json.mediationsdk.logger.IronLog;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.x0 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/x0;", "Lcom/ironsource/w0;", "Landroid/app/Activity;", "activity", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "", "a", "", "Lcom/ironsource/tm;", "Lcom/ironsource/tm;", "networkShowApi", "<init>", "(Lcom/ironsource/tm;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14236x0 implements InterfaceC14199w0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14110tm networkShowApi;

    public C14236x0(@NotNull InterfaceC14110tm networkShowApi) {
        Intrinsics.m151744j(networkShowApi, "networkShowApi");
        this.networkShowApi = networkShowApi;
    }

    @Override // com.json.InterfaceC14199w0
    /* JADX INFO: renamed from: a */
    public void mo98743a(@NotNull Activity activity, @NotNull C13802mi adInstance) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(adInstance, "adInstance");
        IronLog.ADAPTER_API.verbose("Show: networkInstanceId=" + adInstance.m96968g() + " adInstanceId=" + adInstance.m96966e());
        this.networkShowApi.mo98398a(activity, adInstance, new HashMap());
    }

    @Override // com.json.InterfaceC14199w0
    /* JADX INFO: renamed from: a */
    public boolean mo98744a(@NotNull C13802mi adInstance) {
        Intrinsics.m151744j(adInstance, "adInstance");
        return this.networkShowApi.mo98399a(adInstance);
    }
}
