package com.json;

import com.json.mediationsdk.logger.IronLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.o7 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u000f"}, m150671d2 = {"Lcom/ironsource/o7;", "Lcom/ironsource/d0;", "Lcom/ironsource/x;", C13467f5.f100128o, "Lcom/ironsource/d0$b;", "loadSelection", "", "a", "", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/nu;", "waterfallInstances", "<init>", "(Lcom/ironsource/s1;Lcom/ironsource/nu;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13865o7 extends AbstractC13381d0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13865o7(@NotNull AbstractC14007s1 adUnitData, @NotNull WaterfallInstances waterfallInstances) {
        super(adUnitData, waterfallInstances);
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
    }

    @Override // com.json.AbstractC13381d0
    /* JADX INFO: renamed from: a */
    public void mo94150a(@NotNull AbstractC14235x instance, @NotNull AbstractC13381d0.b loadSelection) {
        String str;
        Intrinsics.m151744j(instance, "instance");
        Intrinsics.m151744j(loadSelection, "loadSelection");
        if (!instance.getIsBidder()) {
            IronLog.INTERNAL.verbose(instance.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name() + " - Instance " + instance.getInstanceName() + " (non-bidder) is ready to load");
            loadSelection.m94158a().add(instance);
            return;
        }
        loadSelection.m94159a(true);
        if (loadSelection.m94163e()) {
            str = "Advanced Loading: Starting to load bidder " + instance.getInstanceName() + ". No other instances will be loaded at the same time.";
            loadSelection.m94158a().add(instance);
        } else {
            str = "Advanced Loading: Won't start loading bidder " + instance.getInstanceName() + " as a non bidder is being loaded";
        }
        IronLog.INTERNAL.verbose(instance.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().name() + " - " + str);
    }

    @Override // com.json.AbstractC13381d0
    /* JADX INFO: renamed from: a */
    public boolean mo94152a(@NotNull AbstractC13381d0.b loadSelection) {
        Intrinsics.m151744j(loadSelection, "loadSelection");
        return super.mo94152a(loadSelection) || loadSelection.getIsBidderReached();
    }
}
