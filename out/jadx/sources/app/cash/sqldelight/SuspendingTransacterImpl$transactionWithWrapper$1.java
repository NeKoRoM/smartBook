package app.cash.sqldelight;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "app.cash.sqldelight.SuspendingTransacterImpl", m151441f = "Transacter.kt", m151442l = {397, 407, TTAdConstant.IMAGE_URL_CODE, TTAdConstant.IMAGE_URL_CODE, TTAdConstant.IMAGE_URL_CODE}, m151443m = "transactionWithWrapper")
final class SuspendingTransacterImpl$transactionWithWrapper$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f49471l;

    /* JADX INFO: renamed from: m */
    Object f49472m;

    /* JADX INFO: renamed from: n */
    Object f49473n;

    /* JADX INFO: renamed from: o */
    Object f49474o;

    /* JADX INFO: renamed from: p */
    Object f49475p;

    /* JADX INFO: renamed from: q */
    boolean f49476q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f49477r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ SuspendingTransacterImpl f49478s;

    /* JADX INFO: renamed from: t */
    int f49479t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SuspendingTransacterImpl$transactionWithWrapper$1(SuspendingTransacterImpl suspendingTransacterImpl, Continuation continuation) {
        super(continuation);
        this.f49478s = suspendingTransacterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49477r = obj;
        this.f49479t |= Integer.MIN_VALUE;
        return this.f49478s.m42594q(false, null, this);
    }
}
