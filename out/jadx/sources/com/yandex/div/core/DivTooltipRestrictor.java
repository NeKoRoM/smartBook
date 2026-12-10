package com.yandex.div.core;

import android.view.View;
import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivTooltip;

/* JADX INFO: loaded from: classes12.dex */
@PublicApi
public interface DivTooltipRestrictor {

    /* JADX INFO: renamed from: a */
    public static final DivTooltipRestrictor f131818a = new DivTooltipRestrictor() { // from class: com.yandex.div.core.k
        @Override // com.yandex.div.core.DivTooltipRestrictor
        /* JADX INFO: renamed from: a */
        public /* synthetic */ DivTooltipRestrictor.DivTooltipShownCallback mo120078a() {
            return AbstractC18892l.m120524c(this);
        }

        @Override // com.yandex.div.core.DivTooltipRestrictor
        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean mo120079b(Div2View div2View, View view, DivTooltip divTooltip) {
            return AbstractC18892l.m120522a(this, div2View, view, divTooltip);
        }

        @Override // com.yandex.div.core.DivTooltipRestrictor
        /* JADX INFO: renamed from: c */
        public final boolean mo120080c(View view, DivTooltip divTooltip) {
            return AbstractC18892l.m120525d(view, divTooltip);
        }

        @Override // com.yandex.div.core.DivTooltipRestrictor
        /* JADX INFO: renamed from: d */
        public /* synthetic */ boolean mo120081d(Div2View div2View, View view, DivTooltip divTooltip, boolean z2) {
            return AbstractC18892l.m120523b(this, div2View, view, divTooltip, z2);
        }
    };

    /* JADX INFO: loaded from: classes11.dex */
    public interface DivTooltipShownCallback {
        /* JADX INFO: renamed from: a */
        void m120082a(Div2View div2View, View view, DivTooltip divTooltip);

        /* JADX INFO: renamed from: b */
        void m120083b(Div2View div2View, View view, DivTooltip divTooltip);
    }

    /* JADX INFO: renamed from: a */
    DivTooltipShownCallback mo120078a();

    /* JADX INFO: renamed from: b */
    boolean mo120079b(Div2View div2View, View view, DivTooltip divTooltip);

    /* JADX INFO: renamed from: c */
    boolean mo120080c(View view, DivTooltip divTooltip);

    /* JADX INFO: renamed from: d */
    boolean mo120081d(Div2View div2View, View view, DivTooltip divTooltip, boolean z2);
}
