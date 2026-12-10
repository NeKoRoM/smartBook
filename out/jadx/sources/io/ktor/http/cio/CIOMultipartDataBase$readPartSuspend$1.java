package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.CIOMultipartDataBase", m151441f = "CIOMultipartDataBase.kt", m151442l = {44, 45}, m151443m = "readPartSuspend")
final class CIOMultipartDataBase$readPartSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168101l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168102m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CIOMultipartDataBase f168103n;

    /* JADX INFO: renamed from: o */
    int f168104o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOMultipartDataBase$readPartSuspend$1(CIOMultipartDataBase cIOMultipartDataBase, Continuation continuation) {
        super(continuation);
        this.f168103n = cIOMultipartDataBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168102m = obj;
        this.f168104o |= Integer.MIN_VALUE;
        return this.f168103n.m147311g(this);
    }
}
