package com.json;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.Placement;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.xl */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/xl;", "Lcom/ironsource/l1;", "Lcom/ironsource/a0;", "a", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/yl;", "adUnitData", "Lcom/ironsource/zl;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/yl;Lcom/ironsource/zl;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14257xl extends AbstractC13684l1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14257xl(@NotNull C13647k1 adTools, @NotNull NativeAdUnitData adUnitData, @NotNull InterfaceC14331zl listener) {
        String str;
        int iM98316b;
        super(adTools, adUnitData, listener);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(listener, "listener");
        Placement placementM95802h = m95802h();
        IronLog.INTERNAL.verbose("placement = " + placementM95802h);
        if (placementM95802h == null || TextUtils.isEmpty(placementM95802h.getPlacementName())) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            str = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{placementM95802h == null ? "placement is null" : "placement name is empty"}, 1));
            Intrinsics.m151743i(str, "format(format, *args)");
            iM98316b = C14089t1.m98316b(adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String());
        } else {
            str = null;
            iM98316b = 510;
        }
        if (str != null) {
            IronLog.API.error(m95794a(str));
            m95795a(iM98316b, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final AbstractC14235x m98956a(C14257xl this$0, AdInstanceData adInstanceData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInstanceData, "adInstanceData");
        return new C13916pl(new C13897p2(this$0.getAdUnitTools(), C14237x1.b.PROVIDER), adInstanceData, new AbstractC13684l1.a());
    }

    @Override // com.json.AbstractC13684l1
    @NotNull
    /* JADX INFO: renamed from: a */
    protected InterfaceC12905a0 mo94373a() {
        return new InterfaceC12905a0() { // from class: com.ironsource.m10
            @Override // com.json.InterfaceC12905a0
            /* JADX INFO: renamed from: a */
            public final AbstractC14235x mo90654a(AdInstanceData adInstanceData) {
                return C14257xl.m98956a(this.f101203a, adInstanceData);
            }
        };
    }
}
