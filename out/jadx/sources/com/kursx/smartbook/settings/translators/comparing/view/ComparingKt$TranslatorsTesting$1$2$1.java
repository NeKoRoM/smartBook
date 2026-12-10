package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.constraintlayout.compose.AbstractC1893d;
import androidx.constraintlayout.compose.AbstractC1896g;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class ComparingKt$TranslatorsTesting$1$2$1 implements Function1<ConstrainScope, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ConstrainedLayoutReference f116814b;

    ComparingKt$TranslatorsTesting$1$2$1(ConstrainedLayoutReference constrainedLayoutReference) {
        this.f116814b = constrainedLayoutReference;
    }

    /* JADX INFO: renamed from: b */
    public final void m107895b(ConstrainScope constrainAs) {
        Intrinsics.m151744j(constrainAs, "$this$constrainAs");
        AbstractC1893d.m24361a(constrainAs.getTop(), this.f116814b.getBottom(), 0.0f, 0.0f, 6, null);
        AbstractC1896g.m24363a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        AbstractC1896g.m24363a(constrainAs.getEnd(), constrainAs.getParent().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String(), 0.0f, 0.0f, 6, null);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m107895b((ConstrainScope) obj);
        return Unit.f175455a;
    }
}
