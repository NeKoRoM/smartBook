package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.q1 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/q1;", "Lcom/ironsource/e8;", "Lkotlin/Result;", "", "result", "", "adUnitId", "Lcom/ironsource/h8;", "cappingType", "a", "(Ljava/lang/Object;Ljava/lang/String;Lcom/ironsource/h8;)V", "Lcom/ironsource/wd$a;", "cappingService", "Lcom/ironsource/ok;", "Lcom/ironsource/ok;", "tools", "", "Lcom/ironsource/gi$d;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "interstitialAdUnits", "<init>", "(Lcom/ironsource/ok;Ljava/util/Map;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13933q1 implements InterfaceC13426e8 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13878ok tools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C13517gi.d> interstitialAdUnits;

    public C13933q1(@NotNull C13878ok tools, @NotNull Map<String, C13517gi.d> interstitialAdUnits) {
        Intrinsics.m151744j(tools, "tools");
        Intrinsics.m151744j(interstitialAdUnits, "interstitialAdUnits");
        this.tools = tools;
        this.interstitialAdUnits = interstitialAdUnits;
    }

    /* JADX INFO: renamed from: a */
    private final void m97564a(Object result, String adUnitId, EnumC13544h8 cappingType) throws JSONException {
        Throwable thM150688e = Result.m150688e(result);
        if (thM150688e != null) {
            this.tools.m97281a(adUnitId, new C13352c8().m93877a(cappingType), thM150688e.getMessage());
        }
    }

    @Override // com.json.InterfaceC13426e8
    /* JADX INFO: renamed from: a */
    public void mo94383a(@NotNull InterfaceC14212wd.a cappingService) {
        Intrinsics.m151744j(cappingService, "cappingService");
        for (Map.Entry<String, C13517gi.d> entry : this.interstitialAdUnits.entrySet()) {
            String key = entry.getKey();
            C13517gi.d value = entry.getValue();
            C14111tn pacing = value.getPacing();
            if (pacing != null) {
                EnumC13544h8 enumC13544h8 = EnumC13544h8.Pacing;
                m97564a(cappingService.mo93664a(key, enumC13544h8, new C14280y7(pacing.getEnabled(), pacing.getNumOfSeconds(), pacing.getUnit())), key, enumC13544h8);
            }
            C13316b8 c13316b8 = value.getCom.ironsource.gi.f java.lang.String();
            if (c13316b8 != null) {
                EnumC13544h8 enumC13544h9 = EnumC13544h8.ShowCount;
                m97564a(cappingService.mo93664a(key, enumC13544h9, new C14280y7(c13316b8.getEnabled(), c13316b8.getMaxImpressions(), c13316b8.getUnit())), key, enumC13544h9);
            }
        }
    }
}
