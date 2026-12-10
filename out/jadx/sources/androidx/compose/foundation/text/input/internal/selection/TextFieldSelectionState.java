package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.content.TransferableContent_androidKt;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text.input.internal.IndexTransformationType;
import androidx.compose.foundation.text.input.internal.MathUtilsKt;
import androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SelectionLayout;
import androidx.compose.foundation.text.selection.SelectionLayoutKt;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text.selection.TextSelectionDelegateKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.hapticfeedback.HapticFeedback;
import androidx.compose.p005ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.platform.ClipEntry;
import androidx.compose.p005ui.platform.ClipboardManager;
import androidx.compose.p005ui.platform.TextToolbar;
import androidx.compose.p005ui.platform.TextToolbarStatus;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0006Á\u0001Â\u0001Ã\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001a\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\bH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010%JQ\u00105\u001a\u0002042\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\bH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u00106J<\u0010:\u001a\u0002042\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\b\u00109\u001a\u0004\u0018\u0001042\u0006\u0010\u0019\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0002ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020\bH\u0000¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u001f¢\u0006\u0004\b@\u0010!JE\u0010G\u001a\u00020\u00162\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\bG\u0010HJ\u0014\u0010I\u001a\u00020\u0016*\u00020\u0015H\u0086@¢\u0006\u0004\bI\u0010\u0018J\u001c\u0010J\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\bH\u0086@¢\u0006\u0004\bJ\u0010\u001bJ\u0010\u0010K\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bK\u0010\u001dJ\u0015\u0010N\u001a\u00020\u00162\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0016¢\u0006\u0004\bP\u0010%J\u0014\u0010Q\u001a\u00020\u0016*\u00020\u0015H\u0086@¢\u0006\u0004\bQ\u0010\u0018J:\u0010W\u001a\u00020\u0016*\u00020\u00152\b\u0010S\u001a\u0004\u0018\u00010R2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00160T2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160TH\u0086@¢\u0006\u0004\bW\u0010XJ\"\u0010Y\u001a\u00020\u0016*\u00020\u00152\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00160TH\u0086@¢\u0006\u0004\bY\u0010ZJ\u001f\u0010[\u001a\u00020=2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010<\u001a\u00020\bH\u0000¢\u0006\u0004\b[\u0010\\J \u0010`\u001a\u00020\u00162\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u00020\u0016¢\u0006\u0004\bb\u0010%J\r\u0010c\u001a\u00020\b¢\u0006\u0004\bc\u0010\u0010J\r\u0010d\u001a\u00020\u0016¢\u0006\u0004\bd\u0010%J\r\u0010e\u001a\u00020\b¢\u0006\u0004\be\u0010\u0010J\u0017\u0010g\u001a\u00020\u00162\b\b\u0002\u0010f\u001a\u00020\b¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\b¢\u0006\u0004\bi\u0010\u0010J\r\u0010j\u001a\u00020\u0016¢\u0006\u0004\bj\u0010%J\r\u0010k\u001a\u00020\b¢\u0006\u0004\bk\u0010\u0010J\r\u0010l\u001a\u00020\u0016¢\u0006\u0004\bl\u0010%J\r\u0010m\u001a\u00020\u0016¢\u0006\u0004\bm\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010u\u001a\u0004\bx\u0010\u0010\"\u0004\by\u0010hR\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010uR\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R1\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0081\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010\u0010\"\u0005\b\u0085\u0001\u0010hR4\u0010\u008e\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u0001\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R9\u0010\u0094\u0001\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u00020\u00118B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0083\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R8\u0010\u0097\u0001\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u00020\u00118B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0017\n\u0006\b\u0095\u0001\u0010\u0083\u0001\u001a\u0005\bu\u0010\u0091\u0001\"\u0006\b\u0096\u0001\u0010\u0093\u0001R7\u0010\u009d\u0001\u001a\u0004\u0018\u00010]2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010]8F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0083\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R5\u0010¤\u0001\u001a\u00030\u009e\u00012\b\u0010\u0081\u0001\u001a\u00030\u009e\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010\u0083\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R1\u0010¨\u0001\u001a\u00020\b2\u0007\u0010\u0081\u0001\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0006\b¥\u0001\u0010\u0083\u0001\u001a\u0005\b¦\u0001\u0010\u0010\"\u0005\b§\u0001\u0010hR1\u0010M\u001a\u00020L2\u0007\u0010\u0081\u0001\u001a\u00020L8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b©\u0001\u0010\u0083\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0005\b¬\u0001\u0010OR\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010²\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010mR\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001d\u0010¸\u0001\u001a\u00020\u00118BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b·\u0001\u0010\u0091\u0001R\u001a\u0010¼\u0001\u001a\u0005\u0018\u00010¹\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001R\u0016\u0010¾\u0001\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010\u0010R\u001a\u0010À\u0001\u001a\u00020\u00118Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¿\u0001\u0010\u0091\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Ä\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/ui/unit/Density;", "density", "", "enabled", "readOnly", "isFocused", "isPassword", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/unit/Density;ZZZZ)V", "h0", "()Z", "Landroidx/compose/ui/geometry/Offset;", "offset", "q0", "(J)Z", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "J", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isStartHandle", "L", "(Landroidx/compose/ui/input/pointer/PointerInputScope;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n0", "Landroidx/compose/ui/geometry/Rect;", "Q", "()Landroidx/compose/ui/geometry/Rect;", "Y", "(Z)J", "k0", "()V", "p0", "contentRect", "C0", "(Landroidx/compose/ui/geometry/Rect;)V", "g0", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "textFieldCharSequence", "", "startOffset", "endOffset", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "adjustment", "allowPreviousSelectionCollapsed", "isStartOfSelection", "Landroidx/compose/ui/text/TextRange;", "G0", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;IIZLandroidx/compose/foundation/text/selection/SelectionAdjustment;ZZ)J", "rawStartOffset", "rawEndOffset", "previousSelection", "d0", "(IILandroidx/compose/ui/text/TextRange;ZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)J", "includePosition", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "S", "(Z)Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "hapticFeedBack", "Landroidx/compose/ui/platform/ClipboardManager;", "clipboardManager", "Landroidx/compose/ui/platform/TextToolbar;", "textToolbar", "E0", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;Landroidx/compose/ui/platform/ClipboardManager;Landroidx/compose/ui/platform/TextToolbar;Landroidx/compose/ui/unit/Density;ZZZ)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "s0", "l0", "Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;", "textToolbarState", "I0", "(Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;)V", "P", "O", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Lkotlin/Function0;", "requestFocus", "showKeyboard", "N", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D0", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "(ZZ)Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "Landroidx/compose/foundation/text/Handle;", "handle", C14170v8.h.f104147L, "F0", "(Landroidx/compose/foundation/text/Handle;J)V", "D", "A", "H", "z", "cancelSelection", "E", "(Z)V", "B", "o0", "C", "r0", "I", "a", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "c", "Landroidx/compose/ui/unit/Density;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "e", "f", "i0", "v0", "g", "h", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "i", "Landroidx/compose/ui/platform/TextToolbar;", "j", "Landroidx/compose/ui/platform/ClipboardManager;", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/runtime/MutableState;", "j0", "w0", "isInTouchMode", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "l", "Lkotlin/jvm/functions/Function0;", "getReceiveContentConfiguration", "()Lkotlin/jvm/functions/Function0;", "y0", "(Lkotlin/jvm/functions/Function0;)V", "receiveContentConfiguration", "m", "c0", "()J", "A0", "(J)V", "startTextLayoutPositionInWindow", C13832nb.f102296q, "x0", "rawHandleDragPosition", "o", "V", "()Landroidx/compose/foundation/text/Handle;", "u0", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;", TtmlNode.TAG_P, "U", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;", "t0", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;)V", "directDragGestureInitiator", CampaignEx.JSON_KEY_AD_Q, "b0", "z0", "showCursorHandle", "r", "f0", "()Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;", "B0", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "s", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "previousSelectionLayout", "t", "previousRawDragOffset", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "u", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "pressInteraction", "R", "currentTextLayoutPositionInWindow", "Landroidx/compose/ui/layout/LayoutCoordinates;", "e0", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "textLayoutCoordinates", "W", "editable", "X", "handleDragPosition", "InputType", "TextFieldMouseSelectionObserver", "TextFieldTextDragObserver", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldSelectionState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TransformedTextFieldState textFieldState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextLayoutState textLayoutState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Density density;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean readOnly;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isFocused;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isPassword;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private HapticFeedback hapticFeedBack;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private TextToolbar textToolbar;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private ClipboardManager clipboardManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState isInTouchMode = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Function0 receiveContentConfiguration;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState startTextLayoutPositionInWindow;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState rawHandleDragPosition;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final MutableState draggingHandle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final MutableState directDragGestureInitiator;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableState showCursorHandle;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MutableState textToolbarState;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private SelectionLayout previousSelectionLayout;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int previousRawDragOffset;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private PressInteraction.Press pressInteraction;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum InputType {
        None,
        Touch,
        Mouse
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u001c\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldMouseSelectionObserver;", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "Lkotlin/Function0;", "", "requestFocus", "<init>", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/geometry/Offset;", "dragPosition", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "adjustment", "", "isStartOfSelection", "Landroidx/compose/ui/text/TextRange;", "f", "(JLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "downPosition", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "e", "(J)Z", "c", "Lkotlin/jvm/functions/Function0;", "", "I", "dragBeginOffsetInText", "J", "dragBeginPosition", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class TextFieldMouseSelectionObserver implements MouseSelectionObserver {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function0 requestFocus;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int dragBeginOffsetInText = -1;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private long dragBeginPosition = Offset.INSTANCE.m17473b();

        public TextFieldMouseSelectionObserver(Function0 function0) {
            this.requestFocus = function0;
        }

        /* JADX INFO: renamed from: f */
        private final long m8295f(long dragPosition, SelectionAdjustment adjustment, boolean isStartOfSelection) {
            Integer numValueOf = Integer.valueOf(this.dragBeginOffsetInText);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : TextFieldSelectionState.this.textLayoutState.m8029h(this.dragBeginPosition, false);
            int iM8029h = TextFieldSelectionState.this.textLayoutState.m8029h(dragPosition, false);
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            long jM8211G0 = textFieldSelectionState.m8211G0(textFieldSelectionState.textFieldState.m8061l(), iIntValue, iM8029h, false, adjustment, false, isStartOfSelection);
            if (this.dragBeginOffsetInText == -1 && !TextRange.m22389h(jM8211G0)) {
                this.dragBeginOffsetInText = TextRange.m22395n(jM8211G0);
            }
            if (TextRange.m22394m(jM8211G0)) {
                jM8211G0 = TextFieldSelectionStateKt.m8328d(jM8211G0);
            }
            TextFieldSelectionState.this.textFieldState.m8072y(jM8211G0);
            TextFieldSelectionState.this.m8272I0(TextToolbarState.Selection);
            return jM8211G0;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: a */
        public boolean mo8296a(final long dragPosition, SelectionAdjustment adjustment) {
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.m8061l().length() == 0) {
                return false;
            }
            TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onDrag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Mouse.onDrag " + ((Object) Offset.m17469t(dragPosition));
                }
            });
            m8295f(dragPosition, adjustment, false);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: b */
        public void mo8297b() {
            TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onDragDone$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Mouse.onDragDone";
                }
            });
            TextFieldSelectionState.this.m8288t0(InputType.None);
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: c */
        public boolean mo8298c(long dragPosition) {
            TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtendDrag$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Mouse.onExtendDrag";
                }
            });
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: d */
        public boolean mo8299d(long downPosition, SelectionAdjustment adjustment) {
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.m8061l().length() == 0) {
                return false;
            }
            TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onStart$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Mouse.onStart";
                }
            });
            TextFieldSelectionState.this.m8288t0(InputType.Mouse);
            this.requestFocus.invoke();
            TextFieldSelectionState.this.previousRawDragOffset = -1;
            this.dragBeginOffsetInText = -1;
            this.dragBeginPosition = downPosition;
            this.dragBeginOffsetInText = TextRange.m22395n(m8295f(downPosition, adjustment, true));
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: e */
        public boolean mo8300e(long downPosition) {
            TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtend$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Mouse.onExtend";
                }
            });
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u001c\u0010\u0019\u001a\u00020\t8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u001c\u0010\u001a\u001a\u00020\t8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldTextDragObserver;", "Landroidx/compose/foundation/text/TextDragObserver;", "Lkotlin/Function0;", "", "requestFocus", "<init>", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function0;)V", "e", "()V", "Landroidx/compose/ui/geometry/Offset;", "point", "a", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "onStop", "onCancel", "startPoint", "c", "delta", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "", "I", "dragBeginOffsetInText", "J", "dragBeginPosition", "dragTotalDistance", "Landroidx/compose/foundation/text/Handle;", "Landroidx/compose/foundation/text/Handle;", "actingHandle", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class TextFieldTextDragObserver implements TextDragObserver {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function0 requestFocus;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int dragBeginOffsetInText = -1;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private long dragBeginPosition;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private long dragTotalDistance;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private Handle actingHandle;

        public TextFieldTextDragObserver(Function0 function0) {
            this.requestFocus = function0;
            Offset.Companion companion = Offset.INSTANCE;
            this.dragBeginPosition = companion.m17473b();
            this.dragTotalDistance = companion.m17474c();
            this.actingHandle = Handle.SelectionEnd;
        }

        /* JADX INFO: renamed from: e */
        private final void m8306e() {
            if (OffsetKt.m17477c(this.dragBeginPosition)) {
                TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onDragStop$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "Touch.onDragStop";
                    }
                });
                TextFieldSelectionState.this.m8264D();
                this.dragBeginOffsetInText = -1;
                Offset.Companion companion = Offset.INSTANCE;
                this.dragBeginPosition = companion.m17473b();
                this.dragTotalDistance = companion.m17474c();
                TextFieldSelectionState.this.previousRawDragOffset = -1;
                TextFieldSelectionState.this.m8288t0(InputType.None);
                this.requestFocus.invoke();
            }
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* JADX INFO: renamed from: a */
        public void mo7248a(long point) {
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* JADX INFO: renamed from: b */
        public void mo7249b(long delta) {
            int iIntValue;
            int iM8029h;
            SelectionAdjustment selectionAdjustmentM8678o;
            Handle handle;
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.m8061l().length() == 0) {
                return;
            }
            long jM17467r = Offset.m17467r(this.dragTotalDistance, delta);
            this.dragTotalDistance = jM17467r;
            final long jM17467r2 = Offset.m17467r(this.dragBeginPosition, jM17467r);
            TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onDrag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Touch.onDrag at " + ((Object) Offset.m17469t(jM17467r2));
                }
            });
            if (this.dragBeginOffsetInText >= 0 || TextFieldSelectionState.this.textLayoutState.m8031k(jM17467r2)) {
                Integer numValueOf = Integer.valueOf(this.dragBeginOffsetInText);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : TextFieldSelectionState.this.textLayoutState.m8029h(this.dragBeginPosition, false);
                iM8029h = TextFieldSelectionState.this.textLayoutState.m8029h(jM17467r2, false);
                if (this.dragBeginOffsetInText < 0 && iIntValue == iM8029h) {
                    return;
                }
                selectionAdjustmentM8678o = SelectionAdjustment.INSTANCE.m8678o();
                TextFieldSelectionState.this.m8272I0(TextToolbarState.Selection);
            } else {
                iIntValue = TextLayoutState.m8022i(TextFieldSelectionState.this.textLayoutState, this.dragBeginPosition, false, 2, null);
                iM8029h = TextLayoutState.m8022i(TextFieldSelectionState.this.textLayoutState, jM17467r2, false, 2, null);
                selectionAdjustmentM8678o = iIntValue == iM8029h ? SelectionAdjustment.INSTANCE.m8676m() : SelectionAdjustment.INSTANCE.m8678o();
            }
            int i3 = iIntValue;
            int i4 = iM8029h;
            SelectionAdjustment selectionAdjustment = selectionAdjustmentM8678o;
            long selection = TextFieldSelectionState.this.textFieldState.m8061l().getSelection();
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            long jM8212H0 = TextFieldSelectionState.m8212H0(textFieldSelectionState, textFieldSelectionState.textFieldState.m8061l(), i3, i4, false, selectionAdjustment, false, false, 64, null);
            if (this.dragBeginOffsetInText == -1 && !TextRange.m22389h(jM8212H0)) {
                this.dragBeginOffsetInText = TextRange.m22395n(jM8212H0);
            }
            if (TextRange.m22394m(jM8212H0)) {
                jM8212H0 = TextFieldSelectionStateKt.m8328d(jM8212H0);
            }
            if (!TextRange.m22388g(jM8212H0, selection)) {
                if (TextRange.m22395n(jM8212H0) == TextRange.m22395n(selection) || TextRange.m22390i(jM8212H0) != TextRange.m22390i(selection)) {
                    handle = ((TextRange.m22395n(jM8212H0) != TextRange.m22395n(selection) || TextRange.m22390i(jM8212H0) == TextRange.m22390i(selection)) && ((float) (TextRange.m22395n(jM8212H0) + TextRange.m22390i(jM8212H0))) / 2.0f <= ((float) (TextRange.m22395n(selection) + TextRange.m22390i(selection))) / 2.0f) ? Handle.SelectionStart : Handle.SelectionEnd;
                } else {
                    handle = Handle.SelectionStart;
                }
                this.actingHandle = handle;
            }
            if (TextRange.m22389h(selection) || !TextRange.m22389h(jM8212H0)) {
                TextFieldSelectionState.this.textFieldState.m8072y(jM8212H0);
            }
            TextFieldSelectionState.this.m8268F0(this.actingHandle, jM17467r2);
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* JADX INFO: renamed from: c */
        public void mo7250c(final long startPoint) {
            if (TextFieldSelectionState.this.enabled) {
                TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onStart$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "Touch.onDragStart after longPress at " + ((Object) Offset.m17469t(startPoint));
                    }
                });
                TextFieldSelectionState.this.m8268F0(this.actingHandle, startPoint);
                TextFieldSelectionState.this.m8260z0(false);
                TextFieldSelectionState.this.m8288t0(InputType.Touch);
                this.dragBeginPosition = startPoint;
                this.dragTotalDistance = Offset.INSTANCE.m17474c();
                TextFieldSelectionState.this.previousRawDragOffset = -1;
                if (TextFieldSelectionState.this.textLayoutState.m8031k(startPoint)) {
                    if (TextFieldSelectionState.this.textFieldState.m8061l().length() == 0) {
                        return;
                    }
                    int iM8022i = TextLayoutState.m8022i(TextFieldSelectionState.this.textLayoutState, startPoint, false, 2, null);
                    long jM8212H0 = TextFieldSelectionState.m8212H0(TextFieldSelectionState.this, new TextFieldCharSequence(TextFieldSelectionState.this.textFieldState.m8061l(), TextRange.INSTANCE.m22400a(), null, null, 12, null), iM8022i, iM8022i, false, SelectionAdjustment.INSTANCE.m8678o(), false, false, 96, null);
                    TextFieldSelectionState.this.textFieldState.m8072y(jM8212H0);
                    TextFieldSelectionState.this.m8272I0(TextToolbarState.Selection);
                    this.dragBeginOffsetInText = TextRange.m22395n(jM8212H0);
                    return;
                }
                int iM8022i2 = TextLayoutState.m8022i(TextFieldSelectionState.this.textLayoutState, startPoint, false, 2, null);
                HapticFeedback hapticFeedback = TextFieldSelectionState.this.hapticFeedBack;
                if (hapticFeedback != null) {
                    hapticFeedback.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
                }
                TextFieldSelectionState.this.textFieldState.m8066q(iM8022i2);
                TextFieldSelectionState.this.m8260z0(true);
                TextFieldSelectionState.this.m8272I0(TextToolbarState.Cursor);
            }
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* JADX INFO: renamed from: d */
        public void mo7251d() {
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onCancel() {
            m8306e();
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onStop() {
            m8306e();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11161a;

        static {
            int[] iArr = new int[IndexTransformationType.values().length];
            try {
                iArr[IndexTransformationType.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IndexTransformationType.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IndexTransformationType.Insertion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IndexTransformationType.Replacement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11161a = iArr;
        }
    }

    public TextFieldSelectionState(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, Density density, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.density = density;
        this.enabled = z2;
        this.readOnly = z3;
        this.isFocused = z4;
        this.isPassword = z5;
        Offset.Companion companion = Offset.INSTANCE;
        this.startTextLayoutPositionInWindow = SnapshotStateKt__SnapshotStateKt.m15856e(Offset.m17453d(companion.m17473b()), null, 2, null);
        this.rawHandleDragPosition = SnapshotStateKt__SnapshotStateKt.m15856e(Offset.m17453d(companion.m17473b()), null, 2, null);
        this.draggingHandle = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.directDragGestureInitiator = SnapshotStateKt__SnapshotStateKt.m15856e(InputType.None, null, 2, null);
        this.showCursorHandle = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
        this.textToolbarState = SnapshotStateKt__SnapshotStateKt.m15856e(TextToolbarState.None, null, 2, null);
        this.previousRawDragOffset = -1;
    }

    /* JADX INFO: renamed from: A0 */
    private final void m8207A0(long j3) {
        this.startTextLayoutPositionInWindow.setValue(Offset.m17453d(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public final void m8208B0(TextToolbarState textToolbarState) {
        this.textToolbarState.setValue(textToolbarState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public final void m8209C0(Rect contentRect) {
        TextToolbar textToolbar = this.textToolbar;
        if (textToolbar != null) {
            boolean zM8293z = m8293z();
            final TextToolbarState textToolbarState = TextToolbarState.None;
            Function0<Unit> function0 = !zM8293z ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168152invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168152invoke() {
                    TextFieldSelectionState.m8210F(this, false, 1, null);
                    this.f11280g.m8272I0(textToolbarState);
                }
            };
            Function0<Unit> function1 = !m8262B() ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168153invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168153invoke() {
                    this.m8285o0();
                    this.f11283g.m8272I0(textToolbarState);
                }
            };
            Function0<Unit> function2 = !m8261A() ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168154invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168154invoke() {
                    this.m8270H();
                    this.f11286g.m8272I0(textToolbarState);
                }
            };
            boolean zM8263C = m8263C();
            final TextToolbarState textToolbarState2 = TextToolbarState.Selection;
            textToolbar.mo6912b(contentRect, function0, function1, function2, !zM8263C ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168155invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168155invoke() {
                    this.m8286r0();
                    this.f11289g.m8272I0(textToolbarState2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m8210F(TextFieldSelectionState textFieldSelectionState, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        textFieldSelectionState.m8266E(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final long m8211G0(TextFieldCharSequence textFieldCharSequence, int startOffset, int endOffset, boolean isStartHandle, SelectionAdjustment adjustment, boolean allowPreviousSelectionCollapsed, boolean isStartOfSelection) {
        HapticFeedback hapticFeedback;
        TextRange textRangeM22383b = TextRange.m22383b(textFieldCharSequence.getSelection());
        long packedValue = textRangeM22383b.getPackedValue();
        if (isStartOfSelection || (!allowPreviousSelectionCollapsed && TextRange.m22389h(packedValue))) {
            textRangeM22383b = null;
        }
        long jM8228d0 = m8228d0(startOffset, endOffset, textRangeM22383b, isStartHandle, adjustment);
        if (TextRange.m22388g(jM8228d0, textFieldCharSequence.getSelection())) {
            return jM8228d0;
        }
        boolean z2 = TextRange.m22394m(jM8228d0) != TextRange.m22394m(textFieldCharSequence.getSelection()) && TextRange.m22388g(TextRangeKt.m22402b(TextRange.m22390i(jM8228d0), TextRange.m22395n(jM8228d0)), textFieldCharSequence.getSelection());
        if (m8283j0() && !z2 && (hapticFeedback = this.hapticFeedBack) != null) {
            hapticFeedback.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
        }
        return jM8228d0;
    }

    /* JADX INFO: renamed from: H0 */
    static /* synthetic */ long m8212H0(TextFieldSelectionState textFieldSelectionState, TextFieldCharSequence textFieldCharSequence, int i3, int i4, boolean z2, SelectionAdjustment selectionAdjustment, boolean z3, boolean z4, int i5, Object obj) {
        return textFieldSelectionState.m8211G0(textFieldCharSequence, i3, i4, z2, selectionAdjustment, (i5 & 32) != 0 ? false : z3, (i5 & 64) != 0 ? false : z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: J */
    public final Object m8213J(PointerInputScope pointerInputScope, Continuation continuation) throws Throwable {
        TextFieldSelectionState$detectCursorHandleDragGestures$1 textFieldSelectionState$detectCursorHandleDragGestures$1;
        TextFieldSelectionState textFieldSelectionState;
        Ref.LongRef longRef;
        Throwable th;
        Ref.LongRef longRef2;
        if (continuation instanceof TextFieldSelectionState$detectCursorHandleDragGestures$1) {
            textFieldSelectionState$detectCursorHandleDragGestures$1 = (TextFieldSelectionState$detectCursorHandleDragGestures$1) continuation;
            int i3 = textFieldSelectionState$detectCursorHandleDragGestures$1.f11181q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$detectCursorHandleDragGestures$1.f11181q = i3 - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$detectCursorHandleDragGestures$1 = new TextFieldSelectionState$detectCursorHandleDragGestures$1(this, continuation);
            }
        } else {
            textFieldSelectionState$detectCursorHandleDragGestures$1 = new TextFieldSelectionState$detectCursorHandleDragGestures$1(this, continuation);
        }
        TextFieldSelectionState$detectCursorHandleDragGestures$1 textFieldSelectionState$detectCursorHandleDragGestures$2 = textFieldSelectionState$detectCursorHandleDragGestures$1;
        Object obj = textFieldSelectionState$detectCursorHandleDragGestures$2.f11179o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textFieldSelectionState$detectCursorHandleDragGestures$2.f11181q;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef2 = (Ref.LongRef) textFieldSelectionState$detectCursorHandleDragGestures$2.f11178n;
            longRef = (Ref.LongRef) textFieldSelectionState$detectCursorHandleDragGestures$2.f11177m;
            textFieldSelectionState = (TextFieldSelectionState) textFieldSelectionState$detectCursorHandleDragGestures$2.f11176l;
            try {
                ResultKt.m150695b(obj);
                m8214K(longRef, longRef2, textFieldSelectionState);
                return Unit.f175455a;
            } catch (Throwable th2) {
                th = th2;
                m8214K(longRef, longRef2, textFieldSelectionState);
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        Offset.Companion companion = Offset.INSTANCE;
        longRef3.f175968b = companion.m17473b();
        final Ref.LongRef longRef4 = new Ref.LongRef();
        longRef4.f175968b = companion.m17473b();
        try {
            Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m8311b(long j3) {
                    longRef3.f175968b = SelectionHandlesKt.m8746a(this.m8277T().m17491j());
                    longRef4.f175968b = Offset.INSTANCE.m17474c();
                    this.m8291w0(true);
                    this.m8240k0();
                    this.m8268F0(Handle.Cursor, longRef3.f175968b);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m8311b(((Offset) obj2).getPackedValue());
                    return Unit.f175455a;
                }
            };
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168146invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168146invoke() {
                    TextFieldSelectionState.m8214K(longRef3, longRef4, this);
                }
            };
            Function0<Unit> function2 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168147invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168147invoke() {
                    TextFieldSelectionState.m8214K(longRef3, longRef4, this);
                }
            };
            Function2<PointerInputChange, Offset, Unit> function3 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8312b(PointerInputChange pointerInputChange, long j3) {
                    Ref.LongRef longRef5 = longRef4;
                    longRef5.f175968b = Offset.m17467r(longRef5.f175968b, j3);
                    this.m8268F0(Handle.Cursor, Offset.m17467r(longRef3.f175968b, longRef4.f175968b));
                    TextFieldSelectionState textFieldSelectionState2 = this;
                    if (textFieldSelectionState2.m8250q0(textFieldSelectionState2.m8280X())) {
                        pointerInputChange.m19396a();
                        HapticFeedback hapticFeedback = this.hapticFeedBack;
                        if (hapticFeedback != null) {
                            hapticFeedback.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m8312b((PointerInputChange) obj2, ((Offset) obj3).getPackedValue());
                    return Unit.f175455a;
                }
            };
            textFieldSelectionState$detectCursorHandleDragGestures$2.f11176l = this;
            textFieldSelectionState$detectCursorHandleDragGestures$2.f11177m = longRef3;
            textFieldSelectionState$detectCursorHandleDragGestures$2.f11178n = longRef4;
            textFieldSelectionState$detectCursorHandleDragGestures$2.f11181q = 1;
            if (DragGestureDetectorKt.m4589k(pointerInputScope, function1, function0, function2, function3, textFieldSelectionState$detectCursorHandleDragGestures$2) == objF) {
                return objF;
            }
            textFieldSelectionState = this;
            longRef = longRef3;
            longRef2 = longRef4;
            m8214K(longRef, longRef2, textFieldSelectionState);
            return Unit.f175455a;
        } catch (Throwable th3) {
            textFieldSelectionState = this;
            longRef = longRef3;
            th = th3;
            longRef2 = longRef4;
            m8214K(longRef, longRef2, textFieldSelectionState);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final void m8214K(Ref.LongRef longRef, Ref.LongRef longRef2, TextFieldSelectionState textFieldSelectionState) {
        if (OffsetKt.m17477c(longRef.f175968b)) {
            Offset.Companion companion = Offset.INSTANCE;
            longRef.f175968b = companion.m17473b();
            longRef2.f175968b = companion.m17473b();
            textFieldSelectionState.m8264D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: L */
    public final Object m8215L(PointerInputScope pointerInputScope, final boolean z2, Continuation continuation) throws Throwable {
        TextFieldSelectionState$detectSelectionHandleDragGestures$1 textFieldSelectionState$detectSelectionHandleDragGestures$1;
        final Handle handle;
        Ref.LongRef longRef;
        final TextFieldSelectionState textFieldSelectionState;
        Ref.LongRef longRef2;
        if (continuation instanceof TextFieldSelectionState$detectSelectionHandleDragGestures$1) {
            textFieldSelectionState$detectSelectionHandleDragGestures$1 = (TextFieldSelectionState$detectSelectionHandleDragGestures$1) continuation;
            int i3 = textFieldSelectionState$detectSelectionHandleDragGestures$1.f11200r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$detectSelectionHandleDragGestures$1.f11200r = i3 - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$detectSelectionHandleDragGestures$1 = new TextFieldSelectionState$detectSelectionHandleDragGestures$1(this, continuation);
            }
        } else {
            textFieldSelectionState$detectSelectionHandleDragGestures$1 = new TextFieldSelectionState$detectSelectionHandleDragGestures$1(this, continuation);
        }
        TextFieldSelectionState$detectSelectionHandleDragGestures$1 textFieldSelectionState$detectSelectionHandleDragGestures$2 = textFieldSelectionState$detectSelectionHandleDragGestures$1;
        Object obj = textFieldSelectionState$detectSelectionHandleDragGestures$2.f11198p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textFieldSelectionState$detectSelectionHandleDragGestures$2.f11200r;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            handle = (Handle) textFieldSelectionState$detectSelectionHandleDragGestures$2.f11197o;
            longRef = (Ref.LongRef) textFieldSelectionState$detectSelectionHandleDragGestures$2.f11196n;
            longRef2 = (Ref.LongRef) textFieldSelectionState$detectSelectionHandleDragGestures$2.f11195m;
            textFieldSelectionState = (TextFieldSelectionState) textFieldSelectionState$detectSelectionHandleDragGestures$2.f11194l;
            try {
                ResultKt.m150695b(obj);
                TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + this.f11217g.m8279V() + " definedOn: " + handle;
                    }
                });
                if (textFieldSelectionState.m8279V() == handle) {
                    m8216M(longRef2, textFieldSelectionState, longRef);
                }
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + this.f11217g.m8279V() + " definedOn: " + handle;
                    }
                });
                if (textFieldSelectionState.m8279V() == handle) {
                    m8216M(longRef2, textFieldSelectionState, longRef);
                }
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        Offset.Companion companion = Offset.INSTANCE;
        longRef3.f175968b = companion.m17473b();
        final Ref.LongRef longRef4 = new Ref.LongRef();
        longRef4.f175968b = companion.m17474c();
        final Handle handle2 = z2 ? Handle.SelectionStart : Handle.SelectionEnd;
        try {
            Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m8313b(long j3) {
                    longRef3.f175968b = SelectionHandlesKt.m8746a(this.m8220Y(z2));
                    this.m8268F0(handle2, longRef3.f175968b);
                    longRef4.f175968b = Offset.INSTANCE.m17474c();
                    this.previousRawDragOffset = -1;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m8313b(((Offset) obj2).getPackedValue());
                    return Unit.f175455a;
                }
            };
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168148invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168148invoke() {
                    TextFieldSelectionState.m8216M(longRef3, this, longRef4);
                }
            };
            Function0<Unit> function2 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168149invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168149invoke() {
                    TextFieldSelectionState.m8216M(longRef3, this, longRef4);
                }
            };
            Function2<PointerInputChange, Offset, Unit> function3 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8314b(PointerInputChange pointerInputChange, long j3) {
                    Ref.LongRef longRef5 = longRef4;
                    longRef5.f175968b = Offset.m17467r(longRef5.f175968b, j3);
                    TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
                    if (textLayoutResultM8027f == null) {
                        return;
                    }
                    this.m8268F0(handle2, Offset.m17467r(longRef3.f175968b, longRef4.f175968b));
                    int iM22370x = z2 ? textLayoutResultM8027f.m22370x(this.m8280X()) : TextRange.m22395n(this.textFieldState.m8061l().getSelection());
                    int iM22390i = z2 ? TextRange.m22390i(this.textFieldState.m8061l().getSelection()) : textLayoutResultM8027f.m22370x(this.m8280X());
                    long selection = this.textFieldState.m8061l().getSelection();
                    TextFieldSelectionState textFieldSelectionState2 = this;
                    long jM8212H0 = TextFieldSelectionState.m8212H0(textFieldSelectionState2, textFieldSelectionState2.textFieldState.m8061l(), iM22370x, iM22390i, z2, SelectionAdjustment.INSTANCE.m8675l(), false, false, 96, null);
                    if (TextRange.m22389h(selection) || !TextRange.m22389h(jM8212H0)) {
                        this.textFieldState.m8072y(jM8212H0);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m8314b((PointerInputChange) obj2, ((Offset) obj3).getPackedValue());
                    return Unit.f175455a;
                }
            };
            textFieldSelectionState$detectSelectionHandleDragGestures$2.f11194l = this;
            textFieldSelectionState$detectSelectionHandleDragGestures$2.f11195m = longRef3;
            textFieldSelectionState$detectSelectionHandleDragGestures$2.f11196n = longRef4;
            textFieldSelectionState$detectSelectionHandleDragGestures$2.f11197o = handle2;
            textFieldSelectionState$detectSelectionHandleDragGestures$2.f11200r = 1;
            handle = handle2;
            longRef = longRef4;
            try {
                if (DragGestureDetectorKt.m4589k(pointerInputScope, function1, function0, function2, function3, textFieldSelectionState$detectSelectionHandleDragGestures$2) == objF) {
                    return objF;
                }
                textFieldSelectionState = this;
                longRef2 = longRef3;
                TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + this.f11217g.m8279V() + " definedOn: " + handle;
                    }
                });
                if (textFieldSelectionState.m8279V() == handle) {
                    m8216M(longRef2, textFieldSelectionState, longRef);
                }
                return Unit.f175455a;
            } catch (Throwable th2) {
                th = th2;
                textFieldSelectionState = this;
                longRef2 = longRef3;
                TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "Selection Handle drag cancelled for draggingHandle: " + this.f11217g.m8279V() + " definedOn: " + handle;
                    }
                });
                if (textFieldSelectionState.m8279V() == handle) {
                    m8216M(longRef2, textFieldSelectionState, longRef);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            handle = handle2;
            longRef = longRef4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final void m8216M(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef2) {
        if (OffsetKt.m17477c(longRef.f175968b)) {
            textFieldSelectionState.m8264D();
            Offset.Companion companion = Offset.INSTANCE;
            longRef.f175968b = companion.m17473b();
            longRef2.f175968b = companion.m17474c();
            textFieldSelectionState.previousRawDragOffset = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final Rect m8217Q() {
        float fM17463n;
        Rect rectM22352e;
        Rect rectM22352e2;
        TextFieldCharSequence textFieldCharSequenceM8061l = this.textFieldState.m8061l();
        if (TextRange.m22389h(textFieldCharSequenceM8061l.getSelection())) {
            Rect rectM8277T = m8277T();
            LayoutCoordinates layoutCoordinatesM8230e0 = m8230e0();
            return RectKt.m17511c(layoutCoordinatesM8230e0 != null ? layoutCoordinatesM8230e0.mo19644C(rectM8277T.m17501t()) : Offset.INSTANCE.m17474c(), rectM8277T.m17498q());
        }
        LayoutCoordinates layoutCoordinatesM8230e1 = m8230e0();
        long jMo19644C = layoutCoordinatesM8230e1 != null ? layoutCoordinatesM8230e1.mo19644C(m8220Y(true)) : Offset.INSTANCE.m17474c();
        LayoutCoordinates layoutCoordinatesM8230e2 = m8230e0();
        long jMo19644C2 = layoutCoordinatesM8230e2 != null ? layoutCoordinatesM8230e2.mo19644C(m8220Y(false)) : Offset.INSTANCE.m17474c();
        LayoutCoordinates layoutCoordinatesM8230e3 = m8230e0();
        float fM17463n2 = 0.0f;
        if (layoutCoordinatesM8230e3 != null) {
            TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
            fM17463n = Offset.m17463n(layoutCoordinatesM8230e3.mo19644C(OffsetKt.m17475a(0.0f, (textLayoutResultM8027f == null || (rectM22352e2 = textLayoutResultM8027f.m22352e(TextRange.m22395n(textFieldCharSequenceM8061l.getSelection()))) == null) ? 0.0f : rectM22352e2.m17499r())));
        } else {
            fM17463n = 0.0f;
        }
        LayoutCoordinates layoutCoordinatesM8230e4 = m8230e0();
        if (layoutCoordinatesM8230e4 != null) {
            TextLayoutResult textLayoutResultM8027f2 = this.textLayoutState.m8027f();
            fM17463n2 = Offset.m17463n(layoutCoordinatesM8230e4.mo19644C(OffsetKt.m17475a(0.0f, (textLayoutResultM8027f2 == null || (rectM22352e = textLayoutResultM8027f2.m22352e(TextRange.m22390i(textFieldCharSequenceM8061l.getSelection()))) == null) ? 0.0f : rectM22352e.m17499r())));
        }
        return new Rect(Math.min(Offset.m17462m(jMo19644C), Offset.m17462m(jMo19644C2)), Math.min(fM17463n, fM17463n2), Math.max(Offset.m17462m(jMo19644C), Offset.m17462m(jMo19644C2)), Math.max(Offset.m17463n(jMo19644C), Offset.m17463n(jMo19644C2)));
    }

    /* JADX INFO: renamed from: R */
    private final long m8218R() {
        LayoutCoordinates layoutCoordinatesM8230e0 = m8230e0();
        return layoutCoordinatesM8230e0 != null ? LayoutCoordinatesKt.m19661f(layoutCoordinatesM8230e0) : Offset.INSTANCE.m17473b();
    }

    /* JADX INFO: renamed from: W */
    private final boolean m8219W() {
        return this.enabled && !this.readOnly;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final long m8220Y(boolean isStartHandle) {
        TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
        if (textLayoutResultM8027f == null) {
            return Offset.INSTANCE.m17474c();
        }
        long selection = this.textFieldState.m8061l().getSelection();
        return TextSelectionDelegateKt.m9027b(textLayoutResultM8027f, isStartHandle ? TextRange.m22395n(selection) : TextRange.m22390i(selection), isStartHandle, TextRange.m22394m(selection));
    }

    /* JADX INFO: renamed from: Z */
    private final long m8221Z() {
        return ((Offset) this.rawHandleDragPosition.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: b0 */
    private final boolean m8224b0() {
        return ((Boolean) this.showCursorHandle.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c0 */
    private final long m8226c0() {
        return ((Offset) this.startTextLayoutPositionInWindow.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: d0 */
    private final long m8228d0(int rawStartOffset, int rawEndOffset, TextRange previousSelection, boolean isStartHandle, SelectionAdjustment adjustment) {
        TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
        if (textLayoutResultM8027f == null) {
            return TextRange.INSTANCE.m22400a();
        }
        if (previousSelection == null && Intrinsics.m151739e(adjustment, SelectionAdjustment.INSTANCE.m8674k())) {
            return TextRangeKt.m22402b(rawStartOffset, rawEndOffset);
        }
        SelectionLayout selectionLayoutM8763c = SelectionLayoutKt.m8763c(textLayoutResultM8027f, rawStartOffset, rawEndOffset, this.previousRawDragOffset, previousSelection != null ? previousSelection.getPackedValue() : TextRange.INSTANCE.m22400a(), previousSelection == null, isStartHandle);
        if (previousSelection != null && !selectionLayoutM8763c.mo8606e(this.previousSelectionLayout)) {
            return previousSelection.getPackedValue();
        }
        long jM8657g = adjustment.mo8663a(selectionLayoutM8763c).m8657g();
        this.previousSelectionLayout = selectionLayoutM8763c;
        if (!isStartHandle) {
            rawStartOffset = rawEndOffset;
        }
        this.previousRawDragOffset = rawStartOffset;
        return jM8657g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final LayoutCoordinates m8230e0() {
        LayoutCoordinates layoutCoordinatesM8030j = this.textLayoutState.m8030j();
        if (layoutCoordinatesM8030j == null || !layoutCoordinatesM8030j.mo19647P()) {
            return null;
        }
        return layoutCoordinatesM8030j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final TextToolbarState m8232f0() {
        return (TextToolbarState) this.textToolbarState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final void m8234g0() {
        TextToolbar textToolbar;
        TextToolbar textToolbar2 = this.textToolbar;
        if ((textToolbar2 != null ? textToolbar2.getStatus() : null) != TextToolbarStatus.Shown || (textToolbar = this.textToolbar) == null) {
            return;
        }
        textToolbar.mo6911a();
    }

    /* JADX INFO: renamed from: h0 */
    private final boolean m8236h0() {
        Rect rectM8877i;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            long jM17491j = m8277T().m17491j();
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            LayoutCoordinates layoutCoordinatesM8230e0 = m8230e0();
            if (layoutCoordinatesM8230e0 == null || (rectM8877i = SelectionManagerKt.m8877i(layoutCoordinatesM8230e0)) == null) {
                return false;
            }
            return SelectionManagerKt.m8872d(rectM8877i, jM17491j);
        } catch (Throwable th) {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public final void m8240k0() {
        m8207A0(m8218R());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final Object m8243m0(Continuation continuation) {
        Object objCollect = FlowKt.m159120u(FlowKt.m159118s(SnapshotStateKt.m15833p(new Function0<TextFieldCharSequence>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextFieldCharSequence invoke() {
                return this.f11256g.textFieldState.m8061l();
            }
        }), TextFieldSelectionState$observeTextChanges$3.f11257b), 1).collect(new FlowCollector() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$4
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TextFieldCharSequence textFieldCharSequence, Continuation continuation2) {
                this.f11258b.m8260z0(false);
                this.f11258b.m8272I0(TextToolbarState.None);
                return Unit.f175455a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final Object m8245n0(Continuation continuation) {
        Object objCollect = SnapshotStateKt.m15833p(new Function0<Rect>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Rect invoke() {
                Rect rectM17505x;
                boolean zM22389h = TextRange.m22389h(this.f11259g.textFieldState.m8061l().getSelection());
                if (((!zM22389h || this.f11259g.m8232f0() != TextToolbarState.Cursor) && (zM22389h || this.f11259g.m8232f0() != TextToolbarState.Selection)) || this.f11259g.m8279V() != null || !this.f11259g.m8283j0()) {
                    return Rect.INSTANCE.m17508a();
                }
                LayoutCoordinates layoutCoordinatesM8230e0 = this.f11259g.m8230e0();
                Rect rectM8877i = layoutCoordinatesM8230e0 != null ? SelectionManagerKt.m8877i(layoutCoordinatesM8230e0) : null;
                if (rectM8877i == null) {
                    return Rect.INSTANCE.m17508a();
                }
                LayoutCoordinates layoutCoordinatesM8230e1 = this.f11259g.m8230e0();
                Offset offsetM17453d = layoutCoordinatesM8230e1 != null ? Offset.m17453d(layoutCoordinatesM8230e1.mo19644C(rectM8877i.m17501t())) : null;
                Intrinsics.m151741g(offsetM17453d);
                Rect rectM17511c = RectKt.m17511c(offsetM17453d.getPackedValue(), rectM8877i.m17498q());
                Rect rectM8217Q = this.f11259g.m8217Q();
                Rect rect = rectM17511c.m17507z(rectM8217Q) ? rectM8217Q : null;
                return (rect == null || (rectM17505x = rect.m17505x(rectM17511c)) == null) ? Rect.INSTANCE.m17508a() : rectM17505x;
            }
        }).collect(new FlowCollector() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$3
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Rect rect, Continuation continuation2) {
                if (Intrinsics.m151739e(rect, Rect.INSTANCE.m17508a())) {
                    this.f11260b.m8234g0();
                } else {
                    this.f11260b.m8209C0(rect);
                }
                return Unit.f175455a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }

    /* JADX INFO: renamed from: p0 */
    private final void m8248p0() {
        AnnotatedString annotatedStringMo20811a;
        String text;
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager == null || (annotatedStringMo20811a = clipboardManager.mo20811a()) == null || (text = annotatedStringMo20811a.getText()) == null) {
            return;
        }
        TransformedTextFieldState.m8049u(this.textFieldState, text, false, TextFieldEditUndoBehavior.NeverMerge, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final boolean m8250q0(long offset) {
        int iM22370x;
        IndexTransformationType indexTransformationType;
        int iM22395n;
        TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
        if (textLayoutResultM8027f == null || (iM22370x = textLayoutResultM8027f.m22370x(offset)) == -1) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        long jM8063n = transformedTextFieldState.m8063n(iM22370x);
        long jM8065p = transformedTextFieldState.m8065p(jM8063n);
        if (TextRange.m22389h(jM8063n) && TextRange.m22389h(jM8065p)) {
            indexTransformationType = IndexTransformationType.Untransformed;
        } else if (TextRange.m22389h(jM8063n) || TextRange.m22389h(jM8065p)) {
            indexTransformationType = (!TextRange.m22389h(jM8063n) || TextRange.m22389h(jM8065p)) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion;
        } else {
            indexTransformationType = IndexTransformationType.Replacement;
        }
        int i3 = WhenMappings.f11161a[indexTransformationType.ordinal()];
        SelectionWedgeAffinity selectionWedgeAffinity = null;
        if (i3 == 1 || i3 == 2) {
            iM22395n = TextRange.m22395n(jM8063n);
        } else if (i3 == 3) {
            selectionWedgeAffinity = MathUtilsKt.m7821b(offset, textLayoutResultM8027f.m22352e(TextRange.m22395n(jM8065p)), textLayoutResultM8027f.m22352e(TextRange.m22390i(jM8065p))) < 0 ? new SelectionWedgeAffinity(WedgeAffinity.Start) : new SelectionWedgeAffinity(WedgeAffinity.End);
            iM22395n = TextRange.m22395n(jM8063n);
        } else {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            iM22395n = MathUtilsKt.m7821b(offset, textLayoutResultM8027f.m22352e(TextRange.m22395n(jM8065p)), textLayoutResultM8027f.m22352e(TextRange.m22390i(jM8065p))) < 0 ? TextRange.m22395n(jM8063n) : TextRange.m22390i(jM8063n);
        }
        long jM22401a = TextRangeKt.m22401a(iM22395n);
        if (TextRange.m22388g(jM22401a, this.textFieldState.m8060k().getSelection()) && (selectionWedgeAffinity == null || Intrinsics.m151739e(selectionWedgeAffinity, this.textFieldState.m8059j()))) {
            return false;
        }
        this.textFieldState.m8073z(jM22401a);
        if (selectionWedgeAffinity != null) {
            this.textFieldState.m8051A(selectionWedgeAffinity);
        }
        return true;
    }

    /* JADX INFO: renamed from: x0 */
    private final void m8258x0(long j3) {
        this.rawHandleDragPosition.setValue(Offset.m17453d(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final void m8260z0(boolean z2) {
        this.showCursorHandle.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: A */
    public final boolean m8261A() {
        return (TextRange.m22389h(this.textFieldState.m8061l().getSelection()) || !m8219W() || this.isPassword) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m8262B() {
        if (!m8219W()) {
            return false;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null && clipboardManager.mo20813c()) {
            return true;
        }
        Function0 function0 = this.receiveContentConfiguration;
        if ((function0 != null ? (ReceiveContentConfiguration) function0.invoke() : null) == null) {
            return false;
        }
        ClipboardManager clipboardManager2 = this.clipboardManager;
        return (clipboardManager2 != null ? clipboardManager2.mo20812b() : null) != null;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m8263C() {
        return TextRange.m22391j(this.textFieldState.m8061l().getSelection()) != this.textFieldState.m8061l().length();
    }

    /* JADX INFO: renamed from: D */
    public final void m8264D() {
        m8289u0(null);
        Offset.Companion companion = Offset.INSTANCE;
        m8258x0(companion.m17473b());
        m8207A0(companion.m17473b());
    }

    /* JADX INFO: renamed from: D0 */
    public final Object m8265D0(PointerInputScope pointerInputScope, Function0 function0, Continuation continuation) {
        Object objM8726n = SelectionGesturesKt.m8726n(pointerInputScope, new TextFieldMouseSelectionObserver(function0), new TextFieldTextDragObserver(function0), continuation);
        return objM8726n == IntrinsicsKt.m151432f() ? objM8726n : Unit.f175455a;
    }

    /* JADX INFO: renamed from: E */
    public final void m8266E(boolean cancelSelection) {
        TextFieldCharSequence textFieldCharSequenceM8061l = this.textFieldState.m8061l();
        if (TextRange.m22389h(textFieldCharSequenceM8061l.getSelection())) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.mo20814d(new AnnotatedString(TextFieldCharSequenceKt.m7479a(textFieldCharSequenceM8061l).toString(), null, null, 6, null));
        }
        if (cancelSelection) {
            this.textFieldState.m8055f();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m8267E0(HapticFeedback hapticFeedBack, ClipboardManager clipboardManager, TextToolbar textToolbar, Density density, boolean enabled, boolean readOnly, boolean isPassword) {
        if (!enabled) {
            m8234g0();
        }
        this.hapticFeedBack = hapticFeedBack;
        this.clipboardManager = clipboardManager;
        this.textToolbar = textToolbar;
        this.density = density;
        this.enabled = enabled;
        this.readOnly = readOnly;
        this.isPassword = isPassword;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m8268F0(Handle handle, long position) {
        m8289u0(handle);
        m8258x0(position);
    }

    /* JADX INFO: renamed from: G */
    public final Object m8269G(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objM158413g = CoroutineScopeKt.m158413g(new TextFieldSelectionState$cursorHandleGestures$2(this, pointerInputScope, null), continuation);
        return objM158413g == IntrinsicsKt.m151432f() ? objM158413g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: H */
    public final void m8270H() {
        TextFieldCharSequence textFieldCharSequenceM8061l = this.textFieldState.m8061l();
        if (TextRange.m22389h(textFieldCharSequenceM8061l.getSelection())) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.mo20814d(new AnnotatedString(TextFieldCharSequenceKt.m7479a(textFieldCharSequenceM8061l).toString(), null, null, 6, null));
        }
        this.textFieldState.m8057h();
    }

    /* JADX INFO: renamed from: I */
    public final void m8271I() {
        if (!TextRange.m22389h(this.textFieldState.m8061l().getSelection())) {
            this.textFieldState.m8054e();
        }
        m8260z0(false);
        m8272I0(TextToolbarState.None);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m8272I0(TextToolbarState textToolbarState) {
        m8208B0(textToolbarState);
    }

    /* JADX INFO: renamed from: N */
    public final Object m8273N(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, final Function0 function0, final Function0 function1, Continuation continuation) {
        Object objM4804h = TapGestureDetectorKt.m4804h(pointerInputScope, new TextFieldSelectionState$detectTextFieldTapGestures$2(mutableInteractionSource, this, null), new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8317b(long j3) {
                TextFieldSelectionStateKt.m8327c(new Function0<String>() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "onTapTextField";
                    }
                });
                function0.invoke();
                if (this.enabled && this.getIsFocused()) {
                    if (!this.readOnly) {
                        function1.invoke();
                        if (this.textFieldState.m8061l().length() > 0) {
                            this.m8260z0(true);
                        }
                    }
                    this.m8272I0(TextToolbarState.None);
                    long jM8023b = this.textLayoutState.m8023b(j3);
                    TextFieldSelectionState textFieldSelectionState = this;
                    textFieldSelectionState.m8250q0(TextLayoutStateKt.m8041b(textFieldSelectionState.textLayoutState, jM8023b));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8317b(((Offset) obj).getPackedValue());
                return Unit.f175455a;
            }
        }, continuation);
        return objM4804h == IntrinsicsKt.m151432f() ? objM4804h : Unit.f175455a;
    }

    /* JADX INFO: renamed from: O */
    public final Object m8274O(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objMo4387P0 = pointerInputScope.mo4387P0(new TextFieldSelectionState$detectTouchMode$2(this, null), continuation);
        return objMo4387P0 == IntrinsicsKt.m151432f() ? objMo4387P0 : Unit.f175455a;
    }

    /* JADX INFO: renamed from: P */
    public final void m8275P() {
        m8234g0();
        this.textToolbar = null;
        this.clipboardManager = null;
        this.hapticFeedBack = null;
    }

    /* JADX INFO: renamed from: S */
    public final TextFieldHandleState m8276S(boolean includePosition) {
        TextFieldCharSequence textFieldCharSequenceM8061l = this.textFieldState.m8061l();
        boolean zM8224b0 = m8224b0();
        boolean z2 = m8278U() == InputType.None;
        Handle handleM8279V = m8279V();
        if (zM8224b0 && z2 && TextRange.m22389h(textFieldCharSequenceM8061l.getSelection()) && textFieldCharSequenceM8061l.m7477h() && textFieldCharSequenceM8061l.length() > 0 && (handleM8279V == Handle.Cursor || m8236h0())) {
            return new TextFieldHandleState(true, includePosition ? m8277T().m17491j() : Offset.INSTANCE.m17473b(), ResolvedTextDirection.Ltr, false, null);
        }
        return TextFieldHandleState.INSTANCE.m8138a();
    }

    /* JADX INFO: renamed from: T */
    public final Rect m8277T() {
        TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
        if (textLayoutResultM8027f == null) {
            return Rect.INSTANCE.m17508a();
        }
        TextFieldCharSequence textFieldCharSequenceM8061l = this.textFieldState.m8061l();
        if (!TextRange.m22389h(textFieldCharSequenceM8061l.getSelection())) {
            return Rect.INSTANCE.m17508a();
        }
        Rect rectM22352e = textLayoutResultM8027f.m22352e(TextRange.m22395n(textFieldCharSequenceM8061l.getSelection()));
        float fMo4383D1 = this.density.mo4383D1(TextFieldCursorKt.m7253b());
        float fM17496o = textLayoutResultM8027f.getLayoutInput().getLayoutDirection() == LayoutDirection.Ltr ? rectM22352e.m17496o() + (fMo4383D1 / 2) : rectM22352e.m17497p() - (fMo4383D1 / 2);
        float f3 = fMo4383D1 / 2;
        float fC = RangesKt.m151902c(RangesKt.m151906g(fM17496o, IntSize.m23637g(textLayoutResultM8027f.getSize()) - f3), f3);
        return new Rect(fC - f3, rectM22352e.m17499r(), fC + f3, rectM22352e.m17490i());
    }

    /* JADX INFO: renamed from: U */
    public final InputType m8278U() {
        return (InputType) this.directDragGestureInitiator.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final Handle m8279V() {
        return (Handle) this.draggingHandle.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final long m8280X() {
        if (OffsetKt.m17478d(m8221Z())) {
            return Offset.INSTANCE.m17473b();
        }
        return OffsetKt.m17478d(m8226c0()) ? TextLayoutStateKt.m8041b(this.textLayoutState, m8221Z()) : Offset.m17467r(m8221Z(), Offset.m17466q(m8226c0(), m8218R()));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX INFO: renamed from: a0 */
    public final TextFieldHandleState m8281a0(boolean isStartHandle, boolean includePosition) {
        boolean z2;
        Rect rectM8877i;
        Rect rectM8877i2;
        Handle handle = isStartHandle ? Handle.SelectionStart : Handle.SelectionEnd;
        TextLayoutResult textLayoutResultM8027f = this.textLayoutState.m8027f();
        if (textLayoutResultM8027f == null) {
            return TextFieldHandleState.INSTANCE.m8138a();
        }
        long selection = this.textFieldState.m8061l().getSelection();
        if (TextRange.m22389h(selection)) {
            return TextFieldHandleState.INSTANCE.m8138a();
        }
        long jM8220Y = m8220Y(isStartHandle);
        if (m8278U() != InputType.None) {
            z2 = false;
        } else {
            if (m8279V() != handle) {
                LayoutCoordinates layoutCoordinatesM8230e0 = m8230e0();
                if (!((layoutCoordinatesM8230e0 == null || (rectM8877i2 = SelectionManagerKt.m8877i(layoutCoordinatesM8230e0)) == null) ? false : SelectionManagerKt.m8872d(rectM8877i2, jM8220Y))) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        if (z2 && this.textFieldState.m8061l().m7477h()) {
            ResolvedTextDirection resolvedTextDirectionM22350c = textLayoutResultM8027f.m22350c(isStartHandle ? TextRange.m22395n(selection) : Math.max(TextRange.m22390i(selection) - 1, 0));
            boolean zM22394m = TextRange.m22394m(selection);
            if (includePosition) {
                LayoutCoordinates layoutCoordinatesM8230e1 = m8230e0();
                if (layoutCoordinatesM8230e1 != null && (rectM8877i = SelectionManagerKt.m8877i(layoutCoordinatesM8230e1)) != null) {
                    jM8220Y = TextLayoutStateKt.m8040a(jM8220Y, rectM8877i);
                }
            } else {
                jM8220Y = Offset.INSTANCE.m17473b();
            }
            return new TextFieldHandleState(true, jM8220Y, resolvedTextDirectionM22350c, zM22394m, null);
        }
        return TextFieldHandleState.INSTANCE.m8138a();
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m8283j0() {
        return ((Boolean) this.isInTouchMode.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l0 */
    public final Object m8284l0(Continuation continuation) throws Throwable {
        TextFieldSelectionState$observeChanges$1 textFieldSelectionState$observeChanges$1;
        TextFieldSelectionState textFieldSelectionState;
        if (continuation instanceof TextFieldSelectionState$observeChanges$1) {
            textFieldSelectionState$observeChanges$1 = (TextFieldSelectionState$observeChanges$1) continuation;
            int i3 = textFieldSelectionState$observeChanges$1.f11248o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$observeChanges$1.f11248o = i3 - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$observeChanges$1 = new TextFieldSelectionState$observeChanges$1(this, continuation);
            }
        } else {
            textFieldSelectionState$observeChanges$1 = new TextFieldSelectionState$observeChanges$1(this, continuation);
        }
        Object obj = textFieldSelectionState$observeChanges$1.f11246m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textFieldSelectionState$observeChanges$1.f11248o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            textFieldSelectionState = (TextFieldSelectionState) textFieldSelectionState$observeChanges$1.f11245l;
            try {
                ResultKt.m150695b(obj);
                textFieldSelectionState.m8260z0(false);
                if (textFieldSelectionState.m8232f0() != TextToolbarState.None) {
                    textFieldSelectionState.m8234g0();
                }
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                textFieldSelectionState.m8260z0(false);
                if (textFieldSelectionState.m8232f0() != TextToolbarState.None) {
                    textFieldSelectionState.m8234g0();
                }
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        try {
            TextFieldSelectionState$observeChanges$2 textFieldSelectionState$observeChanges$2 = new TextFieldSelectionState$observeChanges$2(this, null);
            textFieldSelectionState$observeChanges$1.f11245l = this;
            textFieldSelectionState$observeChanges$1.f11248o = 1;
            if (CoroutineScopeKt.m158413g(textFieldSelectionState$observeChanges$2, textFieldSelectionState$observeChanges$1) == objF) {
                return objF;
            }
            textFieldSelectionState = this;
            textFieldSelectionState.m8260z0(false);
            if (textFieldSelectionState.m8232f0() != TextToolbarState.None) {
                textFieldSelectionState.m8234g0();
            }
            return Unit.f175455a;
        } catch (Throwable th2) {
            th = th2;
            textFieldSelectionState = this;
            textFieldSelectionState.m8260z0(false);
            if (textFieldSelectionState.m8232f0() != TextToolbarState.None) {
                textFieldSelectionState.m8234g0();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m8285o0() {
        ReceiveContentConfiguration receiveContentConfiguration;
        ClipEntry clipEntryMo20812b;
        ClipEntry clipEntry;
        String strM4288a;
        Function0 function0 = this.receiveContentConfiguration;
        if (function0 == null || (receiveContentConfiguration = (ReceiveContentConfiguration) function0.invoke()) == null) {
            m8248p0();
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager == null || (clipEntryMo20812b = clipboardManager.mo20812b()) == null) {
            m8248p0();
            return;
        }
        TransferableContent transferableContentMo4269c = receiveContentConfiguration.getReceiveContentListener().mo4269c(new TransferableContent(clipEntryMo20812b, clipEntryMo20812b.m21151b(), TransferableContent.Source.INSTANCE.m4285a(), null, 8, null));
        if (transferableContentMo4269c == null || (clipEntry = transferableContentMo4269c.getClipEntry()) == null || (strM4288a = TransferableContent_androidKt.m4288a(clipEntry)) == null) {
            return;
        }
        TransformedTextFieldState.m8049u(this.textFieldState, strM4288a, false, TextFieldEditUndoBehavior.NeverMerge, 2, null);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m8286r0() {
        this.textFieldState.m8071x();
    }

    /* JADX INFO: renamed from: s0 */
    public final Object m8287s0(PointerInputScope pointerInputScope, boolean z2, Continuation continuation) {
        Object objM158413g = CoroutineScopeKt.m158413g(new TextFieldSelectionState$selectionHandleGestures$2(this, pointerInputScope, z2, null), continuation);
        return objM158413g == IntrinsicsKt.m151432f() ? objM158413g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m8288t0(InputType inputType) {
        this.directDragGestureInitiator.setValue(inputType);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m8289u0(Handle handle) {
        this.draggingHandle.setValue(handle);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m8290v0(boolean z2) {
        this.isFocused = z2;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m8291w0(boolean z2) {
        this.isInTouchMode.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: y0 */
    public final void m8292y0(Function0 function0) {
        this.receiveContentConfiguration = function0;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m8293z() {
        return (TextRange.m22389h(this.textFieldState.m8061l().getSelection()) || this.isPassword) ? false : true;
    }
}
