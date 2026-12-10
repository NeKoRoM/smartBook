package io.ktor.client.statement;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.statement.HttpStatement", m151441f = "HttpStatement.kt", m151442l = {47, 50, IronSourceConstants.SET_USER_ID, IronSourceConstants.SET_USER_ID}, m151443m = "execute")
final class HttpStatement$execute$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167560l;

    /* JADX INFO: renamed from: m */
    Object f167561m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f167562n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpStatement f167563o;

    /* JADX INFO: renamed from: p */
    int f167564p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpStatement$execute$1(HttpStatement httpStatement, Continuation continuation) {
        super(continuation);
        this.f167563o = httpStatement;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167562n = obj;
        this.f167564p |= Integer.MIN_VALUE;
        return this.f167563o.m146813c(null, this);
    }
}
