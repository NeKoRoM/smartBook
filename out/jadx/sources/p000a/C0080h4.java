package p000a;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: a.h4 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.interactor.OrderScreenInteractor$emitNullBnpl$1", m151441f = "OrderScreenInteractor.kt", m151442l = {193}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class C0080h4 extends SuspendLambda implements Function2<FlowCollector, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f462l;

    /* JADX INFO: renamed from: m */
    public int f463m;

    /* JADX INFO: renamed from: n */
    public int f464n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f465o;

    public C0080h4(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C0080h4 c0080h4 = new C0080h4(continuation);
        c0080h4.f465o = obj;
        return c0080h4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0080h4) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003a -> B:13:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r5.f464n
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            int r1 = r5.f463m
            int r3 = r5.f462l
            java.lang.Object r4 = r5.f465o
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.m150695b(r6)
            goto L3d
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1f:
            kotlin.ResultKt.m150695b(r6)
            java.lang.Object r6 = r5.f465o
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            r1 = 2
            r3 = 0
            r4 = r6
            r1 = 0
            r3 = 2
        L2b:
            if (r1 >= r3) goto L3f
            r5.f465o = r4
            r5.f462l = r3
            r5.f463m = r1
            r5.f464n = r2
            r6 = 0
            java.lang.Object r6 = r4.emit(r6, r5)
            if (r6 != r0) goto L3d
            return r0
        L3d:
            int r1 = r1 + r2
            goto L2b
        L3f:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000a.C0080h4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
