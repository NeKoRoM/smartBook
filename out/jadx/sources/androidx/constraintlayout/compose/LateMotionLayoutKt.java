package androidx.constraintlayout.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.Ref;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009a\u0001\u0010\u0017\u001a\u00020\n2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0002\b\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001ae\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Landroidx/compose/runtime/MutableState;", "Landroidx/constraintlayout/compose/ConstraintSet;", "start", TtmlNode.END, "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlinx/coroutines/channels/Channel;", "channel", "Landroidx/compose/runtime/State;", "", "contentTracker", "Landroidx/compose/ui/node/Ref;", "Landroidx/constraintlayout/compose/CompositionSource;", "compositionSource", "", "optimizationLevel", "Lkotlin/Function0;", "finishedAnimationListener", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/animation/core/AnimationSpec;Lkotlinx/coroutines/channels/Channel;Landroidx/compose/runtime/State;Landroidx/compose/ui/node/Ref;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "startProvider", "endProvider", "motionProgress", "Landroidx/constraintlayout/compose/MotionMeasurer;", "measurer", "Landroidx/compose/ui/layout/MeasurePolicy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Landroidx/compose/ui/node/Ref;Landroidx/compose/runtime/State;Landroidx/constraintlayout/compose/MotionMeasurer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "constraintlayout-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LateMotionLayoutKt {
    /* JADX INFO: renamed from: a */
    public static final void m24100a(final MutableState mutableState, final MutableState mutableState2, final AnimationSpec animationSpec, final Channel channel, final androidx.compose.runtime.State state, final Ref ref, final int i3, final Function0 function0, final Modifier modifier, final Function2 function2, Composer composer, final int i4) {
        int i5;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(688627412);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(mutableState) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(mutableState2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(animationSpec) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(channel) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerMo14944y.mo14935p(state) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i5 |= (i4 & 262144) == 0 ? composerMo14944y.mo14935p(ref) : composerMo14944y.mo14911N(ref) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= composerMo14944y.mo14940u(i3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 67108864 : 33554432;
        }
        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i5 & 306783379) == 306783378 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(688627412, i5, -1, "androidx.constraintlayout.compose.LateMotionLayout (LateMotionLayout.kt:55)");
            }
            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new MotionMeasurer(density);
                composerMo14944y.mo14902E(objMo14909L);
            }
            final MotionMeasurer motionMeasurer = (MotionMeasurer) objMo14909L;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = AnimatableKt.m3200b(0.0f, 0.0f, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Animatable animatable = (Animatable) objMo14909L2;
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = animatable.m3188g();
                composerMo14944y.mo14902E(objMo14909L3);
            }
            androidx.compose.runtime.State state2 = (androidx.compose.runtime.State) objMo14909L3;
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = SnapshotIntStateKt.m15798a(1);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            MutableIntState mutableIntState = (MutableIntState) objMo14909L4;
            Object objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new Function0<ConstraintSet>() { // from class: androidx.constraintlayout.compose.LateMotionLayoutKt$LateMotionLayout$measurePolicy$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ConstraintSet invoke() {
                        Object value = mutableState.getValue();
                        Intrinsics.m151741g(value);
                        return (ConstraintSet) value;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L5);
            }
            Function0 function1 = (Function0) objMo14909L5;
            Object objMo14909L6 = composerMo14944y.mo14909L();
            if (objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = new Function0<ConstraintSet>() { // from class: androidx.constraintlayout.compose.LateMotionLayoutKt$LateMotionLayout$measurePolicy$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ConstraintSet invoke() {
                        Object value = mutableState2.getValue();
                        Intrinsics.m151741g(value);
                        return (ConstraintSet) value;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            int i6 = i5;
            MeasurePolicy measurePolicyM24101b = m24101b(function1, (Function0) objMo14909L6, state, ref, state2, motionMeasurer, i3);
            boolean zMo14911N = composerMo14944y.mo14911N(motionMeasurer);
            Object objMo14909L7 = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L7 == companion.m14946a()) {
                objMo14909L7 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.constraintlayout.compose.LateMotionLayoutKt$LateMotionLayout$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24102b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.m24265a(semanticsPropertyReceiver, motionMeasurer);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m24102b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            LayoutKt.m19672a(SemanticsModifierKt.m21748d(modifier, false, (Function1) objMo14909L7, 1, null), function2, measurePolicyM24101b, composerMo14944y, (i6 >> 24) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0);
            boolean zMo14911N2 = composerMo14944y.mo14911N(channel) | ((i6 & 14) == 4) | ((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i6 & 458752) == 131072 || ((i6 & 262144) != 0 && composerMo14944y.mo14911N(ref))) | composerMo14944y.mo14911N(animatable) | composerMo14944y.mo14911N(animationSpec) | ((i6 & 29360128) == 8388608);
            Object objMo14909L8 = composerMo14944y.mo14909L();
            if (zMo14911N2 || objMo14909L8 == companion.m14946a()) {
                composer2 = composerMo14944y;
                LateMotionLayoutKt$LateMotionLayout$2$1 lateMotionLayoutKt$LateMotionLayout$2$1 = new LateMotionLayoutKt$LateMotionLayout$2$1(channel, mutableIntState, mutableState, mutableState2, ref, animatable, animationSpec, function0, null);
                composer2.mo14902E(lateMotionLayoutKt$LateMotionLayout$2$1);
                objMo14909L8 = lateMotionLayoutKt$LateMotionLayout$2$1;
            } else {
                composer2 = composerMo14944y;
            }
            EffectsKt.m15220e(channel, (Function2) objMo14909L8, composer2, (i6 >> 9) & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.LateMotionLayoutKt$LateMotionLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24103b(Composer composer3, int i7) {
                    LateMotionLayoutKt.m24100a(mutableState, mutableState2, animationSpec, channel, state, ref, i3, function0, modifier, function2, composer3, RecomposeScopeImplKt.m15433a(i4 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24103b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    private static final MeasurePolicy m24101b(final Function0 function0, final Function0 function1, final androidx.compose.runtime.State state, final Ref ref, final androidx.compose.runtime.State state2, final MotionMeasurer motionMeasurer, final int i3) {
        return new MeasurePolicy() { // from class: androidx.constraintlayout.compose.LateMotionLayoutKt$lateMotionLayoutMeasurePolicy$1
            @Override // androidx.compose.p005ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: a */
            public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
                state.getValue();
                MotionMeasurer motionMeasurer2 = motionMeasurer;
                LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                ConstraintSet constraintSet = (ConstraintSet) function0.invoke();
                ConstraintSet constraintSet2 = (ConstraintSet) function1.invoke();
                TransitionImpl transitionImplM24281a = TransitionImpl.INSTANCE.m24281a();
                int i4 = i3;
                float fFloatValue = ((Number) state2.getValue()).floatValue();
                CompositionSource compositionSource = (CompositionSource) ref.getValue();
                if (compositionSource == null) {
                    compositionSource = CompositionSource.Unknown;
                }
                long jM24236K = motionMeasurer2.m24236K(j3, layoutDirection, constraintSet, constraintSet2, transitionImplM24281a, list, i4, fFloatValue, compositionSource, null);
                ref.m20724b(CompositionSource.Unknown);
                int iM23637g = IntSize.m23637g(jM24236K);
                int iM23636f = IntSize.m23636f(jM24236K);
                final MotionMeasurer motionMeasurer3 = motionMeasurer;
                return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.constraintlayout.compose.LateMotionLayoutKt$lateMotionLayoutMeasurePolicy$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24106b(Placeable.PlacementScope placementScope) {
                        motionMeasurer3.m24130w(placementScope, list);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m24106b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // androidx.compose.p005ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: b */
            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i4) {
                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i4);
            }

            @Override // androidx.compose.p005ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: c */
            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i4) {
                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i4);
            }

            @Override // androidx.compose.p005ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: d */
            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i4) {
                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i4);
            }

            @Override // androidx.compose.p005ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: g */
            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i4) {
                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i4);
            }
        };
    }
}
