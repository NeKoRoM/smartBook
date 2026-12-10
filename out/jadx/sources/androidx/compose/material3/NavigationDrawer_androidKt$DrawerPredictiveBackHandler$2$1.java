package androidx.compose.material3;

import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.material3.internal.PredictiveBack;
import androidx.core.app.NotificationCompat;
import androidx.view.BackEventCompat;
import com.json.C13864o6;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_PROGRESS, "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/jvm/JvmSuppressWildcards;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1", m151441f = "NavigationDrawer.android.kt", m151442l = {C13864o6.f102389f, 86, 86, 86}, m151443m = "invokeSuspend")
final class NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 extends SuspendLambda implements Function2<Flow<BackEventCompat>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f18982l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f18983m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DrawerPredictiveBackState f18984n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CoroutineScope f18985o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DrawerState f18986p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ boolean f18987q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Ref.FloatRef f18988r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Ref.FloatRef f18989s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Ref.FloatRef f18990t;

    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2", m151441f = "NavigationDrawer.android.kt", m151442l = {77}, m151443m = "invokeSuspend")
    static final class C12432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f18996l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ DrawerPredictiveBackState f18997m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12432(DrawerPredictiveBackState drawerPredictiveBackState, Continuation continuation) {
            super(2, continuation);
            this.f18997m = drawerPredictiveBackState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12432(this.f18997m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C12432) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f18996l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                float fM11654b = this.f18997m.m11654b();
                final DrawerPredictiveBackState drawerPredictiveBackState = this.f18997m;
                Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2.1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12258b(float f3, float f4) {
                        drawerPredictiveBackState.m11657e(f3);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m12258b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                        return Unit.f175455a;
                    }
                };
                this.f18996l = 1;
                if (SuspendAnimationKt.m3550e(fM11654b, 0.0f, 0.0f, null, function2, this, 12, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f18997m.m11653a();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1(DrawerPredictiveBackState drawerPredictiveBackState, CoroutineScope coroutineScope, DrawerState drawerState, boolean z2, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.FloatRef floatRef3, Continuation continuation) {
        super(2, continuation);
        this.f18984n = drawerPredictiveBackState;
        this.f18985o = coroutineScope;
        this.f18986p = drawerState;
        this.f18987q = z2;
        this.f18988r = floatRef;
        this.f18989s = floatRef2;
        this.f18990t = floatRef3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 = new NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1(this.f18984n, this.f18985o, this.f18986p, this.f18987q, this.f18988r, this.f18989s, this.f18990t, continuation);
        navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1.f18983m = obj;
        return navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Flow flow, Continuation continuation) {
        return ((NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1) create(flow, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f18982l;
        try {
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.m150695b(obj);
                    } else {
                        if (i3 != 2 && i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th = (Throwable) this.f18983m;
                            ResultKt.m150695b(obj);
                            throw th;
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                Flow flow = (Flow) this.f18983m;
                final DrawerPredictiveBackState drawerPredictiveBackState = this.f18984n;
                final boolean z2 = this.f18987q;
                final Ref.FloatRef floatRef = this.f18988r;
                final Ref.FloatRef floatRef2 = this.f18989s;
                final Ref.FloatRef floatRef3 = this.f18990t;
                FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(BackEventCompat backEventCompat, Continuation continuation) {
                        drawerPredictiveBackState.m11660h(PredictiveBack.f22463a.m13846a(backEventCompat.getProgress()), backEventCompat.getSwipeEdge() == 0, z2, floatRef.f175966b, floatRef2.f175966b, floatRef3.f175966b);
                        return Unit.f175455a;
                    }
                };
                this.f18982l = 1;
                if (flow.collect(flowCollector, this) == objF) {
                    return objF;
                }
                if (this.f18984n.m11656d()) {
                    BuildersKt__Builders_commonKt.m158294d(this.f18985o, null, null, new C12432(this.f18984n, null), 3, null);
                }
                DrawerState drawerState = this.f18986p;
                this.f18982l = 2;
                if (drawerState.m11665d(this) == objF) {
                    return objF;
                }
            } catch (CancellationException unused) {
                this.f18984n.m11653a();
                if (this.f18984n.m11656d()) {
                    BuildersKt__Builders_commonKt.m158294d(this.f18985o, null, null, new C12432(this.f18984n, null), 3, null);
                }
                DrawerState drawerState2 = this.f18986p;
                this.f18982l = 3;
                if (drawerState2.m11665d(this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        } catch (Throwable th2) {
            if (this.f18984n.m11656d()) {
                BuildersKt__Builders_commonKt.m158294d(this.f18985o, null, null, new C12432(this.f18984n, null), 3, null);
            }
            DrawerState drawerState3 = this.f18986p;
            this.f18983m = th2;
            this.f18982l = 4;
            if (drawerState3.m11665d(this) == objF) {
                return objF;
            }
            throw th2;
        }
    }
}
