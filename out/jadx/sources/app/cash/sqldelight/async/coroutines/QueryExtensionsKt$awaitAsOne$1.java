package app.cash.sqldelight.async.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "app.cash.sqldelight.async.coroutines.QueryExtensionsKt", m151441f = "QueryExtensions.kt", m151442l = {29}, m151443m = "awaitAsOne")
final class QueryExtensionsKt$awaitAsOne$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f49502l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f49503m;

    /* JADX INFO: renamed from: n */
    int f49504n;

    QueryExtensionsKt$awaitAsOne$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49503m = obj;
        this.f49504n |= Integer.MIN_VALUE;
        return QueryExtensionsKt.m42613b(null, this);
    }
}
