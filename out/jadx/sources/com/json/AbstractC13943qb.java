package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.qb */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/qb;", "Lcom/ironsource/w1;", "Lcom/ironsource/b1;", "adProperties", "", "", "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC13943qb implements InterfaceC14200w1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m97596a(@NotNull C13309b1 adProperties) {
        Intrinsics.m151744j(adProperties, "adProperties");
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        String string = adProperties.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String().toString();
        Intrinsics.m151743i(string, "adProperties.adFormat.toString()");
        map.put(C13328bk.EVENTS_LEVEL_PLAY_AD_FORMAT_NAME, string);
        map.put("adf", Integer.valueOf(C13674ks.m95748b(adProperties.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String())));
        map.put(C13328bk.EVENTS_LEVEL_PLAY_AD_ID, adProperties.getLevelPlayAdId().getId());
        map.put("mediationAdUnitId", adProperties.getAdUnitId());
        map.put("isMultipleAdUnits", 1);
        return map;
    }
}
