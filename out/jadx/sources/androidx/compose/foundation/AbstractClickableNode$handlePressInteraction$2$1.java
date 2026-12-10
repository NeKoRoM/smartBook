package androidx.compose.foundation;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", m151441f = "Clickable.kt", m151442l = {1139, 1141, 1148, 1149, 1158}, m151443m = "invokeSuspend")
final class AbstractClickableNode$handlePressInteraction$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    boolean f5408l;

    /* JADX INFO: renamed from: m */
    int f5409m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f5410n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PressGestureScope f5411o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f5412p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutableInteractionSource f5413q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ AbstractClickableNode f5414r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractClickableNode$handlePressInteraction$2$1(PressGestureScope pressGestureScope, long j3, MutableInteractionSource mutableInteractionSource, AbstractClickableNode abstractClickableNode, Continuation continuation) {
        super(2, continuation);
        this.f5411o = pressGestureScope;
        this.f5412p = j3;
        this.f5413q = mutableInteractionSource;
        this.f5414r = abstractClickableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AbstractClickableNode$handlePressInteraction$2$1 abstractClickableNode$handlePressInteraction$2$1 = new AbstractClickableNode$handlePressInteraction$2$1(this.f5411o, this.f5412p, this.f5413q, this.f5414r, continuation);
        abstractClickableNode$handlePressInteraction$2$1.f5410n = obj;
        return abstractClickableNode$handlePressInteraction$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AbstractClickableNode$handlePressInteraction$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job jobM158294d;
        Object objMo4707c1;
        boolean z2;
        PressInteraction.Press press;
        PressInteraction.Release release;
        MutableInteractionSource mutableInteractionSource;
        PressInteraction.Release release2;
        MutableInteractionSource mutableInteractionSource2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5409m;
        if (i3 != 0) {
            if (i3 == 1) {
                jobM158294d = (Job) this.f5410n;
                ResultKt.m150695b(obj);
                objMo4707c1 = obj;
            } else if (i3 == 2) {
                z2 = this.f5408l;
                ResultKt.m150695b(obj);
                if (z2) {
                    press = new PressInteraction.Press(this.f5412p, null);
                    release = new PressInteraction.Release(press);
                    mutableInteractionSource = this.f5413q;
                    this.f5410n = release;
                    this.f5409m = 3;
                    if (mutableInteractionSource.mo4970b(press, this) == objF) {
                        return objF;
                    }
                    release2 = release;
                    mutableInteractionSource2 = this.f5413q;
                    this.f5410n = null;
                    this.f5409m = 4;
                    if (mutableInteractionSource2.mo4970b(release2, this) == objF) {
                        return objF;
                    }
                }
            } else if (i3 == 3) {
                release2 = (PressInteraction.Release) this.f5410n;
                ResultKt.m150695b(obj);
                mutableInteractionSource2 = this.f5413q;
                this.f5410n = null;
                this.f5409m = 4;
                if (mutableInteractionSource2.mo4970b(release2, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 4 && i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f5414r.pressInteraction = null;
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        jobM158294d = BuildersKt__Builders_commonKt.m158294d((CoroutineScope) this.f5410n, null, null, new AbstractClickableNode$handlePressInteraction$2$1$delayJob$1(this.f5414r, this.f5412p, this.f5413q, null), 3, null);
        PressGestureScope pressGestureScope = this.f5411o;
        this.f5410n = jobM158294d;
        this.f5409m = 1;
        objMo4707c1 = pressGestureScope.mo4707c1(this);
        if (objMo4707c1 == objF) {
            return objF;
        }
        boolean zBooleanValue = ((Boolean) objMo4707c1).booleanValue();
        if (jobM158294d.isActive()) {
            this.f5410n = null;
            this.f5408l = zBooleanValue;
            this.f5409m = 2;
            if (JobKt.m158528g(jobM158294d, this) == objF) {
                return objF;
            }
            z2 = zBooleanValue;
            if (z2) {
                press = new PressInteraction.Press(this.f5412p, null);
                release = new PressInteraction.Release(press);
                mutableInteractionSource = this.f5413q;
                this.f5410n = release;
                this.f5409m = 3;
                if (mutableInteractionSource.mo4970b(press, this) == objF) {
                    return objF;
                }
                release2 = release;
                mutableInteractionSource2 = this.f5413q;
                this.f5410n = null;
                this.f5409m = 4;
                if (mutableInteractionSource2.mo4970b(release2, this) == objF) {
                    return objF;
                }
            }
        } else {
            PressInteraction.Press press2 = this.f5414r.pressInteraction;
            if (press2 != null) {
                MutableInteractionSource mutableInteractionSource3 = this.f5413q;
                Interaction release3 = zBooleanValue ? new PressInteraction.Release(press2) : new PressInteraction.Cancel(press2);
                this.f5410n = null;
                this.f5409m = 5;
                if (mutableInteractionSource3.mo4970b(release3, this) == objF) {
                    return objF;
                }
            }
        }
        this.f5414r.pressInteraction = null;
        return Unit.f175455a;
    }
}
