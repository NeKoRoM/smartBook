package androidx.compose.material;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.gestures.AbstractC0650c;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ShadowKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.PointMode;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.util.MathHelpersKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0081\u0001\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0081\u0001\u0010\u0015\u001a\u00020\u00032\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\t\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aM\u0010\u001b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001am\u0010#\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0003¢\u0006\u0004\b#\u0010$\u001aF\u0010)\u001a\u00020\u0003*\u00020%2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010(\u001a\u00020&H\u0003ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001aU\u0010-\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0000H\u0003¢\u0006\u0004\b-\u0010.\u001a5\u00102\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0000H\u0002¢\u0006\u0004\b2\u00103\u001a5\u0010;\u001a\u0010\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u0000\u0018\u000109*\u0002042\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0082@ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u0010>\u001a7\u0010D\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0000H\u0002¢\u0006\u0004\bD\u0010E\u001aC\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00002\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0000H\u0002¢\u0006\u0004\bF\u0010G\u001a'\u0010J\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u0000H\u0002¢\u0006\u0004\bJ\u0010K\u001aU\u0010H\u001a\u00020\u00032\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00000N2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\bH\u0010P\u001ac\u0010Q\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bQ\u0010R\u001aq\u0010Z\u001a\u00020\u0005*\u00020\u00052\u0006\u0010T\u001a\u00020S2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u00072\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00000V2\u0018\u0010X\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00020V2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00000N2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bZ\u0010[\u001a0\u0010^\u001a\u00020\u00032\u0006\u0010T\u001a\u00020S2\u0006\u0010/\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020\u00002\u0006\u0010]\u001a\u00020\u0000H\u0082@¢\u0006\u0004\b^\u0010_\u001a\u009f\u0001\u0010d\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00000V2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00000V2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0018\u0010X\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00020V2\u001e\u0010c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030b0VH\u0002¢\u0006\u0004\bd\u0010e\"\u001a\u0010h\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u00102\u001a\u0004\bf\u0010g\"\u0014\u0010i\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00102\"\u0014\u0010j\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00102\"\u0014\u0010k\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00102\"\u001a\u0010m\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u00102\u001a\u0004\bl\u0010g\"\u0014\u0010n\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102\"\u0014\u0010o\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00102\"\u0014\u0010r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q\"\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00000s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010u\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006w"}, m150671d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "", "steps", "Lkotlin/Function0;", "onValueChangeFinished", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/material/SliderColors;", "colors", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/SliderColors;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material/SliderColors;Landroidx/compose/runtime/Composer;II)V", "positionFraction", "", "tickFractions", "width", "e", "(ZFLjava/util/List;Landroidx/compose/material/SliderColors;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "positionFractionStart", "positionFractionEnd", "startInteractionSource", "endInteractionSource", "startThumbSemantics", "endThumbSemantics", "c", "(ZFFLjava/util/List;Landroidx/compose/material/SliderColors;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/ui/unit/Dp;", "offset", "thumbSize", "f", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/ui/Modifier;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/SliderColors;ZFLandroidx/compose/runtime/Composer;I)V", "thumbPx", "trackStrokeWidth", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/SliderColors;ZFFLjava/util/List;FFLandroidx/compose/runtime/Composer;I)V", "current", "minPx", "maxPx", "F", "(FLjava/util/List;FF)F", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/input/pointer/PointerId;", "id", "Landroidx/compose/ui/input/pointer/PointerType;", "type", "Lkotlin/Pair;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "x", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(I)Ljava/util/List;", "a1", "b1", "x1", "a2", "b2", "B", "(FFFFF)F", "C", "(FFLkotlin/ranges/ClosedFloatingPointRange;FF)Lkotlin/ranges/ClosedFloatingPointRange;", "a", "pos", "y", "(FFF)F", "scaleToOffset", "trackRange", "Landroidx/compose/runtime/MutableState;", "valueState", "(Lkotlin/jvm/functions/Function1;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/MutableState;FLandroidx/compose/runtime/Composer;I)V", "D", "(Landroidx/compose/ui/Modifier;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;I)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/DraggableState;", "draggableState", "isRtl", "Landroidx/compose/runtime/State;", "rawOffset", "gestureEndAction", "pressOffset", "E", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/DraggableState;Landroidx/compose/foundation/interaction/MutableInteractionSource;FZLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Z)Landroidx/compose/ui/Modifier;", "target", "velocity", "w", "(Landroidx/compose/foundation/gestures/DraggableState;FFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rawOffsetStart", "rawOffsetEnd", "Lkotlin/Function2;", "onDrag", "A", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;ZZFLkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)Landroidx/compose/ui/Modifier;", "z", "()F", "ThumbRadius", "ThumbRippleRadius", "ThumbDefaultElevation", "ThumbPressedElevation", "getTrackHeight", "TrackHeight", "SliderHeight", "SliderMinWidth", "h", "Landroidx/compose/ui/Modifier;", "DefaultSliderConstraints", "Landroidx/compose/animation/core/TweenSpec;", "i", "Landroidx/compose/animation/core/TweenSpec;", "SliderToTickAnimation", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SliderKt {

    /* JADX INFO: renamed from: a */
    private static final float f14068a = C1840Dp.m23553h(10);

    /* JADX INFO: renamed from: b */
    private static final float f14069b = C1840Dp.m23553h(24);

    /* JADX INFO: renamed from: c */
    private static final float f14070c = C1840Dp.m23553h(1);

    /* JADX INFO: renamed from: d */
    private static final float f14071d = C1840Dp.m23553h(6);

    /* JADX INFO: renamed from: e */
    private static final float f14072e = C1840Dp.m23553h(4);

    /* JADX INFO: renamed from: f */
    private static final float f14073f;

    /* JADX INFO: renamed from: g */
    private static final float f14074g;

    /* JADX INFO: renamed from: h */
    private static final Modifier f14075h;

    /* JADX INFO: renamed from: i */
    private static final TweenSpec f14076i;

    static {
        float fM23553h = C1840Dp.m23553h(48);
        f14073f = fM23553h;
        float fM23553h2 = C1840Dp.m23553h(144);
        f14074g = fM23553h2;
        f14075h = SizeKt.m5465k(SizeKt.m5448A(Modifier.INSTANCE, fM23553h2, 0.0f, 2, null), 0.0f, fM23553h, 1, null);
        f14076i = new TweenSpec(100, 0, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Modifier m10028A(Modifier modifier, MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, State state, State state2, boolean z2, boolean z3, float f3, ClosedFloatingPointRange closedFloatingPointRange, State state3, State state4) {
        return z2 ? SuspendingPointerInputFilterKt.m19502e(modifier, new Object[]{mutableInteractionSource, mutableInteractionSource2, Float.valueOf(f3), Boolean.valueOf(z3), closedFloatingPointRange}, new SliderKt$rangeSliderPressDragModifier$1(mutableInteractionSource, mutableInteractionSource2, state, state2, state4, z3, f3, state3, null)) : modifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final float m10029B(float f3, float f4, float f5, float f6, float f7) {
        return MathHelpersKt.m23731b(f6, f7, m10059y(f3, f4, f5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final ClosedFloatingPointRange m10030C(float f3, float f4, ClosedFloatingPointRange closedFloatingPointRange, float f5, float f6) {
        return RangesKt.m151901b(m10029B(f3, f4, ((Number) closedFloatingPointRange.getStart()).floatValue(), f5, f6), m10029B(f3, f4, ((Number) closedFloatingPointRange.getEndInclusive()).floatValue(), f5, f6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Modifier m10031D(Modifier modifier, float f3, final boolean z2, final Function1 function1, final Function0 function0, final ClosedFloatingPointRange closedFloatingPointRange, final int i3) {
        final float fL = RangesKt.m151911l(f3, ((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue());
        return ProgressSemanticsKt.m4198b(SemanticsModifierKt.m21748d(modifier, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SliderKt$sliderSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m10099b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                if (!z2) {
                    SemanticsPropertiesKt.m21896l(semanticsPropertyReceiver);
                }
                final ClosedFloatingPointRange closedFloatingPointRange2 = closedFloatingPointRange;
                final int i4 = i3;
                final float f4 = fL;
                final Function1 function2 = function1;
                final Function0 function3 = function0;
                SemanticsPropertiesKt.m21895k0(semanticsPropertyReceiver, null, new Function1<Float, Boolean>() { // from class: androidx.compose.material.SliderKt$sliderSemantics$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Boolean m10100b(float f5) {
                        int i5;
                        float fL2 = RangesKt.m151911l(f5, ((Number) closedFloatingPointRange2.getStart()).floatValue(), ((Number) closedFloatingPointRange2.getEndInclusive()).floatValue());
                        int i6 = i4;
                        boolean z3 = false;
                        if (i6 > 0 && (i5 = i6 + 1) >= 0) {
                            float fAbs = fL2;
                            float f6 = fAbs;
                            int i7 = 0;
                            while (true) {
                                float fM23731b = MathHelpersKt.m23731b(((Number) closedFloatingPointRange2.getStart()).floatValue(), ((Number) closedFloatingPointRange2.getEndInclusive()).floatValue(), i7 / (i4 + 1));
                                float f7 = fM23731b - fL2;
                                if (Math.abs(f7) <= fAbs) {
                                    fAbs = Math.abs(f7);
                                    f6 = fM23731b;
                                }
                                if (i7 == i5) {
                                    break;
                                }
                                i7++;
                            }
                            fL2 = f6;
                        }
                        if (fL2 != f4) {
                            function2.invoke(Float.valueOf(fL2));
                            Function0 function4 = function3;
                            if (function4 != null) {
                                function4.invoke();
                            }
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m10100b(((Number) obj).floatValue());
                    }
                }, 1, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10099b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }, 1, null), f3, closedFloatingPointRange, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Modifier m10032E(Modifier modifier, final DraggableState draggableState, final MutableInteractionSource mutableInteractionSource, final float f3, final boolean z2, final State state, final State state2, final MutableState mutableState, final boolean z3) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.SliderKt$sliderTapModifier$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m10101b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("sliderTapModifier");
                inspectorInfo.getProperties().m21411c("draggableState", draggableState);
                inspectorInfo.getProperties().m21411c("interactionSource", mutableInteractionSource);
                inspectorInfo.getProperties().m21411c("maxPx", Float.valueOf(f3));
                inspectorInfo.getProperties().m21411c("isRtl", Boolean.valueOf(z2));
                inspectorInfo.getProperties().m21411c("rawOffset", state);
                inspectorInfo.getProperties().m21411c("gestureEndAction", state2);
                inspectorInfo.getProperties().m21411c("pressOffset", mutableState);
                inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(z3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10101b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material.SliderKt$sliderTapModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v20 ??, still in use, count: 1, list:
                  (r14v20 ?? I:java.lang.Object) from 0x00a9: INVOKE (r13v0 ?? I:androidx.compose.runtime.Composer), (r14v20 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.E(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            /* JADX INFO: renamed from: b */
            public final androidx.compose.p005ui.Modifier m10102b(
            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v20 ??, still in use, count: 1, list:
                  (r14v20 ?? I:java.lang.Object) from 0x00a9: INVOKE (r13v0 ?? I:androidx.compose.runtime.Composer), (r14v20 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.E(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                */

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m10102b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final float m10033F(float f3, List list, float f4, float f5) {
        Object obj;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fAbs = Math.abs(MathHelpersKt.m23731b(f4, f5, ((Number) obj2).floatValue()) - f3);
            int iP = CollectionsKt.m151044p(list);
            int i3 = 1;
            if (1 <= iP) {
                while (true) {
                    Object obj3 = list.get(i3);
                    float fAbs2 = Math.abs(MathHelpersKt.m23731b(f4, f5, ((Number) obj3).floatValue()) - f3);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        obj2 = obj3;
                        fAbs = fAbs2;
                    }
                    if (i3 == iP) {
                        break;
                    }
                    i3++;
                }
            }
            obj = obj2;
        }
        Float f6 = (Float) obj;
        return f6 != null ? MathHelpersKt.m23731b(f4, f5, f6.floatValue()) : f3;
    }

    /* JADX INFO: renamed from: G */
    private static final List m10034G(int i3) {
        if (i3 == 0) {
            return CollectionsKt.m151042n();
        }
        int i4 = i3 + 2;
        ArrayList arrayList = new ArrayList(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            arrayList.add(Float.valueOf(i5 / (i3 + 1)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m10035a(final Function1 function1, final ClosedFloatingPointRange closedFloatingPointRange, final ClosedFloatingPointRange closedFloatingPointRange2, final MutableState mutableState, final float f3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-743965752);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function1) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(closedFloatingPointRange) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(closedFloatingPointRange2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(mutableState) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-743965752, i4, -1, "androidx.compose.material.CorrectValueSideEffect (Slider.kt:847)");
            }
            boolean z2 = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i4 & 14) == 4) | ((57344 & i4) == 16384) | ((i4 & 7168) == 2048) | ((i4 & 896) == 256);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SliderKt$CorrectValueSideEffect$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168185invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168185invoke() {
                        float fFloatValue = (((Number) closedFloatingPointRange.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRange.getStart()).floatValue()) / 1000;
                        float fFloatValue2 = ((Number) function1.invoke(Float.valueOf(f3))).floatValue();
                        if (Math.abs(fFloatValue2 - ((Number) mutableState.getValue()).floatValue()) <= fFloatValue || !closedFloatingPointRange2.mo151865b((Comparable) mutableState.getValue())) {
                            return;
                        }
                        mutableState.setValue(Float.valueOf(fFloatValue2));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            EffectsKt.m15222g((Function0) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$CorrectValueSideEffect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10061b(Composer composer2, int i5) {
                    SliderKt.m10035a(function1, closedFloatingPointRange, closedFloatingPointRange2, mutableState, f3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10061b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0138  */
    /* JADX WARN: Code duplicated, block: B:109:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x013f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0144  */
    /* JADX WARN: Code duplicated, block: B:114:0x014e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0151  */
    /* JADX WARN: Code duplicated, block: B:117:0x0154  */
    /* JADX WARN: Code duplicated, block: B:119:0x0158  */
    /* JADX WARN: Code duplicated, block: B:122:0x015d  */
    /* JADX WARN: Code duplicated, block: B:125:0x018e  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:145:0x0252  */
    /* JADX WARN: Code duplicated, block: B:149:0x0262  */
    /* JADX WARN: Code duplicated, block: B:151:0x0274  */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX INFO: renamed from: b */
    public static final void m10036b(final ClosedFloatingPointRange closedFloatingPointRange, final Function1 function1, Modifier modifier, boolean z2, ClosedFloatingPointRange closedFloatingPointRange2, int i3, Function0 function0, SliderColors sliderColors, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        boolean z3;
        int i8;
        ClosedFloatingPointRange closedFloatingPointRange3;
        int i9;
        int i10;
        int i11;
        int i12;
        Function0 function2;
        int i13;
        SliderColors sliderColorsM10021a;
        boolean z4;
        ClosedFloatingPointRange closedFloatingPointRangeB;
        int i14;
        Object objMo14909L;
        Composer.Companion companion;
        MutableInteractionSource mutableInteractionSource;
        Object objMo14909L2;
        MutableInteractionSource mutableInteractionSource2;
        boolean z5;
        Object objMo14909L3;
        final Modifier modifier3;
        final int i15;
        final SliderColors sliderColors2;
        final ClosedFloatingPointRange closedFloatingPointRange4;
        final Function0 function3;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i16;
        Composer composerMo14944y = composer.mo14944y(-1556183027);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(closedFloatingPointRange) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        int i17 = i5 & 4;
        if (i17 == 0) {
            if ((i4 & 384) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                if ((i4 & 24576) == 0) {
                    if ((i5 & 16) == 0) {
                        closedFloatingPointRange3 = closedFloatingPointRange2;
                        if (composerMo14944y.mo14935p(closedFloatingPointRange3)) {
                            i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i6 |= i16;
                    } else {
                        closedFloatingPointRange3 = closedFloatingPointRange2;
                    }
                    i16 = Segment.SIZE;
                    i6 |= i16;
                } else {
                    closedFloatingPointRange3 = closedFloatingPointRange2;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= 196608;
                    i10 = i3;
                } else {
                    i10 = i3;
                    if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14940u(i10)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i6 |= i11;
                    }
                }
                i12 = i5 & 64;
                if (i12 != 0) {
                    i6 |= 1572864;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i6 |= i13;
                    }
                }
                if ((i4 & 12582912) == 0) {
                    if ((i5 & 128) == 0) {
                        sliderColorsM10021a = sliderColors;
                        int i18 = composerMo14944y.mo14935p(sliderColorsM10021a) ? 8388608 : 4194304;
                        i6 |= i18;
                    } else {
                        sliderColorsM10021a = sliderColors;
                    }
                    i6 |= i18;
                } else {
                    sliderColorsM10021a = sliderColors;
                }
                if ((i6 & 4793491) == 4793490 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange3;
                        }
                        if (i9 != 0) {
                            i14 = 0;
                        } else {
                            i14 = i10;
                        }
                        if (i12 != 0) {
                            function2 = null;
                        }
                        if ((i5 & 128) != 0) {
                            i6 &= -29360129;
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 16) != 0) {
                            i6 &= -57345;
                        }
                        if ((i5 & 128) != 0) {
                            i6 &= -29360129;
                        }
                        z4 = z3;
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                        i14 = i10;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1556183027, i6, -1, "androidx.compose.material.RangeSlider (Slider.kt:305)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objMo14909L2;
                    if (i14 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    State stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, (i6 >> 3) & 14);
                    if ((i6 & 458752) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z5 || objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = m10034G(i14);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    List list = (List) objMo14909L3;
                    Modifier modifierM9728c = InteractiveComponentSizeKt.m9728c(modifier2);
                    float f3 = f14068a;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5472r(modifierM9728c, C1840Dp.m23553h(4 * f3), C1840Dp.m23553h(f3 * 2), 0.0f, 0.0f, 12, null), null, false, ComposableLambdaKt.m16516e(652589923, true, new SliderKt$RangeSlider$2(closedFloatingPointRangeB, closedFloatingPointRange, list, function2, stateM15832o, mutableInteractionSource, mutableInteractionSource2, z4, i14, sliderColorsM10021a), composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i15 = i14;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange4 = closedFloatingPointRangeB;
                    function3 = function2;
                    z6 = z4;
                } else {
                    composerMo14944y.mo14930k();
                    function3 = function2;
                    modifier3 = modifier2;
                    z6 = z3;
                    i15 = i10;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange4 = closedFloatingPointRange3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10074b(Composer composer2, int i19) {
                            SliderKt.m10036b(closedFloatingPointRange, function1, modifier3, z6, closedFloatingPointRange4, i15, function3, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10074b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            z3 = z2;
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    closedFloatingPointRange3 = closedFloatingPointRange2;
                    if (composerMo14944y.mo14935p(closedFloatingPointRange3)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i16;
                } else {
                    closedFloatingPointRange3 = closedFloatingPointRange2;
                }
                i16 = Segment.SIZE;
                i6 |= i16;
            } else {
                closedFloatingPointRange3 = closedFloatingPointRange2;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
                i10 = i3;
            } else {
                i10 = i3;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
            }
            i12 = i5 & 64;
            if (i12 != 0) {
                i6 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i6 |= i13;
                }
            }
            if ((i4 & 12582912) == 0) {
                if ((i5 & 128) == 0) {
                    sliderColorsM10021a = sliderColors;
                    if (composerMo14944y.mo14935p(sliderColorsM10021a)) {
                    }
                    i6 |= i18;
                } else {
                    sliderColorsM10021a = sliderColors;
                }
                i6 |= i18;
            } else {
                sliderColorsM10021a = sliderColors;
            }
            if ((i6 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1556183027, i6, -1, "androidx.compose.material.RangeSlider (Slider.kt:305)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objMo14909L2;
                if (i14 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o2 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i6 >> 3) & 14);
                if ((i6 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                List list2 = (List) objMo14909L3;
                Modifier modifierM9728c2 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f4 = f14068a;
                BoxWithConstraintsKt.m5093a(SizeKt.m5472r(modifierM9728c2, C1840Dp.m23553h(4 * f4), C1840Dp.m23553h(f4 * 2), 0.0f, 0.0f, 12, null), null, false, ComposableLambdaKt.m16516e(652589923, true, new SliderKt$RangeSlider$2(closedFloatingPointRangeB, closedFloatingPointRange, list2, function2, stateM15832o2, mutableInteractionSource, mutableInteractionSource2, z4, i14, sliderColorsM10021a), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i15 = i14;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange4 = closedFloatingPointRangeB;
                function3 = function2;
                z6 = z4;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1556183027, i6, -1, "androidx.compose.material.RangeSlider (Slider.kt:305)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objMo14909L2;
                if (i14 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o3 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i6 >> 3) & 14);
                if ((i6 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                List list3 = (List) objMo14909L3;
                Modifier modifierM9728c3 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f5 = f14068a;
                BoxWithConstraintsKt.m5093a(SizeKt.m5472r(modifierM9728c3, C1840Dp.m23553h(4 * f5), C1840Dp.m23553h(f5 * 2), 0.0f, 0.0f, 12, null), null, false, ComposableLambdaKt.m16516e(652589923, true, new SliderKt$RangeSlider$2(closedFloatingPointRangeB, closedFloatingPointRange, list3, function2, stateM15832o3, mutableInteractionSource, mutableInteractionSource2, z4, i14, sliderColorsM10021a), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i15 = i14;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange4 = closedFloatingPointRangeB;
                function3 = function2;
                z6 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10074b(Composer composer2, int i19) {
                        SliderKt.m10036b(closedFloatingPointRange, function1, modifier3, z6, closedFloatingPointRange4, i15, function3, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10074b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    closedFloatingPointRange3 = closedFloatingPointRange2;
                    if (composerMo14944y.mo14935p(closedFloatingPointRange3)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i16;
                } else {
                    closedFloatingPointRange3 = closedFloatingPointRange2;
                }
                i16 = Segment.SIZE;
                i6 |= i16;
            } else {
                closedFloatingPointRange3 = closedFloatingPointRange2;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i6 |= 196608;
                i10 = i3;
            } else {
                i10 = i3;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
            }
            i12 = i5 & 64;
            if (i12 != 0) {
                i6 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i6 |= i13;
                }
            }
            if ((i4 & 12582912) == 0) {
                if ((i5 & 128) == 0) {
                    sliderColorsM10021a = sliderColors;
                    if (composerMo14944y.mo14935p(sliderColorsM10021a)) {
                    }
                    i6 |= i18;
                } else {
                    sliderColorsM10021a = sliderColors;
                }
                i6 |= i18;
            } else {
                sliderColorsM10021a = sliderColors;
            }
            if ((i6 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1556183027, i6, -1, "androidx.compose.material.RangeSlider (Slider.kt:305)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objMo14909L2;
                if (i14 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o4 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i6 >> 3) & 14);
                if ((i6 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                List list4 = (List) objMo14909L3;
                Modifier modifierM9728c4 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f6 = f14068a;
                BoxWithConstraintsKt.m5093a(SizeKt.m5472r(modifierM9728c4, C1840Dp.m23553h(4 * f6), C1840Dp.m23553h(f6 * 2), 0.0f, 0.0f, 12, null), null, false, ComposableLambdaKt.m16516e(652589923, true, new SliderKt$RangeSlider$2(closedFloatingPointRangeB, closedFloatingPointRange, list4, function2, stateM15832o4, mutableInteractionSource, mutableInteractionSource2, z4, i14, sliderColorsM10021a), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i15 = i14;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange4 = closedFloatingPointRangeB;
                function3 = function2;
                z6 = z4;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange3;
                    }
                    if (i9 != 0) {
                        i14 = 0;
                    } else {
                        i14 = i10;
                    }
                    if (i12 != 0) {
                        function2 = null;
                    }
                    if ((i5 & 128) != 0) {
                        i6 &= -29360129;
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1556183027, i6, -1, "androidx.compose.material.RangeSlider (Slider.kt:305)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objMo14909L2;
                if (i14 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o5 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i6 >> 3) & 14);
                if ((i6 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L3 = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = m10034G(i14);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                List list5 = (List) objMo14909L3;
                Modifier modifierM9728c5 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f7 = f14068a;
                BoxWithConstraintsKt.m5093a(SizeKt.m5472r(modifierM9728c5, C1840Dp.m23553h(4 * f7), C1840Dp.m23553h(f7 * 2), 0.0f, 0.0f, 12, null), null, false, ComposableLambdaKt.m16516e(652589923, true, new SliderKt$RangeSlider$2(closedFloatingPointRangeB, closedFloatingPointRange, list5, function2, stateM15832o5, mutableInteractionSource, mutableInteractionSource2, z4, i14, sliderColorsM10021a), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i15 = i14;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange4 = closedFloatingPointRangeB;
                function3 = function2;
                z6 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10074b(Composer composer2, int i19) {
                        SliderKt.m10036b(closedFloatingPointRange, function1, modifier3, z6, closedFloatingPointRange4, i15, function3, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10074b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        z3 = z2;
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                closedFloatingPointRange3 = closedFloatingPointRange2;
                if (composerMo14944y.mo14935p(closedFloatingPointRange3)) {
                    i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i6 |= i16;
            } else {
                closedFloatingPointRange3 = closedFloatingPointRange2;
            }
            i16 = Segment.SIZE;
            i6 |= i16;
        } else {
            closedFloatingPointRange3 = closedFloatingPointRange2;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            i6 |= 196608;
            i10 = i3;
        } else {
            i10 = i3;
            if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14940u(i10)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
        }
        i12 = i5 & 64;
        if (i12 != 0) {
            i6 |= 1572864;
            function2 = function0;
        } else {
            function2 = function0;
            if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i6 |= i13;
            }
        }
        if ((i4 & 12582912) == 0) {
            if ((i5 & 128) == 0) {
                sliderColorsM10021a = sliderColors;
                if (composerMo14944y.mo14935p(sliderColorsM10021a)) {
                }
                i6 |= i18;
            } else {
                sliderColorsM10021a = sliderColors;
            }
            i6 |= i18;
        } else {
            sliderColorsM10021a = sliderColors;
        }
        if ((i6 & 4793491) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange3;
                }
                if (i9 != 0) {
                    i14 = 0;
                } else {
                    i14 = i10;
                }
                if (i12 != 0) {
                    function2 = null;
                }
                if ((i5 & 128) != 0) {
                    i6 &= -29360129;
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange3;
                }
                if (i9 != 0) {
                    i14 = 0;
                } else {
                    i14 = i10;
                }
                if (i12 != 0) {
                    function2 = null;
                }
                if ((i5 & 128) != 0) {
                    i6 &= -29360129;
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1556183027, i6, -1, "androidx.compose.material.RangeSlider (Slider.kt:305)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = InteractionSourceKt.m4968a();
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableInteractionSource = (MutableInteractionSource) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = InteractionSourceKt.m4968a();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objMo14909L2;
            if (i14 < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            State stateM15832o6 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i6 >> 3) & 14);
            if ((i6 & 458752) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            objMo14909L3 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L3 = m10034G(i14);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = m10034G(i14);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            List list6 = (List) objMo14909L3;
            Modifier modifierM9728c6 = InteractiveComponentSizeKt.m9728c(modifier2);
            float f8 = f14068a;
            BoxWithConstraintsKt.m5093a(SizeKt.m5472r(modifierM9728c6, C1840Dp.m23553h(4 * f8), C1840Dp.m23553h(f8 * 2), 0.0f, 0.0f, 12, null), null, false, ComposableLambdaKt.m16516e(652589923, true, new SliderKt$RangeSlider$2(closedFloatingPointRangeB, closedFloatingPointRange, list6, function2, stateM15832o6, mutableInteractionSource, mutableInteractionSource2, z4, i14, sliderColorsM10021a), composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            i15 = i14;
            sliderColors2 = sliderColorsM10021a;
            closedFloatingPointRange4 = closedFloatingPointRangeB;
            function3 = function2;
            z6 = z4;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange3;
                }
                if (i9 != 0) {
                    i14 = 0;
                } else {
                    i14 = i10;
                }
                if (i12 != 0) {
                    function2 = null;
                }
                if ((i5 & 128) != 0) {
                    i6 &= -29360129;
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange3;
                }
                if (i9 != 0) {
                    i14 = 0;
                } else {
                    i14 = i10;
                }
                if (i12 != 0) {
                    function2 = null;
                }
                if ((i5 & 128) != 0) {
                    i6 &= -29360129;
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1556183027, i6, -1, "androidx.compose.material.RangeSlider (Slider.kt:305)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = InteractionSourceKt.m4968a();
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableInteractionSource = (MutableInteractionSource) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = InteractionSourceKt.m4968a();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objMo14909L2;
            if (i14 < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            State stateM15832o7 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i6 >> 3) & 14);
            if ((i6 & 458752) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            objMo14909L3 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L3 = m10034G(i14);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = m10034G(i14);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            List list7 = (List) objMo14909L3;
            Modifier modifierM9728c7 = InteractiveComponentSizeKt.m9728c(modifier2);
            float f9 = f14068a;
            BoxWithConstraintsKt.m5093a(SizeKt.m5472r(modifierM9728c7, C1840Dp.m23553h(4 * f9), C1840Dp.m23553h(f9 * 2), 0.0f, 0.0f, 12, null), null, false, ComposableLambdaKt.m16516e(652589923, true, new SliderKt$RangeSlider$2(closedFloatingPointRangeB, closedFloatingPointRange, list7, function2, stateM15832o7, mutableInteractionSource, mutableInteractionSource2, z4, i14, sliderColorsM10021a), composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            i15 = i14;
            sliderColors2 = sliderColorsM10021a;
            closedFloatingPointRange4 = closedFloatingPointRangeB;
            function3 = function2;
            z6 = z4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10074b(Composer composer2, int i19) {
                    SliderKt.m10036b(closedFloatingPointRange, function1, modifier3, z6, closedFloatingPointRange4, i15, function3, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10074b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m10037c(final boolean z2, final float f3, final float f4, final List list, final SliderColors sliderColors, final float f5, final MutableInteractionSource mutableInteractionSource, final MutableInteractionSource mutableInteractionSource2, final Modifier modifier, final Modifier modifier2, final Modifier modifier3, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-278895713);
        if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14939t(f4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(list) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14935p(sliderColors) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14939t(f5) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= composerMo14944y.mo14935p(mutableInteractionSource) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14935p(mutableInteractionSource2) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 67108864 : 33554432;
        }
        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier2) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (composerMo14944y.mo14935p(modifier3) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i5 & 306783379) == 306783378 && (i6 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-278895713, i5, i6, "androidx.compose.material.RangeSliderImpl (Slider.kt:633)");
            }
            Strings.Companion companion = Strings.INSTANCE;
            final String strM10176a = Strings_androidKt.m10176a(companion.m10175g(), composerMo14944y, 6);
            final String strM10176a2 = Strings_androidKt.m10176a(companion.m10174f(), composerMo14944y, 6);
            Modifier modifierMo2732j0 = modifier.mo2732j0(f14075h);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierMo2732j0);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            float fMo4383D1 = density.mo4383D1(f14072e);
            float f6 = f14068a;
            float fMo4383D2 = density.mo4383D1(f6);
            float fMo4395z0 = density.mo4395z0(f5);
            float fM23553h = C1840Dp.m23553h(f6 * 2);
            float fM23553h2 = C1840Dp.m23553h(fMo4395z0 * f3);
            float fM23553h3 = C1840Dp.m23553h(fMo4395z0 * f4);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM5460f = SizeKt.m5460f(boxScopeInstance.mo5089a(companion4, companion2.m16916h()), 0.0f, 1, null);
            int i7 = i5 >> 9;
            int i8 = i5 << 6;
            int i9 = i5;
            m10041g(modifierM5460f, sliderColors, z2, f3, f4, list, fMo4383D2, fMo4383D1, composerMo14944y, (i8 & 896) | (i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i8 & 7168) | (i8 & 57344) | (i8 & 458752));
            composer2 = composerMo14944y;
            boolean zMo14935p = composer2.mo14935p(strM10176a);
            Object objMo14909L = composer2.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSliderImpl$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10075b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM10176a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10075b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L);
            }
            int i10 = i9 & 57344;
            int i11 = (i9 << 15) & 458752;
            m10040f(boxScopeInstance, FocusableKt.m4062a(SemanticsModifierKt.m21747c(companion4, true, (Function1) objMo14909L), true, mutableInteractionSource).mo2732j0(modifier2), fM23553h2, mutableInteractionSource, sliderColors, z2, fM23553h, composer2, (i7 & 7168) | 1572870 | i10 | i11);
            boolean zMo14935p2 = composer2.mo14935p(strM10176a2);
            Object objMo14909L2 = composer2.mo14909L();
            if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSliderImpl$1$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10076b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM10176a2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10076b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            m10040f(boxScopeInstance, FocusableKt.m4062a(SemanticsModifierKt.m21747c(companion4, true, (Function1) objMo14909L2), true, mutableInteractionSource2).mo2732j0(modifier3), fM23553h3, mutableInteractionSource2, sliderColors, z2, fM23553h, composer2, ((i9 >> 12) & 7168) | 1572870 | i10 | i11);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSliderImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10077b(Composer composer3, int i12) {
                    SliderKt.m10037c(z2, f3, f4, list, sliderColors, f5, mutableInteractionSource, mutableInteractionSource2, modifier, modifier2, modifier3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10077b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0115  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0138  */
    /* JADX WARN: Code duplicated, block: B:116:0x0154 A[PHI: r0 r5 r6 r7 r8 r9 r39
      0x0154: PHI (r0v16 kotlin.ranges.ClosedFloatingPointRange) = (r0v7 kotlin.ranges.ClosedFloatingPointRange), (r0v20 kotlin.ranges.ClosedFloatingPointRange) binds: [B:136:0x0185, B:115:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r5v27 int) = (r5v21 int), (r5v30 int) binds: [B:136:0x0185, B:115:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r6v12 int) = (r6v8 int), (r6v13 int) binds: [B:136:0x0185, B:115:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r7v7 androidx.compose.ui.Modifier) = (r7v3 androidx.compose.ui.Modifier), (r7v2 androidx.compose.ui.Modifier) binds: [B:136:0x0185, B:115:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r8v9 androidx.compose.foundation.interaction.MutableInteractionSource) = 
      (r8v6 androidx.compose.foundation.interaction.MutableInteractionSource)
      (r8v10 androidx.compose.foundation.interaction.MutableInteractionSource)
     binds: [B:136:0x0185, B:115:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r9v7 boolean) = (r9v3 boolean), (r9v2 boolean) binds: [B:136:0x0185, B:115:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r39v4 kotlin.jvm.functions.Function0) = (r39v1 kotlin.jvm.functions.Function0), (r39v5 kotlin.jvm.functions.Function0) binds: [B:136:0x0185, B:115:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x015c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0161  */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:124:0x0170  */
    /* JADX WARN: Code duplicated, block: B:126:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x0175  */
    /* JADX WARN: Code duplicated, block: B:130:0x0179  */
    /* JADX WARN: Code duplicated, block: B:131:0x017c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0181  */
    /* JADX WARN: Code duplicated, block: B:137:0x0187  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x0202  */
    /* JADX WARN: Code duplicated, block: B:154:0x020a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0212  */
    /* JADX WARN: Code duplicated, block: B:159:0x0299  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:165:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    /* JADX INFO: renamed from: d */
    public static final void m10038d(final float f3, final Function1 function1, Modifier modifier, boolean z2, ClosedFloatingPointRange closedFloatingPointRange, int i3, Function0 function0, MutableInteractionSource mutableInteractionSource, SliderColors sliderColors, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        boolean z3;
        int i8;
        ClosedFloatingPointRange closedFloatingPointRange2;
        int i9;
        int i10;
        int i11;
        int i12;
        Function0 function2;
        int i13;
        int i14;
        int i15;
        ClosedFloatingPointRange closedFloatingPointRangeB;
        final int i16;
        Function0 function3;
        final MutableInteractionSource mutableInteractionSource2;
        int i17;
        int i18;
        SliderColors sliderColorsM10021a;
        MutableInteractionSource mutableInteractionSource3;
        boolean z4;
        Object objMo14909L;
        final Modifier modifier3;
        final boolean z5;
        final Function0 function4;
        final SliderColors sliderColors2;
        final ClosedFloatingPointRange closedFloatingPointRange3;
        Object objMo14909L2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i19;
        Composer composerMo14944y = composer.mo14944y(-1962335196);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        int i20 = i5 & 4;
        if (i20 == 0) {
            if ((i4 & 384) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                if ((i4 & 24576) == 0) {
                    if ((i5 & 16) == 0) {
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        if (composerMo14944y.mo14935p(closedFloatingPointRange2)) {
                            i19 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i6 |= i19;
                    } else {
                        closedFloatingPointRange2 = closedFloatingPointRange;
                    }
                    i19 = Segment.SIZE;
                    i6 |= i19;
                } else {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    if ((196608 & i4) == 0) {
                        i10 = i3;
                        if (composerMo14944y.mo14940u(i10)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i6 |= i11;
                    }
                    i12 = i5 & 64;
                    if (i12 != 0) {
                        i6 |= 1572864;
                        function2 = function0;
                    } else {
                        function2 = function0;
                        if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function2)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i6 |= i13;
                        }
                    }
                    i14 = i5 & 128;
                    if (i14 != 0) {
                        i6 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i6 |= i15;
                    }
                    if ((i4 & 100663296) != 0) {
                        i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
                    }
                    if ((i6 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z3 = true;
                            }
                            if ((i5 & 16) != 0) {
                                closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                                i6 &= -57345;
                            } else {
                                closedFloatingPointRangeB = closedFloatingPointRange2;
                            }
                            if (i9 != 0) {
                                i16 = 0;
                            } else {
                                i16 = i10;
                            }
                            if (i12 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            mutableInteractionSource2 = i14 == 0 ? mutableInteractionSource : null;
                            if ((i5 & 256) != 0) {
                                i17 = 131072;
                                i18 = i6 & (-234881025);
                                sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                            }
                            if (mutableInteractionSource2 == null) {
                                composerMo14944y.mo14936q(246071380);
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L2 = InteractionSourceKt.m4968a();
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                composerMo14944y.mo14933n();
                                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                            } else {
                                composerMo14944y.mo14936q(-407704861);
                                composerMo14944y.mo14933n();
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if (i16 >= 0) {
                                throw new IllegalArgumentException("steps should be >= 0");
                            }
                            State stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                            if ((i18 & 458752) == i17) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = m10034G(i16);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            Modifier modifierM9728c = InteractiveComponentSizeKt.m9728c(modifier2);
                            float f4 = f14068a;
                            float f5 = 2;
                            ClosedFloatingPointRange closedFloatingPointRange4 = closedFloatingPointRangeB;
                            BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c, C1840Dp.m23553h(f4 * f5), C1840Dp.m23553h(f4 * f5), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o), composerMo14944y, 54), composerMo14944y, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z5 = z3;
                            function4 = function3;
                            sliderColors2 = sliderColorsM10021a;
                            closedFloatingPointRange3 = closedFloatingPointRange4;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 16) != 0) {
                                i6 &= -57345;
                            }
                            if ((i5 & 256) != 0) {
                                i6 &= -234881025;
                            }
                            mutableInteractionSource2 = mutableInteractionSource;
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                            i16 = i10;
                            function3 = function2;
                        }
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                        }
                        if (mutableInteractionSource2 == null) {
                            composerMo14944y.mo14936q(246071380);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                        } else {
                            composerMo14944y.mo14936q(-407704861);
                            composerMo14944y.mo14933n();
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (i16 >= 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        State stateM15832o2 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                        if ((i18 & 458752) == i17) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z4) {
                            objMo14909L = m10034G(i16);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = m10034G(i16);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Modifier modifierM9728c2 = InteractiveComponentSizeKt.m9728c(modifier2);
                        float f6 = f14068a;
                        float f7 = 2;
                        ClosedFloatingPointRange closedFloatingPointRange5 = closedFloatingPointRangeB;
                        BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c2, C1840Dp.m23553h(f6 * f7), C1840Dp.m23553h(f6 * f7), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o2), composerMo14944y, 54), composerMo14944y, 3072, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z5 = z3;
                        function4 = function3;
                        sliderColors2 = sliderColorsM10021a;
                        closedFloatingPointRange3 = closedFloatingPointRange5;
                    } else {
                        composerMo14944y.mo14930k();
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier3 = modifier2;
                        z5 = z3;
                        closedFloatingPointRange3 = closedFloatingPointRange2;
                        i16 = i10;
                        function4 = function2;
                        sliderColors2 = sliderColors;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10087b(Composer composer2, int i21) {
                                SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10087b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 196608;
                i10 = i3;
                i12 = i5 & 64;
                if (i12 != 0) {
                    i6 |= 1572864;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i6 |= i13;
                    }
                }
                i14 = i5 & 128;
                if (i14 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
                }
                if ((i6 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composerMo14944y.mo14936q(246071380);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                    } else {
                        composerMo14944y.mo14936q(-407704861);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i16 >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    State stateM15832o3 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                    if ((i18 & 458752) == i17) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM9728c3 = InteractiveComponentSizeKt.m9728c(modifier2);
                    float f8 = f14068a;
                    float f9 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange6 = closedFloatingPointRangeB;
                    BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c3, C1840Dp.m23553h(f8 * f9), C1840Dp.m23553h(f8 * f9), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o3), composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z3;
                    function4 = function3;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange3 = closedFloatingPointRange6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composerMo14944y.mo14936q(246071380);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                    } else {
                        composerMo14944y.mo14936q(-407704861);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i16 >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    State stateM15832o4 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                    if ((i18 & 458752) == i17) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM9728c4 = InteractiveComponentSizeKt.m9728c(modifier2);
                    float f10 = f14068a;
                    float f11 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange7 = closedFloatingPointRangeB;
                    BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c4, C1840Dp.m23553h(f10 * f11), C1840Dp.m23553h(f10 * f11), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o4), composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z3;
                    function4 = function3;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange3 = closedFloatingPointRange7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10087b(Composer composer2, int i21) {
                            SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10087b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            z3 = z2;
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    if (composerMo14944y.mo14935p(closedFloatingPointRange2)) {
                        i19 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i19;
                } else {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                }
                i19 = Segment.SIZE;
                i6 |= i19;
            } else {
                closedFloatingPointRange2 = closedFloatingPointRange;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    i10 = i3;
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 64;
                if (i12 != 0) {
                    i6 |= 1572864;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i6 |= i13;
                    }
                }
                i14 = i5 & 128;
                if (i14 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
                }
                if ((i6 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composerMo14944y.mo14936q(246071380);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                    } else {
                        composerMo14944y.mo14936q(-407704861);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i16 >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    State stateM15832o5 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                    if ((i18 & 458752) == i17) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM9728c5 = InteractiveComponentSizeKt.m9728c(modifier2);
                    float f12 = f14068a;
                    float f13 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange8 = closedFloatingPointRangeB;
                    BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c5, C1840Dp.m23553h(f12 * f13), C1840Dp.m23553h(f12 * f13), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o5), composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z3;
                    function4 = function3;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange3 = closedFloatingPointRange8;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composerMo14944y.mo14936q(246071380);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                    } else {
                        composerMo14944y.mo14936q(-407704861);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i16 >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    State stateM15832o6 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                    if ((i18 & 458752) == i17) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM9728c6 = InteractiveComponentSizeKt.m9728c(modifier2);
                    float f14 = f14068a;
                    float f15 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange9 = closedFloatingPointRangeB;
                    BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c6, C1840Dp.m23553h(f14 * f15), C1840Dp.m23553h(f14 * f15), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o6), composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z3;
                    function4 = function3;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange3 = closedFloatingPointRange9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10087b(Composer composer2, int i21) {
                            SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10087b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            i10 = i3;
            i12 = i5 & 64;
            if (i12 != 0) {
                i6 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i6 |= i13;
                }
            }
            i14 = i5 & 128;
            if (i14 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i6 |= i15;
            }
            if ((i4 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
            }
            if ((i6 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(246071380);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                } else {
                    composerMo14944y.mo14936q(-407704861);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i16 >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o7 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                if ((i18 & 458752) == i17) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM9728c7 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f16 = f14068a;
                float f17 = 2;
                ClosedFloatingPointRange closedFloatingPointRange10 = closedFloatingPointRangeB;
                BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c7, C1840Dp.m23553h(f16 * f17), C1840Dp.m23553h(f16 * f17), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o7), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z3;
                function4 = function3;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange3 = closedFloatingPointRange10;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(246071380);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                } else {
                    composerMo14944y.mo14936q(-407704861);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i16 >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o8 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                if ((i18 & 458752) == i17) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM9728c8 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f18 = f14068a;
                float f19 = 2;
                ClosedFloatingPointRange closedFloatingPointRange11 = closedFloatingPointRangeB;
                BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c8, C1840Dp.m23553h(f18 * f19), C1840Dp.m23553h(f18 * f19), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o8), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z3;
                function4 = function3;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange3 = closedFloatingPointRange11;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10087b(Composer composer2, int i21) {
                        SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10087b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            if ((i4 & 24576) == 0) {
                if ((i5 & 16) == 0) {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    if (composerMo14944y.mo14935p(closedFloatingPointRange2)) {
                        i19 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i6 |= i19;
                } else {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                }
                i19 = Segment.SIZE;
                i6 |= i19;
            } else {
                closedFloatingPointRange2 = closedFloatingPointRange;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    i10 = i3;
                    if (composerMo14944y.mo14940u(i10)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 64;
                if (i12 != 0) {
                    i6 |= 1572864;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i6 |= i13;
                    }
                }
                i14 = i5 & 128;
                if (i14 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
                if ((i4 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
                }
                if ((i6 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composerMo14944y.mo14936q(246071380);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                    } else {
                        composerMo14944y.mo14936q(-407704861);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i16 >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    State stateM15832o9 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                    if ((i18 & 458752) == i17) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM9728c9 = InteractiveComponentSizeKt.m9728c(modifier2);
                    float f110 = f14068a;
                    float f111 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange12 = closedFloatingPointRangeB;
                    BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c9, C1840Dp.m23553h(f110 * f111), C1840Dp.m23553h(f110 * f111), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o9), composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z3;
                    function4 = function3;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange3 = closedFloatingPointRange12;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z3 = true;
                        }
                        if ((i5 & 16) != 0) {
                            closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                            i6 &= -57345;
                        } else {
                            closedFloatingPointRangeB = closedFloatingPointRange2;
                        }
                        if (i9 != 0) {
                            i16 = 0;
                        } else {
                            i16 = i10;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i14 == 0) {
                        }
                        if ((i5 & 256) != 0) {
                            i17 = 131072;
                            i18 = i6 & (-234881025);
                            sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        } else {
                            i17 = 131072;
                            i18 = i6;
                            sliderColorsM10021a = sliderColors;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (mutableInteractionSource2 == null) {
                        composerMo14944y.mo14936q(246071380);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                    } else {
                        composerMo14944y.mo14936q(-407704861);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i16 >= 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    State stateM15832o10 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                    if ((i18 & 458752) == i17) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = m10034G(i16);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM9728c10 = InteractiveComponentSizeKt.m9728c(modifier2);
                    float f112 = f14068a;
                    float f113 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange13 = closedFloatingPointRangeB;
                    BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c10, C1840Dp.m23553h(f112 * f113), C1840Dp.m23553h(f112 * f113), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o10), composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z5 = z3;
                    function4 = function3;
                    sliderColors2 = sliderColorsM10021a;
                    closedFloatingPointRange3 = closedFloatingPointRange13;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10087b(Composer composer2, int i21) {
                            SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10087b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            i10 = i3;
            i12 = i5 & 64;
            if (i12 != 0) {
                i6 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i6 |= i13;
                }
            }
            i14 = i5 & 128;
            if (i14 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i6 |= i15;
            }
            if ((i4 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
            }
            if ((i6 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(246071380);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                } else {
                    composerMo14944y.mo14936q(-407704861);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i16 >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o11 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                if ((i18 & 458752) == i17) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM9728c11 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f114 = f14068a;
                float f115 = 2;
                ClosedFloatingPointRange closedFloatingPointRange14 = closedFloatingPointRangeB;
                BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c11, C1840Dp.m23553h(f114 * f115), C1840Dp.m23553h(f114 * f115), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o11), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z3;
                function4 = function3;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange3 = closedFloatingPointRange14;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(246071380);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                } else {
                    composerMo14944y.mo14936q(-407704861);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i16 >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o12 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                if ((i18 & 458752) == i17) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM9728c12 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f116 = f14068a;
                float f117 = 2;
                ClosedFloatingPointRange closedFloatingPointRange15 = closedFloatingPointRangeB;
                BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c12, C1840Dp.m23553h(f116 * f117), C1840Dp.m23553h(f116 * f117), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o12), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z3;
                function4 = function3;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange3 = closedFloatingPointRange15;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10087b(Composer composer2, int i21) {
                        SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10087b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        z3 = z2;
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                closedFloatingPointRange2 = closedFloatingPointRange;
                if (composerMo14944y.mo14935p(closedFloatingPointRange2)) {
                    i19 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i6 |= i19;
            } else {
                closedFloatingPointRange2 = closedFloatingPointRange;
            }
            i19 = Segment.SIZE;
            i6 |= i19;
        } else {
            closedFloatingPointRange2 = closedFloatingPointRange;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                i10 = i3;
                if (composerMo14944y.mo14940u(i10)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
            i12 = i5 & 64;
            if (i12 != 0) {
                i6 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i6 |= i13;
                }
            }
            i14 = i5 & 128;
            if (i14 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i6 |= i15;
            }
            if ((i4 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
            }
            if ((i6 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(246071380);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                } else {
                    composerMo14944y.mo14936q(-407704861);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i16 >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o13 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                if ((i18 & 458752) == i17) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM9728c13 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f118 = f14068a;
                float f119 = 2;
                ClosedFloatingPointRange closedFloatingPointRange16 = closedFloatingPointRangeB;
                BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c13, C1840Dp.m23553h(f118 * f119), C1840Dp.m23553h(f118 * f119), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o13), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z3;
                function4 = function3;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange3 = closedFloatingPointRange16;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i5 & 16) != 0) {
                        closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                        i6 &= -57345;
                    } else {
                        closedFloatingPointRangeB = closedFloatingPointRange2;
                    }
                    if (i9 != 0) {
                        i16 = 0;
                    } else {
                        i16 = i10;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i14 == 0) {
                    }
                    if ((i5 & 256) != 0) {
                        i17 = 131072;
                        i18 = i6 & (-234881025);
                        sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    } else {
                        i17 = 131072;
                        i18 = i6;
                        sliderColorsM10021a = sliderColors;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (mutableInteractionSource2 == null) {
                    composerMo14944y.mo14936q(246071380);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
                } else {
                    composerMo14944y.mo14936q(-407704861);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i16 >= 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                State stateM15832o14 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
                if ((i18 & 458752) == i17) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = m10034G(i16);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM9728c14 = InteractiveComponentSizeKt.m9728c(modifier2);
                float f1110 = f14068a;
                float f1111 = 2;
                ClosedFloatingPointRange closedFloatingPointRange17 = closedFloatingPointRangeB;
                BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c14, C1840Dp.m23553h(f1110 * f1111), C1840Dp.m23553h(f1110 * f1111), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o14), composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z5 = z3;
                function4 = function3;
                sliderColors2 = sliderColorsM10021a;
                closedFloatingPointRange3 = closedFloatingPointRange17;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10087b(Composer composer2, int i21) {
                        SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10087b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 196608;
        i10 = i3;
        i12 = i5 & 64;
        if (i12 != 0) {
            i6 |= 1572864;
            function2 = function0;
        } else {
            function2 = function0;
            if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i6 |= i13;
            }
        }
        i14 = i5 & 128;
        if (i14 != 0) {
            i6 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i6 |= i15;
        }
        if ((i4 & 100663296) != 0) {
            i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14935p(sliderColors)) ? 33554432 : 67108864;
        }
        if ((i6 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange2;
                }
                if (i9 != 0) {
                    i16 = 0;
                } else {
                    i16 = i10;
                }
                if (i12 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i14 == 0) {
                }
                if ((i5 & 256) != 0) {
                    i17 = 131072;
                    i18 = i6 & (-234881025);
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                } else {
                    i17 = 131072;
                    i18 = i6;
                    sliderColorsM10021a = sliderColors;
                }
            } else {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange2;
                }
                if (i9 != 0) {
                    i16 = 0;
                } else {
                    i16 = i10;
                }
                if (i12 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i14 == 0) {
                }
                if ((i5 & 256) != 0) {
                    i17 = 131072;
                    i18 = i6 & (-234881025);
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                } else {
                    i17 = 131072;
                    i18 = i6;
                    sliderColorsM10021a = sliderColors;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
            }
            if (mutableInteractionSource2 == null) {
                composerMo14944y.mo14936q(246071380);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
            } else {
                composerMo14944y.mo14936q(-407704861);
                composerMo14944y.mo14933n();
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (i16 >= 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            State stateM15832o15 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
            if ((i18 & 458752) == i17) {
                z4 = true;
            } else {
                z4 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L = m10034G(i16);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = m10034G(i16);
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM9728c15 = InteractiveComponentSizeKt.m9728c(modifier2);
            float f1112 = f14068a;
            float f1113 = 2;
            ClosedFloatingPointRange closedFloatingPointRange18 = closedFloatingPointRangeB;
            BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c15, C1840Dp.m23553h(f1112 * f1113), C1840Dp.m23553h(f1112 * f1113), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o15), composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z5 = z3;
            function4 = function3;
            sliderColors2 = sliderColorsM10021a;
            closedFloatingPointRange3 = closedFloatingPointRange18;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange2;
                }
                if (i9 != 0) {
                    i16 = 0;
                } else {
                    i16 = i10;
                }
                if (i12 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i14 == 0) {
                }
                if ((i5 & 256) != 0) {
                    i17 = 131072;
                    i18 = i6 & (-234881025);
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                } else {
                    i17 = 131072;
                    i18 = i6;
                    sliderColorsM10021a = sliderColors;
                }
            } else {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i5 & 16) != 0) {
                    closedFloatingPointRangeB = RangesKt.m151901b(0.0f, 1.0f);
                    i6 &= -57345;
                } else {
                    closedFloatingPointRangeB = closedFloatingPointRange2;
                }
                if (i9 != 0) {
                    i16 = 0;
                } else {
                    i16 = i10;
                }
                if (i12 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i14 == 0) {
                }
                if ((i5 & 256) != 0) {
                    i17 = 131072;
                    i18 = i6 & (-234881025);
                    sliderColorsM10021a = SliderDefaults.f14058a.m10021a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                } else {
                    i17 = 131072;
                    i18 = i6;
                    sliderColorsM10021a = sliderColors;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1962335196, i18, -1, "androidx.compose.material.Slider (Slider.kt:159)");
            }
            if (mutableInteractionSource2 == null) {
                composerMo14944y.mo14936q(246071380);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L2;
            } else {
                composerMo14944y.mo14936q(-407704861);
                composerMo14944y.mo14933n();
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (i16 >= 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            State stateM15832o16 = SnapshotStateKt.m15832o(function1, composerMo14944y, (i18 >> 3) & 14);
            if ((i18 & 458752) == i17) {
                z4 = true;
            } else {
                z4 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L = m10034G(i16);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = m10034G(i16);
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM9728c16 = InteractiveComponentSizeKt.m9728c(modifier2);
            float f1114 = f14068a;
            float f1115 = 2;
            ClosedFloatingPointRange closedFloatingPointRange19 = closedFloatingPointRangeB;
            BoxWithConstraintsKt.m5093a(FocusableKt.m4062a(m10031D(SizeKt.m5472r(modifierM9728c16, C1840Dp.m23553h(f1114 * f1115), C1840Dp.m23553h(f1114 * f1115), 0.0f, 0.0f, 12, null), f3, z3, function1, function3, closedFloatingPointRangeB, i16), z3, mutableInteractionSource3), null, false, ComposableLambdaKt.m16516e(2085116814, true, new SliderKt$Slider$2(closedFloatingPointRangeB, f3, (List) objMo14909L, function3, mutableInteractionSource3, z3, sliderColorsM10021a, stateM15832o16), composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z5 = z3;
            function4 = function3;
            sliderColors2 = sliderColorsM10021a;
            closedFloatingPointRange3 = closedFloatingPointRange19;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10087b(Composer composer2, int i21) {
                    SliderKt.m10038d(f3, function1, modifier3, z5, closedFloatingPointRange3, i16, function4, mutableInteractionSource2, sliderColors2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10087b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m10039e(final boolean z2, final float f3, final List list, final SliderColors sliderColors, final float f4, final MutableInteractionSource mutableInteractionSource, final Modifier modifier, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1679682785);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(list) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(sliderColors) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14939t(f4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(mutableInteractionSource) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(modifier) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        int i5 = i4;
        if ((599187 & i5) == 599186 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1679682785, i5, -1, "androidx.compose.material.SliderImpl (Slider.kt:592)");
            }
            Modifier modifierMo2732j0 = modifier.mo2732j0(f14075h);
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierMo2732j0);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            float fMo4383D1 = density.mo4383D1(f14072e);
            float f5 = f14068a;
            float fMo4383D2 = density.mo4383D1(f5);
            float fMo4395z0 = density.mo4395z0(f4);
            float fM23553h = C1840Dp.m23553h(f5 * 2);
            float fM23553h2 = C1840Dp.m23553h(fMo4395z0 * f3);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            int i6 = i5 >> 6;
            int i7 = i5 << 9;
            m10041g(SizeKt.m5460f(companion2, 0.0f, 1, null), sliderColors, z2, 0.0f, f3, list, fMo4383D2, fMo4383D1, composerMo14944y, (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3078 | ((i5 << 6) & 896) | (i7 & 57344) | (i7 & 458752));
            m10040f(boxScopeInstance, companion2, fM23553h2, mutableInteractionSource, sliderColors, z2, fM23553h, composerMo14944y, (i6 & 7168) | 1572918 | ((i5 << 3) & 57344) | ((i5 << 15) & 458752));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$SliderImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10088b(Composer composer2, int i8) {
                    SliderKt.m10039e(z2, f3, list, sliderColors, f4, mutableInteractionSource, modifier, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10088b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m10040f(final BoxScope boxScope, final Modifier modifier, final float f3, final MutableInteractionSource mutableInteractionSource, final SliderColors sliderColors, final boolean z2, final float f4, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(428907178);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(boxScope) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(mutableInteractionSource) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14935p(sliderColors) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14939t(f4) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        int i5 = i4;
        if ((599187 & i5) == 599186 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(428907178, i5, -1, "androidx.compose.material.SliderThumb (Slider.kt:696)");
            }
            Modifier modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, f3, 0.0f, 0.0f, 0.0f, 14, null);
            Alignment.Companion companion = Alignment.INSTANCE;
            Modifier modifierMo5089a = boxScope.mo5089a(modifierM5395m, companion.m16916h());
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5089a);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objMo14909L == companion3.m14946a()) {
                objMo14909L = SnapshotStateKt.m15823f();
                composerMo14944y.mo14902E(objMo14909L);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objMo14909L;
            boolean z3 = (i5 & 7168) == 2048;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z3 || objMo14909L2 == companion3.m14946a()) {
                objMo14909L2 = new SliderKt$SliderThumb$1$1$1(mutableInteractionSource, snapshotStateList, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            int i6 = i5 >> 9;
            EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L2, composerMo14944y, i6 & 14);
            SpacerKt.m5502a(BackgroundKt.m3851a(ShadowKt.m17183b(HoverableKt.m4084b(IndicationKt.m4097b(SizeKt.m5476v(modifier, f4, f4), mutableInteractionSource, RippleKt.m9987f(false, f14069b, 0L, composerMo14944y, 54, 4)), mutableInteractionSource, false, 2, null), z2 ? !snapshotStateList.isEmpty() ? f14071d : f14070c : C1840Dp.m23553h(0), RoundedCornerShapeKt.m6881f(), false, 0L, 0L, 24, null), ((Color) sliderColors.mo9503c(z2, composerMo14944y, ((i5 >> 15) & 14) | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED)).getValue()).getValue(), RoundedCornerShapeKt.m6881f()), composerMo14944y, 0);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$SliderThumb$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10090b(Composer composer2, int i7) {
                    SliderKt.m10040f(boxScope, modifier, f3, mutableInteractionSource, sliderColors, z2, f4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10090b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m10041g(final Modifier modifier, final SliderColors sliderColors, final boolean z2, final float f3, final float f4, final List list, final float f5, final float f6, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(1833126050);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(sliderColors) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14939t(f4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(list) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14939t(f5) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14939t(f6) ? 8388608 : 4194304;
        }
        if ((i4 & 4793491) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1833126050, i4, -1, "androidx.compose.material.Track (Slider.kt:747)");
            }
            int i5 = ((i4 >> 6) & 14) | 48 | ((i4 << 3) & 896);
            final State stateMo9501a = sliderColors.mo9501a(z2, false, composerMo14944y, i5);
            final State stateMo9501a2 = sliderColors.mo9501a(z2, true, composerMo14944y, i5);
            final State stateMo9502b = sliderColors.mo9502b(z2, false, composerMo14944y, i5);
            final State stateMo9502b2 = sliderColors.mo9502b(z2, true, composerMo14944y, i5);
            boolean zMo14935p = ((29360128 & i4) == 8388608) | ((i4 & 3670016) == 1048576) | composerMo14944y.mo14935p(stateMo9501a) | ((57344 & i4) == 16384) | ((i4 & 7168) == 2048) | composerMo14944y.mo14935p(stateMo9501a2) | composerMo14944y.mo14911N(list) | composerMo14944y.mo14935p(stateMo9502b) | composerMo14944y.mo14935p(stateMo9502b2);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                composer2 = composerMo14944y;
                Object obj = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.SliderKt$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10091b(DrawScope drawScope) {
                        boolean z3 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                        long jM17475a = OffsetKt.m17475a(f5, Offset.m17463n(drawScope.mo18411E0()));
                        long jM17475a2 = OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()) - f5, Offset.m17463n(drawScope.mo18411E0()));
                        long j3 = z3 ? jM17475a2 : jM17475a;
                        if (!z3) {
                            jM17475a = jM17475a2;
                        }
                        long value = ((Color) stateMo9501a.getValue()).getValue();
                        float f7 = f6;
                        StrokeCap.Companion companion = StrokeCap.INSTANCE;
                        long j4 = j3;
                        DrawScope.CC.m18468j(drawScope, value, j3, jM17475a, f7, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        DrawScope.CC.m18468j(drawScope, ((Color) stateMo9501a2.getValue()).getValue(), OffsetKt.m17475a(Offset.m17462m(j4) + ((Offset.m17462m(jM17475a) - Offset.m17462m(j4)) * f3), Offset.m17463n(drawScope.mo18411E0())), OffsetKt.m17475a(Offset.m17462m(j4) + ((Offset.m17462m(jM17475a) - Offset.m17462m(j4)) * f4), Offset.m17463n(drawScope.mo18411E0())), f6, companion.m18177b(), null, 0.0f, null, 0, 480, null);
                        List list2 = list;
                        float f8 = f4;
                        float f9 = f3;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj2 : list2) {
                            float fFloatValue = ((Number) obj2).floatValue();
                            Boolean boolValueOf = Boolean.valueOf(fFloatValue > f8 || fFloatValue < f9);
                            Object arrayList = linkedHashMap.get(boolValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(boolValueOf, arrayList);
                            }
                            ((List) arrayList).add(obj2);
                        }
                        State state = stateMo9502b;
                        State state2 = stateMo9502b2;
                        float f10 = f6;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                            List list3 = (List) entry.getValue();
                            ArrayList arrayList2 = new ArrayList(list3.size());
                            int size = list3.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                arrayList2.add(Offset.m17453d(OffsetKt.m17475a(Offset.m17462m(OffsetKt.m17479e(j4, jM17475a, ((Number) list3.get(i6)).floatValue())), Offset.m17463n(drawScope.mo18411E0()))));
                            }
                            DrawScope.CC.m18471m(drawScope, arrayList2, PointMode.INSTANCE.m18081b(), ((Color) (zBooleanValue ? state : state2).getValue()).getValue(), f10, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m10091b((DrawScope) obj2);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(obj);
                objMo14909L = obj;
            } else {
                composer2 = composerMo14944y;
            }
            CanvasKt.m3938b(modifier, (Function1) objMo14909L, composer2, i4 & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SliderKt$Track$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10092b(Composer composer3, int i6) {
                    SliderKt.m10041g(modifier, sliderColors, z2, f3, f4, list, f5, f6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m10092b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Object m10057w(DraggableState draggableState, float f3, float f4, float f5, Continuation continuation) {
        Object objM4877a = AbstractC0650c.m4877a(draggableState, null, new SliderKt$animateToTarget$2(f3, f4, f5, null), continuation, 1, null);
        return objM4877a == IntrinsicsKt.m151432f() ? objM4877a : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: x */
    public static final Object m10058x(AwaitPointerEventScope awaitPointerEventScope, long j3, int i3, Continuation continuation) {
        SliderKt$awaitSlop$1 sliderKt$awaitSlop$1;
        Ref.FloatRef floatRef;
        if (continuation instanceof SliderKt$awaitSlop$1) {
            sliderKt$awaitSlop$1 = (SliderKt$awaitSlop$1) continuation;
            int i4 = sliderKt$awaitSlop$1.f14258n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sliderKt$awaitSlop$1.f14258n = i4 - Integer.MIN_VALUE;
            } else {
                sliderKt$awaitSlop$1 = new SliderKt$awaitSlop$1(continuation);
            }
        } else {
            sliderKt$awaitSlop$1 = new SliderKt$awaitSlop$1(continuation);
        }
        SliderKt$awaitSlop$1 sliderKt$awaitSlop$2 = sliderKt$awaitSlop$1;
        Object obj = sliderKt$awaitSlop$2.f14257m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = sliderKt$awaitSlop$2.f14258n;
        if (i5 == 0) {
            ResultKt.m150695b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Function2<PointerInputChange, Float, Unit> function2 = new Function2<PointerInputChange, Float, Unit>() { // from class: androidx.compose.material.SliderKt$awaitSlop$postPointerSlop$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10095b(PointerInputChange pointerInputChange, float f3) {
                    pointerInputChange.m19396a();
                    floatRef2.f175966b = f3;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m10095b((PointerInputChange) obj2, ((Number) obj3).floatValue());
                    return Unit.f175455a;
                }
            };
            sliderKt$awaitSlop$2.f14256l = floatRef2;
            sliderKt$awaitSlop$2.f14258n = 1;
            Object objM9536a = DragGestureDetectorCopyKt.m9536a(awaitPointerEventScope, j3, i3, function2, sliderKt$awaitSlop$2);
            if (objM9536a == objF) {
                return objF;
            }
            obj = objM9536a;
            floatRef = floatRef2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) sliderKt$awaitSlop$2.f14256l;
            ResultKt.m150695b(obj);
        }
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return TuplesKt.m150704a(pointerInputChange, Boxing.m151436d(floatRef.f175966b));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final float m10059y(float f3, float f4, float f5) {
        float f6 = f4 - f3;
        float f7 = f6 == 0.0f ? 0.0f : (f5 - f3) / f6;
        float f8 = f7 >= 0.0f ? f7 : 0.0f;
        if (f8 > 1.0f) {
            return 1.0f;
        }
        return f8;
    }

    /* JADX INFO: renamed from: z */
    public static final float m10060z() {
        return f14068a;
    }
}
