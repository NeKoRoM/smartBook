package androidx.view.compose;

import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.view.BackEventCompat;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a_\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002A\u0010\f\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u00050\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010²\u0006G\u0010\u000f\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u00050\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\nX\u008a\u0084\u0002"}, m150671d2 = {"", "enabled", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/coroutines/Continuation;", "", "", "onBack", "a", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "currentOnBack", "activity-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PredictiveBackHandlerKt {
    /* JADX INFO: renamed from: a */
    public static final void m379a(final boolean z2, final Function2 function2, Composer composer, final int i3, final int i4) {
        Composer composerMo14944y = composer.mo14944y(-642000585);
        if ((i4 & 1) != 0) {
            z2 = true;
        }
        final State stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, 8);
        composerMo14944y.mo14908K(-723524056);
        composerMo14944y.mo14908K(-3687241);
        Object objMo14909L = composerMo14944y.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
            objMo14909L = compositionScopedCoroutineScopeCanceller;
        }
        composerMo14944y.mo14919V();
        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
        composerMo14944y.mo14919V();
        composerMo14944y.mo14908K(-3687241);
        Object objMo14909L2 = composerMo14944y.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new OnBackPressedCallback(z2) { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                private OnBackInstance onBackInstance;

                @Override // androidx.view.OnBackPressedCallback
                /* JADX INFO: renamed from: f */
                public void mo291f() {
                    super.mo291f();
                    OnBackInstance onBackInstance = this.onBackInstance;
                    if (onBackInstance != null) {
                        onBackInstance.m374a();
                    }
                }

                @Override // androidx.view.OnBackPressedCallback
                /* JADX INFO: renamed from: g */
                public void mo292g() {
                    OnBackInstance onBackInstance = this.onBackInstance;
                    if (onBackInstance != null && !onBackInstance.m377d()) {
                        onBackInstance.m374a();
                        this.onBackInstance = null;
                    }
                    if (this.onBackInstance == null) {
                        this.onBackInstance = new OnBackInstance(coroutineScope, false, PredictiveBackHandlerKt.m380b(stateM15832o));
                    }
                    OnBackInstance onBackInstance2 = this.onBackInstance;
                    if (onBackInstance2 != null) {
                        onBackInstance2.m375b();
                    }
                }

                @Override // androidx.view.OnBackPressedCallback
                /* JADX INFO: renamed from: h */
                public void mo293h(BackEventCompat backEvent) {
                    super.mo293h(backEvent);
                    OnBackInstance onBackInstance = this.onBackInstance;
                    if (onBackInstance != null) {
                        ChannelResult.m158893b(onBackInstance.m378e(backEvent));
                    }
                }

                @Override // androidx.view.OnBackPressedCallback
                /* JADX INFO: renamed from: i */
                public void mo294i(BackEventCompat backEvent) {
                    super.mo294i(backEvent);
                    OnBackInstance onBackInstance = this.onBackInstance;
                    if (onBackInstance != null) {
                        onBackInstance.m374a();
                    }
                    this.onBackInstance = new OnBackInstance(coroutineScope, true, PredictiveBackHandlerKt.m380b(stateM15832o));
                }
            };
            composerMo14944y.mo14902E(objMo14909L2);
        }
        composerMo14944y.mo14919V();
        final PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 predictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 = (PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1) objMo14909L2;
        EffectsKt.m15220e(Boolean.valueOf(z2), new PredictiveBackHandlerKt$PredictiveBackHandler$1(predictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1, z2, null), composerMo14944y, (i3 & 14) | 64);
        OnBackPressedDispatcherOwner onBackPressedDispatcherOwnerM370a = LocalOnBackPressedDispatcherOwner.f1515a.m370a(composerMo14944y, 6);
        if (onBackPressedDispatcherOwnerM370a == null) {
            throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
        }
        final OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwnerM370a.getOnBackPressedDispatcher();
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        EffectsKt.m15216a(lifecycleOwner, onBackPressedDispatcher, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                onBackPressedDispatcher.m313i(lifecycleOwner, predictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1);
                final PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 predictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$2 = predictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1;
                return new DisposableEffectResult() { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$2$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public void dispose() {
                        m296k();
                    }
                };
            }
        }, composerMo14944y, 72);
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A == null) {
            return;
        }
        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m383b(Composer composer2, int i5) {
                PredictiveBackHandlerKt.m379a(z2, function2, composer2, i3 | 1, i4);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m383b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Function2 m380b(State state) {
        return (Function2) state.getValue();
    }
}
