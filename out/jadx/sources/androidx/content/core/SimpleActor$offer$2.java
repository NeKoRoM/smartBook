package androidx.content.core;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SimpleActor$offer$2", m151441f = "SimpleActor.kt", m151442l = {122, 122}, m151443m = "invokeSuspend")
final class SimpleActor$offer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f36400l;

    /* JADX INFO: renamed from: m */
    int f36401m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SimpleActor f36402n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SimpleActor$offer$2(SimpleActor simpleActor, Continuation continuation) {
        super(2, continuation);
        this.f36402n = simpleActor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SimpleActor$offer$2(this.f36402n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SimpleActor$offer$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005f -> B:21:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0055
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r5.f36401m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m150695b(r6)
            goto L62
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            java.lang.Object r1 = r5.f36400l
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            kotlin.ResultKt.m150695b(r6)
            goto L56
        L22:
            kotlin.ResultKt.m150695b(r6)
            androidx.datastore.core.SimpleActor r6 = r5.f36402n
            java.util.concurrent.atomic.AtomicInteger r6 = androidx.content.core.SimpleActor.m28971c(r6)
            int r6 = r6.get()
            if (r6 <= 0) goto L33
            r6 = 1
            goto L34
        L33:
            r6 = 0
        L34:
            if (r6 == 0) goto L71
        L36:
            androidx.datastore.core.SimpleActor r6 = r5.f36402n
            kotlinx.coroutines.CoroutineScope r6 = androidx.content.core.SimpleActor.m28972d(r6)
            kotlinx.coroutines.CoroutineScopeKt.m158414h(r6)
            androidx.datastore.core.SimpleActor r6 = r5.f36402n
            kotlin.jvm.functions.Function2 r1 = androidx.content.core.SimpleActor.m28969a(r6)
            androidx.datastore.core.SimpleActor r6 = r5.f36402n
            kotlinx.coroutines.channels.Channel r6 = androidx.content.core.SimpleActor.m28970b(r6)
            r5.f36400l = r1
            r5.f36401m = r3
            java.lang.Object r6 = r6.mo158816G(r5)
            if (r6 != r0) goto L56
            return r0
        L56:
            r4 = 0
            r5.f36400l = r4
            r5.f36401m = r2
            java.lang.Object r6 = r1.invoke(r6, r5)
            if (r6 != r0) goto L62
            return r0
        L62:
            androidx.datastore.core.SimpleActor r6 = r5.f36402n
            java.util.concurrent.atomic.AtomicInteger r6 = androidx.content.core.SimpleActor.m28971c(r6)
            int r6 = r6.decrementAndGet()
            if (r6 != 0) goto L36
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        L71:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.SimpleActor$offer$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
