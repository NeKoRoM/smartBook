package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CodeKt$observe$1", m151441f = "Code.kt", m151442l = {245}, m151443m = "invokeSuspend")
final class CodeKt$observe$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f194189l;

    /* JADX INFO: renamed from: m */
    int f194190m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReceiveChannel f194191n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f194192o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CodeKt$observe$1(ReceiveChannel receiveChannel, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f194191n = receiveChannel;
        this.f194192o = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CodeKt$observe$1(this.f194191n, this.f194192o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CodeKt$observe$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r4.f194190m
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r4.f194189l
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.m150695b(r5)
            goto L30
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1b:
            kotlin.ResultKt.m150695b(r5)
            kotlinx.coroutines.channels.ReceiveChannel r5 = r4.f194191n
            kotlinx.coroutines.channels.ChannelIterator r5 = r5.iterator()
            r1 = r5
        L25:
            r4.f194189l = r1
            r4.f194190m = r2
            java.lang.Object r5 = r1.mo158840a(r4)
            if (r5 != r0) goto L30
            return r0
        L30:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L42
            java.lang.Object r5 = r1.next()
            kotlin.jvm.functions.Function1 r3 = r4.f194192o
            r3.invoke(r5)
            goto L25
        L42:
            kotlin.Unit r5 = kotlin.Unit.f175455a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.march.CodeKt$observe$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
