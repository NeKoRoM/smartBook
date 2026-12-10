package com.json;

import com.json.mediationsdk.logger.IronLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.u9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/u9;", "Lcom/ironsource/d0;", "Lcom/ironsource/x;", C13467f5.f100128o, "Lcom/ironsource/d0$b;", "loadSelection", "", "a", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/nu;", "waterfallInstances", "<init>", "(Lcom/ironsource/s1;Lcom/ironsource/nu;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C14134u9 extends AbstractC13381d0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14134u9(@NotNull AbstractC14007s1 adUnitData, @NotNull WaterfallInstances waterfallInstances) {
        super(adUnitData, waterfallInstances);
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
    }

    @Override // com.json.AbstractC13381d0
    /* JADX INFO: renamed from: a */
    public void mo94150a(@NotNull AbstractC14235x instance, @NotNull AbstractC13381d0.b loadSelection) {
        Intrinsics.m151744j(instance, "instance");
        Intrinsics.m151744j(loadSelection, "loadSelection");
        IronLog.INTERNAL.verbose(instance.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name() + " - Instance " + instance.getInstanceSignature() + " is ready to load");
        loadSelection.m94158a().add(instance);
    }
}
