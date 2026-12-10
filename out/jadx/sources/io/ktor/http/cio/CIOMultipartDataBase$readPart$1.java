package io.ktor.http.cio;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.CIOMultipartDataBase", m151441f = "CIOMultipartDataBase.kt", m151442l = {C24020c9.f164483J, C24020c9.f164484K}, m151443m = "readPart")
final class CIOMultipartDataBase$readPart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168097l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168098m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CIOMultipartDataBase f168099n;

    /* JADX INFO: renamed from: o */
    int f168100o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CIOMultipartDataBase$readPart$1(CIOMultipartDataBase cIOMultipartDataBase, Continuation continuation) {
        super(continuation);
        this.f168099n = cIOMultipartDataBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168098m = obj;
        this.f168100o |= Integer.MIN_VALUE;
        return this.f168099n.mo147312a(this);
    }
}
