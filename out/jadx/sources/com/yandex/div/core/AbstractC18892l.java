package com.yandex.div.core;

import android.view.View;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivTooltip;

/* JADX INFO: renamed from: com.yandex.div.core.l */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC18892l {
    static {
        DivTooltipRestrictor divTooltipRestrictor = DivTooltipRestrictor.f131818a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m120522a(DivTooltipRestrictor divTooltipRestrictor, Div2View div2View, View view, DivTooltip divTooltip) {
        return divTooltipRestrictor.mo120080c(view, divTooltip);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m120523b(DivTooltipRestrictor divTooltipRestrictor, Div2View div2View, View view, DivTooltip divTooltip, boolean z2) {
        return divTooltipRestrictor.mo120079b(div2View, view, divTooltip);
    }

    /* JADX INFO: renamed from: c */
    public static DivTooltipRestrictor.DivTooltipShownCallback m120524c(DivTooltipRestrictor divTooltipRestrictor) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m120525d(View view, DivTooltip divTooltip) {
        return true;
    }
}
