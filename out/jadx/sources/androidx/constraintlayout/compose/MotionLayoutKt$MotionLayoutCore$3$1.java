package androidx.constraintlayout.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$3$1", m151441f = "MotionLayout.kt", m151442l = {473, 483}, m151443m = "invokeSuspend")
final class MotionLayoutKt$MotionLayoutCore$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f31453l;

    /* JADX INFO: renamed from: m */
    int f31454m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Channel f31455n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Animatable f31456o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnimationSpec f31457p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function0 f31458q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ MutableState f31459r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ MutableState f31460s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ MutableState f31461t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionLayoutKt$MotionLayoutCore$3$1(Channel channel, Animatable animatable, AnimationSpec animationSpec, Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Continuation continuation) {
        super(2, continuation);
        this.f31455n = channel;
        this.f31456o = animatable;
        this.f31457p = animationSpec;
        this.f31458q = function0;
        this.f31459r = mutableState;
        this.f31460s = mutableState2;
        this.f31461t = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotionLayoutKt$MotionLayoutCore$3$1(this.f31455n, this.f31456o, this.f31457p, this.f31458q, this.f31459r, this.f31460s, this.f31461t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MotionLayoutKt$MotionLayoutCore$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ae -> B:39:0x00af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c2 -> B:12:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x0082
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r0 = r12.f31454m
            r9 = 2
            r10 = 1
            if (r0 == 0) goto L29
            if (r0 == r10) goto L1f
            if (r0 != r9) goto L17
            java.lang.Object r0 = r12.f31453l
            kotlinx.coroutines.channels.ChannelIterator r0 = (kotlinx.coroutines.channels.ChannelIterator) r0
            kotlin.ResultKt.m150695b(r13)
            goto Laf
        L17:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1f:
            java.lang.Object r0 = r12.f31453l
            kotlinx.coroutines.channels.ChannelIterator r0 = (kotlinx.coroutines.channels.ChannelIterator) r0
            kotlin.ResultKt.m150695b(r13)
            r1 = r13
        L27:
            r11 = r0
            goto L3d
        L29:
            kotlin.ResultKt.m150695b(r13)
            kotlinx.coroutines.channels.Channel r0 = r12.f31455n
            kotlinx.coroutines.channels.ChannelIterator r0 = r0.iterator()
        L32:
            r12.f31453l = r0
            r12.f31454m = r10
            java.lang.Object r1 = r0.mo158840a(r12)
            if (r1 != r8) goto L27
            return r8
        L3d:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto Lc5
            java.lang.Object r0 = r11.next()
            androidx.constraintlayout.compose.ConstraintSet r0 = (androidx.constraintlayout.compose.ConstraintSet) r0
            kotlinx.coroutines.channels.Channel r1 = r12.f31455n
            java.lang.Object r1 = r1.mo158812C()
            java.lang.Object r1 = kotlinx.coroutines.channels.ChannelResult.m158897f(r1)
            androidx.constraintlayout.compose.ConstraintSet r1 = (androidx.constraintlayout.compose.ConstraintSet) r1
            if (r1 != 0) goto L5a
            goto L5b
        L5a:
            r0 = r1
        L5b:
            androidx.compose.runtime.MutableState r1 = r12.f31459r
            boolean r1 = androidx.constraintlayout.compose.MotionLayoutKt.m24198o(r1)
            if (r1 == 0) goto L66
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L67
        L66:
            r1 = 0
        L67:
            androidx.compose.runtime.MutableState r2 = r12.f31459r
            boolean r2 = androidx.constraintlayout.compose.MotionLayoutKt.m24198o(r2)
            if (r2 == 0) goto L76
            androidx.compose.runtime.MutableState r2 = r12.f31460s
            androidx.constraintlayout.compose.ConstraintSet r2 = androidx.constraintlayout.compose.MotionLayoutKt.m24194k(r2)
            goto L7c
        L76:
            androidx.compose.runtime.MutableState r2 = r12.f31461t
            androidx.constraintlayout.compose.ConstraintSet r2 = androidx.constraintlayout.compose.MotionLayoutKt.m24196m(r2)
        L7c:
            boolean r2 = kotlin.jvm.internal.Intrinsics.m151739e(r0, r2)
            if (r2 != 0) goto Lc2
            androidx.compose.runtime.MutableState r2 = r12.f31459r
            boolean r2 = androidx.constraintlayout.compose.MotionLayoutKt.m24198o(r2)
            if (r2 == 0) goto L90
            androidx.compose.runtime.MutableState r2 = r12.f31461t
            androidx.constraintlayout.compose.MotionLayoutKt.m24197n(r2, r0)
            goto L95
        L90:
            androidx.compose.runtime.MutableState r2 = r12.f31460s
            androidx.constraintlayout.compose.MotionLayoutKt.m24195l(r2, r0)
        L95:
            androidx.compose.animation.core.Animatable r0 = r12.f31456o
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m151436d(r1)
            androidx.compose.animation.core.AnimationSpec r2 = r12.f31457p
            r12.f31453l = r11
            r12.f31454m = r9
            r3 = 0
            r4 = 0
            r6 = 12
            r7 = 0
            r5 = r12
            java.lang.Object r0 = androidx.compose.animation.core.Animatable.m3181f(r0, r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r8) goto Lae
            return r8
        Lae:
            r0 = r11
        Laf:
            androidx.compose.runtime.MutableState r1 = r12.f31459r
            boolean r2 = androidx.constraintlayout.compose.MotionLayoutKt.m24198o(r1)
            r2 = r2 ^ r10
            androidx.constraintlayout.compose.MotionLayoutKt.m24199p(r1, r2)
            kotlin.jvm.functions.Function0 r1 = r12.f31458q
            if (r1 == 0) goto L32
            r1.invoke()
            goto L32
        Lc2:
            r0 = r11
            goto L32
        Lc5:
            kotlin.Unit r0 = kotlin.Unit.f175455a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
