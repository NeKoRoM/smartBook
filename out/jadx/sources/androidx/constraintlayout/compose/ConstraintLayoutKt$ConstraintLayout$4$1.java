package androidx.constraintlayout.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.MutableIntState;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.ConstraintLayoutKt$ConstraintLayout$4$1", m151441f = "ConstraintLayout.kt", m151442l = {774, 784}, m151443m = "invokeSuspend")
public final class ConstraintLayoutKt$ConstraintLayout$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f31093l;

    /* JADX INFO: renamed from: m */
    int f31094m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Channel f31095n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableIntState f31096o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Animatable f31097p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ AnimationSpec f31098q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function0 f31099r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ MutableState f31100s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ MutableState f31101t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintLayoutKt$ConstraintLayout$4$1(Channel channel, MutableIntState mutableIntState, Animatable animatable, AnimationSpec animationSpec, Function0 function0, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.f31095n = channel;
        this.f31096o = mutableIntState;
        this.f31097p = animatable;
        this.f31098q = animationSpec;
        this.f31099r = function0;
        this.f31100s = mutableState;
        this.f31101t = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConstraintLayoutKt$ConstraintLayout$4$1(this.f31095n, this.f31096o, this.f31097p, this.f31098q, this.f31099r, this.f31100s, this.f31101t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ConstraintLayoutKt$ConstraintLayout$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a8 -> B:7:0x0015). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c2 -> B:12:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r14.f31094m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r14.f31093l
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.m150695b(r15)
        L15:
            r15 = r1
            goto Lab
        L18:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L20:
            java.lang.Object r1 = r14.f31093l
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.m150695b(r15)
            goto L3f
        L28:
            kotlin.ResultKt.m150695b(r15)
            kotlinx.coroutines.channels.Channel r15 = r14.f31095n
            kotlinx.coroutines.channels.ChannelIterator r15 = r15.iterator()
        L31:
            r14.f31093l = r15
            r14.f31094m = r3
            java.lang.Object r1 = r15.mo158840a(r14)
            if (r1 != r0) goto L3c
            return r0
        L3c:
            r13 = r1
            r1 = r15
            r15 = r13
        L3f:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto Lc5
            java.lang.Object r15 = r1.next()
            androidx.constraintlayout.compose.ConstraintSet r15 = (androidx.constraintlayout.compose.ConstraintSet) r15
            kotlinx.coroutines.channels.Channel r4 = r14.f31095n
            java.lang.Object r4 = r4.mo158812C()
            java.lang.Object r4 = kotlinx.coroutines.channels.ChannelResult.m158897f(r4)
            androidx.constraintlayout.compose.ConstraintSet r4 = (androidx.constraintlayout.compose.ConstraintSet) r4
            if (r4 != 0) goto L5c
            goto L5d
        L5c:
            r15 = r4
        L5d:
            androidx.compose.runtime.MutableIntState r4 = r14.f31096o
            int r4 = r4.getIntValue()
            if (r4 != r3) goto L6c
            androidx.compose.runtime.MutableState r4 = r14.f31100s
            androidx.constraintlayout.compose.ConstraintSet r4 = androidx.constraintlayout.compose.ConstraintLayoutKt.m23995f(r4)
            goto L72
        L6c:
            androidx.compose.runtime.MutableState r4 = r14.f31101t
            androidx.constraintlayout.compose.ConstraintSet r4 = androidx.constraintlayout.compose.ConstraintLayoutKt.m23997h(r4)
        L72:
            boolean r4 = kotlin.jvm.internal.Intrinsics.m151739e(r15, r4)
            if (r4 != 0) goto Lc2
            androidx.compose.runtime.MutableIntState r4 = r14.f31096o
            int r4 = r4.getIntValue()
            if (r4 != r3) goto L86
            androidx.compose.runtime.MutableState r4 = r14.f31101t
            androidx.constraintlayout.compose.ConstraintLayoutKt.m23998i(r4, r15)
            goto L8b
        L86:
            androidx.compose.runtime.MutableState r4 = r14.f31100s
            androidx.constraintlayout.compose.ConstraintLayoutKt.m23996g(r4, r15)
        L8b:
            androidx.compose.animation.core.Animatable r5 = r14.f31097p
            androidx.compose.runtime.MutableIntState r15 = r14.f31096o
            int r15 = r15.getIntValue()
            float r15 = (float) r15
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.m151436d(r15)
            androidx.compose.animation.core.AnimationSpec r7 = r14.f31098q
            r14.f31093l = r1
            r14.f31094m = r2
            r8 = 0
            r9 = 0
            r11 = 12
            r12 = 0
            r10 = r14
            java.lang.Object r15 = androidx.compose.animation.core.Animatable.m3181f(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r15 != r0) goto L15
            return r0
        Lab:
            androidx.compose.runtime.MutableIntState r1 = r14.f31096o
            int r4 = r1.getIntValue()
            if (r4 != r3) goto Lb5
            r4 = 0
            goto Lb6
        Lb5:
            r4 = 1
        Lb6:
            r1.mo15326a(r4)
            kotlin.jvm.functions.Function0 r1 = r14.f31099r
            if (r1 == 0) goto L31
            r1.invoke()
            goto L31
        Lc2:
            r15 = r1
            goto L31
        Lc5:
            kotlin.Unit r15 = kotlin.Unit.f175455a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.ConstraintLayoutKt$ConstraintLayout$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
