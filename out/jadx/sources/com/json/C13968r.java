package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.r */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\t\u001a\u00020\b2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0014\u0010\t\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/r;", "Lcom/ironsource/qd;", "Lcom/ironsource/qd$a;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/ironsource/services/AdFormat;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "", "isCapped", "", "a", "", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/Map;", "adFormatCappedMap", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13968r implements InterfaceC13945qd, InterfaceC13945qd.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<IronSource.AD_UNIT, AtomicBoolean> adFormatCappedMap = MapsKt.m151210o(TuplesKt.m150704a(IronSource.AD_UNIT.REWARDED_VIDEO, new AtomicBoolean(false)), TuplesKt.m150704a(IronSource.AD_UNIT.INTERSTITIAL, new AtomicBoolean(false)), TuplesKt.m150704a(IronSource.AD_UNIT.BANNER, new AtomicBoolean(false)));

    @Override // com.json.InterfaceC13945qd.a
    /* JADX INFO: renamed from: a */
    public void mo97598a(@NotNull IronSource.AD_UNIT adFormat, boolean isCapped) {
        Intrinsics.m151744j(adFormat, "adFormat");
        AtomicBoolean atomicBoolean = this.adFormatCappedMap.get(adFormat);
        if (atomicBoolean != null) {
            atomicBoolean.set(isCapped);
        }
    }

    @Override // com.json.InterfaceC13945qd
    /* JADX INFO: renamed from: a */
    public boolean mo97597a(@NotNull IronSource.AD_UNIT adFormat) {
        Intrinsics.m151744j(adFormat, "adFormat");
        AtomicBoolean atomicBoolean = this.adFormatCappedMap.get(adFormat);
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        return false;
    }
}
