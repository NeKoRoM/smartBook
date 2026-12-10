package com.arkivanov.decompose.errorhandler;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class ErrorHandlersKt$onDecomposeError$1 extends FunctionReferenceImpl implements Function1<Exception, Unit> {

    /* JADX INFO: renamed from: b */
    public static final ErrorHandlersKt$onDecomposeError$1 f61169b = new ErrorHandlersKt$onDecomposeError$1();

    ErrorHandlersKt$onDecomposeError$1() {
        super(1, PrintErrorKt.class, "printError", "printError(Ljava/lang/Exception;)V", 1);
    }

    /* JADX INFO: renamed from: M */
    public final void m54657M(Exception p2) {
        Intrinsics.m151744j(p2, "p0");
        PrintErrorKt.m54658a(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m54657M((Exception) obj);
        return Unit.f175455a;
    }
}
