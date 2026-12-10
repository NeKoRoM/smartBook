package com.kursx.smartbook.reader.controllers;

import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class ReaderViewController$drawBookData$adapter$1 extends FunctionReferenceImpl implements Function1<ReaderVMEvent, Unit> {
    ReaderViewController$drawBookData$adapter$1(Object obj) {
        super(1, obj, ReaderViewModel.class, "sendEvent", "sendEvent(Lcom/kursx/smartbook/shared/UiEvent;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m105346M(ReaderVMEvent p2) {
        Intrinsics.m151744j(p2, "p0");
        ((ReaderViewModel) this.receiver).m108184l(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m105346M((ReaderVMEvent) obj);
        return Unit.f175455a;
    }
}
