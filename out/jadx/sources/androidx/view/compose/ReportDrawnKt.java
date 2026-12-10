package androidx.view.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.view.FullyDrawnReporter;
import androidx.view.FullyDrawnReporterOwner;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a0\u0010\f\u001a\u00020\u00032\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m150671d2 = {"Lkotlin/Function0;", "", "predicate", "", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "a", "(Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "activity-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ReportDrawnKt {
    /* JADX INFO: renamed from: a */
    public static final void m390a(Composer composer, final int i3) {
        Composer composerMo14944y = composer.mo14944y(-1357012904);
        if (i3 == 0 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            m392c(new Function0<Boolean>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawn$1
                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.TRUE;
                }
            }, composerMo14944y, 6);
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A == null) {
            return;
        }
        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawn$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m393b(Composer composer2, int i4) {
                ReportDrawnKt.m390a(composer2, i3 | 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m393b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static final void m391b(final Function1 function1, Composer composer, final int i3) {
        FullyDrawnReporter fullyDrawnReporter;
        Composer composerMo14944y = composer.mo14944y(945311272);
        FullyDrawnReporterOwner fullyDrawnReporterOwnerM368a = LocalFullyDrawnReporterOwner.f1512a.m368a(composerMo14944y, 6);
        if (fullyDrawnReporterOwnerM368a == null || (fullyDrawnReporter = fullyDrawnReporterOwnerM368a.getFullyDrawnReporter()) == null) {
            ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A == null) {
                return;
            }
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$fullyDrawnReporter$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m395b(Composer composer2, int i4) {
                    ReportDrawnKt.m391b(function1, composer2, i3 | 1);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m395b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
            return;
        }
        EffectsKt.m15219d(function1, fullyDrawnReporter, new ReportDrawnKt$ReportDrawnAfter$1(fullyDrawnReporter, function1, null), composerMo14944y, 584);
        ScopeUpdateScope scopeUpdateScopeMo14898A2 = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A2 == null) {
            return;
        }
        scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m394b(Composer composer2, int i4) {
                ReportDrawnKt.m391b(function1, composer2, i3 | 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m394b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final void m392c(final Function0 function0, Composer composer, final int i3) {
        int i4;
        final FullyDrawnReporter fullyDrawnReporter;
        Composer composerMo14944y = composer.mo14944y(-2047119994);
        if ((i3 & 14) == 0) {
            i4 = (composerMo14944y.mo14935p(function0) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 11) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            FullyDrawnReporterOwner fullyDrawnReporterOwnerM368a = LocalFullyDrawnReporterOwner.f1512a.m368a(composerMo14944y, 6);
            if (fullyDrawnReporterOwnerM368a == null || (fullyDrawnReporter = fullyDrawnReporterOwnerM368a.getFullyDrawnReporter()) == null) {
                ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A == null) {
                    return;
                }
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m398b(Composer composer2, int i5) {
                        ReportDrawnKt.m392c(function0, composer2, i3 | 1);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m398b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            EffectsKt.m15216a(fullyDrawnReporter, function0, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    if (fullyDrawnReporter.m285e()) {
                        return new DisposableEffectResult() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                    final ReportDrawnComposition reportDrawnComposition = new ReportDrawnComposition(fullyDrawnReporter, function0);
                    return new DisposableEffectResult() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$invoke$$inlined$onDispose$2
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            reportDrawnComposition.m387g();
                        }
                    };
                }
            }, composerMo14944y, ((i4 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 8);
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A2 = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A2 == null) {
            return;
        }
        scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m397b(Composer composer2, int i5) {
                ReportDrawnKt.m392c(function0, composer2, i3 | 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m397b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        });
    }
}
