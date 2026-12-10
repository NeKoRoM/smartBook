package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ds */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/ds;", "Lcom/ironsource/u9;", "Lcom/ironsource/nu;", "waterfallInstances", "", "a", "Lcom/ironsource/x;", C13467f5.f100128o, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lcom/ironsource/s1;", "adUnitData", "<init>", "(Lcom/ironsource/s1;Lcom/ironsource/nu;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13409ds extends C14134u9 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13409ds(@NotNull AbstractC14007s1 adUnitData, @NotNull WaterfallInstances waterfallInstances) {
        super(adUnitData, waterfallInstances);
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
    }

    /* JADX INFO: renamed from: a */
    private final int m94328a(WaterfallInstances waterfallInstances) {
        Integer num;
        List<AbstractC14235x> listM97173b = waterfallInstances.m97173b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM97173b) {
            if (((AbstractC14235x) obj).getIsInstanceLoaded()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(m94329b((AbstractC14235x) it.next()));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(m94329b((AbstractC14235x) it.next()));
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    private final int m94329b(AbstractC14235x instance) {
        return instance.getAuctionResponseItem().m94613k();
    }

    @Override // com.json.AbstractC13381d0
    /* JADX INFO: renamed from: a */
    protected boolean mo94154a(@NotNull AbstractC14235x instance, @NotNull WaterfallInstances waterfallInstances) {
        Intrinsics.m151744j(instance, "instance");
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
        return m94328a(waterfallInstances) < m94329b(instance);
    }
}
