package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.material3.internal.PredictiveBack;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.core.app.NotificationCompat;
import androidx.view.BackEventCompat;
import com.json.InterfaceC13347c3;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_PROGRESS, "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/jvm/JvmSuppressWildcards;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1", m151441f = "SearchBar.android.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_LOAD_SUCCESS}, m151443m = "invokeSuspend")
final class SearchBar_androidKt$SearchBar$2$1 extends SuspendLambda implements Function2<Flow<BackEventCompat>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f19907l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f19908m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutatorMutex f19909n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableFloatState f19910o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Animatable f19911p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function1 f19912q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ MutableState f19913r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ MutableState f19914s;

    /* JADX INFO: renamed from: androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1", m151441f = "SearchBar.android.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS, 216}, m151443m = "invokeSuspend")
    static final class C12571 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f19915l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ MutableFloatState f19916m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Flow f19917n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Animatable f19918o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Function1 f19919p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ MutableState f19920q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ MutableState f19921r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12571(MutableFloatState mutableFloatState, Flow flow, Animatable animatable, Function1 function1, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
            super(1, continuation);
            this.f19916m = mutableFloatState;
            this.f19917n = flow;
            this.f19918o = animatable;
            this.f19919p = function1;
            this.f19920q = mutableState;
            this.f19921r = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C12571(this.f19916m, this.f19917n, this.f19918o, this.f19919p, this.f19920q, this.f19921r, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C12571) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f19915l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    this.f19916m.mo15325o(Float.NaN);
                    Flow flow = this.f19917n;
                    final MutableState mutableState = this.f19920q;
                    final MutableState mutableState2 = this.f19921r;
                    final Animatable animatable = this.f19918o;
                    FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.material3.SearchBar_androidKt.SearchBar.2.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object emit(BackEventCompat backEventCompat, Continuation continuation) {
                            if (mutableState.getValue() == null) {
                                mutableState.setValue(backEventCompat);
                            }
                            mutableState2.setValue(backEventCompat);
                            Object objM3196t = animatable.m3196t(Boxing.m151436d(1 - PredictiveBack.f22463a.m13846a(backEventCompat.getProgress())), continuation);
                            return objM3196t == IntrinsicsKt.m151432f() ? objM3196t : Unit.f175455a;
                        }
                    };
                    this.f19915l = 1;
                    if (flow.collect(flowCollector, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                        this.f19916m.mo15325o(Float.NaN);
                        this.f19920q.setValue(null);
                        this.f19921r.setValue(null);
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj);
                }
                this.f19916m.mo15325o(((Number) this.f19918o.m3192m()).floatValue());
                this.f19919p.invoke(Boxing.m151433a(false));
            } catch (CancellationException unused) {
                Animatable animatable2 = this.f19918o;
                Float fM151436d = Boxing.m151436d(1.0f);
                FiniteAnimationSpec finiteAnimationSpec = SearchBar_androidKt.f19848n;
                this.f19915l = 2;
                if (Animatable.m3181f(animatable2, fM151436d, finiteAnimationSpec, null, null, this, 12, null) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchBar_androidKt$SearchBar$2$1(MutatorMutex mutatorMutex, MutableFloatState mutableFloatState, Animatable animatable, Function1 function1, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.f19909n = mutatorMutex;
        this.f19910o = mutableFloatState;
        this.f19911p = animatable;
        this.f19912q = function1;
        this.f19913r = mutableState;
        this.f19914s = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SearchBar_androidKt$SearchBar$2$1 searchBar_androidKt$SearchBar$2$1 = new SearchBar_androidKt$SearchBar$2$1(this.f19909n, this.f19910o, this.f19911p, this.f19912q, this.f19913r, this.f19914s, continuation);
        searchBar_androidKt$SearchBar$2$1.f19908m = obj;
        return searchBar_androidKt$SearchBar$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Flow flow, Continuation continuation) {
        return ((SearchBar_androidKt$SearchBar$2$1) create(flow, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f19907l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow flow = (Flow) this.f19908m;
            MutatorMutex mutatorMutex = this.f19909n;
            C12571 c12571 = new C12571(this.f19910o, flow, this.f19911p, this.f19912q, this.f19913r, this.f19914s, null);
            this.f19907l = 1;
            if (MutatorMutex.m4175e(mutatorMutex, null, c12571, this, 1, null) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
