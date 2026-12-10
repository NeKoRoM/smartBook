package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpRedirect$Plugin", m151441f = "HttpRedirect.kt", m151442l = {107}, m151443m = "handleCall")
final class HttpRedirect$Plugin$handleCall$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166817l;

    /* JADX INFO: renamed from: m */
    Object f166818m;

    /* JADX INFO: renamed from: n */
    Object f166819n;

    /* JADX INFO: renamed from: o */
    Object f166820o;

    /* JADX INFO: renamed from: p */
    Object f166821p;

    /* JADX INFO: renamed from: q */
    Object f166822q;

    /* JADX INFO: renamed from: r */
    Object f166823r;

    /* JADX INFO: renamed from: s */
    Object f166824s;

    /* JADX INFO: renamed from: t */
    boolean f166825t;

    /* JADX INFO: renamed from: u */
    /* synthetic */ Object f166826u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ HttpRedirect.Companion f166827v;

    /* JADX INFO: renamed from: w */
    int f166828w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRedirect$Plugin$handleCall$1(HttpRedirect.Companion companion, Continuation continuation) {
        super(continuation);
        this.f166827v = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166826u = obj;
        this.f166828w |= Integer.MIN_VALUE;
        return this.f166827v.m146338e(null, null, null, false, null, this);
    }
}
