package com.kursx.smartbook.dictionary.exportchoice;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class ExportChoiceDialog$initRecyclerView$adapter$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    ExportChoiceDialog$initRecyclerView$adapter$2(Object obj) {
        super(1, obj, ExportChoiceViewModel.class, "changeState", "changeState(I)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m102358M(int i3) {
        ((ExportChoiceViewModel) this.receiver).m102371i(i3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m102358M(((Number) obj).intValue());
        return Unit.f175455a;
    }
}
