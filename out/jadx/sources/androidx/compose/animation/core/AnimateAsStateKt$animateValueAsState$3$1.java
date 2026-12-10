package androidx.compose.animation.core;

import androidx.compose.runtime.State;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "Landroidx/compose/animation/core/AnimationVector;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", m151441f = "AnimateAsState.kt", m151442l = {419}, m151443m = "invokeSuspend")
final class AnimateAsStateKt$animateValueAsState$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f4813l;

    /* JADX INFO: renamed from: m */
    int f4814m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f4815n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Channel f4816o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Animatable f4817p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ State f4818q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ State f4819r;

    /* JADX INFO: renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "Landroidx/compose/animation/core/AnimationVector;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", m151441f = "AnimateAsState.kt", m151442l = {428}, m151443m = "invokeSuspend")
    static final class C05401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f4820l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Object f4821m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Animatable f4822n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ State f4823o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ State f4824p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05401(Object obj, Animatable animatable, State state, State state2, Continuation continuation) {
            super(2, continuation);
            this.f4821m = obj;
            this.f4822n = animatable;
            this.f4823o = state;
            this.f4824p = state2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C05401(this.f4821m, this.f4822n, this.f4823o, this.f4824p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C05401) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f4820l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (!Intrinsics.m151739e(this.f4821m, this.f4822n.m3190k())) {
                    Animatable animatable = this.f4822n;
                    Object obj2 = this.f4821m;
                    AnimationSpec animationSpecM3215g = AnimateAsStateKt.m3215g(this.f4823o);
                    this.f4820l = 1;
                    if (Animatable.m3181f(animatable, obj2, animationSpecM3215g, null, null, this, 12, null) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            Function1 function1M3214f = AnimateAsStateKt.m3214f(this.f4824p);
            if (function1M3214f != null) {
                function1M3214f.invoke(this.f4822n.m3192m());
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimateAsStateKt$animateValueAsState$3$1(Channel channel, Animatable animatable, State state, State state2, Continuation continuation) {
        super(2, continuation);
        this.f4816o = channel;
        this.f4817p = animatable;
        this.f4818q = state;
        this.f4819r = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AnimateAsStateKt$animateValueAsState$3$1 animateAsStateKt$animateValueAsState$3$1 = new AnimateAsStateKt$animateValueAsState$3$1(this.f4816o, this.f4817p, this.f4818q, this.f4819r, continuation);
        animateAsStateKt$animateValueAsState$3$1.f4815n = obj;
        return animateAsStateKt$animateValueAsState$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AnimateAsStateKt$animateValueAsState$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003a -> B:12:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x003c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r13.f4814m
            r2 = 1
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r13.f4813l
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r3 = r13.f4815n
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            kotlin.ResultKt.m150695b(r14)
            r4 = r14
            goto L3d
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            kotlin.ResultKt.m150695b(r14)
            java.lang.Object r1 = r13.f4815n
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlinx.coroutines.channels.Channel r3 = r13.f4816o
            kotlinx.coroutines.channels.ChannelIterator r3 = r3.iterator()
            r12 = r3
            r3 = r1
            r1 = r12
        L30:
            r13.f4815n = r3
            r13.f4813l = r1
            r13.f4814m = r2
            java.lang.Object r4 = r1.mo158840a(r13)
            if (r4 != r0) goto L3d
            return r0
        L3d:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L6f
            java.lang.Object r4 = r1.next()
            kotlinx.coroutines.channels.Channel r5 = r13.f4816o
            java.lang.Object r5 = r5.mo158812C()
            java.lang.Object r5 = kotlinx.coroutines.channels.ChannelResult.m158897f(r5)
            if (r5 != 0) goto L57
            r7 = r4
            goto L58
        L57:
            r7 = r5
        L58:
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1 r4 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1
            androidx.compose.animation.core.Animatable r8 = r13.f4817p
            androidx.compose.runtime.State r9 = r13.f4818q
            androidx.compose.runtime.State r10 = r13.f4819r
            r11 = 0
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11)
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            r5 = r3
            r8 = r4
            kotlinx.coroutines.BuildersKt.m158285d(r5, r6, r7, r8, r9, r10)
            goto L30
        L6f:
            kotlin.Unit r0 = kotlin.Unit.f175455a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
