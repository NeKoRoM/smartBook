package coil.intercept;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.EngineInterceptor", m151441f = "EngineInterceptor.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED}, m151443m = "decode")
final class EngineInterceptor$decode$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f50099l;

    /* JADX INFO: renamed from: m */
    Object f50100m;

    /* JADX INFO: renamed from: n */
    Object f50101n;

    /* JADX INFO: renamed from: o */
    Object f50102o;

    /* JADX INFO: renamed from: p */
    Object f50103p;

    /* JADX INFO: renamed from: q */
    Object f50104q;

    /* JADX INFO: renamed from: r */
    Object f50105r;

    /* JADX INFO: renamed from: s */
    Object f50106s;

    /* JADX INFO: renamed from: t */
    int f50107t;

    /* JADX INFO: renamed from: u */
    /* synthetic */ Object f50108u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ EngineInterceptor f50109v;

    /* JADX INFO: renamed from: w */
    int f50110w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EngineInterceptor$decode$1(EngineInterceptor engineInterceptor, Continuation continuation) {
        super(continuation);
        this.f50109v = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50108u = obj;
        this.f50110w |= Integer.MIN_VALUE;
        return this.f50109v.m43028i(null, null, null, null, null, null, this);
    }
}
