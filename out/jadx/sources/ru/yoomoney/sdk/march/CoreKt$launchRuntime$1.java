package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "STATE", "", "INPUT", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt$launchRuntime$1", m151441f = "Core.kt", m151442l = {170}, m151443m = "invokeSuspend")
final class CoreKt$launchRuntime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f194218l;

    /* JADX INFO: renamed from: m */
    Object f194219m;

    /* JADX INFO: renamed from: n */
    Object f194220n;

    /* JADX INFO: renamed from: o */
    int f194221o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Out f194222p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function3 f194223q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Channel f194224r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function2 f194225s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreKt$launchRuntime$1(Out out, Function3 function3, Channel channel, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f194222p = out;
        this.f194223q = function3;
        this.f194224r = channel;
        this.f194225s = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreKt$launchRuntime$1(this.f194222p, this.f194223q, this.f194224r, this.f194225s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CoreKt$launchRuntime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0087  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:20:0x0095->B:32:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0054 -> B:12:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x00b3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r9.f194221o
            r2 = 1
            if (r1 == 0) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r9.f194220n
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r3 = r9.f194219m
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r4 = r9.f194218l
            kotlin.ResultKt.m150695b(r10)
            goto L57
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            kotlin.ResultKt.m150695b(r10)
            ru.yoomoney.sdk.march.Out r10 = r9.f194222p
            java.lang.Object r10 = r10.getState()
            kotlin.jvm.functions.Function3 r1 = r9.f194223q
            java.util.Map r3 = kotlin.collections.MapsKt.m151206k()
            ru.yoomoney.sdk.march.Out r4 = r9.f194222p
            java.util.List r4 = r4.getSources()
            kotlinx.coroutines.channels.Channel r5 = r9.f194224r
            java.lang.Object r1 = r1.invoke(r3, r4, r5)
            java.util.Map r1 = (java.util.Map) r1
            kotlinx.coroutines.channels.Channel r3 = r9.f194224r
            kotlinx.coroutines.channels.ChannelIterator r3 = r3.iterator()
            r4 = r10
            r8 = r3
            r3 = r1
            r1 = r8
        L48:
            r9.f194218l = r4
            r9.f194219m = r3
            r9.f194220n = r1
            r9.f194221o = r2
            java.lang.Object r10 = r1.mo158840a(r9)
            if (r10 != r0) goto L57
            return r0
        L57:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb3
            java.lang.Object r10 = r1.next()
            kotlin.jvm.functions.Function2 r5 = r9.f194225s
            java.lang.Object r10 = r5.invoke(r4, r10)
            ru.yoomoney.sdk.march.Out r10 = (ru.yoomoney.sdk.march.Out) r10
            java.lang.Object r4 = r10.getState()
            kotlin.jvm.functions.Function3 r5 = r9.f194223q
            java.util.List r6 = r10.getSources()
            kotlinx.coroutines.channels.Channel r7 = r9.f194224r
            java.lang.Object r3 = r5.invoke(r3, r6, r7)
            java.util.Map r3 = (java.util.Map) r3
            java.util.List r10 = r10.getSources()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            boolean r5 = r10 instanceof java.util.Collection
            if (r5 == 0) goto L91
            r5 = r10
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L91
            goto La6
        L91:
            java.util.Iterator r10 = r10.iterator()
        L95:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto La6
            java.lang.Object r5 = r10.next()
            ru.yoomoney.sdk.march.Effect r5 = (ru.yoomoney.sdk.march.Effect) r5
            boolean r5 = r5 instanceof ru.yoomoney.sdk.march.Effect.Input
            if (r5 == 0) goto L95
            goto L48
        La6:
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto L48
            kotlinx.coroutines.channels.Channel r10 = r9.f194224r
            r5 = 0
            kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.m158988a(r10, r5, r2, r5)
            goto L48
        Lb3:
            kotlin.Unit r10 = kotlin.Unit.f175455a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.march.CoreKt$launchRuntime$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
