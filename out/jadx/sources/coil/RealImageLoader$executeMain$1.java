package coil;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.RealImageLoader", m151441f = "RealImageLoader.kt", m151442l = {162, 174, 178}, m151443m = "executeMain")
final class RealImageLoader$executeMain$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f49897l;

    /* JADX INFO: renamed from: m */
    Object f49898m;

    /* JADX INFO: renamed from: n */
    Object f49899n;

    /* JADX INFO: renamed from: o */
    Object f49900o;

    /* JADX INFO: renamed from: p */
    Object f49901p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f49902q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ RealImageLoader f49903r;

    /* JADX INFO: renamed from: s */
    int f49904s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RealImageLoader$executeMain$1(RealImageLoader realImageLoader, Continuation continuation) {
        super(continuation);
        this.f49903r = realImageLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49902q = obj;
        this.f49904s |= Integer.MIN_VALUE;
        return this.f49903r.m42838f(null, 0, this);
    }
}
