package com.kursx.smartbook.settings.translators.p221vm;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class TranslatorsViewModel$addPhraseTranslators$1$1 extends FunctionReferenceImpl implements Function1<TranslatorsViewModelEvent, Unit> {
    TranslatorsViewModel$addPhraseTranslators$1$1(Object obj) {
        super(1, obj, TranslatorsViewModel.class, "sendEvent", "sendEvent(Lcom/kursx/smartbook/shared/UiEvent;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m107987M(TranslatorsViewModelEvent p2) {
        Intrinsics.m151744j(p2, "p0");
        ((TranslatorsViewModel) this.receiver).m108184l(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m107987M((TranslatorsViewModelEvent) obj);
        return Unit.f175455a;
    }
}
