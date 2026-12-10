package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.constraintlayout.compose.AbstractC1893d;
import androidx.constraintlayout.compose.AbstractC1896g;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.Dimension;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class ComparingKt$TranslatorsTesting$1$3$1 implements Function1<ConstrainScope, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ConstrainedLayoutReference f116815b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ConstrainedLayoutReference f116816c;

    ComparingKt$TranslatorsTesting$1$3$1(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
        this.f116815b = constrainedLayoutReference;
        this.f116816c = constrainedLayoutReference2;
    }

    /* JADX INFO: renamed from: b */
    public final void m107896b(ConstrainScope constrainAs) {
        Intrinsics.m151744j(constrainAs, "$this$constrainAs");
        AbstractC1893d.m24361a(constrainAs.getTop(), this.f116815b.getBottom(), 0.0f, 0.0f, 6, null);
        AbstractC1896g.m24363a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        AbstractC1896g.m24363a(constrainAs.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String(), constrainAs.getParent().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String(), 0.0f, 0.0f, 6, null);
        AbstractC1893d.m24361a(constrainAs.getBottom(), this.f116816c.getTop(), 0.0f, 0.0f, 6, null);
        constrainAs.m23968g(Dimension.INSTANCE.m24060a());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m107896b((ConstrainScope) obj);
        return Unit.f175455a;
    }
}
