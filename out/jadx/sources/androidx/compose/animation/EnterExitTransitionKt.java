package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.graphics.TransformOriginKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a)\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001aB\u0010\u0012\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aB\u0010\u0015\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a6\u0010\u001a\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aX\u0010!\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b!\u0010\"\u001aX\u0010%\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b%\u0010&\u001aX\u0010+\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010*\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b+\u0010,\u001aX\u00100\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020-2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010/\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b0\u00101\u001aX\u00103\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u00102\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b()\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b3\u00104\u001aX\u00106\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020-2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b6\u00107\u001aD\u00109\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u00108\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b9\u0010\u0013\u001aD\u0010;\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010:\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b;\u0010\u0016\u001a\u0013\u0010<\u001a\u00020\u001c*\u00020'H\u0002¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010>\u001a\u00020\u001c*\u00020-H\u0002¢\u0006\u0004\b>\u0010?\u001aA\u0010I\u001a\u00020H*\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\b2\u000e\b\u0002\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001e0D2\u0006\u0010G\u001a\u00020FH\u0001¢\u0006\u0004\bI\u0010J\u001a!\u0010K\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010B\u001a\u00020\u0004H\u0001¢\u0006\u0004\bK\u0010L\u001a!\u0010M\u001a\u00020\b*\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010C\u001a\u00020\bH\u0001¢\u0006\u0004\bM\u0010N\u001a1\u0010P\u001a\u00020O*\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\b2\u0006\u0010G\u001a\u00020FH\u0003¢\u0006\u0004\bP\u0010Q\" \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U\"\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00010W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\"\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000b0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010Y\"\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\r0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010Y\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006a²\u0006\u000e\u0010_\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010`\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "animationSpec", "initialAlpha", "Landroidx/compose/animation/EnterTransition;", C13832nb.f102296q, "(Landroidx/compose/animation/core/FiniteAnimationSpec;F)Landroidx/compose/animation/EnterTransition;", "targetAlpha", "Landroidx/compose/animation/ExitTransition;", TtmlNode.TAG_P, "(Landroidx/compose/animation/core/FiniteAnimationSpec;F)Landroidx/compose/animation/ExitTransition;", "Landroidx/compose/ui/unit/IntOffset;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "Lkotlin/ParameterName;", "name", "fullSize", "initialOffset", "z", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/EnterTransition;", "targetOffset", "C", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/ExitTransition;", "initialScale", "Landroidx/compose/ui/graphics/TransformOrigin;", "transformOrigin", "r", "(Landroidx/compose/animation/core/FiniteAnimationSpec;FJ)Landroidx/compose/animation/EnterTransition;", "Landroidx/compose/ui/Alignment;", "expandFrom", "", "clip", "initialSize", "j", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/EnterTransition;", "shrinkTowards", "targetSize", "v", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/ExitTransition;", "Landroidx/compose/ui/Alignment$Horizontal;", "", "fullWidth", "initialWidth", "h", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/ui/Alignment$Horizontal;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/EnterTransition;", "Landroidx/compose/ui/Alignment$Vertical;", "fullHeight", "initialHeight", "l", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/ui/Alignment$Vertical;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/EnterTransition;", "targetWidth", "t", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/ui/Alignment$Horizontal;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/ExitTransition;", "targetHeight", "x", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/ui/Alignment$Vertical;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/ExitTransition;", "initialOffsetY", "A", "targetOffsetY", "D", "F", "(Landroidx/compose/ui/Alignment$Horizontal;)Landroidx/compose/ui/Alignment;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/ui/Alignment$Vertical;)Landroidx/compose/ui/Alignment;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "enter", "exit", "Lkotlin/Function0;", "isEnabled", "", "label", "Landroidx/compose/ui/Modifier;", "g", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "H", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/EnterTransition;", "K", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/ExitTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/ExitTransition;", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "e", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/animation/core/AnimationVector2D;", "a", "Landroidx/compose/animation/core/TwoWayConverter;", "TransformOriginVectorConverter", "Landroidx/compose/animation/core/SpringSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/SpringSpec;", "DefaultAlphaAndScaleSpring", "c", "DefaultOffsetAnimationSpec", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "DefaultSizeAnimationSpec", "activeEnter", "activeExit", "animation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EnterExitTransitionKt {

    /* JADX INFO: renamed from: a */
    private static final TwoWayConverter f4489a = VectorConvertersKt.m3688a(new Function1<TransformOrigin, AnimationVector2D>() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1
        /* JADX INFO: renamed from: b */
        public final AnimationVector2D m2879b(long j3) {
            return new AnimationVector2D(TransformOrigin.m18213f(j3), TransformOrigin.m18214g(j3));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m2879b(((TransformOrigin) obj).getPackedValue());
        }
    }, new Function1<AnimationVector2D, TransformOrigin>() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2
        /* JADX INFO: renamed from: b */
        public final long m2880b(AnimationVector2D animationVector2D) {
            return TransformOriginKt.m18219a(animationVector2D.getV1(), animationVector2D.getV2());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return TransformOrigin.m18209b(m2880b((AnimationVector2D) obj));
        }
    });

    /* JADX INFO: renamed from: b */
    private static final SpringSpec f4490b = AnimationSpecKt.m3256l(0.0f, 400.0f, null, 5, null);

    /* JADX INFO: renamed from: c */
    private static final SpringSpec f4491c = AnimationSpecKt.m3256l(0.0f, 400.0f, IntOffset.m23595b(VisibilityThresholdsKt.m3749e(IntOffset.INSTANCE)), 1, null);

    /* JADX INFO: renamed from: d */
    private static final SpringSpec f4492d = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);

    /* JADX INFO: renamed from: A */
    public static final EnterTransition m2840A(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return m2878z(finiteAnimationSpec, new Function1<IntSize, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInVertically$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2902b(long j3) {
                return IntOffsetKt.m23610a(0, ((Number) function1.invoke(Integer.valueOf(IntSize.m23636f(j3)))).intValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntOffset.m23595b(m2902b(((IntSize) obj).getPackedValue()));
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ EnterTransition m2841B(FiniteAnimationSpec finiteAnimationSpec, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntOffset.m23595b(VisibilityThresholdsKt.m3749e(IntOffset.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideInVertically$1
                /* JADX INFO: renamed from: b */
                public final Integer m2901b(int i4) {
                    return Integer.valueOf((-i4) / 2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m2901b(((Number) obj2).intValue());
                }
            };
        }
        return m2840A(finiteAnimationSpec, function1);
    }

    /* JADX INFO: renamed from: C */
    public static final ExitTransition m2842C(FiniteAnimationSpec finiteAnimationSpec, Function1 function1) {
        return new ExitTransitionImpl(new TransitionData(null, new Slide(function1, finiteAnimationSpec), null, null, false, null, 61, null));
    }

    /* JADX INFO: renamed from: D */
    public static final ExitTransition m2843D(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return m2842C(finiteAnimationSpec, new Function1<IntSize, IntOffset>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2906b(long j3) {
                return IntOffsetKt.m23610a(0, ((Number) function1.invoke(Integer.valueOf(IntSize.m23636f(j3)))).intValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntOffset.m23595b(m2906b(((IntSize) obj).getPackedValue()));
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ ExitTransition m2844E(FiniteAnimationSpec finiteAnimationSpec, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntOffset.m23595b(VisibilityThresholdsKt.m3749e(IntOffset.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$slideOutVertically$1
                /* JADX INFO: renamed from: b */
                public final Integer m2905b(int i4) {
                    return Integer.valueOf((-i4) / 2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m2905b(((Number) obj2).intValue());
                }
            };
        }
        return m2843D(finiteAnimationSpec, function1);
    }

    /* JADX INFO: renamed from: F */
    private static final Alignment m2845F(Alignment.Horizontal horizontal) {
        Alignment.Companion companion = Alignment.INSTANCE;
        if (Intrinsics.m151739e(horizontal, companion.m16919k())) {
            return companion.m16916h();
        }
        return Intrinsics.m151739e(horizontal, companion.m16918j()) ? companion.m16914f() : companion.m16913e();
    }

    /* JADX INFO: renamed from: G */
    private static final Alignment m2846G(Alignment.Vertical vertical) {
        Alignment.Companion companion = Alignment.INSTANCE;
        if (Intrinsics.m151739e(vertical, companion.m16920l())) {
            return companion.m16921m();
        }
        return Intrinsics.m151739e(vertical, companion.m16909a()) ? companion.m16910b() : companion.m16913e();
    }

    /* JADX INFO: renamed from: H */
    public static final EnterTransition m2847H(Transition transition, EnterTransition enterTransition, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(21614502, i3, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:910)");
        }
        boolean z2 = (((i3 & 14) ^ 6) > 4 && composer.mo14935p(transition)) || (i3 & 6) == 4;
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(enterTransition, null, 2, null);
            composer.mo14902E(objMo14909L);
        }
        MutableState mutableState = (MutableState) objMo14909L;
        if (transition.m3604i() == transition.m3612q() && transition.m3604i() == EnterExitState.Visible) {
            if (transition.m3615v()) {
                m2849J(mutableState, enterTransition);
            } else {
                m2849J(mutableState, EnterTransition.INSTANCE.m2936a());
            }
        } else if (transition.m3612q() == EnterExitState.Visible) {
            m2849J(mutableState, m2848I(mutableState).m2935c(enterTransition));
        }
        EnterTransition enterTransitionM2848I = m2848I(mutableState);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return enterTransitionM2848I;
    }

    /* JADX INFO: renamed from: I */
    private static final EnterTransition m2848I(MutableState mutableState) {
        return (EnterTransition) mutableState.getValue();
    }

    /* JADX INFO: renamed from: J */
    private static final void m2849J(MutableState mutableState, EnterTransition enterTransition) {
        mutableState.setValue(enterTransition);
    }

    /* JADX INFO: renamed from: K */
    public static final ExitTransition m2850K(Transition transition, ExitTransition exitTransition, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1363864804, i3, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:930)");
        }
        boolean z2 = (((i3 & 14) ^ 6) > 4 && composer.mo14935p(transition)) || (i3 & 6) == 4;
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(exitTransition, null, 2, null);
            composer.mo14902E(objMo14909L);
        }
        MutableState mutableState = (MutableState) objMo14909L;
        if (transition.m3604i() == transition.m3612q() && transition.m3604i() == EnterExitState.Visible) {
            if (transition.m3615v()) {
                m2852M(mutableState, exitTransition);
            } else {
                m2852M(mutableState, ExitTransition.INSTANCE.m2940a());
            }
        } else if (transition.m3612q() != EnterExitState.Visible) {
            m2852M(mutableState, m2851L(mutableState).m2939c(exitTransition));
        }
        ExitTransition exitTransitionM2851L = m2851L(mutableState);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return exitTransitionM2851L;
    }

    /* JADX INFO: renamed from: L */
    private static final ExitTransition m2851L(MutableState mutableState) {
        return (ExitTransition) mutableState.getValue();
    }

    /* JADX INFO: renamed from: M */
    private static final void m2852M(MutableState mutableState, ExitTransition exitTransition) {
        mutableState.setValue(exitTransition);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0122  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX INFO: renamed from: e */
    private static final GraphicsLayerBlockForEnterExit m2857e(final Transition transition, final EnterTransition enterTransition, final ExitTransition exitTransition, String str, Composer composer, int i3) {
        final Transition.DeferredAnimation deferredAnimation;
        final Transition.DeferredAnimation deferredAnimation2;
        boolean z2;
        boolean z3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(642253525, i3, -1, "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:958)");
        }
        boolean z4 = true;
        boolean z5 = (enterTransition.getData().getFade() == null && exitTransition.getData().getFade() == null) ? false : true;
        boolean z6 = (enterTransition.getData().getScale() == null && exitTransition.getData().getScale() == null) ? false : true;
        Transition.DeferredAnimation deferredAnimationM3660c = null;
        if (z5) {
            composer.mo14936q(-675389204);
            TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(FloatCompanionObject.f175956a);
            Object objMo14909L = composer.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = str + " alpha";
                composer.mo14902E(objMo14909L);
            }
            Transition.DeferredAnimation deferredAnimationM3660c2 = androidx.compose.animation.core.TransitionKt.m3660c(transition, twoWayConverterM3696i, (String) objMo14909L, composer, (i3 & 14) | 384, 0);
            composer.mo14933n();
            deferredAnimation = deferredAnimationM3660c2;
        } else {
            composer.mo14936q(-675252433);
            composer.mo14933n();
            deferredAnimation = null;
        }
        if (z6) {
            composer.mo14936q(-675193780);
            TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(FloatCompanionObject.f175956a);
            Object objMo14909L2 = composer.mo14909L();
            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = str + " scale";
                composer.mo14902E(objMo14909L2);
            }
            Transition.DeferredAnimation deferredAnimationM3660c3 = androidx.compose.animation.core.TransitionKt.m3660c(transition, twoWayConverterM3696i2, (String) objMo14909L2, composer, (i3 & 14) | 384, 0);
            composer.mo14933n();
            deferredAnimation2 = deferredAnimationM3660c3;
        } else {
            composer.mo14936q(-675057009);
            composer.mo14933n();
            deferredAnimation2 = null;
        }
        if (z6) {
            composer.mo14936q(-674987940);
            deferredAnimationM3660c = androidx.compose.animation.core.TransitionKt.m3660c(transition, f4489a, "TransformOriginInterruptionHandling", composer, (i3 & 14) | 384, 0);
            composer.mo14933n();
        } else {
            composer.mo14936q(-674835793);
            composer.mo14933n();
        }
        boolean zMo14911N = composer.mo14911N(deferredAnimation);
        if (((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(enterTransition)) {
            z2 = true;
        } else if ((i3 & 48) == 32) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = zMo14911N | z2;
        if (((i3 & 896) ^ 384) > 256 && composer.mo14935p(exitTransition)) {
            z3 = true;
        } else if ((i3 & 384) == 256) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zMo14911N2 = z7 | z3 | composer.mo14911N(deferredAnimation2);
        if (((i3 & 14) ^ 6) <= 4 || !composer.mo14935p(transition)) {
            if ((i3 & 6) != 4) {
                z4 = false;
            }
        }
        boolean zMo14911N3 = zMo14911N2 | z4 | composer.mo14911N(deferredAnimationM3660c);
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14911N3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
            final Transition.DeferredAnimation deferredAnimation3 = deferredAnimationM3660c;
            objMo14909L3 = new GraphicsLayerBlockForEnterExit() { // from class: androidx.compose.animation.b
                @Override // androidx.compose.animation.GraphicsLayerBlockForEnterExit
                public final Function1 init() {
                    return EnterExitTransitionKt.m2858f(deferredAnimation, deferredAnimation2, transition, enterTransition, exitTransition, deferredAnimation3);
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit = (GraphicsLayerBlockForEnterExit) objMo14909L3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return graphicsLayerBlockForEnterExit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX INFO: renamed from: f */
    public static final Function1 m2858f(Transition.DeferredAnimation deferredAnimation, Transition.DeferredAnimation deferredAnimation2, Transition transition, final EnterTransition enterTransition, final ExitTransition exitTransition, Transition.DeferredAnimation deferredAnimation3) {
        final TransformOrigin transformOriginM18209b;
        final State stateM3619a = deferredAnimation != null ? deferredAnimation.m3619a(new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FiniteAnimationSpec invoke(Transition.Segment segment) {
                FiniteAnimationSpec animationSpec;
                FiniteAnimationSpec animationSpec2;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (segment.mo2716a(enterExitState, enterExitState2)) {
                    Fade fade = enterTransition.getData().getFade();
                    return (fade == null || (animationSpec2 = fade.getAnimationSpec()) == null) ? EnterExitTransitionKt.f4490b : animationSpec2;
                }
                if (!segment.mo2716a(enterExitState2, EnterExitState.PostExit)) {
                    return EnterExitTransitionKt.f4490b;
                }
                Fade fade2 = exitTransition.getData().getFade();
                return (fade2 == null || (animationSpec = fade2.getAnimationSpec()) == null) ? EnterExitTransitionKt.f4490b : animationSpec;
            }
        }, new Function1<EnterExitState, Float>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$2

            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f4499a;

                static {
                    int[] iArr = new int[EnterExitState.values().length];
                    try {
                        iArr[EnterExitState.Visible.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnterExitState.PreEnter.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnterExitState.PostExit.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f4499a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke(EnterExitState enterExitState) {
                int i3 = WhenMappings.f4499a[enterExitState.ordinal()];
                float alpha = 1.0f;
                if (i3 != 1) {
                    if (i3 == 2) {
                        Fade fade = enterTransition.getData().getFade();
                        if (fade != null) {
                            alpha = fade.getAlpha();
                        }
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Fade fade2 = exitTransition.getData().getFade();
                        if (fade2 != null) {
                            alpha = fade2.getAlpha();
                        }
                    }
                }
                return Float.valueOf(alpha);
            }
        }) : null;
        final State stateM3619a2 = deferredAnimation2 != null ? deferredAnimation2.m3619a(new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FiniteAnimationSpec invoke(Transition.Segment segment) {
                FiniteAnimationSpec animationSpec;
                FiniteAnimationSpec animationSpec2;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (segment.mo2716a(enterExitState, enterExitState2)) {
                    Scale scale = enterTransition.getData().getScale();
                    return (scale == null || (animationSpec2 = scale.getAnimationSpec()) == null) ? EnterExitTransitionKt.f4490b : animationSpec2;
                }
                if (!segment.mo2716a(enterExitState2, EnterExitState.PostExit)) {
                    return EnterExitTransitionKt.f4490b;
                }
                Scale scale2 = exitTransition.getData().getScale();
                return (scale2 == null || (animationSpec = scale2.getAnimationSpec()) == null) ? EnterExitTransitionKt.f4490b : animationSpec;
            }
        }, new Function1<EnterExitState, Float>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2

            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f4507a;

                static {
                    int[] iArr = new int[EnterExitState.values().length];
                    try {
                        iArr[EnterExitState.Visible.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnterExitState.PreEnter.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnterExitState.PostExit.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f4507a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke(EnterExitState enterExitState) {
                int i3 = WhenMappings.f4507a[enterExitState.ordinal()];
                float scale = 1.0f;
                if (i3 != 1) {
                    if (i3 == 2) {
                        Scale scale2 = enterTransition.getData().getScale();
                        if (scale2 != null) {
                            scale = scale2.getScale();
                        }
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Scale scale3 = exitTransition.getData().getScale();
                        if (scale3 != null) {
                            scale = scale3.getScale();
                        }
                    }
                }
                return Float.valueOf(scale);
            }
        }) : null;
        if (transition.m3604i() == EnterExitState.PreEnter) {
            Scale scale = enterTransition.getData().getScale();
            if (scale == null && (scale = exitTransition.getData().getScale()) == null) {
                transformOriginM18209b = null;
            } else {
                transformOriginM18209b = TransformOrigin.m18209b(scale.getTransformOrigin());
            }
        } else {
            Scale scale2 = exitTransition.getData().getScale();
            if (scale2 == null && (scale2 = enterTransition.getData().getScale()) == null) {
                transformOriginM18209b = null;
            } else {
                transformOriginM18209b = TransformOrigin.m18209b(scale2.getTransformOrigin());
            }
        }
        final State stateM3619a3 = deferredAnimation3 != null ? deferredAnimation3.m3619a(new Function1<Transition.Segment<EnterExitState>, FiniteAnimationSpec<TransformOrigin>>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FiniteAnimationSpec invoke(Transition.Segment segment) {
                return AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
            }
        }, new Function1<EnterExitState, TransformOrigin>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2

            /* JADX INFO: renamed from: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2$WhenMappings */
            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f4512a;

                static {
                    int[] iArr = new int[EnterExitState.values().length];
                    try {
                        iArr[EnterExitState.Visible.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnterExitState.PreEnter.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnterExitState.PostExit.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f4512a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2887b(EnterExitState enterExitState) {
                TransformOrigin transformOriginM18209b2;
                int i3 = WhenMappings.f4512a[enterExitState.ordinal()];
                if (i3 != 1) {
                    transformOriginM18209b2 = null;
                    if (i3 == 2) {
                        Scale scale3 = enterTransition.getData().getScale();
                        if (scale3 != null || (scale3 = exitTransition.getData().getScale()) != null) {
                            transformOriginM18209b2 = TransformOrigin.m18209b(scale3.getTransformOrigin());
                        }
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Scale scale4 = exitTransition.getData().getScale();
                        if (scale4 != null || (scale4 = enterTransition.getData().getScale()) != null) {
                            transformOriginM18209b2 = TransformOrigin.m18209b(scale4.getTransformOrigin());
                        }
                    }
                } else {
                    transformOriginM18209b2 = transformOriginM18209b;
                }
                return transformOriginM18209b2 != null ? transformOriginM18209b2.getPackedValue() : TransformOrigin.INSTANCE.m18218a();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return TransformOrigin.m18209b(m2887b((EnterExitState) obj));
            }
        }) : null;
        return new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$block$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m2883b(GraphicsLayerScope graphicsLayerScope) {
                State state = stateM3619a;
                graphicsLayerScope.mo17924c(state != null ? ((Number) state.getValue()).floatValue() : 1.0f);
                State state2 = stateM3619a2;
                graphicsLayerScope.mo17931i(state2 != null ? ((Number) state2.getValue()).floatValue() : 1.0f);
                State state3 = stateM3619a2;
                graphicsLayerScope.mo17933k(state3 != null ? ((Number) state3.getValue()).floatValue() : 1.0f);
                State state4 = stateM3619a3;
                graphicsLayerScope.mo17926d0(state4 != null ? ((TransformOrigin) state4.getValue()).getPackedValue() : TransformOrigin.INSTANCE.m18218a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m2883b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: g */
    public static final Modifier m2859g(Transition transition, EnterTransition enterTransition, ExitTransition exitTransition, Function0 function0, String str, Composer composer, int i3, int i4) {
        Transition.DeferredAnimation deferredAnimation;
        Transition.DeferredAnimation deferredAnimation2;
        ChangeSize changeSize;
        final Function0 function1 = (i4 & 4) != 0 ? new Function0<Boolean>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$1
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        } : function0;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(28261782, i3, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:869)");
        }
        int i5 = i3 & 14;
        EnterTransition enterTransitionM2847H = m2847H(transition, enterTransition, composer, i3 & WebSocketProtocol.PAYLOAD_SHORT);
        int i6 = i3 >> 3;
        ExitTransition exitTransitionM2850K = m2850K(transition, exitTransition, composer, (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i5);
        boolean z2 = true;
        boolean z3 = (enterTransitionM2847H.getData().getSlide() == null && exitTransitionM2850K.getData().getSlide() == null) ? false : true;
        boolean z4 = (enterTransitionM2847H.getData().getChangeSize() == null && exitTransitionM2850K.getData().getChangeSize() == null) ? false : true;
        Transition.DeferredAnimation deferredAnimation3 = null;
        if (z3) {
            composer.mo14936q(-821375963);
            TwoWayConverter twoWayConverterM3694g = VectorConvertersKt.m3694g(IntOffset.INSTANCE);
            Object objMo14909L = composer.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = str + " slide";
                composer.mo14902E(objMo14909L);
            }
            Transition.DeferredAnimation deferredAnimationM3660c = androidx.compose.animation.core.TransitionKt.m3660c(transition, twoWayConverterM3694g, (String) objMo14909L, composer, i5 | 384, 0);
            composer.mo14933n();
            deferredAnimation = deferredAnimationM3660c;
        } else {
            composer.mo14936q(-821278096);
            composer.mo14933n();
            deferredAnimation = null;
        }
        if (z4) {
            composer.mo14936q(-821202177);
            TwoWayConverter twoWayConverterM3695h = VectorConvertersKt.m3695h(IntSize.INSTANCE);
            Object objMo14909L2 = composer.mo14909L();
            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = str + " shrink/expand";
                composer.mo14902E(objMo14909L2);
            }
            Transition.DeferredAnimation deferredAnimationM3660c2 = androidx.compose.animation.core.TransitionKt.m3660c(transition, twoWayConverterM3695h, (String) objMo14909L2, composer, i5 | 384, 0);
            composer.mo14933n();
            deferredAnimation2 = deferredAnimationM3660c2;
        } else {
            composer.mo14936q(-821099041);
            composer.mo14933n();
            deferredAnimation2 = null;
        }
        if (z4) {
            composer.mo14936q(-821034002);
            TwoWayConverter twoWayConverterM3694g2 = VectorConvertersKt.m3694g(IntOffset.INSTANCE);
            Object objMo14909L3 = composer.mo14909L();
            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = str + " InterruptionHandlingOffset";
                composer.mo14902E(objMo14909L3);
            }
            Transition.DeferredAnimation deferredAnimationM3660c3 = androidx.compose.animation.core.TransitionKt.m3660c(transition, twoWayConverterM3694g2, (String) objMo14909L3, composer, i5 | 384, 0);
            composer.mo14933n();
            deferredAnimation3 = deferredAnimationM3660c3;
        } else {
            composer.mo14936q(-820883777);
            composer.mo14933n();
        }
        ChangeSize changeSize2 = enterTransitionM2847H.getData().getChangeSize();
        final boolean z5 = ((changeSize2 == null || changeSize2.getClip()) && ((changeSize = exitTransitionM2850K.getData().getChangeSize()) == null || changeSize.getClip()) && z4) ? false : true;
        GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExitM2857e = m2857e(transition, enterTransitionM2847H, exitTransitionM2850K, str, composer, i5 | (i6 & 7168));
        Modifier.Companion companion = Modifier.INSTANCE;
        boolean zMo14938s = composer.mo14938s(z5);
        if ((((i3 & 7168) ^ 3072) <= 2048 || !composer.mo14935p(function1)) && (i3 & 3072) != 2048) {
            z2 = false;
        }
        boolean z6 = zMo14938s | z2;
        Object objMo14909L4 = composer.mo14909L();
        if (z6 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
            objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.animation.EnterExitTransitionKt$createModifier$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m2888b(GraphicsLayerScope graphicsLayerScope) {
                    graphicsLayerScope.mo17937s(!z5 && ((Boolean) function1.invoke()).booleanValue());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m2888b((GraphicsLayerScope) obj);
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L4);
        }
        Modifier modifierMo2732j0 = GraphicsLayerModifierKt.m17909a(companion, (Function1) objMo14909L4).mo2732j0(new EnterExitTransitionElement(transition, deferredAnimation2, deferredAnimation3, deferredAnimation, enterTransitionM2847H, exitTransitionM2850K, function1, graphicsLayerBlockForEnterExitM2857e));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return modifierMo2732j0;
    }

    /* JADX INFO: renamed from: h */
    public static final EnterTransition m2860h(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z2, final Function1 function1) {
        return m2862j(finiteAnimationSpec, m2845F(horizontal), z2, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2890b(long j3) {
                return IntSizeKt.m23642a(((Number) function1.invoke(Integer.valueOf(IntSize.m23637g(j3)))).intValue(), IntSize.m23636f(j3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntSize.m23632b(m2890b(((IntSize) obj).getPackedValue()));
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ EnterTransition m2861i(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            horizontal = Alignment.INSTANCE.m16918j();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$1
                /* JADX INFO: renamed from: b */
                public final Integer m2889b(int i4) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m2889b(((Number) obj2).intValue());
                }
            };
        }
        return m2860h(finiteAnimationSpec, horizontal, z2, function1);
    }

    /* JADX INFO: renamed from: j */
    public static final EnterTransition m2862j(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, boolean z2, Function1 function1) {
        return new EnterTransitionImpl(new TransitionData(null, null, new ChangeSize(alignment, function1, finiteAnimationSpec, z2), null, false, null, 59, null));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ EnterTransition m2863k(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            alignment = Alignment.INSTANCE.m16911c();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            function1 = new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandIn$1
                /* JADX INFO: renamed from: b */
                public final long m2891b(long j3) {
                    return IntSizeKt.m23642a(0, 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return IntSize.m23632b(m2891b(((IntSize) obj2).getPackedValue()));
                }
            };
        }
        return m2862j(finiteAnimationSpec, alignment, z2, function1);
    }

    /* JADX INFO: renamed from: l */
    public static final EnterTransition m2864l(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z2, final Function1 function1) {
        return m2862j(finiteAnimationSpec, m2846G(vertical), z2, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2893b(long j3) {
                return IntSizeKt.m23642a(IntSize.m23637g(j3), ((Number) function1.invoke(Integer.valueOf(IntSize.m23636f(j3)))).intValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntSize.m23632b(m2893b(((IntSize) obj).getPackedValue()));
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ EnterTransition m2865m(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            vertical = Alignment.INSTANCE.m16909a();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$1
                /* JADX INFO: renamed from: b */
                public final Integer m2892b(int i4) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m2892b(((Number) obj2).intValue());
                }
            };
        }
        return m2864l(finiteAnimationSpec, vertical, z2, function1);
    }

    /* JADX INFO: renamed from: n */
    public static final EnterTransition m2866n(FiniteAnimationSpec finiteAnimationSpec, float f3) {
        return new EnterTransitionImpl(new TransitionData(new Fade(f3, finiteAnimationSpec), null, null, null, false, null, 62, null));
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ EnterTransition m2867o(FiniteAnimationSpec finiteAnimationSpec, float f3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, null, 5, null);
        }
        if ((i3 & 2) != 0) {
            f3 = 0.0f;
        }
        return m2866n(finiteAnimationSpec, f3);
    }

    /* JADX INFO: renamed from: p */
    public static final ExitTransition m2868p(FiniteAnimationSpec finiteAnimationSpec, float f3) {
        return new ExitTransitionImpl(new TransitionData(new Fade(f3, finiteAnimationSpec), null, null, null, false, null, 62, null));
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ ExitTransition m2869q(FiniteAnimationSpec finiteAnimationSpec, float f3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, null, 5, null);
        }
        if ((i3 & 2) != 0) {
            f3 = 0.0f;
        }
        return m2868p(finiteAnimationSpec, f3);
    }

    /* JADX INFO: renamed from: r */
    public static final EnterTransition m2870r(FiniteAnimationSpec finiteAnimationSpec, float f3, long j3) {
        return new EnterTransitionImpl(new TransitionData(null, null, null, new Scale(f3, j3, finiteAnimationSpec, null), false, null, 55, null));
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ EnterTransition m2871s(FiniteAnimationSpec finiteAnimationSpec, float f3, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, null, 5, null);
        }
        if ((i3 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i3 & 4) != 0) {
            j3 = TransformOrigin.INSTANCE.m18218a();
        }
        return m2870r(finiteAnimationSpec, f3, j3);
    }

    /* JADX INFO: renamed from: t */
    public static final ExitTransition m2872t(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z2, final Function1 function1) {
        return m2874v(finiteAnimationSpec, m2845F(horizontal), z2, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2895b(long j3) {
                return IntSizeKt.m23642a(((Number) function1.invoke(Integer.valueOf(IntSize.m23637g(j3)))).intValue(), IntSize.m23636f(j3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntSize.m23632b(m2895b(((IntSize) obj).getPackedValue()));
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ ExitTransition m2873u(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            horizontal = Alignment.INSTANCE.m16918j();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$1
                /* JADX INFO: renamed from: b */
                public final Integer m2894b(int i4) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m2894b(((Number) obj2).intValue());
                }
            };
        }
        return m2872t(finiteAnimationSpec, horizontal, z2, function1);
    }

    /* JADX INFO: renamed from: v */
    public static final ExitTransition m2874v(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, boolean z2, Function1 function1) {
        return new ExitTransitionImpl(new TransitionData(null, null, new ChangeSize(alignment, function1, finiteAnimationSpec, z2), null, false, null, 59, null));
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ ExitTransition m2875w(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            alignment = Alignment.INSTANCE.m16911c();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            function1 = new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkOut$1
                /* JADX INFO: renamed from: b */
                public final long m2896b(long j3) {
                    return IntSizeKt.m23642a(0, 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return IntSize.m23632b(m2896b(((IntSize) obj2).getPackedValue()));
                }
            };
        }
        return m2874v(finiteAnimationSpec, alignment, z2, function1);
    }

    /* JADX INFO: renamed from: x */
    public static final ExitTransition m2876x(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z2, final Function1 function1) {
        return m2874v(finiteAnimationSpec, m2846G(vertical), z2, new Function1<IntSize, IntSize>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final long m2898b(long j3) {
                return IntSizeKt.m23642a(IntSize.m23637g(j3), ((Number) function1.invoke(Integer.valueOf(IntSize.m23636f(j3)))).intValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return IntSize.m23632b(m2898b(((IntSize) obj).getPackedValue()));
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ ExitTransition m2877y(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            vertical = Alignment.INSTANCE.m16909a();
        }
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        if ((i3 & 8) != 0) {
            function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$1
                /* JADX INFO: renamed from: b */
                public final Integer m2897b(int i4) {
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m2897b(((Number) obj2).intValue());
                }
            };
        }
        return m2876x(finiteAnimationSpec, vertical, z2, function1);
    }

    /* JADX INFO: renamed from: z */
    public static final EnterTransition m2878z(FiniteAnimationSpec finiteAnimationSpec, Function1 function1) {
        return new EnterTransitionImpl(new TransitionData(null, new Slide(function1, finiteAnimationSpec), null, null, false, null, 61, null));
    }
}
