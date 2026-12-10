package com.json;

import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.eo */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0017\u0010\u0018J8\u0010\u000b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/eo;", "", "Lkotlin/Result;", "", "result", "", C13633jo.f100855d, "Lcom/unity3d/mediation/LevelPlay$AdFormat;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/h8;", "cappingType", "a", "(Ljava/lang/Object;Ljava/lang/String;Lcom/unity3d/mediation/LevelPlay$AdFormat;Lcom/ironsource/h8;)V", "Lcom/ironsource/oe$a;", "cappingService", "Lcom/ironsource/ok;", "Lcom/ironsource/ok;", "tools", "", "Lcom/ironsource/gi$d;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "interstitialPlacements", "<init>", "(Lcom/ironsource/ok;Ljava/util/Map;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13449eo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13878ok tools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, C13517gi.d> interstitialPlacements;

    public C13449eo(@NotNull C13878ok tools, @NotNull Map<String, C13517gi.d> interstitialPlacements) {
        Intrinsics.m151744j(tools, "tools");
        Intrinsics.m151744j(interstitialPlacements, "interstitialPlacements");
        this.tools = tools;
        this.interstitialPlacements = interstitialPlacements;
    }

    /* JADX INFO: renamed from: a */
    private final void m94482a(Object result, String placementName, LevelPlay.AdFormat adFormat, EnumC13544h8 cappingType) throws JSONException {
        Throwable thM150688e = Result.m150688e(result);
        if (thM150688e != null) {
            int iM93877a = new C13352c8().m93877a(cappingType);
            C13878ok c13878ok = this.tools;
            c13878ok.m97282a(placementName, c13878ok.m97273a(adFormat), iM93877a, thM150688e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m94483a(@NotNull InterfaceC13872oe.a cappingService) {
        Intrinsics.m151744j(cappingService, "cappingService");
        LevelPlay.AdFormat adFormat = LevelPlay.AdFormat.INTERSTITIAL;
        for (Map.Entry<String, C13517gi.d> entry : this.interstitialPlacements.entrySet()) {
            String key = entry.getKey();
            C13517gi.d value = entry.getValue();
            C13316b8 c13316b8 = value.getCom.ironsource.gi.f java.lang.String();
            if (c13316b8 != null) {
                EnumC13544h8 enumC13544h8 = EnumC13544h8.ShowCount;
                m94482a(cappingService.mo94312a(key, adFormat, enumC13544h8, new C14280y7(c13316b8.getEnabled(), c13316b8.getMaxImpressions(), c13316b8.getUnit())), key, adFormat, enumC13544h8);
            }
            C14111tn pacing = value.getPacing();
            if (pacing != null) {
                EnumC13544h8 enumC13544h9 = EnumC13544h8.Pacing;
                m94482a(cappingService.mo94312a(key, adFormat, enumC13544h9, new C14280y7(pacing.getEnabled(), pacing.getNumOfSeconds(), EnumC13507g8.Second)), key, adFormat, enumC13544h9);
            }
            EnumC13544h8 enumC13544h10 = EnumC13544h8.Delivery;
            C12915aa c12915aa = value.getCom.ironsource.gi.h java.lang.String();
            m94482a(cappingService.mo94312a(key, adFormat, enumC13544h10, new C14280y7(c12915aa != null ? Boolean.valueOf(c12915aa.getEnabled()) : null, null, null, 6, null)), key, adFormat, enumC13544h10);
        }
    }
}
