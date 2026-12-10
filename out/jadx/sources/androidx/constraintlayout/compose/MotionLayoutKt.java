package androidx.constraintlayout.compose;

import android.os.Build;
import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.draw.ScaleKt;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.Ref;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a¤\u0001\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0084\u0001\u0010 \u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a¥\u0001\u0010-\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u001e\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u001aH\u0001¢\u0006\u0004\b-\u0010.\u001ac\u00108\u001a\u0002072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0/2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u00100\u001a\u00020\"2\u0006\u00101\u001a\u00020\"2\u0006\u0010&\u001a\u0002022\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b8\u00109\u001a!\u0010:\u001a\u00020\n2\u0006\u00104\u001a\u0002032\b\u0010(\u001a\u0004\u0018\u00010'H\u0001¢\u0006\u0004\b:\u0010;\u001a\u0017\u0010<\u001a\u0002032\u0006\u0010\u001e\u001a\u00020\u0005H\u0001¢\u0006\u0004\b<\u0010=\u001a;\u0010?\u001a\u00020\u0007*\u00020\u00072\u0006\u00106\u001a\u0002052\u0006\u0010>\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)H\u0001¢\u0006\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\"8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020)8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionScene;", "motionScene", "", "constraintSetName", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "finishedAnimationListener", "Landroidx/constraintlayout/compose/DebugFlags;", "debugFlags", "", "optimizationLevel", "Landroidx/compose/runtime/MutableState;", "contentTracker", "Landroidx/compose/ui/node/Ref;", "Landroidx/constraintlayout/compose/CompositionSource;", "compositionSource", "Landroidx/constraintlayout/compose/InvalidationStrategy;", "invalidationStrategy", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/MotionLayoutScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Landroidx/constraintlayout/compose/MotionScene;Ljava/lang/String;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/MutableState;Landroidx/compose/ui/node/Ref;Landroidx/constraintlayout/compose/InvalidationStrategy;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", NotificationCompat.CATEGORY_PROGRESS, "transitionName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/constraintlayout/compose/MotionScene;FLjava/lang/String;IILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/node/Ref;Landroidx/constraintlayout/compose/InvalidationStrategy;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/constraintlayout/compose/ConstraintSet;", "start", TtmlNode.END, "Landroidx/constraintlayout/compose/Transition;", "transition", "Landroidx/constraintlayout/compose/LayoutInformationReceiver;", "informationReceiver", "", "showBounds", "showPaths", "showKeyPositions", "a", "(Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/Transition;FLandroidx/constraintlayout/compose/LayoutInformationReceiver;IZZZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/node/Ref;Landroidx/constraintlayout/compose/InvalidationStrategy;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/State;", "constraintSetStart", "constraintSetEnd", "Landroidx/constraintlayout/compose/TransitionImpl;", "Landroidx/compose/runtime/MutableFloatState;", "motionProgress", "Landroidx/constraintlayout/compose/MotionMeasurer;", "measurer", "Landroidx/compose/ui/layout/MeasurePolicy;", "s", "(Landroidx/compose/runtime/State;Landroidx/compose/ui/node/Ref;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/TransitionImpl;Landroidx/compose/runtime/MutableFloatState;Landroidx/constraintlayout/compose/MotionMeasurer;ILandroidx/constraintlayout/compose/InvalidationStrategy;)Landroidx/compose/ui/layout/MeasurePolicy;", "j", "(Landroidx/compose/runtime/MutableFloatState;Landroidx/constraintlayout/compose/LayoutInformationReceiver;Landroidx/compose/runtime/Composer;I)V", CampaignEx.JSON_KEY_AD_Q, "(FLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/MutableFloatState;", "scaleFactor", "r", "(Landroidx/compose/ui/Modifier;Landroidx/constraintlayout/compose/MotionMeasurer;FZZZ)Landroidx/compose/ui/Modifier;", "animateToEnd", "constraintlayout-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MotionLayoutKt {
    /* JADX INFO: renamed from: a */
    public static final void m24184a(final ConstraintSet constraintSet, final ConstraintSet constraintSet2, final Transition transition, final float f3, final LayoutInformationReceiver layoutInformationReceiver, final int i3, final boolean z2, final boolean z3, final boolean z4, final Modifier modifier, final MutableState mutableState, final Ref ref, final InvalidationStrategy invalidationStrategy, final Function3 function3, Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        Composer composer2;
        boolean z5;
        boolean z6;
        boolean z7;
        Composer composerMo14944y = composer.mo14944y(-657259923);
        if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(constraintSet) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(constraintSet2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14935p(transition) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerMo14944y.mo14939t(f3) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= (32768 & i4) == 0 ? composerMo14944y.mo14935p(layoutInformationReceiver) : composerMo14944y.mo14911N(layoutInformationReceiver) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= composerMo14944y.mo14938s(z2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= composerMo14944y.mo14938s(z3) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= composerMo14944y.mo14938s(z4) ? 67108864 : 33554432;
        }
        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
            i6 |= composerMo14944y.mo14935p(modifier) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (composerMo14944y.mo14935p(mutableState) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= (i5 & 64) == 0 ? composerMo14944y.mo14935p(ref) : composerMo14944y.mo14911N(ref) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= composerMo14944y.mo14911N(invalidationStrategy) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= composerMo14944y.mo14911N(function3) ? C13781a.f101803n : 1024;
        }
        int i8 = i7;
        if ((i6 & 306783379) == 306783378 && (i8 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-657259923, i6, i8, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:575)");
            }
            int i9 = i6 >> 9;
            MutableFloatState mutableFloatStateM24200q = m24200q(f3, composerMo14944y, i9 & 14);
            TransitionImpl transitionImplM24281a = transition instanceof TransitionImpl ? (TransitionImpl) transition : null;
            if (transitionImplM24281a == null) {
                transitionImplM24281a = TransitionImpl.INSTANCE.m24281a();
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotLongStateKt.m15800a(0L);
                composerMo14944y.mo14902E(objMo14909L);
            }
            MutableLongState mutableLongState = (MutableLongState) objMo14909L;
            mutableLongState.mo15284e();
            if (layoutInformationReceiver != null) {
                layoutInformationReceiver.mo24071s(mutableLongState);
            }
            m24193j(mutableFloatStateM24200q, layoutInformationReceiver, composerMo14944y, i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            LayoutDirection layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new MotionMeasurer(density);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final MotionMeasurer motionMeasurer = (MotionMeasurer) objMo14909L2;
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new MotionLayoutScope(motionMeasurer, mutableFloatStateM24200q);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            final MotionLayoutScope motionLayoutScope = (MotionLayoutScope) objMo14909L3;
            boolean z8 = ((i6 & 14) == 4) | ((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i6 & 896) == 256);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (z8 || objMo14909L4 == companion.m14946a()) {
                motionMeasurer.m24235H(constraintSet, constraintSet2, layoutDirection, transitionImplM24281a, mutableFloatStateM24200q.mo15227c());
                objMo14909L4 = Boolean.TRUE;
                composerMo14944y.mo14902E(objMo14909L4);
            }
            ((Boolean) objMo14909L4).booleanValue();
            composerMo14944y.mo14936q(-487866413);
            if (invalidationStrategy.getOnObservedStateChange() != null) {
                Snapshot.Companion companion2 = Snapshot.INSTANCE;
                boolean z9 = ((i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32 || ((i8 & 64) != 0 && composerMo14944y.mo14911N(ref))) | ((i8 & 14) == 4);
                Object objMo14909L5 = composerMo14944y.mo14909L();
                if (z9 || objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<Object, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$8$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24212b(Object obj) {
                            mutableState.setValue(Unit.f175455a);
                            if (ref.getValue() == CompositionSource.Unknown) {
                                ref.m20724b(CompositionSource.Content);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m24212b(obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Snapshot.Companion.m16664i(companion2, (Function1) objMo14909L5, null, invalidationStrategy.getOnObservedStateChange(), 2, null);
            }
            composerMo14944y.mo14933n();
            TransitionImpl transitionImpl = transitionImplM24281a;
            composer2 = composerMo14944y;
            MeasurePolicy measurePolicyM24202s = m24202s(mutableState, ref, constraintSet, constraintSet2, transitionImpl, mutableFloatStateM24200q, motionMeasurer, i3, invalidationStrategy);
            motionMeasurer.m24116c(layoutInformationReceiver);
            MotionLayoutDebugFlags forcedDrawDebug = layoutInformationReceiver != null ? layoutInformationReceiver.getForcedDrawDebug() : null;
            float forcedScaleFactor = motionMeasurer.getForcedScaleFactor();
            if (forcedDrawDebug == null || forcedDrawDebug == MotionLayoutDebugFlags.UNKNOWN) {
                z5 = z2;
                z6 = z3;
                z7 = z4;
            } else {
                z5 = forcedDrawDebug == MotionLayoutDebugFlags.SHOW_ALL;
                z6 = z5;
                z7 = z6;
            }
            composer2.mo14936q(-487808243);
            boolean z10 = Build.VERSION.SDK_INT >= 30 && Api30Impl.m23949a((View) composer2.mo14900C(AndroidCompositionLocals_androidKt.m21080k()));
            composer2.mo14933n();
            Modifier modifierM24167c = MotionDragHandlerKt.m24167c(m24201r(modifier, motionMeasurer, forcedScaleFactor, z10 ? true : z5, z6, z7), transition == null ? TransitionImpl.INSTANCE.m24281a() : transition, mutableFloatStateM24200q, motionMeasurer);
            boolean zMo14911N = composer2.mo14911N(motionMeasurer);
            Object objMo14909L6 = composer2.mo14909L();
            if (zMo14911N || objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$9$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24213b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.m24265a(semanticsPropertyReceiver, motionMeasurer);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m24213b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L6);
            }
            LayoutKt.m19672a(SemanticsModifierKt.m21748d(modifierM24167c, false, (Function1) objMo14909L6, 1, null), ComposableLambdaKt.m16516e(1008059664, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24207b(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1008059664, i10, -1, "androidx.constraintlayout.compose.MotionLayoutCore.<anonymous> (MotionLayout.kt:675)");
                    }
                    function3.invoke(motionLayoutScope, composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24207b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), measurePolicyM24202s, composer2, 48, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24208b(Composer composer3, int i10) {
                    MotionLayoutKt.m24184a(constraintSet, constraintSet2, transition, f3, layoutInformationReceiver, i3, z2, z3, z4, modifier, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24208b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m24185b(final MotionScene motionScene, final float f3, final String str, final int i3, final int i4, final Modifier modifier, final MutableState mutableState, final Ref ref, final InvalidationStrategy invalidationStrategy, final Function3 function3, Composer composer, final int i5) {
        int i6;
        String strMo24266a;
        String strMo24267b;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(1160212844);
        if ((i5 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(motionScene) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= composerMo14944y.mo14935p(str) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= composerMo14944y.mo14940u(i4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i5) == 0) {
            i6 |= composerMo14944y.mo14935p(modifier) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= composerMo14944y.mo14935p(mutableState) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i5) == 0) {
            i6 |= (16777216 & i5) == 0 ? composerMo14944y.mo14935p(ref) : composerMo14944y.mo14911N(ref) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i6 |= composerMo14944y.mo14911N(invalidationStrategy) ? 67108864 : 33554432;
        }
        if ((805306368 & i5) == 0) {
            i6 |= composerMo14944y.mo14911N(function3) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i6 & 306783379) == 306783378 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1160212844, i6, -1, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:521)");
            }
            int i7 = i6 & 14;
            boolean z2 = ((i6 & 896) == 256) | (i7 == 4);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = motionScene.mo24097m(str);
                composerMo14944y.mo14902E(objMo14909L);
            }
            Transition transition = (Transition) objMo14909L;
            boolean zMo14935p = (i7 == 4) | composerMo14944y.mo14935p(transition);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                if (transition == null || (strMo24266a = transition.mo24266a()) == null) {
                    strMo24266a = "start";
                }
                objMo14909L2 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            ConstraintSet constraintSet = (ConstraintSet) objMo14909L2;
            boolean zMo14935p2 = (i7 == 4) | composerMo14944y.mo14935p(transition);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                if (transition == null || (strMo24267b = transition.mo24267b()) == null) {
                    strMo24267b = TtmlNode.END;
                }
                objMo14909L3 = motionScene.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            ConstraintSet constraintSet2 = (ConstraintSet) objMo14909L3;
            if (constraintSet == null || constraintSet2 == null) {
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24210b(Composer composer3, int i8) {
                            MotionLayoutKt.m24185b(motionScene, f3, str, i3, i4, modifier, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24210b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
            }
            int i8 = i6 >> 18;
            composer2 = composerMo14944y;
            m24184a(constraintSet, constraintSet2, transition, f3, motionScene instanceof LayoutInformationReceiver ? (LayoutInformationReceiver) motionScene : null, i3, DebugFlags.m24050d(i4), DebugFlags.m24052f(i4), DebugFlags.m24051e(i4), modifier, mutableState, ref, invalidationStrategy, function3, composer2, ((i6 << 6) & 465920) | ((i6 << 12) & 1879048192), (i8 & 896) | (i8 & 14) | (Ref.f28659b << 3) | (i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i8 & 7168));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A2 = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A2 != null) {
            scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24211b(Composer composer3, int i9) {
                    MotionLayoutKt.m24185b(motionScene, f3, str, i3, i4, modifier, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24211b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0112  */
    /* JADX WARN: Code duplicated, block: B:103:0x0118  */
    /* JADX WARN: Code duplicated, block: B:105:0x011d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0125  */
    /* JADX WARN: Code duplicated, block: B:108:0x0128  */
    /* JADX WARN: Code duplicated, block: B:112:0x0130  */
    /* JADX WARN: Code duplicated, block: B:113:0x0136  */
    /* JADX WARN: Code duplicated, block: B:115:0x013a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0142  */
    /* JADX WARN: Code duplicated, block: B:118:0x0145  */
    /* JADX WARN: Code duplicated, block: B:120:0x014c  */
    /* JADX WARN: Code duplicated, block: B:123:0x015a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0173  */
    /* JADX WARN: Code duplicated, block: B:131:0x0178  */
    /* JADX WARN: Code duplicated, block: B:133:0x017c  */
    /* JADX WARN: Code duplicated, block: B:134:0x017f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0183  */
    /* JADX WARN: Code duplicated, block: B:137:0x018c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0190  */
    /* JADX WARN: Code duplicated, block: B:140:0x0195  */
    /* JADX WARN: Code duplicated, block: B:143:0x019d  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:155:0x01db  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:164:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0205  */
    /* JADX WARN: Code duplicated, block: B:167:0x020b  */
    /* JADX WARN: Code duplicated, block: B:171:0x021d  */
    /* JADX WARN: Code duplicated, block: B:172:0x021f  */
    /* JADX WARN: Code duplicated, block: B:175:0x022b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x0238  */
    /* JADX WARN: Code duplicated, block: B:184:0x0242  */
    /* JADX WARN: Code duplicated, block: B:188:0x0250 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:272:0x0434  */
    /* JADX WARN: Code duplicated, block: B:276:0x045c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0465  */
    /* JADX WARN: Code duplicated, block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0102  */
    /* JADX WARN: Code duplicated, block: B:96:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x010b  */
    /* JADX INFO: renamed from: c */
    public static final void m24186c(final MotionScene motionScene, final String str, final AnimationSpec animationSpec, Modifier modifier, Function0 function0, int i3, int i4, final MutableState mutableState, final Ref ref, final InvalidationStrategy invalidationStrategy, final Function3 function3, Composer composer, final int i5, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean zMo14911N;
        int i18;
        int i19;
        int i20;
        int i21;
        Modifier modifier3;
        Function0 function1;
        int iM24056a;
        int i22;
        Object objMo14909L;
        Composer.Companion companion;
        int i23;
        boolean z2;
        boolean zMo14941v;
        Object objMo14909L2;
        Transition transition;
        boolean z3;
        boolean zMo14941v2;
        Object objMo14909L3;
        String strMo24266a;
        ConstraintSet constraintSet;
        boolean z4;
        boolean zMo14941v3;
        String strMo24267b;
        MotionScene motionScene2;
        Object objMo24096g;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        LayoutInformationReceiver layoutInformationReceiver;
        LayoutInformationReceiver layoutInformationReceiver2;
        Composer composer2;
        final Modifier modifier4;
        final Function0 function2;
        final int i24;
        final int i25;
        ScopeUpdateScope scopeUpdateScopeMo14898A2;
        Composer composerMo14944y = composer.mo14944y(1132252061);
        if ((i7 & 1) != 0) {
            i8 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i8 = (composerMo14944y.mo14935p(motionScene) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i5 & 48) == 0) {
            i8 |= composerMo14944y.mo14935p(str) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i5 & 384) == 0) {
            i8 |= composerMo14944y.mo14911N(animationSpec) ? 256 : 128;
        }
        int i26 = i7 & 8;
        if (i26 == 0) {
            if ((i5 & 3072) == 0) {
                modifier2 = modifier;
                i8 |= composerMo14944y.mo14935p(modifier2) ? C13781a.f101803n : 1024;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i5 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function0)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    i8 |= 196608;
                    i12 = i3;
                } else {
                    i12 = i3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i12)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i8 |= i13;
                    }
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i8 |= 1572864;
                    i15 = i4;
                } else {
                    i15 = i4;
                    if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14940u(i15)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                }
                if ((i7 & 128) != 0) {
                    if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(mutableState)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i8 |= i17;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i5 & 100663296) == 0) {
                        if ((134217728 & i5) == 0) {
                            zMo14911N = composerMo14944y.mo14935p(ref);
                        } else {
                            zMo14911N = composerMo14944y.mo14911N(ref);
                        }
                        if (zMo14911N) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i8 |= i18;
                    }
                    if ((i7 & 512) != 0) {
                        if ((805306368 & i5) == 0) {
                            if (composerMo14944y.mo14911N(invalidationStrategy)) {
                                i19 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i19 = DriveFile.MODE_READ_ONLY;
                            }
                            i8 |= i19;
                        }
                        if ((i7 & 1024) != 0) {
                            i20 = i6 | 6;
                        } else if ((i6 & 6) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i6 | i21;
                        } else {
                            i20 = i6;
                        }
                        if ((i8 & 306783379) != 306783378 && (i20 & 3) == 2 && composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14930k();
                            function2 = function0;
                            i25 = i15;
                            i24 = i12;
                            modifier4 = modifier2;
                            composer2 = composerMo14944y;
                        } else {
                            if (i26 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i9 != 0) {
                                function1 = null;
                            } else {
                                function1 = function0;
                            }
                            if (i11 != 0) {
                                iM24056a = DebugFlags.INSTANCE.m24056a();
                            } else {
                                iM24056a = i12;
                            }
                            if (i14 != 0) {
                                i22 = 257;
                            } else {
                                i22 = i15;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotLongStateKt.m15800a(0L);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            MutableLongState mutableLongState = (MutableLongState) objMo14909L;
                            long jMo15284e = mutableLongState.mo15284e();
                            i23 = i8 & 14;
                            if (i23 == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zMo14941v = composerMo14944y.mo14941v(jMo15284e) | z2;
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14941v || objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = motionScene.mo24097m("default");
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            transition = (Transition) objMo14909L2;
                            long jMo15284e2 = mutableLongState.mo15284e();
                            if (i23 == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zMo14941v2 = composerMo14944y.mo14941v(jMo15284e2) | z3;
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14941v2 || objMo14909L3 == companion.m14946a()) {
                                if (transition != null || (strMo24266a = transition.mo24266a()) == null) {
                                    strMo24266a = "start";
                                }
                                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            constraintSet = (ConstraintSet) objMo14909L3;
                            long jMo15284e3 = mutableLongState.mo15284e();
                            if (i23 == 4) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            zMo14941v3 = composerMo14944y.mo14941v(jMo15284e3) | z4;
                            Object objMo14909L4 = composerMo14944y.mo14909L();
                            if (!zMo14941v3 || objMo14909L4 == companion.m14946a()) {
                                if (transition != null || (strMo24267b = transition.mo24267b()) == null) {
                                    strMo24267b = TtmlNode.END;
                                }
                                motionScene2 = motionScene;
                                objMo24096g = motionScene2.mo24096g(strMo24267b);
                                composerMo14944y.mo14902E(objMo24096g);
                            } else {
                                objMo24096g = objMo14909L4;
                                motionScene2 = motionScene;
                            }
                            ConstraintSet constraintSet2 = (ConstraintSet) objMo24096g;
                            if (constraintSet != null || constraintSet2 == null) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                                if (scopeUpdateScopeMo14898A != null) {
                                    final Modifier modifier5 = modifier3;
                                    final Function0 function4 = function1;
                                    final int i27 = iM24056a;
                                    final int i28 = i22;
                                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24206b(Composer composer3, int i29) {
                                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier5, function4, i27, i28, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m24206b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            boolean z5 = i23 == 4;
                            Object objMo14909L5 = composerMo14944y.mo14909L();
                            if (z5 || objMo14909L5 == companion.m14946a()) {
                                MutableState mutableStateM15856e = SnapshotStateKt__SnapshotStateKt.m15856e(constraintSet, null, 2, null);
                                composerMo14944y.mo14902E(mutableStateM15856e);
                                objMo14909L5 = mutableStateM15856e;
                            }
                            MutableState mutableState2 = (MutableState) objMo14909L5;
                            boolean z6 = i23 == 4;
                            Object objMo14909L6 = composerMo14944y.mo14909L();
                            if (z6 || objMo14909L6 == companion.m14946a()) {
                                MutableState mutableStateM15856e2 = SnapshotStateKt__SnapshotStateKt.m15856e(constraintSet2, null, 2, null);
                                composerMo14944y.mo14902E(mutableStateM15856e2);
                                objMo14909L6 = mutableStateM15856e2;
                            }
                            MutableState mutableState3 = (MutableState) objMo14909L6;
                            boolean z7 = (i23 == 4) | ((i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                            Object objMo14909L7 = composerMo14944y.mo14909L();
                            if (z7 || objMo14909L7 == companion.m14946a()) {
                                ConstraintSet constraintSetMo24096g = str != null ? motionScene.mo24096g(str) : null;
                                composerMo14944y.mo14902E(constraintSetMo24096g);
                                objMo14909L7 = constraintSetMo24096g;
                            }
                            final ConstraintSet constraintSet3 = (ConstraintSet) objMo14909L7;
                            Object objMo14909L8 = composerMo14944y.mo14909L();
                            if (objMo14909L8 == companion.m14946a()) {
                                objMo14909L8 = AnimatableKt.m3200b(0.0f, 0.0f, 2, null);
                                composerMo14944y.mo14902E(objMo14909L8);
                            }
                            Animatable animatable = (Animatable) objMo14909L8;
                            boolean z8 = i23 == 4;
                            Object objMo14909L9 = composerMo14944y.mo14909L();
                            if (z8 || objMo14909L9 == companion.m14946a()) {
                                objMo14909L9 = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L9);
                            }
                            MutableState mutableState4 = (MutableState) objMo14909L9;
                            Object objMo14909L10 = composerMo14944y.mo14909L();
                            if (objMo14909L10 == companion.m14946a()) {
                                layoutInformationReceiver = null;
                                objMo14909L10 = ChannelKt.m158891b(-1, null, null, 6, null);
                                composerMo14944y.mo14902E(objMo14909L10);
                            } else {
                                layoutInformationReceiver = null;
                            }
                            final Channel channel = (Channel) objMo14909L10;
                            composerMo14944y.mo14936q(-488021789);
                            if (constraintSet3 != null) {
                                boolean zMo14911N2 = composerMo14944y.mo14911N(channel) | composerMo14944y.mo14935p(constraintSet3);
                                Object objMo14909L11 = composerMo14944y.mo14909L();
                                if (zMo14911N2 || objMo14909L11 == companion.m14946a()) {
                                    objMo14909L11 = new Function0<Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168294invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168294invoke() {
                                            channel.mo147629A(constraintSet3);
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L11);
                                }
                                EffectsKt.m15222g((Function0) objMo14909L11, composerMo14944y, 0);
                                boolean zMo14911N3 = composerMo14944y.mo14911N(channel) | composerMo14944y.mo14935p(mutableState4) | composerMo14944y.mo14935p(mutableState2) | composerMo14944y.mo14935p(mutableState3) | composerMo14944y.mo14911N(animatable) | composerMo14944y.mo14911N(animationSpec) | ((57344 & i8) == 16384);
                                Object objMo14909L12 = composerMo14944y.mo14909L();
                                if (zMo14911N3 || objMo14909L12 == companion.m14946a()) {
                                    layoutInformationReceiver2 = null;
                                    MotionLayoutKt$MotionLayoutCore$3$1 motionLayoutKt$MotionLayoutCore$3$1 = new MotionLayoutKt$MotionLayoutCore$3$1(channel, animatable, animationSpec, function1, mutableState4, mutableState2, mutableState3, null);
                                    composerMo14944y.mo14902E(motionLayoutKt$MotionLayoutCore$3$1);
                                    objMo14909L12 = motionLayoutKt$MotionLayoutCore$3$1;
                                } else {
                                    layoutInformationReceiver2 = null;
                                }
                                EffectsKt.m15219d(motionScene2, channel, (Function2) objMo14909L12, composerMo14944y, i23);
                            } else {
                                i8 = i8;
                                mutableState2 = mutableState2;
                                layoutInformationReceiver2 = layoutInformationReceiver;
                                i20 = i20;
                            }
                            composerMo14944y.mo14933n();
                            ConstraintSet constraintSetM24187d = m24187d(mutableState2);
                            ConstraintSet constraintSetM24189f = m24189f(mutableState3);
                            float fFloatValue = ((Number) animatable.m3192m()).floatValue();
                            LayoutInformationReceiver layoutInformationReceiver3 = motionScene2 instanceof LayoutInformationReceiver ? (LayoutInformationReceiver) motionScene2 : layoutInformationReceiver2;
                            int i29 = i8 >> 21;
                            int i30 = (i29 & 896) | (i29 & 14) | (Ref.f28659b << 3) | (i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 << 9) & 7168);
                            composer2 = composerMo14944y;
                            m24184a(constraintSetM24187d, constraintSetM24189f, transition, fFloatValue, layoutInformationReceiver3, i22, DebugFlags.m24050d(iM24056a), DebugFlags.m24052f(iM24056a), DebugFlags.m24051e(iM24056a), modifier3, mutableState, ref, invalidationStrategy, function3, composer2, ((i8 >> 3) & 458752) | ((i8 << 18) & 1879048192), i30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            function2 = function1;
                            i24 = iM24056a;
                            i25 = i22;
                        }
                        scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                        if (scopeUpdateScopeMo14898A2 != null) {
                            scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24209b(Composer composer3, int i31) {
                                    MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m24209b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i8 |= DriveFile.MODE_READ_WRITE;
                    if ((i7 & 1024) != 0) {
                        i20 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i6 | i21;
                    } else {
                        i20 = i6;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i11 != 0) {
                            iM24056a = DebugFlags.INSTANCE.m24056a();
                        } else {
                            iM24056a = i12;
                        }
                        if (i14 != 0) {
                            i22 = 257;
                        } else {
                            i22 = i15;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotLongStateKt.m15800a(0L);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        MutableLongState mutableLongState2 = (MutableLongState) objMo14909L;
                        long jMo15284e4 = mutableLongState2.mo15284e();
                        i23 = i8 & 14;
                        if (i23 == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zMo14941v = composerMo14944y.mo14941v(jMo15284e4) | z2;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14941v) {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        transition = (Transition) objMo14909L2;
                        long jMo15284e5 = mutableLongState2.mo15284e();
                        if (i23 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zMo14941v2 = composerMo14944y.mo14941v(jMo15284e5) | z3;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14941v2) {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        constraintSet = (ConstraintSet) objMo14909L3;
                        long jMo15284e6 = mutableLongState2.mo15284e();
                        if (i23 == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zMo14941v3 = composerMo14944y.mo14941v(jMo15284e6) | z4;
                        Object objMo14909L13 = composerMo14944y.mo14909L();
                        if (zMo14941v3) {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        } else {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        }
                        ConstraintSet constraintSet4 = (ConstraintSet) objMo24096g;
                        if (constraintSet != null) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier6 = modifier3;
                            final Function0 function5 = function1;
                            final int i210 = iM24056a;
                            final int i211 = i22;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24206b(Composer composer3, int i212) {
                                    MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier6, function5, i210, i211, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m24206b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState3 = (MutableLongState) objMo14909L;
                    long jMo15284e7 = mutableLongState3.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e7) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e8 = mutableLongState3.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e8) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e9 = mutableLongState3.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e9) | z4;
                    Object objMo14909L14 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet5 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier7 = modifier3;
                        final Function0 function6 = function1;
                        final int i212 = iM24056a;
                        final int i213 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i214) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier7, function6, i212, i213, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                    scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A2 != null) {
                        scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24209b(Composer composer3, int i31) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24209b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if ((134217728 & i5) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(ref);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(ref);
                    }
                    if (zMo14911N) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                if ((i7 & 512) != 0) {
                    if ((805306368 & i5) == 0) {
                        if (composerMo14944y.mo14911N(invalidationStrategy)) {
                            i19 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i19 = DriveFile.MODE_READ_ONLY;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 1024) != 0) {
                        i20 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i6 | i21;
                    } else {
                        i20 = i6;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i11 != 0) {
                            iM24056a = DebugFlags.INSTANCE.m24056a();
                        } else {
                            iM24056a = i12;
                        }
                        if (i14 != 0) {
                            i22 = 257;
                        } else {
                            i22 = i15;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotLongStateKt.m15800a(0L);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        MutableLongState mutableLongState4 = (MutableLongState) objMo14909L;
                        long jMo15284e10 = mutableLongState4.mo15284e();
                        i23 = i8 & 14;
                        if (i23 == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zMo14941v = composerMo14944y.mo14941v(jMo15284e10) | z2;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14941v) {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        transition = (Transition) objMo14909L2;
                        long jMo15284e11 = mutableLongState4.mo15284e();
                        if (i23 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zMo14941v2 = composerMo14944y.mo14941v(jMo15284e11) | z3;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14941v2) {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        constraintSet = (ConstraintSet) objMo14909L3;
                        long jMo15284e12 = mutableLongState4.mo15284e();
                        if (i23 == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zMo14941v3 = composerMo14944y.mo14941v(jMo15284e12) | z4;
                        Object objMo14909L15 = composerMo14944y.mo14909L();
                        if (zMo14941v3) {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        } else {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        }
                        ConstraintSet constraintSet6 = (ConstraintSet) objMo24096g;
                        if (constraintSet != null) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier8 = modifier3;
                            final Function0 function7 = function1;
                            final int i214 = iM24056a;
                            final int i215 = i22;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24206b(Composer composer3, int i216) {
                                    MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier8, function7, i214, i215, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m24206b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState5 = (MutableLongState) objMo14909L;
                    long jMo15284e13 = mutableLongState5.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e13) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e14 = mutableLongState5.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e14) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e15 = mutableLongState5.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e15) | z4;
                    Object objMo14909L16 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet7 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier9 = modifier3;
                        final Function0 function8 = function1;
                        final int i216 = iM24056a;
                        final int i217 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i218) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier9, function8, i216, i217, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                    scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A2 != null) {
                        scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24209b(Composer composer3, int i31) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24209b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= DriveFile.MODE_READ_WRITE;
                if ((i7 & 1024) != 0) {
                    i20 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i6 | i21;
                } else {
                    i20 = i6;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState6 = (MutableLongState) objMo14909L;
                    long jMo15284e16 = mutableLongState6.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e16) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e17 = mutableLongState6.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e17) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e18 = mutableLongState6.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e18) | z4;
                    Object objMo14909L17 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet8 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier10 = modifier3;
                        final Function0 function9 = function1;
                        final int i218 = iM24056a;
                        final int i219 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i2110) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier10, function9, i218, i219, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState7 = (MutableLongState) objMo14909L;
                long jMo15284e19 = mutableLongState7.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e19) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e110 = mutableLongState7.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e110) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e111 = mutableLongState7.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e111) | z4;
                Object objMo14909L18 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet9 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier11 = modifier3;
                    final Function0 function10 = function1;
                    final int i2110 = iM24056a;
                    final int i2111 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i2112) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier11, function10, i2110, i2111, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
                scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A2 != null) {
                    scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24209b(Composer composer3, int i31) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24209b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 24576;
            i11 = i7 & 32;
            if (i11 != 0) {
                i8 |= 196608;
                i12 = i3;
            } else {
                i12 = i3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i12)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i8 |= i13;
                }
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i8 |= 1572864;
                i15 = i4;
            } else {
                i15 = i4;
                if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(i15)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i7 & 128) != 0) {
                if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableState)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if ((134217728 & i5) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(ref);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(ref);
                    }
                    if (zMo14911N) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                if ((i7 & 512) != 0) {
                    if ((805306368 & i5) == 0) {
                        if (composerMo14944y.mo14911N(invalidationStrategy)) {
                            i19 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i19 = DriveFile.MODE_READ_ONLY;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 1024) != 0) {
                        i20 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i6 | i21;
                    } else {
                        i20 = i6;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i11 != 0) {
                            iM24056a = DebugFlags.INSTANCE.m24056a();
                        } else {
                            iM24056a = i12;
                        }
                        if (i14 != 0) {
                            i22 = 257;
                        } else {
                            i22 = i15;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotLongStateKt.m15800a(0L);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        MutableLongState mutableLongState8 = (MutableLongState) objMo14909L;
                        long jMo15284e112 = mutableLongState8.mo15284e();
                        i23 = i8 & 14;
                        if (i23 == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zMo14941v = composerMo14944y.mo14941v(jMo15284e112) | z2;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14941v) {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        transition = (Transition) objMo14909L2;
                        long jMo15284e113 = mutableLongState8.mo15284e();
                        if (i23 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zMo14941v2 = composerMo14944y.mo14941v(jMo15284e113) | z3;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14941v2) {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        constraintSet = (ConstraintSet) objMo14909L3;
                        long jMo15284e114 = mutableLongState8.mo15284e();
                        if (i23 == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zMo14941v3 = composerMo14944y.mo14941v(jMo15284e114) | z4;
                        Object objMo14909L19 = composerMo14944y.mo14909L();
                        if (zMo14941v3) {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        } else {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        }
                        ConstraintSet constraintSet10 = (ConstraintSet) objMo24096g;
                        if (constraintSet != null) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier12 = modifier3;
                            final Function0 function11 = function1;
                            final int i2112 = iM24056a;
                            final int i2113 = i22;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24206b(Composer composer3, int i2114) {
                                    MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier12, function11, i2112, i2113, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m24206b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState9 = (MutableLongState) objMo14909L;
                    long jMo15284e115 = mutableLongState9.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e115) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e116 = mutableLongState9.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e116) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e117 = mutableLongState9.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e117) | z4;
                    Object objMo14909L110 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet11 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier13 = modifier3;
                        final Function0 function12 = function1;
                        final int i2114 = iM24056a;
                        final int i2115 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i2116) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier13, function12, i2114, i2115, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                    scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A2 != null) {
                        scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24209b(Composer composer3, int i31) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24209b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= DriveFile.MODE_READ_WRITE;
                if ((i7 & 1024) != 0) {
                    i20 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i6 | i21;
                } else {
                    i20 = i6;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState10 = (MutableLongState) objMo14909L;
                    long jMo15284e118 = mutableLongState10.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e118) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e119 = mutableLongState10.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e119) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e1110 = mutableLongState10.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1110) | z4;
                    Object objMo14909L111 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet12 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier14 = modifier3;
                        final Function0 function13 = function1;
                        final int i2116 = iM24056a;
                        final int i2117 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i2118) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier14, function13, i2116, i2117, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState11 = (MutableLongState) objMo14909L;
                long jMo15284e1111 = mutableLongState11.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e1111) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e1112 = mutableLongState11.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e1112) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e1113 = mutableLongState11.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1113) | z4;
                Object objMo14909L112 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet13 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier15 = modifier3;
                    final Function0 function14 = function1;
                    final int i2118 = iM24056a;
                    final int i2119 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i21110) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier15, function14, i2118, i2119, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
                scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A2 != null) {
                    scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24209b(Composer composer3, int i31) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24209b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if ((134217728 & i5) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(ref);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(ref);
                }
                if (zMo14911N) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i8 |= i18;
            }
            if ((i7 & 512) != 0) {
                if ((805306368 & i5) == 0) {
                    if (composerMo14944y.mo14911N(invalidationStrategy)) {
                        i19 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i19 = DriveFile.MODE_READ_ONLY;
                    }
                    i8 |= i19;
                }
                if ((i7 & 1024) != 0) {
                    i20 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i6 | i21;
                } else {
                    i20 = i6;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState12 = (MutableLongState) objMo14909L;
                    long jMo15284e1114 = mutableLongState12.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e1114) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e1115 = mutableLongState12.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e1115) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e1116 = mutableLongState12.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1116) | z4;
                    Object objMo14909L113 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet14 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier16 = modifier3;
                        final Function0 function15 = function1;
                        final int i21110 = iM24056a;
                        final int i21111 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i21112) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier16, function15, i21110, i21111, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState13 = (MutableLongState) objMo14909L;
                long jMo15284e1117 = mutableLongState13.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e1117) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e1118 = mutableLongState13.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e1118) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e1119 = mutableLongState13.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1119) | z4;
                Object objMo14909L114 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet15 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier3;
                    final Function0 function16 = function1;
                    final int i21112 = iM24056a;
                    final int i21113 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i21114) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier17, function16, i21112, i21113, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
                scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A2 != null) {
                    scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24209b(Composer composer3, int i31) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24209b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= DriveFile.MODE_READ_WRITE;
            if ((i7 & 1024) != 0) {
                i20 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i6 | i21;
            } else {
                i20 = i6;
            }
            if ((i8 & 306783379) != 306783378) {
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState14 = (MutableLongState) objMo14909L;
                long jMo15284e11110 = mutableLongState14.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e11110) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e11111 = mutableLongState14.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e11111) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e11112 = mutableLongState14.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e11112) | z4;
                Object objMo14909L115 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet16 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier18 = modifier3;
                    final Function0 function17 = function1;
                    final int i21114 = iM24056a;
                    final int i21115 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i21116) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier18, function17, i21114, i21115, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
            }
            if (i26 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i11 != 0) {
                iM24056a = DebugFlags.INSTANCE.m24056a();
            } else {
                iM24056a = i12;
            }
            if (i14 != 0) {
                i22 = 257;
            } else {
                i22 = i15;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotLongStateKt.m15800a(0L);
                composerMo14944y.mo14902E(objMo14909L);
            }
            MutableLongState mutableLongState15 = (MutableLongState) objMo14909L;
            long jMo15284e11113 = mutableLongState15.mo15284e();
            i23 = i8 & 14;
            if (i23 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zMo14941v = composerMo14944y.mo14941v(jMo15284e11113) | z2;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14941v) {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            }
            transition = (Transition) objMo14909L2;
            long jMo15284e11114 = mutableLongState15.mo15284e();
            if (i23 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            zMo14941v2 = composerMo14944y.mo14941v(jMo15284e11114) | z3;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14941v2) {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            constraintSet = (ConstraintSet) objMo14909L3;
            long jMo15284e11115 = mutableLongState15.mo15284e();
            if (i23 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14941v3 = composerMo14944y.mo14941v(jMo15284e11115) | z4;
            Object objMo14909L116 = composerMo14944y.mo14909L();
            if (zMo14941v3) {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            } else {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            }
            ConstraintSet constraintSet17 = (ConstraintSet) objMo24096g;
            if (constraintSet != null) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier19 = modifier3;
                final Function0 function18 = function1;
                final int i21116 = iM24056a;
                final int i21117 = i22;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24206b(Composer composer3, int i21118) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier19, function18, i21116, i21117, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24206b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            return;
            scopeUpdateScopeMo14898A2 = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A2 != null) {
                scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24209b(Composer composer3, int i31) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24209b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i5 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function0)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i8 |= i10;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                i8 |= 196608;
                i12 = i3;
            } else {
                i12 = i3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i12)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i8 |= i13;
                }
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i8 |= 1572864;
                i15 = i4;
            } else {
                i15 = i4;
                if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(i15)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
            }
            if ((i7 & 128) != 0) {
                if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableState)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i5 & 100663296) == 0) {
                    if ((134217728 & i5) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(ref);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(ref);
                    }
                    if (zMo14911N) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i8 |= i18;
                }
                if ((i7 & 512) != 0) {
                    if ((805306368 & i5) == 0) {
                        if (composerMo14944y.mo14911N(invalidationStrategy)) {
                            i19 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i19 = DriveFile.MODE_READ_ONLY;
                        }
                        i8 |= i19;
                    }
                    if ((i7 & 1024) != 0) {
                        i20 = i6 | 6;
                    } else if ((i6 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i6 | i21;
                    } else {
                        i20 = i6;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i11 != 0) {
                            iM24056a = DebugFlags.INSTANCE.m24056a();
                        } else {
                            iM24056a = i12;
                        }
                        if (i14 != 0) {
                            i22 = 257;
                        } else {
                            i22 = i15;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotLongStateKt.m15800a(0L);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        MutableLongState mutableLongState16 = (MutableLongState) objMo14909L;
                        long jMo15284e11116 = mutableLongState16.mo15284e();
                        i23 = i8 & 14;
                        if (i23 == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zMo14941v = composerMo14944y.mo14941v(jMo15284e11116) | z2;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14941v) {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = motionScene.mo24097m("default");
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        transition = (Transition) objMo14909L2;
                        long jMo15284e11117 = mutableLongState16.mo15284e();
                        if (i23 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zMo14941v2 = composerMo14944y.mo14941v(jMo15284e11117) | z3;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14941v2) {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            if (transition != null) {
                                strMo24266a = "start";
                            } else {
                                strMo24266a = "start";
                            }
                            objMo14909L3 = motionScene.mo24096g(strMo24266a);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        constraintSet = (ConstraintSet) objMo14909L3;
                        long jMo15284e11118 = mutableLongState16.mo15284e();
                        if (i23 == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zMo14941v3 = composerMo14944y.mo14941v(jMo15284e11118) | z4;
                        Object objMo14909L117 = composerMo14944y.mo14909L();
                        if (zMo14941v3) {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        } else {
                            if (transition != null) {
                                strMo24267b = TtmlNode.END;
                            } else {
                                strMo24267b = TtmlNode.END;
                            }
                            motionScene2 = motionScene;
                            objMo24096g = motionScene2.mo24096g(strMo24267b);
                            composerMo14944y.mo14902E(objMo24096g);
                        }
                        ConstraintSet constraintSet18 = (ConstraintSet) objMo24096g;
                        if (constraintSet != null) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier110 = modifier3;
                            final Function0 function19 = function1;
                            final int i21118 = iM24056a;
                            final int i21119 = i22;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24206b(Composer composer3, int i211110) {
                                    MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier110, function19, i21118, i21119, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m24206b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState17 = (MutableLongState) objMo14909L;
                    long jMo15284e11119 = mutableLongState17.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e11119) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e111110 = mutableLongState17.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111110) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e111111 = mutableLongState17.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e111111) | z4;
                    Object objMo14909L118 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet19 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier111 = modifier3;
                        final Function0 function110 = function1;
                        final int i211110 = iM24056a;
                        final int i211111 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i211112) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier111, function110, i211110, i211111, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                    scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A2 != null) {
                        scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24209b(Composer composer3, int i31) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24209b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i8 |= DriveFile.MODE_READ_WRITE;
                if ((i7 & 1024) != 0) {
                    i20 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i6 | i21;
                } else {
                    i20 = i6;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState18 = (MutableLongState) objMo14909L;
                    long jMo15284e111112 = mutableLongState18.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e111112) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e111113 = mutableLongState18.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111113) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e111114 = mutableLongState18.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e111114) | z4;
                    Object objMo14909L119 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet110 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier112 = modifier3;
                        final Function0 function111 = function1;
                        final int i211112 = iM24056a;
                        final int i211113 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i211114) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier112, function111, i211112, i211113, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState19 = (MutableLongState) objMo14909L;
                long jMo15284e111115 = mutableLongState19.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e111115) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e111116 = mutableLongState19.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111116) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e111117 = mutableLongState19.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e111117) | z4;
                Object objMo14909L1110 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet111 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier113 = modifier3;
                    final Function0 function112 = function1;
                    final int i211114 = iM24056a;
                    final int i211115 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i211116) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier113, function112, i211114, i211115, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
                scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A2 != null) {
                    scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24209b(Composer composer3, int i31) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24209b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if ((134217728 & i5) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(ref);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(ref);
                }
                if (zMo14911N) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i8 |= i18;
            }
            if ((i7 & 512) != 0) {
                if ((805306368 & i5) == 0) {
                    if (composerMo14944y.mo14911N(invalidationStrategy)) {
                        i19 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i19 = DriveFile.MODE_READ_ONLY;
                    }
                    i8 |= i19;
                }
                if ((i7 & 1024) != 0) {
                    i20 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i6 | i21;
                } else {
                    i20 = i6;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState110 = (MutableLongState) objMo14909L;
                    long jMo15284e111118 = mutableLongState110.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e111118) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e111119 = mutableLongState110.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111119) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e1111110 = mutableLongState110.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1111110) | z4;
                    Object objMo14909L1111 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet112 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier114 = modifier3;
                        final Function0 function113 = function1;
                        final int i211116 = iM24056a;
                        final int i211117 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i211118) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier114, function113, i211116, i211117, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState111 = (MutableLongState) objMo14909L;
                long jMo15284e1111111 = mutableLongState111.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e1111111) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e1111112 = mutableLongState111.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e1111112) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e1111113 = mutableLongState111.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1111113) | z4;
                Object objMo14909L1112 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet113 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier115 = modifier3;
                    final Function0 function114 = function1;
                    final int i211118 = iM24056a;
                    final int i211119 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i2111110) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier115, function114, i211118, i211119, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
                scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A2 != null) {
                    scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24209b(Composer composer3, int i31) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24209b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= DriveFile.MODE_READ_WRITE;
            if ((i7 & 1024) != 0) {
                i20 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i6 | i21;
            } else {
                i20 = i6;
            }
            if ((i8 & 306783379) != 306783378) {
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState112 = (MutableLongState) objMo14909L;
                long jMo15284e1111114 = mutableLongState112.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e1111114) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e1111115 = mutableLongState112.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e1111115) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e1111116 = mutableLongState112.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1111116) | z4;
                Object objMo14909L1113 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet114 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier116 = modifier3;
                    final Function0 function115 = function1;
                    final int i2111110 = iM24056a;
                    final int i2111111 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i2111112) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier116, function115, i2111110, i2111111, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
            }
            if (i26 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i11 != 0) {
                iM24056a = DebugFlags.INSTANCE.m24056a();
            } else {
                iM24056a = i12;
            }
            if (i14 != 0) {
                i22 = 257;
            } else {
                i22 = i15;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotLongStateKt.m15800a(0L);
                composerMo14944y.mo14902E(objMo14909L);
            }
            MutableLongState mutableLongState113 = (MutableLongState) objMo14909L;
            long jMo15284e1111117 = mutableLongState113.mo15284e();
            i23 = i8 & 14;
            if (i23 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zMo14941v = composerMo14944y.mo14941v(jMo15284e1111117) | z2;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14941v) {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            }
            transition = (Transition) objMo14909L2;
            long jMo15284e1111118 = mutableLongState113.mo15284e();
            if (i23 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            zMo14941v2 = composerMo14944y.mo14941v(jMo15284e1111118) | z3;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14941v2) {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            constraintSet = (ConstraintSet) objMo14909L3;
            long jMo15284e1111119 = mutableLongState113.mo15284e();
            if (i23 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1111119) | z4;
            Object objMo14909L1114 = composerMo14944y.mo14909L();
            if (zMo14941v3) {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            } else {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            }
            ConstraintSet constraintSet115 = (ConstraintSet) objMo24096g;
            if (constraintSet != null) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier117 = modifier3;
                final Function0 function116 = function1;
                final int i2111112 = iM24056a;
                final int i2111113 = i22;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24206b(Composer composer3, int i2111114) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier117, function116, i2111112, i2111113, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24206b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            return;
            scopeUpdateScopeMo14898A2 = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A2 != null) {
                scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24209b(Composer composer3, int i31) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24209b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 24576;
        i11 = i7 & 32;
        if (i11 != 0) {
            i8 |= 196608;
            i12 = i3;
        } else {
            i12 = i3;
            if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i12)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i8 |= i13;
            }
        }
        i14 = i7 & 64;
        if (i14 != 0) {
            i8 |= 1572864;
            i15 = i4;
        } else {
            i15 = i4;
            if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14940u(i15)) {
                    i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
        }
        if ((i7 & 128) != 0) {
            if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableState)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i8 |= i17;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if ((134217728 & i5) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(ref);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(ref);
                }
                if (zMo14911N) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i8 |= i18;
            }
            if ((i7 & 512) != 0) {
                if ((805306368 & i5) == 0) {
                    if (composerMo14944y.mo14911N(invalidationStrategy)) {
                        i19 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i19 = DriveFile.MODE_READ_ONLY;
                    }
                    i8 |= i19;
                }
                if ((i7 & 1024) != 0) {
                    i20 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i6 | i21;
                } else {
                    i20 = i6;
                }
                if ((i8 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i11 != 0) {
                        iM24056a = DebugFlags.INSTANCE.m24056a();
                    } else {
                        iM24056a = i12;
                    }
                    if (i14 != 0) {
                        i22 = 257;
                    } else {
                        i22 = i15;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotLongStateKt.m15800a(0L);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    MutableLongState mutableLongState114 = (MutableLongState) objMo14909L;
                    long jMo15284e11111110 = mutableLongState114.mo15284e();
                    i23 = i8 & 14;
                    if (i23 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14941v = composerMo14944y.mo14941v(jMo15284e11111110) | z2;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14941v) {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = motionScene.mo24097m("default");
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    transition = (Transition) objMo14909L2;
                    long jMo15284e11111111 = mutableLongState114.mo15284e();
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zMo14941v2 = composerMo14944y.mo14941v(jMo15284e11111111) | z3;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14941v2) {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        if (transition != null) {
                            strMo24266a = "start";
                        } else {
                            strMo24266a = "start";
                        }
                        objMo14909L3 = motionScene.mo24096g(strMo24266a);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    constraintSet = (ConstraintSet) objMo14909L3;
                    long jMo15284e11111112 = mutableLongState114.mo15284e();
                    if (i23 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zMo14941v3 = composerMo14944y.mo14941v(jMo15284e11111112) | z4;
                    Object objMo14909L1115 = composerMo14944y.mo14909L();
                    if (zMo14941v3) {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    } else {
                        if (transition != null) {
                            strMo24267b = TtmlNode.END;
                        } else {
                            strMo24267b = TtmlNode.END;
                        }
                        motionScene2 = motionScene;
                        objMo24096g = motionScene2.mo24096g(strMo24267b);
                        composerMo14944y.mo14902E(objMo24096g);
                    }
                    ConstraintSet constraintSet116 = (ConstraintSet) objMo24096g;
                    if (constraintSet != null) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier118 = modifier3;
                        final Function0 function117 = function1;
                        final int i2111114 = iM24056a;
                        final int i2111115 = i22;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24206b(Composer composer3, int i2111116) {
                                MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier118, function117, i2111114, i2111115, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m24206b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState115 = (MutableLongState) objMo14909L;
                long jMo15284e11111113 = mutableLongState115.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e11111113) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e11111114 = mutableLongState115.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e11111114) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e11111115 = mutableLongState115.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e11111115) | z4;
                Object objMo14909L1116 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet117 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier119 = modifier3;
                    final Function0 function118 = function1;
                    final int i2111116 = iM24056a;
                    final int i2111117 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i2111118) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier119, function118, i2111116, i2111117, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
                scopeUpdateScopeMo14898A2 = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A2 != null) {
                    scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24209b(Composer composer3, int i31) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24209b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i8 |= DriveFile.MODE_READ_WRITE;
            if ((i7 & 1024) != 0) {
                i20 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i6 | i21;
            } else {
                i20 = i6;
            }
            if ((i8 & 306783379) != 306783378) {
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState116 = (MutableLongState) objMo14909L;
                long jMo15284e11111116 = mutableLongState116.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e11111116) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e11111117 = mutableLongState116.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e11111117) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e11111118 = mutableLongState116.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e11111118) | z4;
                Object objMo14909L1117 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet118 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier1110 = modifier3;
                    final Function0 function119 = function1;
                    final int i2111118 = iM24056a;
                    final int i2111119 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i21111110) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier1110, function119, i2111118, i2111119, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
            }
            if (i26 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i11 != 0) {
                iM24056a = DebugFlags.INSTANCE.m24056a();
            } else {
                iM24056a = i12;
            }
            if (i14 != 0) {
                i22 = 257;
            } else {
                i22 = i15;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotLongStateKt.m15800a(0L);
                composerMo14944y.mo14902E(objMo14909L);
            }
            MutableLongState mutableLongState117 = (MutableLongState) objMo14909L;
            long jMo15284e11111119 = mutableLongState117.mo15284e();
            i23 = i8 & 14;
            if (i23 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zMo14941v = composerMo14944y.mo14941v(jMo15284e11111119) | z2;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14941v) {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            }
            transition = (Transition) objMo14909L2;
            long jMo15284e111111110 = mutableLongState117.mo15284e();
            if (i23 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111111110) | z3;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14941v2) {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            constraintSet = (ConstraintSet) objMo14909L3;
            long jMo15284e111111111 = mutableLongState117.mo15284e();
            if (i23 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14941v3 = composerMo14944y.mo14941v(jMo15284e111111111) | z4;
            Object objMo14909L1118 = composerMo14944y.mo14909L();
            if (zMo14941v3) {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            } else {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            }
            ConstraintSet constraintSet119 = (ConstraintSet) objMo24096g;
            if (constraintSet != null) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1111 = modifier3;
                final Function0 function1110 = function1;
                final int i21111110 = iM24056a;
                final int i21111111 = i22;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24206b(Composer composer3, int i21111112) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier1111, function1110, i21111110, i21111111, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24206b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            return;
            scopeUpdateScopeMo14898A2 = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A2 != null) {
                scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24209b(Composer composer3, int i31) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24209b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= 12582912;
        if ((i7 & 256) != 0) {
            i8 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            if ((134217728 & i5) == 0) {
                zMo14911N = composerMo14944y.mo14935p(ref);
            } else {
                zMo14911N = composerMo14944y.mo14911N(ref);
            }
            if (zMo14911N) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i8 |= i18;
        }
        if ((i7 & 512) != 0) {
            if ((805306368 & i5) == 0) {
                if (composerMo14944y.mo14911N(invalidationStrategy)) {
                    i19 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i19 = DriveFile.MODE_READ_ONLY;
                }
                i8 |= i19;
            }
            if ((i7 & 1024) != 0) {
                i20 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i6 | i21;
            } else {
                i20 = i6;
            }
            if ((i8 & 306783379) != 306783378) {
                if (i26 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i11 != 0) {
                    iM24056a = DebugFlags.INSTANCE.m24056a();
                } else {
                    iM24056a = i12;
                }
                if (i14 != 0) {
                    i22 = 257;
                } else {
                    i22 = i15;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotLongStateKt.m15800a(0L);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableLongState mutableLongState118 = (MutableLongState) objMo14909L;
                long jMo15284e111111112 = mutableLongState118.mo15284e();
                i23 = i8 & 14;
                if (i23 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14941v = composerMo14944y.mo14941v(jMo15284e111111112) | z2;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14941v) {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = motionScene.mo24097m("default");
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                transition = (Transition) objMo14909L2;
                long jMo15284e111111113 = mutableLongState118.mo15284e();
                if (i23 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111111113) | z3;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14941v2) {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    if (transition != null) {
                        strMo24266a = "start";
                    } else {
                        strMo24266a = "start";
                    }
                    objMo14909L3 = motionScene.mo24096g(strMo24266a);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                constraintSet = (ConstraintSet) objMo14909L3;
                long jMo15284e111111114 = mutableLongState118.mo15284e();
                if (i23 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14941v3 = composerMo14944y.mo14941v(jMo15284e111111114) | z4;
                Object objMo14909L1119 = composerMo14944y.mo14909L();
                if (zMo14941v3) {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                } else {
                    if (transition != null) {
                        strMo24267b = TtmlNode.END;
                    } else {
                        strMo24267b = TtmlNode.END;
                    }
                    motionScene2 = motionScene;
                    objMo24096g = motionScene2.mo24096g(strMo24267b);
                    composerMo14944y.mo14902E(objMo24096g);
                }
                ConstraintSet constraintSet1110 = (ConstraintSet) objMo24096g;
                if (constraintSet != null) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier1112 = modifier3;
                    final Function0 function1111 = function1;
                    final int i21111112 = iM24056a;
                    final int i21111113 = i22;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24206b(Composer composer3, int i21111114) {
                            MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier1112, function1111, i21111112, i21111113, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24206b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
            }
            if (i26 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i11 != 0) {
                iM24056a = DebugFlags.INSTANCE.m24056a();
            } else {
                iM24056a = i12;
            }
            if (i14 != 0) {
                i22 = 257;
            } else {
                i22 = i15;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotLongStateKt.m15800a(0L);
                composerMo14944y.mo14902E(objMo14909L);
            }
            MutableLongState mutableLongState119 = (MutableLongState) objMo14909L;
            long jMo15284e111111115 = mutableLongState119.mo15284e();
            i23 = i8 & 14;
            if (i23 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zMo14941v = composerMo14944y.mo14941v(jMo15284e111111115) | z2;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14941v) {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            }
            transition = (Transition) objMo14909L2;
            long jMo15284e111111116 = mutableLongState119.mo15284e();
            if (i23 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111111116) | z3;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14941v2) {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            constraintSet = (ConstraintSet) objMo14909L3;
            long jMo15284e111111117 = mutableLongState119.mo15284e();
            if (i23 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14941v3 = composerMo14944y.mo14941v(jMo15284e111111117) | z4;
            Object objMo14909L11110 = composerMo14944y.mo14909L();
            if (zMo14941v3) {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            } else {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            }
            ConstraintSet constraintSet1111 = (ConstraintSet) objMo24096g;
            if (constraintSet != null) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1113 = modifier3;
                final Function0 function1112 = function1;
                final int i21111114 = iM24056a;
                final int i21111115 = i22;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24206b(Composer composer3, int i21111116) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier1113, function1112, i21111114, i21111115, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24206b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            return;
            scopeUpdateScopeMo14898A2 = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A2 != null) {
                scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24209b(Composer composer3, int i31) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24209b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i8 |= DriveFile.MODE_READ_WRITE;
        if ((i7 & 1024) != 0) {
            i20 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i20 = i6 | i21;
        } else {
            i20 = i6;
        }
        if ((i8 & 306783379) != 306783378) {
            if (i26 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i11 != 0) {
                iM24056a = DebugFlags.INSTANCE.m24056a();
            } else {
                iM24056a = i12;
            }
            if (i14 != 0) {
                i22 = 257;
            } else {
                i22 = i15;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotLongStateKt.m15800a(0L);
                composerMo14944y.mo14902E(objMo14909L);
            }
            MutableLongState mutableLongState1110 = (MutableLongState) objMo14909L;
            long jMo15284e111111118 = mutableLongState1110.mo15284e();
            i23 = i8 & 14;
            if (i23 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zMo14941v = composerMo14944y.mo14941v(jMo15284e111111118) | z2;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14941v) {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = motionScene.mo24097m("default");
                composerMo14944y.mo14902E(objMo14909L2);
            }
            transition = (Transition) objMo14909L2;
            long jMo15284e111111119 = mutableLongState1110.mo15284e();
            if (i23 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            zMo14941v2 = composerMo14944y.mo14941v(jMo15284e111111119) | z3;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14941v2) {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                if (transition != null) {
                    strMo24266a = "start";
                } else {
                    strMo24266a = "start";
                }
                objMo14909L3 = motionScene.mo24096g(strMo24266a);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            constraintSet = (ConstraintSet) objMo14909L3;
            long jMo15284e1111111110 = mutableLongState1110.mo15284e();
            if (i23 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1111111110) | z4;
            Object objMo14909L11111 = composerMo14944y.mo14909L();
            if (zMo14941v3) {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            } else {
                if (transition != null) {
                    strMo24267b = TtmlNode.END;
                } else {
                    strMo24267b = TtmlNode.END;
                }
                motionScene2 = motionScene;
                objMo24096g = motionScene2.mo24096g(strMo24267b);
                composerMo14944y.mo14902E(objMo24096g);
            }
            ConstraintSet constraintSet1112 = (ConstraintSet) objMo24096g;
            if (constraintSet != null) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier1114 = modifier3;
                final Function0 function1113 = function1;
                final int i21111116 = iM24056a;
                final int i21111117 = i22;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24206b(Composer composer3, int i21111118) {
                        MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier1114, function1113, i21111116, i21111117, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m24206b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
                return;
            }
            return;
        }
        if (i26 != 0) {
            modifier3 = Modifier.INSTANCE;
        } else {
            modifier3 = modifier2;
        }
        if (i9 != 0) {
            function1 = null;
        } else {
            function1 = function0;
        }
        if (i11 != 0) {
            iM24056a = DebugFlags.INSTANCE.m24056a();
        } else {
            iM24056a = i12;
        }
        if (i14 != 0) {
            i22 = 257;
        } else {
            i22 = i15;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1132252061, i8, i20, "androidx.constraintlayout.compose.MotionLayoutCore (MotionLayout.kt:431)");
        }
        objMo14909L = composerMo14944y.mo14909L();
        companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotLongStateKt.m15800a(0L);
            composerMo14944y.mo14902E(objMo14909L);
        }
        MutableLongState mutableLongState1111 = (MutableLongState) objMo14909L;
        long jMo15284e1111111111 = mutableLongState1111.mo15284e();
        i23 = i8 & 14;
        if (i23 == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        zMo14941v = composerMo14944y.mo14941v(jMo15284e1111111111) | z2;
        objMo14909L2 = composerMo14944y.mo14909L();
        if (zMo14941v) {
            objMo14909L2 = motionScene.mo24097m("default");
            composerMo14944y.mo14902E(objMo14909L2);
        } else {
            objMo14909L2 = motionScene.mo24097m("default");
            composerMo14944y.mo14902E(objMo14909L2);
        }
        transition = (Transition) objMo14909L2;
        long jMo15284e1111111112 = mutableLongState1111.mo15284e();
        if (i23 == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        zMo14941v2 = composerMo14944y.mo14941v(jMo15284e1111111112) | z3;
        objMo14909L3 = composerMo14944y.mo14909L();
        if (zMo14941v2) {
            if (transition != null) {
                strMo24266a = "start";
            } else {
                strMo24266a = "start";
            }
            objMo14909L3 = motionScene.mo24096g(strMo24266a);
            composerMo14944y.mo14902E(objMo14909L3);
        } else {
            if (transition != null) {
                strMo24266a = "start";
            } else {
                strMo24266a = "start";
            }
            objMo14909L3 = motionScene.mo24096g(strMo24266a);
            composerMo14944y.mo14902E(objMo14909L3);
        }
        constraintSet = (ConstraintSet) objMo14909L3;
        long jMo15284e1111111113 = mutableLongState1111.mo15284e();
        if (i23 == 4) {
            z4 = true;
        } else {
            z4 = false;
        }
        zMo14941v3 = composerMo14944y.mo14941v(jMo15284e1111111113) | z4;
        Object objMo14909L11112 = composerMo14944y.mo14909L();
        if (zMo14941v3) {
            if (transition != null) {
                strMo24267b = TtmlNode.END;
            } else {
                strMo24267b = TtmlNode.END;
            }
            motionScene2 = motionScene;
            objMo24096g = motionScene2.mo24096g(strMo24267b);
            composerMo14944y.mo14902E(objMo24096g);
        } else {
            if (transition != null) {
                strMo24267b = TtmlNode.END;
            } else {
                strMo24267b = TtmlNode.END;
            }
            motionScene2 = motionScene;
            objMo24096g = motionScene2.mo24096g(strMo24267b);
            composerMo14944y.mo14902E(objMo24096g);
        }
        ConstraintSet constraintSet1113 = (ConstraintSet) objMo24096g;
        if (constraintSet != null) {
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier1115 = modifier3;
            final Function0 function1114 = function1;
            final int i21111118 = iM24056a;
            final int i21111119 = i22;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24206b(Composer composer3, int i211111110) {
                    MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier1115, function1114, i21111118, i21111119, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24206b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
            return;
        }
        return;
        scopeUpdateScopeMo14898A2 = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A2 != null) {
            scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24209b(Composer composer3, int i31) {
                    MotionLayoutKt.m24186c(motionScene, str, animationSpec, modifier4, function2, i24, i25, mutableState, ref, invalidationStrategy, function3, composer3, RecomposeScopeImplKt.m15433a(i5 | 1), RecomposeScopeImplKt.m15433a(i6), i7);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24209b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final ConstraintSet m24187d(MutableState mutableState) {
        return (ConstraintSet) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m24188e(MutableState mutableState, ConstraintSet constraintSet) {
        mutableState.setValue(constraintSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final ConstraintSet m24189f(MutableState mutableState) {
        return (ConstraintSet) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m24190g(MutableState mutableState, ConstraintSet constraintSet) {
        mutableState.setValue(constraintSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m24191h(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m24192i(MutableState mutableState, boolean z2) {
        mutableState.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: j */
    public static final void m24193j(final MutableFloatState mutableFloatState, final LayoutInformationReceiver layoutInformationReceiver, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1501096015);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(mutableFloatState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composerMo14944y.mo14935p(layoutInformationReceiver) : composerMo14944y.mo14911N(layoutInformationReceiver) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1501096015, i4, -1, "androidx.constraintlayout.compose.UpdateWithForcedIfNoUserChange (MotionLayout.kt:1011)");
            }
            if (layoutInformationReceiver == null) {
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$UpdateWithForcedIfNoUserChange$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24214b(Composer composer2, int i5) {
                            MotionLayoutKt.m24193j(mutableFloatState, layoutInformationReceiver, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m24214b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                    return;
                }
                return;
            }
            float fMo15227c = mutableFloatState.mo15227c();
            float forcedProgress = layoutInformationReceiver.getForcedProgress();
            Object objMo14909L = composerMo14944y.mo14909L();
            Object obj = objMo14909L;
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                Ref ref = new Ref();
                ref.m20724b(Float.valueOf(fMo15227c));
                composerMo14944y.mo14902E(ref);
                obj = ref;
            }
            Ref ref2 = (Ref) obj;
            if (Float.isNaN(forcedProgress) || !Intrinsics.m151737c((Float) ref2.getValue(), fMo15227c)) {
                layoutInformationReceiver.mo24093p();
            } else {
                mutableFloatState.mo15325o(forcedProgress);
            }
            ref2.m20724b(Float.valueOf(fMo15227c));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A2 = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A2 != null) {
            scopeUpdateScopeMo14898A2.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$UpdateWithForcedIfNoUserChange$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24215b(Composer composer2, int i5) {
                    MotionLayoutKt.m24193j(mutableFloatState, layoutInformationReceiver, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m24215b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: q */
    public static final MutableFloatState m24200q(float f3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1721363510, i3, -1, "androidx.constraintlayout.compose.createAndUpdateMotionProgress (MotionLayout.kt:1038)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = PrimitiveSnapshotStateKt.m15370a(f3);
            composer.mo14902E(objMo14909L);
        }
        MutableFloatState mutableFloatState = (MutableFloatState) objMo14909L;
        Object objMo14909L2 = composer.mo14909L();
        Object obj = objMo14909L2;
        if (objMo14909L2 == companion.m14946a()) {
            kotlin.jvm.internal.Ref.FloatRef floatRef = new kotlin.jvm.internal.Ref.FloatRef();
            floatRef.f175966b = f3;
            composer.mo14902E(floatRef);
            obj = floatRef;
        }
        kotlin.jvm.internal.Ref.FloatRef floatRef2 = (kotlin.jvm.internal.Ref.FloatRef) obj;
        if (floatRef2.f175966b != f3) {
            floatRef2.f175966b = f3;
            mutableFloatState.mo15325o(f3);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return mutableFloatState;
    }

    /* JADX INFO: renamed from: r */
    public static final Modifier m24201r(Modifier modifier, final MotionMeasurer motionMeasurer, float f3, final boolean z2, final boolean z3, final boolean z4) {
        if (!Float.isNaN(f3)) {
            modifier = ScaleKt.m17166a(modifier, f3);
        }
        return (z2 || z4 || z3) ? DrawModifierKt.m17138b(modifier, new Function1<DrawScope, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$motionDebug$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m24216b(DrawScope drawScope) {
                motionMeasurer.m24232B(drawScope, z2, z3, z4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m24216b((DrawScope) obj);
                return Unit.f175455a;
            }
        }) : modifier;
    }

    /* JADX INFO: renamed from: s */
    public static final MeasurePolicy m24202s(final androidx.compose.runtime.State state, final Ref ref, final ConstraintSet constraintSet, final ConstraintSet constraintSet2, final TransitionImpl transitionImpl, final MutableFloatState mutableFloatState, final MotionMeasurer motionMeasurer, final int i3, final InvalidationStrategy invalidationStrategy) {
        return new MeasurePolicy() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$motionLayoutMeasurePolicy$1
            @Override // androidx.compose.p005ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: a */
            public final MeasureResult mo2693a(MeasureScope measureScope, final List list, long j3) {
                state.getValue();
                MotionMeasurer motionMeasurer2 = motionMeasurer;
                LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                ConstraintSet constraintSet3 = constraintSet;
                ConstraintSet constraintSet4 = constraintSet2;
                TransitionImpl transitionImpl2 = transitionImpl;
                int i4 = i3;
                float fMo15227c = mutableFloatState.mo15227c();
                CompositionSource compositionSource = (CompositionSource) ref.getValue();
                if (compositionSource == null) {
                    compositionSource = CompositionSource.Unknown;
                }
                long jM24236K = motionMeasurer2.m24236K(j3, layoutDirection, constraintSet3, constraintSet4, transitionImpl2, list, i4, fMo15227c, compositionSource, invalidationStrategy.getShouldInvalidate());
                ref.m20724b(CompositionSource.Unknown);
                int iM23637g = IntSize.m23637g(jM24236K);
                int iM23636f = IntSize.m23636f(jM24236K);
                final MotionMeasurer motionMeasurer3 = motionMeasurer;
                return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.constraintlayout.compose.MotionLayoutKt$motionLayoutMeasurePolicy$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24217b(Placeable.PlacementScope placementScope) {
                        motionMeasurer3.m24130w(placementScope, list);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m24217b((Placeable.PlacementScope) obj);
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
