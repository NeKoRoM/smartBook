package com.json;

import android.app.Activity;
import com.json.sdk.IronSourceNetwork;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.um */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ,\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/um;", "Lcom/ironsource/tm;", "Landroid/app/Activity;", "activity", "Lcom/ironsource/mi;", C14170v8.h.f104193p0, "", "", "showParams", "", "a", "", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14147um implements InterfaceC14110tm {
    @Override // com.json.InterfaceC14110tm
    /* JADX INFO: renamed from: a */
    public void mo98398a(@NotNull Activity activity, @NotNull C13802mi adInstance, @NotNull Map<String, String> showParams) throws Exception {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(adInstance, "adInstance");
        Intrinsics.m151744j(showParams, "showParams");
        IronSourceNetwork.showAd(activity, adInstance, showParams);
    }

    @Override // com.json.InterfaceC14110tm
    /* JADX INFO: renamed from: a */
    public boolean mo98399a(@NotNull C13802mi adInstance) {
        Intrinsics.m151744j(adInstance, "adInstance");
        return IronSourceNetwork.isAdAvailableForInstance(adInstance);
    }
}
