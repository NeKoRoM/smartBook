package androidx.compose.material3.internal;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.p505compose.LocalLifecycleOwnerKt;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a=\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"", "listenToTouchExplorationState", "listenToSwitchAccessState", "Landroidx/compose/runtime/State;", "c", "(ZZLandroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Landroidx/lifecycle/Lifecycle$Event;", "", "handleEvent", "Lkotlin/Function0;", "onDispose", "a", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AccessibilityServiceStateProvider_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m13628a(final LifecycleOwner lifecycleOwner, Function1 function1, Function0 function0, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1868327245);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(lifecycleOwner) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                function1 = new Function1<Lifecycle.Event, Unit>() { // from class: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$1
                    /* JADX INFO: renamed from: b */
                    public final void m13631b(Lifecycle.Event event) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13631b((Lifecycle.Event) obj);
                        return Unit.f175455a;
                    }
                };
            }
            if (i7 != 0) {
                function0 = new Function0<Unit>() { // from class: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168227invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168227invoke() {
                    }
                };
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1868327245, i5, -1, "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:74)");
            }
            boolean zMo14911N = ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14911N(lifecycleOwner) | ((i5 & 896) == 256);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new AccessibilityServiceStateProvider_androidKt$ObserveState$3$1(lifecycleOwner, function1, function0);
                composerMo14944y.mo14902E(objMo14909L);
            }
            EffectsKt.m15217b(lifecycleOwner, (Function1) objMo14909L, composerMo14944y, i5 & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Function1 function2 = function1;
        final Function0 function3 = function0;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13635b(Composer composer2, int i8) {
                    AccessibilityServiceStateProvider_androidKt.m13628a(lifecycleOwner, function2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13635b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final State m13630c(boolean z2, boolean z3, Composer composer, int i3, int i4) {
        boolean z4 = true;
        if ((i4 & 1) != 0) {
            z2 = true;
        }
        if ((i4 & 2) != 0) {
            z3 = true;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1771705152, i3, -1, "androidx.compose.material3.internal.rememberAccessibilityServiceState (AccessibilityServiceStateProvider.android.kt:46)");
        }
        Object systemService = ((Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g())).getSystemService("accessibility");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        final AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        boolean z5 = (((i3 & 14) ^ 6) > 4 && composer.mo14938s(z2)) || (i3 & 6) == 4;
        if ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 || !composer.mo14938s(z3)) && (i3 & 48) != 32) {
            z4 = false;
        }
        boolean z6 = z5 | z4;
        Object objMo14909L = composer.mo14909L();
        if (z6 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Listener(z2, z3);
            composer.mo14902E(objMo14909L);
        }
        final Listener listener = (Listener) objMo14909L;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) composer.mo14900C(LocalLifecycleOwnerKt.m31547a());
        boolean zMo14935p = composer.mo14935p(listener) | composer.mo14911N(accessibilityManager);
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function1<Lifecycle.Event, Unit>() { // from class: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m13636b(Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        listener.m13818n(accessibilityManager);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m13636b((Lifecycle.Event) obj);
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        Function1 function1 = (Function1) objMo14909L2;
        boolean zMo14935p2 = composer.mo14935p(listener) | composer.mo14911N(accessibilityManager);
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168228invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168228invoke() {
                    listener.m13819s(accessibilityManager);
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        m13628a(lifecycleOwner, function1, (Function0) objMo14909L3, composer, 0, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return listener;
    }
}
