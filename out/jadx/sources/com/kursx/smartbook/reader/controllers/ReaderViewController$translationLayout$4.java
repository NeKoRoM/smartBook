package com.kursx.smartbook.reader.controllers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
/* synthetic */ class ReaderViewController$translationLayout$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    ReaderViewController$translationLayout$4(Object obj) {
        super(1, obj, ReaderViewController.class, "refreshHoldersWithWord", "refreshHoldersWithWord(Ljava/lang/String;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m105348M(String p2) {
        Intrinsics.m151744j(p2, "p0");
        ((ReaderViewController) this.receiver).m105343y0(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m105348M((String) obj);
        return Unit.f175455a;
    }
}
