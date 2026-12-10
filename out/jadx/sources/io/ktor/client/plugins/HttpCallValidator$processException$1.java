package io.ktor.client.plugins;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpCallValidator", m151441f = "HttpCallValidator.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION, IronSourceConstants.REGISTER_TRIGGER}, m151443m = "processException")
final class HttpCallValidator$processException$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166774l;

    /* JADX INFO: renamed from: m */
    Object f166775m;

    /* JADX INFO: renamed from: n */
    Object f166776n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f166777o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpCallValidator f166778p;

    /* JADX INFO: renamed from: q */
    int f166779q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCallValidator$processException$1(HttpCallValidator httpCallValidator, Continuation continuation) {
        super(continuation);
        this.f166778p = httpCallValidator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166777o = obj;
        this.f166779q |= Integer.MIN_VALUE;
        return this.f166778p.m146299e(null, null, this);
    }
}
