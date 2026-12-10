package androidx.compose.animation.core;

import androidx.annotation.RestrictTo;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14128u3;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0005}~\u007f\u0080\u0001B1\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0010\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\u0012J'\u0010$\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\u001a2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u001a2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b)\u0010(J)\u0010,\u001a\u00020\u001a2\u0018\u0010+\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b,\u0010-J)\u0010.\u001a\u00020\u00102\u0018\u0010+\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u0010\u0001\u001a\u00020\u00102\u0006\u0010\"\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0001\u00100J\u0017\u00101\u001a\u00020\u00102\u0006\u0010\"\u001a\u00028\u0000H\u0001¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\rH\u0000¢\u0006\u0004\b3\u0010\u001fJ\u0017\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0015H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0010H\u0000¢\u0006\u0004\b;\u0010\u0012J\u000f\u0010<\u001a\u00020\u0010H\u0000¢\u0006\u0004\b<\u0010\u0012J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010>J)\u0010A\u001a\u00020\u00102\u0018\u0010@\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030?R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010I\u001a\u0004\bJ\u0010>R+\u0010\"\u001a\u00028\u00002\u0006\u0010K\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u00100R7\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000P2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000P8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010L\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR+\u0010Y\u001a\u00020\r2\u0006\u0010K\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010V\u001a\u0004\bW\u0010\u000f\"\u0004\bX\u0010\u001fR+\u0010\\\u001a\u00020\r2\u0006\u0010K\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010V\u001a\u0004\bZ\u0010\u000f\"\u0004\b[\u0010\u001fR+\u0010b\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010L\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR,\u0010f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u00000c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u001e\u0010h\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010eR+\u0010k\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020\u001a8G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010L\u001a\u0004\bi\u0010_\"\u0004\bj\u0010aR\"\u0010n\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bl\u00106\u001a\u0004\bl\u0010\u000f\"\u0004\bm\u0010\u001fR\u001b\u0010q\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010o\u001a\u0004\bp\u0010\u000fR\u0011\u0010r\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bd\u0010NR\u0011\u0010t\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\bs\u0010_R$\u0010#\u001a\u00020\r2\u0006\u0010u\u001a\u00020\r8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bv\u0010\u000f\"\u0004\bw\u0010\u001fR)\u0010z\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u00000x8F¢\u0006\u0006\u001a\u0004\b]\u0010yR\u001a\u0010|\u001a\u00020\u001a8GX\u0087\u0004¢\u0006\f\u0012\u0004\b{\u0010\u0012\u001a\u0004\bg\u0010_¨\u0006\u0081\u0001"}, m150671d2 = {"Landroidx/compose/animation/core/Transition;", "S", "", "Landroidx/compose/animation/core/TransitionState;", "transitionState", "parentTransition", "", "label", "<init>", "(Landroidx/compose/animation/core/TransitionState;Landroidx/compose/animation/core/Transition;Ljava/lang/String;)V", "(Landroidx/compose/animation/core/TransitionState;Ljava/lang/String;)V", "initialState", "(Ljava/lang/Object;Ljava/lang/String;)V", "", "f", "()J", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()V", "w", "frameTimeNanos", "", "durationScale", "y", "(JF)V", "scaledPlayTimeNanos", "", "scaleToEnd", "z", "(JZ)V", "B", "(J)V", "x", "A", "targetState", "playTimeNanos", "H", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "transition", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/Transition;)Z", "E", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "animation", "c", "(Landroidx/compose/animation/core/Transition$TransitionAnimationState;)Z", "D", "(Landroidx/compose/animation/core/Transition$TransitionAnimationState;)V", "(Ljava/lang/Object;)V", "e", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "I", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "animationState", "J", "(Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;)V", "fraction", "F", "(F)V", "g", "R", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "deferredAnimation", "C", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;)V", "a", "Landroidx/compose/animation/core/TransitionState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/Transition;", "m", "()Landroidx/compose/animation/core/Transition;", "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "<set-?>", "Landroidx/compose/runtime/MutableState;", CampaignEx.JSON_KEY_AD_Q, "()Ljava/lang/Object;", "O", "Landroidx/compose/animation/core/Transition$Segment;", "o", "()Landroidx/compose/animation/core/Transition$Segment;", "M", "(Landroidx/compose/animation/core/Transition$Segment;)V", C14128u3.f103866i, "Landroidx/compose/runtime/MutableLongState;", "t", "Q", "_playTimeNanos", TtmlNode.TAG_P, "N", "startTimeNanos", "h", "s", "()Z", "P", "(Z)V", "updateChildrenNeeded", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "i", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_animations", "j", "_transitions", "v", "L", "isSeeking", "l", "setLastSeekedTimeNanos$animation_core_release", "lastSeekedTimeNanos", "Landroidx/compose/runtime/State;", "r", "totalDurationNanos", "currentState", "u", "isRunning", "value", C13832nb.f102296q, "K", "", "()Ljava/util/List;", "animations", "getHasInitialValueAnimations$annotations", "hasInitialValueAnimations", "DeferredAnimation", "Segment", "SegmentImpl", "TransitionAnimationState", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class Transition<S> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TransitionState transitionState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Transition parentTransition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState targetState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState segment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableLongState _playTimeNanos;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableLongState startTimeNanos;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableState updateChildrenNeeded;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final SnapshotStateList _animations;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final SnapshotStateList _transitions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState isSeeking;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private long lastSeekedTimeNanos;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final State totalDurationNanos;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001)B%\b\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ[\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00142#\u0010\u000f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000b¢\u0006\u0002\b\u000e2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R{\u0010(\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"2.\u0010#\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b\u001d\u0010&\"\u0004\b$\u0010'¨\u0006*"}, m150671d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationVector;", "V", "", "Landroidx/compose/animation/core/TwoWayConverter;", "typeConverter", "", "label", "<init>", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;)V", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "Landroidx/compose/runtime/State;", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/State;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Landroidx/compose/animation/core/TwoWayConverter;", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "Landroidx/compose/animation/core/Transition;", "<set-?>", "c", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", "(Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;)V", "data", "DeferredAnimationData", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @RestrictTo
    @SourceDebugExtension
    public final class DeferredAnimation<T, V extends AnimationVector> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final TwoWayConverter typeConverter;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final MutableState data = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004Bm\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b\u0012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0015\u0010\u0016R-\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR?\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R=\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u0014\u0010&\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m150671d2 = {"Landroidx/compose/animation/core/Transition$DeferredAnimation$DeferredAnimationData;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "Landroidx/compose/animation/core/Transition;", "animation", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "<init>", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/core/Transition$TransitionAnimationState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", C14128u3.f103866i, "", TtmlNode.TAG_P, "(Landroidx/compose/animation/core/Transition$Segment;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "h", "()Landroidx/compose/animation/core/Transition$TransitionAnimationState;", "c", "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", C13832nb.f102296q, "(Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_K, "m", "getValue", "()Ljava/lang/Object;", "value", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public final class DeferredAnimationData<T, V extends AnimationVector> implements State<T> {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final TransitionAnimationState animation;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private Function1 transitionSpec;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private Function1 targetValueByState;

            public DeferredAnimationData(TransitionAnimationState transitionAnimationState, Function1 function1, Function1 function2) {
                this.animation = transitionAnimationState;
                this.transitionSpec = function1;
                this.targetValueByState = function2;
            }

            @Override // androidx.compose.runtime.State
            public Object getValue() {
                m3628p(Transition.this.m3610o());
                return this.animation.getValue();
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final TransitionAnimationState getAnimation() {
                return this.animation;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final Function1 getTargetValueByState() {
                return this.targetValueByState;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final Function1 getTransitionSpec() {
                return this.transitionSpec;
            }

            /* JADX INFO: renamed from: m */
            public final void m3626m(Function1 function1) {
                this.targetValueByState = function1;
            }

            /* JADX INFO: renamed from: n */
            public final void m3627n(Function1 function1) {
                this.transitionSpec = function1;
            }

            /* JADX INFO: renamed from: p */
            public final void m3628p(Segment segment) {
                Object objInvoke = this.targetValueByState.invoke(segment.getTargetState());
                if (!Transition.this.m3615v()) {
                    this.animation.m3642L(objInvoke, (FiniteAnimationSpec) this.transitionSpec.invoke(segment));
                } else {
                    this.animation.m3640J(this.targetValueByState.invoke(segment.getInitialState()), objInvoke, (FiniteAnimationSpec) this.transitionSpec.invoke(segment));
                }
            }
        }

        public DeferredAnimation(TwoWayConverter twoWayConverter, String str) {
            this.typeConverter = twoWayConverter;
            this.label = str;
        }

        /* JADX INFO: renamed from: a */
        public final State m3619a(Function1 transitionSpec, Function1 targetValueByState) {
            DeferredAnimationData deferredAnimationDataM3620b = m3620b();
            if (deferredAnimationDataM3620b == null) {
                Transition transition = Transition.this;
                deferredAnimationDataM3620b = new DeferredAnimationData(new TransitionAnimationState(targetValueByState.invoke(transition.m3604i()), AnimationStateKt.m3278i(this.typeConverter, targetValueByState.invoke(Transition.this.m3604i())), this.typeConverter, this.label), transitionSpec, targetValueByState);
                Transition transition2 = Transition.this;
                m3621c(deferredAnimationDataM3620b);
                transition2.m3599c(deferredAnimationDataM3620b.getAnimation());
            }
            Transition transition3 = Transition.this;
            deferredAnimationDataM3620b.m3626m(targetValueByState);
            deferredAnimationDataM3620b.m3627n(transitionSpec);
            deferredAnimationDataM3620b.m3628p(transition3.m3610o());
            return deferredAnimationDataM3620b;
        }

        /* JADX INFO: renamed from: b */
        public final DeferredAnimationData m3620b() {
            return (DeferredAnimationData) this.data.getValue();
        }

        /* JADX INFO: renamed from: c */
        public final void m3621c(DeferredAnimationData deferredAnimationData) {
            this.data.setValue(deferredAnimationData);
        }

        /* JADX INFO: renamed from: d */
        public final void m3622d() {
            DeferredAnimationData deferredAnimationDataM3620b = m3620b();
            if (deferredAnimationDataM3620b != null) {
                Transition transition = Transition.this;
                deferredAnimationDataM3620b.getAnimation().m3640J(deferredAnimationDataM3620b.getTargetValueByState().invoke(transition.m3610o().getInitialState()), deferredAnimationDataM3620b.getTargetValueByState().invoke(transition.m3610o().getTargetState()), (FiniteAnimationSpec) deferredAnimationDataM3620b.getTransitionSpec().invoke(transition.m3610o()));
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0005\u001a\u00020\u0004*\u00028\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, m150671d2 = {"Landroidx/compose/animation/core/Transition$Segment;", "S", "", "targetState", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", "initialState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Segment<S> {

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: a */
        boolean mo2716a(Object obj, Object obj2);

        /* JADX INFO: renamed from: b */
        Object getTargetState();

        /* JADX INFO: renamed from: d */
        Object getInitialState();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/animation/core/Transition$SegmentImpl;", "S", "Landroidx/compose/animation/core/Transition$Segment;", "initialState", "targetState", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class SegmentImpl<S> implements Segment<S> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object initialState;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Object targetState;

        public SegmentImpl(Object obj, Object obj2) {
            this.initialState = obj;
            this.targetState = obj2;
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean mo2716a(Object obj, Object obj2) {
            return AbstractC0566l.m3759a(this, obj, obj2);
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        /* JADX INFO: renamed from: b, reason: from getter */
        public Object getTargetState() {
            return this.targetState;
        }

        @Override // androidx.compose.animation.core.Transition.Segment
        /* JADX INFO: renamed from: d, reason: from getter */
        public Object getInitialState() {
            return this.initialState;
        }

        public boolean equals(Object other) {
            if (other instanceof Segment) {
                Segment segment = (Segment) other;
                if (Intrinsics.m151739e(getInitialState(), segment.getInitialState()) && Intrinsics.m151739e(getTargetState(), segment.getTargetState())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Object initialState = getInitialState();
            int iHashCode = (initialState != null ? initialState.hashCode() : 0) * 31;
            Object targetState = getTargetState();
            return iHashCode + (targetState != null ? targetState.hashCode() : 0);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b+\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0000¢\u0006\u0004\b$\u0010\u001aJ\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020\u000f2\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b,\u0010-R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010&R+\u0010'\u001a\u00028\u00012\u0006\u00105\u001a\u00028\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00010<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R7\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(2\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00010(8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u00107\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DRC\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020E2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020E8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u00107\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010P\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010#R$\u0010S\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR+\u0010X\u001a\u00020\r2\u0006\u00105\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bF\u00107\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010]\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010\u001fR\u0016\u0010`\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R+\u0010c\u001a\u00028\u00012\u0006\u00105\u001a\u00028\u00018V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bM\u00107\u001a\u0004\ba\u00109\"\u0004\bb\u0010;R\u0016\u0010f\u001a\u00028\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR+\u0010j\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00128@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010g\u001a\u0004\b^\u0010h\"\u0004\bi\u0010\u0018R\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010_R\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010n¨\u0006p"}, m150671d2 = {"Landroidx/compose/animation/core/Transition$TransitionAnimationState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/runtime/State;", "initialValue", "initialVelocityVector", "Landroidx/compose/animation/core/TwoWayConverter;", "typeConverter", "", "label", "<init>", "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;)V", "", "isInterrupted", "", "H", "(Ljava/lang/Object;Z)V", "", "playTimeNanos", "scaleToEnd", "v", "(JZ)V", "y", "(J)V", "K", "()V", "w", "", "fraction", "x", "(F)V", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "animationState", "D", "(Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;)V", "h", "toString", "()Ljava/lang/String;", "targetValue", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "animationSpec", "L", "(Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "J", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/TwoWayConverter;", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "c", "Ljava/lang/String;", "getLabel", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", "s", "()Ljava/lang/Object;", "F", "(Ljava/lang/Object;)V", "Landroidx/compose/animation/core/SpringSpec;", "f", "Landroidx/compose/animation/core/SpringSpec;", "defaultSpring", "g", "l", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "A", "(Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "Landroidx/compose/animation/core/TargetBasedAnimation;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/animation/core/TargetBasedAnimation;", "z", "(Landroidx/compose/animation/core/TargetBasedAnimation;)V", "animation", "i", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", C13832nb.f102296q, "()Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "setInitialValueState$animation_core_release", "initialValueState", "j", "Landroidx/compose/animation/core/TargetBasedAnimation;", "initialValueAnimation", "u", "()Z", "C", "(Z)V", "isFinished", "Landroidx/compose/runtime/MutableFloatState;", TtmlNode.TAG_P, "()F", "E", "resetSnapValue", "m", "Z", "useOnlyInitialValue", "getValue", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "value", "o", "Landroidx/compose/animation/core/AnimationVector;", "velocityVector", "Landroidx/compose/runtime/MutableLongState;", "()J", "B", "durationNanos", CampaignEx.JSON_KEY_AD_Q, "isSeeking", "r", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "interruptionSpec", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Stable
    @SourceDebugExtension
    public final class TransitionAnimationState<T, V extends AnimationVector> implements State<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final TwoWayConverter typeConverter;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final MutableState targetValue;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final SpringSpec defaultSpring;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final MutableState animationSpec;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final MutableState animation;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private SeekableTransitionState.SeekingAnimationState initialValueState;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private TargetBasedAnimation initialValueAnimation;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private final MutableState isFinished;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final MutableFloatState resetSnapValue;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private boolean useOnlyInitialValue;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private final MutableState value;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private AnimationVector velocityVector;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private final MutableLongState durationNanos;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private boolean isSeeking;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private final FiniteAnimationSpec interruptionSpec;

        public TransitionAnimationState(Object obj, AnimationVector animationVector, TwoWayConverter twoWayConverter, String str) {
            Object objInvoke;
            this.typeConverter = twoWayConverter;
            this.label = str;
            this.targetValue = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
            SpringSpec springSpecM3256l = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
            this.defaultSpring = springSpecM3256l;
            this.animationSpec = SnapshotStateKt__SnapshotStateKt.m15856e(springSpecM3256l, null, 2, null);
            this.animation = SnapshotStateKt__SnapshotStateKt.m15856e(new TargetBasedAnimation(m3645l(), twoWayConverter, obj, m3633s(), animationVector), null, 2, null);
            this.isFinished = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);
            this.resetSnapValue = PrimitiveSnapshotStateKt.m15370a(-1.0f);
            this.value = SnapshotStateKt__SnapshotStateKt.m15856e(obj, null, 2, null);
            this.velocityVector = animationVector;
            this.durationNanos = SnapshotLongStateKt.m15800a(m3644k().getDurationNanos());
            Float f3 = (Float) VisibilityThresholdsKt.m3752h().get(twoWayConverter);
            if (f3 != null) {
                float fFloatValue = f3.floatValue();
                AnimationVector animationVector2 = (AnimationVector) twoWayConverter.getConvertToVector().invoke(obj);
                int iMo3281b = animationVector2.getSize();
                for (int i3 = 0; i3 < iMo3281b; i3++) {
                    animationVector2.mo3284e(i3, fFloatValue);
                }
                objInvoke = this.typeConverter.getConvertFromVector().invoke(animationVector2);
            } else {
                objInvoke = null;
            }
            this.interruptionSpec = AnimationSpecKt.m3256l(0.0f, 0.0f, objInvoke, 3, null);
        }

        /* JADX INFO: renamed from: A */
        private final void m3629A(FiniteAnimationSpec finiteAnimationSpec) {
            this.animationSpec.setValue(finiteAnimationSpec);
        }

        /* JADX INFO: renamed from: F */
        private final void m3630F(Object obj) {
            this.targetValue.setValue(obj);
        }

        /* JADX INFO: renamed from: H */
        private final void m3631H(Object initialValue, boolean isInterrupted) {
            TargetBasedAnimation targetBasedAnimation = this.initialValueAnimation;
            if (Intrinsics.m151739e(targetBasedAnimation != null ? targetBasedAnimation.getMutableTargetValue() : null, m3633s())) {
                m3634z(new TargetBasedAnimation(this.interruptionSpec, this.typeConverter, initialValue, initialValue, AnimationVectorsKt.m3302g(this.velocityVector)));
                this.useOnlyInitialValue = true;
                m3635B(m3644k().getDurationNanos());
                return;
            }
            AnimationSpec animationSpecM3645l = (!isInterrupted || this.isSeeking || (m3645l() instanceof SpringSpec)) ? m3645l() : this.interruptionSpec;
            if (Transition.this.m3609n() > 0) {
                animationSpecM3645l = AnimationSpecKt.m3247c(animationSpecM3645l, Transition.this.m3609n());
            }
            m3634z(new TargetBasedAnimation(animationSpecM3645l, this.typeConverter, initialValue, m3633s(), this.velocityVector));
            m3635B(m3644k().getDurationNanos());
            this.useOnlyInitialValue = false;
            Transition.this.m3583w();
        }

        /* JADX INFO: renamed from: I */
        static /* synthetic */ void m3632I(TransitionAnimationState transitionAnimationState, Object obj, boolean z2, int i3, Object obj2) {
            if ((i3 & 1) != 0) {
                obj = transitionAnimationState.getValue();
            }
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            transitionAnimationState.m3631H(obj, z2);
        }

        /* JADX INFO: renamed from: s */
        private final Object m3633s() {
            return this.targetValue.getValue();
        }

        /* JADX INFO: renamed from: z */
        private final void m3634z(TargetBasedAnimation targetBasedAnimation) {
            this.animation.setValue(targetBasedAnimation);
        }

        /* JADX INFO: renamed from: B */
        public final void m3635B(long j3) {
            this.durationNanos.mo15329r(j3);
        }

        /* JADX INFO: renamed from: C */
        public final void m3636C(boolean z2) {
            this.isFinished.setValue(Boolean.valueOf(z2));
        }

        /* JADX INFO: renamed from: D */
        public final void m3637D(SeekableTransitionState.SeekingAnimationState animationState) {
            if (!Intrinsics.m151739e(m3644k().getMutableTargetValue(), m3644k().getMutableInitialValue())) {
                this.initialValueAnimation = m3644k();
                this.initialValueState = animationState;
            }
            m3634z(new TargetBasedAnimation(this.interruptionSpec, this.typeConverter, getValue(), getValue(), AnimationVectorsKt.m3302g(this.velocityVector)));
            m3635B(m3644k().getDurationNanos());
            this.useOnlyInitialValue = true;
        }

        /* JADX INFO: renamed from: E */
        public final void m3638E(float f3) {
            this.resetSnapValue.mo15325o(f3);
        }

        /* JADX INFO: renamed from: G */
        public void m3639G(Object obj) {
            this.value.setValue(obj);
        }

        /* JADX INFO: renamed from: J */
        public final void m3640J(Object initialValue, Object targetValue, FiniteAnimationSpec animationSpec) {
            m3630F(targetValue);
            m3629A(animationSpec);
            if (Intrinsics.m151739e(m3644k().getMutableInitialValue(), initialValue) && Intrinsics.m151739e(m3644k().getMutableTargetValue(), targetValue)) {
                return;
            }
            m3632I(this, initialValue, false, 2, null);
        }

        /* JADX INFO: renamed from: K */
        public final void m3641K() {
            TargetBasedAnimation targetBasedAnimation;
            SeekableTransitionState.SeekingAnimationState seekingAnimationState = this.initialValueState;
            if (seekingAnimationState == null || (targetBasedAnimation = this.initialValueAnimation) == null) {
                return;
            }
            long jE = MathKt.m151832e(seekingAnimationState.getDurationNanos() * ((double) seekingAnimationState.getValue()));
            Object objMo3220e = targetBasedAnimation.mo3220e(jE);
            if (this.useOnlyInitialValue) {
                m3644k().m3573k(objMo3220e);
            }
            m3644k().m3572j(objMo3220e);
            m3635B(m3644k().getDurationNanos());
            if (m3648p() == -2.0f || this.useOnlyInitialValue) {
                m3639G(objMo3220e);
            } else {
                m3653y(Transition.this.m3609n());
            }
            if (jE < seekingAnimationState.getDurationNanos()) {
                seekingAnimationState.m3499k(false);
            } else {
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
        }

        /* JADX INFO: renamed from: L */
        public final void m3642L(Object targetValue, FiniteAnimationSpec animationSpec) {
            if (this.useOnlyInitialValue) {
                TargetBasedAnimation targetBasedAnimation = this.initialValueAnimation;
                if (Intrinsics.m151739e(targetValue, targetBasedAnimation != null ? targetBasedAnimation.getMutableTargetValue() : null)) {
                    return;
                }
            }
            if (Intrinsics.m151739e(m3633s(), targetValue) && m3648p() == -1.0f) {
                return;
            }
            m3630F(targetValue);
            m3629A(animationSpec);
            m3631H(m3648p() == -3.0f ? targetValue : getValue(), !m3649u());
            m3636C(m3648p() == -3.0f);
            if (m3648p() >= 0.0f) {
                m3639G(m3644k().mo3220e((long) (m3644k().getDurationNanos() * m3648p())));
            } else if (m3648p() == -3.0f) {
                m3639G(targetValue);
            }
            this.useOnlyInitialValue = false;
            m3638E(-1.0f);
        }

        @Override // androidx.compose.runtime.State
        public Object getValue() {
            return this.value.getValue();
        }

        /* JADX INFO: renamed from: h */
        public final void m3643h() {
            this.initialValueAnimation = null;
            this.initialValueState = null;
            this.useOnlyInitialValue = false;
        }

        /* JADX INFO: renamed from: k */
        public final TargetBasedAnimation m3644k() {
            return (TargetBasedAnimation) this.animation.getValue();
        }

        /* JADX INFO: renamed from: l */
        public final FiniteAnimationSpec m3645l() {
            return (FiniteAnimationSpec) this.animationSpec.getValue();
        }

        /* JADX INFO: renamed from: m */
        public final long m3646m() {
            return this.durationNanos.mo15284e();
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final SeekableTransitionState.SeekingAnimationState getInitialValueState() {
            return this.initialValueState;
        }

        /* JADX INFO: renamed from: p */
        public final float m3648p() {
            return this.resetSnapValue.mo15227c();
        }

        public String toString() {
            return "current value: " + getValue() + ", target: " + m3633s() + ", spec: " + m3645l();
        }

        /* JADX INFO: renamed from: u */
        public final boolean m3649u() {
            return ((Boolean) this.isFinished.getValue()).booleanValue();
        }

        /* JADX INFO: renamed from: v */
        public final void m3650v(long playTimeNanos, boolean scaleToEnd) {
            if (scaleToEnd) {
                playTimeNanos = m3644k().getDurationNanos();
            }
            m3639G(m3644k().mo3220e(playTimeNanos));
            this.velocityVector = m3644k().mo3222g(playTimeNanos);
            if (m3644k().mo3217b(playTimeNanos)) {
                m3636C(true);
            }
        }

        /* JADX INFO: renamed from: w */
        public final void m3651w() {
            m3638E(-2.0f);
        }

        /* JADX INFO: renamed from: x */
        public final void m3652x(float fraction) {
            if (fraction != -4.0f && fraction != -5.0f) {
                m3638E(fraction);
                return;
            }
            TargetBasedAnimation targetBasedAnimation = this.initialValueAnimation;
            if (targetBasedAnimation != null) {
                m3644k().m3572j(targetBasedAnimation.getMutableTargetValue());
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
            Object objM3571i = fraction == -4.0f ? m3644k().getMutableInitialValue() : m3644k().getMutableTargetValue();
            m3644k().m3572j(objM3571i);
            m3644k().m3573k(objM3571i);
            m3639G(objM3571i);
            m3635B(m3644k().getDurationNanos());
        }

        /* JADX INFO: renamed from: y */
        public final void m3653y(long playTimeNanos) {
            if (m3648p() == -1.0f) {
                this.isSeeking = true;
                if (Intrinsics.m151739e(m3644k().getMutableTargetValue(), m3644k().getMutableInitialValue())) {
                    m3639G(m3644k().getMutableTargetValue());
                } else {
                    m3639G(m3644k().mo3220e(playTimeNanos));
                    this.velocityVector = m3644k().mo3222g(playTimeNanos);
                }
            }
        }
    }

    public Transition(TransitionState transitionState, Transition transition, String str) {
        this.transitionState = transitionState;
        this.parentTransition = transition;
        this.label = str;
        this.targetState = SnapshotStateKt__SnapshotStateKt.m15856e(m3604i(), null, 2, null);
        this.segment = SnapshotStateKt__SnapshotStateKt.m15856e(new SegmentImpl(m3604i(), m3604i()), null, 2, null);
        this._playTimeNanos = SnapshotLongStateKt.m15800a(0L);
        this.startTimeNanos = SnapshotLongStateKt.m15800a(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.updateChildrenNeeded = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this._animations = SnapshotStateKt.m15823f();
        this._transitions = SnapshotStateKt.m15823f();
        this.isSeeking = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.totalDurationNanos = SnapshotStateKt.m15822e(new Function0<Long>() { // from class: androidx.compose.animation.core.Transition$totalDurationNanos$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Long invoke() {
                return Long.valueOf(this.f5252g.m3580f());
            }
        });
        transitionState.mo3430f(this);
    }

    public Transition(TransitionState transitionState, String str) {
        this(transitionState, null, str);
    }

    public Transition(Object obj, String str) {
        this(new MutableTransitionState(obj), null, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G */
    private final void m3574G() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TransitionAnimationState) snapshotStateList.get(i3)).m3651w();
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((Transition) snapshotStateList2.get(i4)).m3574G();
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m3575M(Segment segment) {
        this.segment.setValue(segment);
    }

    /* JADX INFO: renamed from: P */
    private final void m3576P(boolean z2) {
        this.updateChildrenNeeded.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: Q */
    private final void m3577Q(long j3) {
        this._playTimeNanos.mo15329r(j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final long m3580f() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            jMax = Math.max(jMax, ((TransitionAnimationState) snapshotStateList.get(i3)).m3646m());
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            jMax = Math.max(jMax, ((Transition) snapshotStateList2.get(i4)).m3580f());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: s */
    private final boolean m3581s() {
        return ((Boolean) this.updateChildrenNeeded.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: t */
    private final long m3582t() {
        return this._playTimeNanos.mo15284e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public final void m3583w() {
        m3576P(true);
        if (m3615v()) {
            SnapshotStateList snapshotStateList = this._animations;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i3 = 0; i3 < size; i3++) {
                TransitionAnimationState transitionAnimationState = (TransitionAnimationState) snapshotStateList.get(i3);
                jMax = Math.max(jMax, transitionAnimationState.m3646m());
                transitionAnimationState.m3653y(this.lastSeekedTimeNanos);
            }
            m3576P(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final void m3584A() {
        m3595N(Long.MIN_VALUE);
        TransitionState transitionState = this.transitionState;
        if (transitionState instanceof MutableTransitionState) {
            transitionState.mo3429d(m3612q());
        }
        m3593K(0L);
        this.transitionState.m3684e(false);
        SnapshotStateList snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) snapshotStateList.get(i3)).m3584A();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m3585B(long frameTimeNanos) {
        m3595N(frameTimeNanos);
        this.transitionState.m3684e(true);
    }

    /* JADX INFO: renamed from: C */
    public final void m3586C(DeferredAnimation deferredAnimation) {
        TransitionAnimationState animation;
        DeferredAnimation.DeferredAnimationData deferredAnimationDataM3620b = deferredAnimation.m3620b();
        if (deferredAnimationDataM3620b == null || (animation = deferredAnimationDataM3620b.getAnimation()) == null) {
            return;
        }
        m3587D(animation);
    }

    /* JADX INFO: renamed from: D */
    public final void m3587D(TransitionAnimationState animation) {
        this._animations.remove(animation);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m3588E(Transition transition) {
        return this._transitions.remove(transition);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    public final void m3589F(float fraction) {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TransitionAnimationState) snapshotStateList.get(i3)).m3652x(fraction);
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((Transition) snapshotStateList2.get(i4)).m3589F(fraction);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public final void m3590H(Object initialState, Object targetState, long playTimeNanos) {
        m3595N(Long.MIN_VALUE);
        this.transitionState.m3684e(false);
        if (!m3615v() || !Intrinsics.m151739e(m3604i(), initialState) || !Intrinsics.m151739e(m3612q(), targetState)) {
            if (!Intrinsics.m151739e(m3604i(), initialState)) {
                TransitionState transitionState = this.transitionState;
                if (transitionState instanceof MutableTransitionState) {
                    transitionState.mo3429d(initialState);
                }
            }
            m3596O(targetState);
            m3594L(true);
            m3575M(new SegmentImpl(initialState, targetState));
        }
        SnapshotStateList snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Transition transition = (Transition) snapshotStateList.get(i3);
            Intrinsics.m151742h(transition, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (transition.m3615v()) {
                transition.m3590H(transition.m3604i(), transition.m3612q(), playTimeNanos);
            }
        }
        SnapshotStateList snapshotStateList2 = this._animations;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((TransitionAnimationState) snapshotStateList2.get(i4)).m3653y(playTimeNanos);
        }
        this.lastSeekedTimeNanos = playTimeNanos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public final void m3591I(long playTimeNanos) {
        if (m3611p() == Long.MIN_VALUE) {
            m3595N(playTimeNanos);
        }
        m3593K(playTimeNanos);
        m3576P(false);
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TransitionAnimationState) snapshotStateList.get(i3)).m3653y(playTimeNanos);
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Transition transition = (Transition) snapshotStateList2.get(i4);
            if (!Intrinsics.m151739e(transition.m3612q(), transition.m3604i())) {
                transition.m3591I(playTimeNanos);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public final void m3592J(SeekableTransitionState.SeekingAnimationState animationState) {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TransitionAnimationState) snapshotStateList.get(i3)).m3637D(animationState);
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((Transition) snapshotStateList2.get(i4)).m3592J(animationState);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m3593K(long j3) {
        if (this.parentTransition == null) {
            m3577Q(j3);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m3594L(boolean z2) {
        this.isSeeking.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: N */
    public final void m3595N(long j3) {
        this.startTimeNanos.mo15329r(j3);
    }

    /* JADX INFO: renamed from: O */
    public final void m3596O(Object obj) {
        this.targetState.setValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final void m3597R() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TransitionAnimationState) snapshotStateList.get(i3)).m3641K();
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((Transition) snapshotStateList2.get(i4)).m3597R();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m3598S(Object targetState) {
        if (Intrinsics.m151739e(m3612q(), targetState)) {
            return;
        }
        m3575M(new SegmentImpl(m3612q(), targetState));
        if (!Intrinsics.m151739e(m3604i(), m3612q())) {
            this.transitionState.mo3429d(m3612q());
        }
        m3596O(targetState);
        if (!m3614u()) {
            m3576P(true);
        }
        m3574G();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3599c(TransitionAnimationState animation) {
        return this._animations.add(animation);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3600d(Transition transition) {
        return this._transitions.add(transition);
    }

    /* JADX INFO: renamed from: e */
    public final void m3601e(final Object obj, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1493585151);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(obj) : composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(this) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1493585151, i4, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1211)");
            }
            if (m3615v()) {
                composerMo14944y.mo14936q(1823992347);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1822507602);
                m3598S(obj);
                if (!Intrinsics.m151739e(obj, m3604i()) || m3614u() || m3581s()) {
                    composerMo14944y.mo14936q(1822738893);
                    Object objMo14909L = composerMo14944y.mo14909L();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L = compositionScopedCoroutineScopeCanceller;
                    }
                    final CoroutineScope coroutineScopeM15187a = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    boolean zMo14911N = composerMo14944y.mo14911N(coroutineScopeM15187a);
                    int i5 = i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    boolean z2 = (i5 == 32) | zMo14911N;
                    Object objMo14909L2 = composerMo14944y.mo14909L();
                    if (z2 || objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.Transition$animateTo$1$1

                            /* JADX INFO: renamed from: androidx.compose.animation.core.Transition$animateTo$1$1$1 */
                            /* JADX INFO: loaded from: classes11.dex */
                            @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            @DebugMetadata(m151440c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", m151441f = "Transition.kt", m151442l = {1227}, m151443m = "invokeSuspend")
                            static final class C05491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                /* JADX INFO: renamed from: l */
                                float f5243l;

                                /* JADX INFO: renamed from: m */
                                int f5244m;

                                /* JADX INFO: renamed from: n */
                                private /* synthetic */ Object f5245n;

                                /* JADX INFO: renamed from: o */
                                final /* synthetic */ Transition f5246o;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C05491(Transition transition, Continuation continuation) {
                                    super(2, continuation);
                                    this.f5246o = transition;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    C05491 c05491 = new C05491(this.f5246o, continuation);
                                    c05491.f5245n = obj;
                                    return c05491;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                    return ((C05491) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    final float fM3560o;
                                    CoroutineScope coroutineScope;
                                    Object objF = IntrinsicsKt.m151432f();
                                    int i3 = this.f5244m;
                                    if (i3 == 0) {
                                        ResultKt.m150695b(obj);
                                        CoroutineScope coroutineScope2 = (CoroutineScope) this.f5245n;
                                        fM3560o = SuspendAnimationKt.m3560o(coroutineScope2.getCoroutineContext());
                                        coroutineScope = coroutineScope2;
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        fM3560o = this.f5243l;
                                        coroutineScope = (CoroutineScope) this.f5245n;
                                        ResultKt.m150695b(obj);
                                    }
                                    while (CoroutineScopeKt.m158415i(coroutineScope)) {
                                        final Transition transition = this.f5246o;
                                        Function1<Long, Unit> function1 = new Function1<Long, Unit>() { // from class: androidx.compose.animation.core.Transition.animateTo.1.1.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m3655b(long j3) {
                                                if (transition.m3615v()) {
                                                    return;
                                                }
                                                transition.m3617y(j3, fM3560o);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m3655b(((Number) obj2).longValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        this.f5245n = coroutineScope;
                                        this.f5243l = fM3560o;
                                        this.f5244m = 1;
                                        if (MonotonicFrameClockKt.m15291c(function1, this) == objF) {
                                            return objF;
                                        }
                                    }
                                    return Unit.f175455a;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                BuildersKt__Builders_commonKt.m158294d(coroutineScopeM15187a, null, CoroutineStart.UNDISPATCHED, new C05491(this, null), 1, null);
                                return new DisposableEffectResult() { // from class: androidx.compose.animation.core.Transition$animateTo$1$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15216a(coroutineScopeM15187a, this, (Function1) objMo14909L2, composerMo14944y, i5);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1823982427);
                    composerMo14944y.mo14933n();
                }
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.core.Transition$animateTo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3656b(Composer composer2, int i6) {
                    this.f5249g.m3601e(obj, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m3656b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m3602g() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((TransitionAnimationState) snapshotStateList.get(i3)).m3643h();
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((Transition) snapshotStateList2.get(i4)).m3602g();
        }
    }

    /* JADX INFO: renamed from: h */
    public final List m3603h() {
        return this._animations;
    }

    /* JADX INFO: renamed from: i */
    public final Object m3604i() {
        return this.transitionState.mo3427a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final boolean m3605j() {
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((TransitionAnimationState) snapshotStateList.get(i3)).getInitialValueState() != null) {
                return true;
            }
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            if (((Transition) snapshotStateList2.get(i4)).m3605j()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getLastSeekedTimeNanos() {
        return this.lastSeekedTimeNanos;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Transition getParentTransition() {
        return this.parentTransition;
    }

    /* JADX INFO: renamed from: n */
    public final long m3609n() {
        Transition transition = this.parentTransition;
        return transition != null ? transition.m3609n() : m3582t();
    }

    /* JADX INFO: renamed from: o */
    public final Segment m3610o() {
        return (Segment) this.segment.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final long m3611p() {
        return this.startTimeNanos.mo15284e();
    }

    /* JADX INFO: renamed from: q */
    public final Object m3612q() {
        return this.targetState.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final long m3613r() {
        return ((Number) this.totalDurationNanos.getValue()).longValue();
    }

    public String toString() {
        List listM3603h = m3603h();
        int size = listM3603h.size();
        String str = "Transition animation values: ";
        for (int i3 = 0; i3 < size; i3++) {
            str = str + ((TransitionAnimationState) listM3603h.get(i3)) + ", ";
        }
        return str;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m3614u() {
        return m3611p() != Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m3615v() {
        return ((Boolean) this.isSeeking.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public final void m3616x() {
        m3584A();
        this.transitionState.mo3431g();
    }

    /* JADX INFO: renamed from: y */
    public final void m3617y(long frameTimeNanos, float durationScale) {
        if (m3611p() == Long.MIN_VALUE) {
            m3585B(frameTimeNanos);
        }
        long jM3611p = frameTimeNanos - m3611p();
        if (durationScale != 0.0f) {
            jM3611p = MathKt.m151832e(jM3611p / ((double) durationScale));
        }
        m3593K(jM3611p);
        m3618z(jM3611p, durationScale == 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final void m3618z(long scaledPlayTimeNanos, boolean scaleToEnd) {
        boolean z2 = true;
        if (m3611p() == Long.MIN_VALUE) {
            m3585B(scaledPlayTimeNanos);
        } else if (!this.transitionState.m3683c()) {
            this.transitionState.m3684e(true);
        }
        m3576P(false);
        SnapshotStateList snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            TransitionAnimationState transitionAnimationState = (TransitionAnimationState) snapshotStateList.get(i3);
            if (!transitionAnimationState.m3649u()) {
                transitionAnimationState.m3650v(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!transitionAnimationState.m3649u()) {
                z2 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Transition transition = (Transition) snapshotStateList2.get(i4);
            if (!Intrinsics.m151739e(transition.m3612q(), transition.m3604i())) {
                transition.m3618z(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!Intrinsics.m151739e(transition.m3612q(), transition.m3604i())) {
                z2 = false;
            }
        }
        if (z2) {
            m3584A();
        }
    }
}
