package com.kursx.smartbook.dictionary.exportchoice;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class ExportChoiceDialog$initRecyclerView$adapter$1 extends FunctionReferenceImpl implements Function2<Long, Boolean, Unit> {
    ExportChoiceDialog$initRecyclerView$adapter$1(Object obj) {
        super(2, obj, ExportChoiceViewModel.class, "changeGroupState", "changeGroupState(JZ)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m102357M(long j3, boolean z2) {
        ((ExportChoiceViewModel) this.receiver).m102370h(j3, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m102357M(((Number) obj).longValue(), ((Boolean) obj2).booleanValue());
        return Unit.f175455a;
    }
}
