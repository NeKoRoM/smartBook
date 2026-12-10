package androidx.compose.material3;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.TransformOriginKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Stable
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJC\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0002\b\r2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u00020\u00148\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001e\u001a\u00020\u00148\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0018\u0010\"\u001a\u00020\u0004*\u00020\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material3/SegmentedButtonDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/SegmentedButtonColors;", "e", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SegmentedButtonColors;", "", "a", "(Landroidx/compose/runtime/Composer;I)V", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "activeContent", "inactiveContent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/unit/Dp;", "width", "Landroidx/compose/foundation/BorderStroke;", "c", "(JF)Landroidx/compose/foundation/BorderStroke;", "F", "f", "()F", "BorderWidth", "h", "IconSize", "Landroidx/compose/material3/ColorScheme;", "g", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SegmentedButtonColors;", "defaultSegmentedButtonColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SegmentedButtonDefaults {

    /* JADX INFO: renamed from: a */
    public static final SegmentedButtonDefaults f20049a = new SegmentedButtonDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float BorderWidth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float IconSize;

    static {
        OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens = OutlinedSegmentedButtonTokens.f23799a;
        BorderWidth = outlinedSegmentedButtonTokens.m14426h();
        IconSize = outlinedSegmentedButtonTokens.m14423e();
    }

    private SegmentedButtonDefaults() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ BorderStroke m12622d(SegmentedButtonDefaults segmentedButtonDefaults, long j3, float f3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f3 = BorderWidth;
        }
        return segmentedButtonDefaults.m12625c(j3, f3);
    }

    /* JADX INFO: renamed from: a */
    public final void m12623a(Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1273041460);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(this) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1273041460, i4, -1, "androidx.compose.material3.SegmentedButtonDefaults.ActiveIcon (SegmentedButton.kt:545)");
            }
            IconKt.m11891d(CheckKt.m10507a(Icons.Filled.f15450a), null, SizeKt.m5474t(Modifier.INSTANCE, IconSize), 0L, composerMo14944y, 48, 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$ActiveIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12630b(Composer composer2, int i5) {
                    this.f20052g.m12623a(composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12630b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m12624b(final boolean z2, Function2 function2, Function2 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Function2 function4;
        int i6;
        Function2 function5;
        int i7;
        final Function2 function2M11336a;
        Function2 function6;
        Composer composer2;
        final Function2 function7;
        final Function2 function8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(683517296);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i8 = i4 & 2;
        if (i8 == 0) {
            if ((i3 & 48) == 0) {
                function4 = function2;
                i5 |= composerMo14944y.mo14911N(function4) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                    if (i8 != 0) {
                        function2M11336a = ComposableSingletons$SegmentedButtonKt.f17068a.m11336a();
                    } else {
                        function2M11336a = function4;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(683517296, i5, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)");
                    }
                    if (function6 == null) {
                        composerMo14944y.mo14936q(1631306250);
                        composer2 = composerMo14944y;
                        function7 = function6;
                        AnimatedVisibilityKt.m2757j(z2, null, EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2870r(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, TransformOriginKt.m18219a(0.0f, 1.0f))), ExitTransition.INSTANCE.m2940a(), null, ComposableLambdaKt.m16516e(-750750819, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12631b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i9) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-750750819, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:579)");
                                }
                                function2M11336a.invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12631b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, (i5 & 14) | 196608, 18);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        function7 = function6;
                        composer2.mo14936q(1631842116);
                        CrossfadeKt.m2824b(Boolean.valueOf(z2), null, null, null, ComposableLambdaKt.m16516e(-1364873619, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12632b(boolean z3, Composer composer3, int i9) {
                                Function2 function9;
                                if ((i9 & 6) == 0) {
                                    i9 |= composer3.mo14938s(z3) ? 4 : 2;
                                }
                                if ((i9 & 19) == 18 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1364873619, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:582)");
                                }
                                if (z3) {
                                    composer3.mo14936q(94251810);
                                    function9 = function2M11336a;
                                } else {
                                    composer3.mo14936q(94252484);
                                    function9 = function7;
                                }
                                function9.invoke(composer3, 0);
                                composer3.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12632b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, (i5 & 14) | 24576, 14);
                        composer2.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function7;
                } else {
                    composerMo14944y.mo14930k();
                    composer2 = composerMo14944y;
                    function2M11336a = function4;
                    function8 = function5;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function9 = function2M11336a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12633b(Composer composer3, int i9) {
                            this.f20057g.m12624b(z2, function9, function8, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12633b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            function5 = function3;
            if ((i5 & 147) == 146) {
                if (i8 != 0) {
                    function2M11336a = ComposableSingletons$SegmentedButtonKt.f17068a.m11336a();
                } else {
                    function2M11336a = function4;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(683517296, i5, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)");
                }
                if (function6 == null) {
                    composerMo14944y.mo14936q(1631306250);
                    composer2 = composerMo14944y;
                    function7 = function6;
                    AnimatedVisibilityKt.m2757j(z2, null, EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2870r(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, TransformOriginKt.m18219a(0.0f, 1.0f))), ExitTransition.INSTANCE.m2940a(), null, ComposableLambdaKt.m16516e(-750750819, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12631b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i9) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-750750819, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:579)");
                            }
                            function2M11336a.invoke(composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12631b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 196608, 18);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    function7 = function6;
                    composer2.mo14936q(1631842116);
                    CrossfadeKt.m2824b(Boolean.valueOf(z2), null, null, null, ComposableLambdaKt.m16516e(-1364873619, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12632b(boolean z3, Composer composer3, int i9) {
                            Function2 function10;
                            if ((i9 & 6) == 0) {
                                i9 |= composer3.mo14938s(z3) ? 4 : 2;
                            }
                            if ((i9 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1364873619, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:582)");
                            }
                            if (z3) {
                                composer3.mo14936q(94251810);
                                function10 = function2M11336a;
                            } else {
                                composer3.mo14936q(94252484);
                                function10 = function7;
                            }
                            function10.invoke(composer3, 0);
                            composer3.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12632b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 24576, 14);
                    composer2.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function7;
            } else {
                if (i8 != 0) {
                    function2M11336a = ComposableSingletons$SegmentedButtonKt.f17068a.m11336a();
                } else {
                    function2M11336a = function4;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(683517296, i5, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)");
                }
                if (function6 == null) {
                    composerMo14944y.mo14936q(1631306250);
                    composer2 = composerMo14944y;
                    function7 = function6;
                    AnimatedVisibilityKt.m2757j(z2, null, EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2870r(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, TransformOriginKt.m18219a(0.0f, 1.0f))), ExitTransition.INSTANCE.m2940a(), null, ComposableLambdaKt.m16516e(-750750819, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12631b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i9) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-750750819, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:579)");
                            }
                            function2M11336a.invoke(composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12631b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 196608, 18);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    function7 = function6;
                    composer2.mo14936q(1631842116);
                    CrossfadeKt.m2824b(Boolean.valueOf(z2), null, null, null, ComposableLambdaKt.m16516e(-1364873619, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12632b(boolean z3, Composer composer3, int i9) {
                            Function2 function10;
                            if ((i9 & 6) == 0) {
                                i9 |= composer3.mo14938s(z3) ? 4 : 2;
                            }
                            if ((i9 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1364873619, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:582)");
                            }
                            if (z3) {
                                composer3.mo14936q(94251810);
                                function10 = function2M11336a;
                            } else {
                                composer3.mo14936q(94252484);
                                function10 = function7;
                            }
                            function10.invoke(composer3, 0);
                            composer3.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12632b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 24576, 14);
                    composer2.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function7;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function10 = function2M11336a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12633b(Composer composer3, int i9) {
                        this.f20057g.m12624b(z2, function10, function8, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12633b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        function4 = function2;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                function5 = function3;
                if (composerMo14944y.mo14911N(function5)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i5 & 147) == 146) {
                if (i8 != 0) {
                    function2M11336a = ComposableSingletons$SegmentedButtonKt.f17068a.m11336a();
                } else {
                    function2M11336a = function4;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(683517296, i5, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)");
                }
                if (function6 == null) {
                    composerMo14944y.mo14936q(1631306250);
                    composer2 = composerMo14944y;
                    function7 = function6;
                    AnimatedVisibilityKt.m2757j(z2, null, EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2870r(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, TransformOriginKt.m18219a(0.0f, 1.0f))), ExitTransition.INSTANCE.m2940a(), null, ComposableLambdaKt.m16516e(-750750819, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12631b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i9) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-750750819, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:579)");
                            }
                            function2M11336a.invoke(composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12631b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 196608, 18);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    function7 = function6;
                    composer2.mo14936q(1631842116);
                    CrossfadeKt.m2824b(Boolean.valueOf(z2), null, null, null, ComposableLambdaKt.m16516e(-1364873619, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12632b(boolean z3, Composer composer3, int i9) {
                            Function2 function11;
                            if ((i9 & 6) == 0) {
                                i9 |= composer3.mo14938s(z3) ? 4 : 2;
                            }
                            if ((i9 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1364873619, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:582)");
                            }
                            if (z3) {
                                composer3.mo14936q(94251810);
                                function11 = function2M11336a;
                            } else {
                                composer3.mo14936q(94252484);
                                function11 = function7;
                            }
                            function11.invoke(composer3, 0);
                            composer3.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12632b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 24576, 14);
                    composer2.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function7;
            } else {
                if (i8 != 0) {
                    function2M11336a = ComposableSingletons$SegmentedButtonKt.f17068a.m11336a();
                } else {
                    function2M11336a = function4;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(683517296, i5, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)");
                }
                if (function6 == null) {
                    composerMo14944y.mo14936q(1631306250);
                    composer2 = composerMo14944y;
                    function7 = function6;
                    AnimatedVisibilityKt.m2757j(z2, null, EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2870r(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, TransformOriginKt.m18219a(0.0f, 1.0f))), ExitTransition.INSTANCE.m2940a(), null, ComposableLambdaKt.m16516e(-750750819, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12631b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i9) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-750750819, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:579)");
                            }
                            function2M11336a.invoke(composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12631b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 196608, 18);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    function7 = function6;
                    composer2.mo14936q(1631842116);
                    CrossfadeKt.m2824b(Boolean.valueOf(z2), null, null, null, ComposableLambdaKt.m16516e(-1364873619, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12632b(boolean z3, Composer composer3, int i9) {
                            Function2 function11;
                            if ((i9 & 6) == 0) {
                                i9 |= composer3.mo14938s(z3) ? 4 : 2;
                            }
                            if ((i9 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1364873619, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:582)");
                            }
                            if (z3) {
                                composer3.mo14936q(94251810);
                                function11 = function2M11336a;
                            } else {
                                composer3.mo14936q(94252484);
                                function11 = function7;
                            }
                            function11.invoke(composer3, 0);
                            composer3.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12632b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, (i5 & 14) | 24576, 14);
                    composer2.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function7;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function11 = function2M11336a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12633b(Composer composer3, int i9) {
                        this.f20057g.m12624b(z2, function11, function8, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12633b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        function5 = function3;
        if ((i5 & 147) == 146) {
            if (i8 != 0) {
                function2M11336a = ComposableSingletons$SegmentedButtonKt.f17068a.m11336a();
            } else {
                function2M11336a = function4;
            }
            if (i6 != 0) {
                function6 = null;
            } else {
                function6 = function5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(683517296, i5, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)");
            }
            if (function6 == null) {
                composerMo14944y.mo14936q(1631306250);
                composer2 = composerMo14944y;
                function7 = function6;
                AnimatedVisibilityKt.m2757j(z2, null, EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2870r(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, TransformOriginKt.m18219a(0.0f, 1.0f))), ExitTransition.INSTANCE.m2940a(), null, ComposableLambdaKt.m16516e(-750750819, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12631b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i9) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-750750819, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:579)");
                        }
                        function2M11336a.invoke(composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12631b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54), composer2, (i5 & 14) | 196608, 18);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                function7 = function6;
                composer2.mo14936q(1631842116);
                CrossfadeKt.m2824b(Boolean.valueOf(z2), null, null, null, ComposableLambdaKt.m16516e(-1364873619, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12632b(boolean z3, Composer composer3, int i9) {
                        Function2 function12;
                        if ((i9 & 6) == 0) {
                            i9 |= composer3.mo14938s(z3) ? 4 : 2;
                        }
                        if ((i9 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1364873619, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:582)");
                        }
                        if (z3) {
                            composer3.mo14936q(94251810);
                            function12 = function2M11336a;
                        } else {
                            composer3.mo14936q(94252484);
                            function12 = function7;
                        }
                        function12.invoke(composer3, 0);
                        composer3.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12632b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54), composer2, (i5 & 14) | 24576, 14);
                composer2.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function8 = function7;
        } else {
            if (i8 != 0) {
                function2M11336a = ComposableSingletons$SegmentedButtonKt.f17068a.m11336a();
            } else {
                function2M11336a = function4;
            }
            if (i6 != 0) {
                function6 = null;
            } else {
                function6 = function5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(683517296, i5, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)");
            }
            if (function6 == null) {
                composerMo14944y.mo14936q(1631306250);
                composer2 = composerMo14944y;
                function7 = function6;
                AnimatedVisibilityKt.m2757j(z2, null, EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2870r(AnimationSpecKt.m3258n(350, 0, null, 6, null), 0.0f, TransformOriginKt.m18219a(0.0f, 1.0f))), ExitTransition.INSTANCE.m2940a(), null, ComposableLambdaKt.m16516e(-750750819, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12631b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i9) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-750750819, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:579)");
                        }
                        function2M11336a.invoke(composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12631b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54), composer2, (i5 & 14) | 196608, 18);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                function7 = function6;
                composer2.mo14936q(1631842116);
                CrossfadeKt.m2824b(Boolean.valueOf(z2), null, null, null, ComposableLambdaKt.m16516e(-1364873619, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12632b(boolean z3, Composer composer3, int i9) {
                        Function2 function12;
                        if ((i9 & 6) == 0) {
                            i9 |= composer3.mo14938s(z3) ? 4 : 2;
                        }
                        if ((i9 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1364873619, i9, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:582)");
                        }
                        if (z3) {
                            composer3.mo14936q(94251810);
                            function12 = function2M11336a;
                        } else {
                            composer3.mo14936q(94252484);
                            function12 = function7;
                        }
                        function12.invoke(composer3, 0);
                        composer3.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12632b(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54), composer2, (i5 & 14) | 24576, 14);
                composer2.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function8 = function7;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Function2 function12 = function2M11336a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12633b(Composer composer3, int i9) {
                    this.f20057g.m12624b(z2, function12, function8, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12633b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final BorderStroke m12625c(long color, float width) {
        return BorderStrokeKt.m3936a(width, color);
    }

    /* JADX INFO: renamed from: e */
    public final SegmentedButtonColors m12626e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(679457321, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:431)");
        }
        SegmentedButtonColors segmentedButtonColorsM12628g = m12628g(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return segmentedButtonColorsM12628g;
    }

    /* JADX INFO: renamed from: f */
    public final float m12627f() {
        return BorderWidth;
    }

    /* JADX INFO: renamed from: g */
    public final SegmentedButtonColors m12628g(ColorScheme colorScheme) {
        SegmentedButtonColors defaultSegmentedButtonColorsCached = colorScheme.getDefaultSegmentedButtonColorsCached();
        if (defaultSegmentedButtonColorsCached != null) {
            return defaultSegmentedButtonColorsCached;
        }
        OutlinedSegmentedButtonTokens outlinedSegmentedButtonTokens = OutlinedSegmentedButtonTokens.f23799a;
        SegmentedButtonColors segmentedButtonColors = new SegmentedButtonColors(ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14427i()), ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14428j()), ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14425g()), colorScheme.getSurface(), ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14429k()), ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14425g()), ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14427i()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14420b()), outlinedSegmentedButtonTokens.m14421c(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14425g()), outlinedSegmentedButtonTokens.m14422d(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface(), ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14420b()), ColorSchemeKt.m11249e(colorScheme, outlinedSegmentedButtonTokens.m14425g()), null);
        colorScheme.m11197f1(segmentedButtonColors);
        return segmentedButtonColors;
    }

    /* JADX INFO: renamed from: h */
    public final float m12629h() {
        return IconSize;
    }
}
