package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.constraintlayout.compose.AbstractC1893d;
import androidx.constraintlayout.compose.AbstractC1896g;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.Dimension;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class ComparingKt$TranslatorsTesting$1$5$1 implements Function1<ConstrainScope, Unit> {

    /* JADX INFO: renamed from: b */
    public static final ComparingKt$TranslatorsTesting$1$5$1 f116823b = new ComparingKt$TranslatorsTesting$1$5$1();

    ComparingKt$TranslatorsTesting$1$5$1() {
    }

    /* JADX INFO: renamed from: b */
    public final void m107901b(ConstrainScope constrainAs) {
        Intrinsics.m151744j(constrainAs, "$this$constrainAs");
        AbstractC1896g.m24363a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        AbstractC1896g.m24363a(constrainAs.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String(), constrainAs.getParent().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String(), 0.0f, 0.0f, 6, null);
        AbstractC1893d.m24361a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), C1840Dp.m23553h(8), 0.0f, 4, null);
        constrainAs.m23969h(Dimension.INSTANCE.m24060a());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m107901b((ConstrainScope) obj);
        return Unit.f175455a;
    }
}
