package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.ValidatingOffsetMappingKt;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.hapticfeedback.HapticFeedback;
import androidx.compose.p005ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.platform.ClipboardManager;
import androidx.compose.p005ui.platform.TextToolbar;
import androidx.compose.p005ui.platform.TextToolbarStatus;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.input.OffsetMapping;
import androidx.compose.p005ui.text.input.PasswordVisualTransformation;
import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.p005ui.text.input.TextFieldValueKt;
import androidx.compose.p005ui.text.input.VisualTransformation;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJB\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010!\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\u0006H\u0000¢\u0006\u0004\b)\u0010\nJ\u000f\u0010*\u001a\u00020\bH\u0000¢\u0006\u0004\b*\u0010+J\u001e\u0010-\u001a\u00020\b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\bH\u0000¢\u0006\u0004\b3\u0010+J\u0019\u00105\u001a\u00020\b2\b\b\u0002\u00104\u001a\u00020\u0006H\u0000¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020\bH\u0000¢\u0006\u0004\b6\u0010+J\u000f\u00107\u001a\u00020\bH\u0000¢\u0006\u0004\b7\u0010+J\u000f\u00108\u001a\u00020\bH\u0000¢\u0006\u0004\b8\u0010+J\u001d\u00109\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0006H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0000¢\u0006\u0004\b?\u0010+J\u000f\u0010@\u001a\u00020\bH\u0000¢\u0006\u0004\b@\u0010+J\u000f\u0010A\u001a\u00020\u0006H\u0000¢\u0006\u0004\bA\u0010BR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\"\u0010N\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR.\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010^\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u000e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010m\u001a\u00020f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR$\u0010u\u001a\u0004\u0018\u00010n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010}\u001a\u0004\u0018\u00010v8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R*\u0010\u0085\u0001\u001a\u0004\u0018\u00010~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R,\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R/\u0010\u0091\u0001\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010a\u001a\u0005\b\u008f\u0001\u0010B\"\u0005\b\u0090\u0001\u0010\nR/\u0010\u0095\u0001\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010a\u001a\u0005\b\u0093\u0001\u0010B\"\u0005\b\u0094\u0001\u0010\nR\u001e\u0010\u0097\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010JR\u001b\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0099\u0001R\u001d\u0010\u009b\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u0010JR7\u0010¢\u0001\u001a\u0005\u0018\u00010\u009c\u00012\t\u0010_\u001a\u0005\u0018\u00010\u009c\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u009d\u0001\u0010a\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R9\u0010¦\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010_\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0004\b!\u0010a\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0005\b¥\u0001\u0010.R\u0019\u0010¨\u0001\u001a\u00030\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010§\u0001R\u0018\u0010ª\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010©\u0001R\u001b\u0010\u00ad\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010¬\u0001R\u001e\u0010±\u0001\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0005\b°\u0001\u0010'R\u001f\u0010µ\u0001\u001a\u00030²\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b)\u0010³\u0001\u001a\u0006\b§\u0001\u0010´\u0001R\u0019\u0010¸\u0001\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¶\u0001\u0010·\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¹\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "", "Landroidx/compose/foundation/text/UndoManager;", "undoManager", "<init>", "(Landroidx/compose/foundation/text/UndoManager;)V", "", C13467f5.f100134u, "", "m0", "(Z)V", "Landroidx/compose/ui/geometry/Rect;", "z", "()Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/text/input/TextFieldValue;", "value", "Landroidx/compose/ui/geometry/Offset;", "currentPosition", "isStartOfSelection", "isStartHandle", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "adjustment", "isTouchBasedSelection", "Landroidx/compose/ui/text/TextRange;", "n0", "(Landroidx/compose/ui/text/input/TextFieldValue;JZZLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "Landroidx/compose/foundation/text/HandleState;", "handleState", "c0", "(Landroidx/compose/foundation/text/HandleState;)V", "Landroidx/compose/ui/text/AnnotatedString;", "annotatedString", "selection", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/text/AnnotatedString;J)Landroidx/compose/ui/text/input/TextFieldValue;", "Landroidx/compose/foundation/text/TextDragObserver;", "Q", "(Z)Landroidx/compose/foundation/text/TextDragObserver;", "r", "()Landroidx/compose/foundation/text/TextDragObserver;", "showFloatingToolbar", "v", "x", "()V", C14170v8.h.f104147L, "t", "(Landroidx/compose/ui/geometry/Offset;)V", "range", "g0", "(J)V", "X", C13832nb.f102296q, "cancelSelection", "o", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "s", "U", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Z)J", "Landroidx/compose/ui/unit/Density;", "density", "B", "(Landroidx/compose/ui/unit/Density;)J", "l0", "R", "S", "()Z", "a", "Landroidx/compose/foundation/text/UndoManager;", "getUndoManager", "()Landroidx/compose/foundation/text/UndoManager;", "Landroidx/compose/ui/text/input/OffsetMapping;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/input/OffsetMapping;", "J", "()Landroidx/compose/ui/text/input/OffsetMapping;", "e0", "(Landroidx/compose/ui/text/input/OffsetMapping;)V", "offsetMapping", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "K", "()Lkotlin/jvm/functions/Function1;", "f0", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "Landroidx/compose/foundation/text/LegacyTextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/text/LegacyTextFieldState;", "L", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "h0", "(Landroidx/compose/foundation/text/LegacyTextFieldState;)V", "state", "<set-?>", "e", "Landroidx/compose/runtime/MutableState;", "O", "()Landroidx/compose/ui/text/input/TextFieldValue;", "j0", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "Landroidx/compose/ui/text/input/VisualTransformation;", "f", "Landroidx/compose/ui/text/input/VisualTransformation;", "P", "()Landroidx/compose/ui/text/input/VisualTransformation;", "k0", "(Landroidx/compose/ui/text/input/VisualTransformation;)V", "visualTransformation", "Landroidx/compose/ui/platform/ClipboardManager;", "g", "Landroidx/compose/ui/platform/ClipboardManager;", "y", "()Landroidx/compose/ui/platform/ClipboardManager;", "V", "(Landroidx/compose/ui/platform/ClipboardManager;)V", "clipboardManager", "Landroidx/compose/ui/platform/TextToolbar;", "h", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "i0", "(Landroidx/compose/ui/platform/TextToolbar;)V", "textToolbar", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "i", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "H", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "d0", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", "hapticFeedBack", "Landroidx/compose/ui/focus/FocusRequester;", "j", "Landroidx/compose/ui/focus/FocusRequester;", "F", "()Landroidx/compose/ui/focus/FocusRequester;", "b0", "(Landroidx/compose/ui/focus/FocusRequester;)V", "focusRequester", CampaignEx.JSON_KEY_AD_K, "D", "Z", "editable", "l", "E", "a0", "enabled", "m", "dragBeginPosition", "", "Ljava/lang/Integer;", "dragBeginOffsetInText", "dragTotalDistance", "Landroidx/compose/foundation/text/Handle;", TtmlNode.TAG_P, "C", "()Landroidx/compose/foundation/text/Handle;", "Y", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle", "A", "()Landroidx/compose/ui/geometry/Offset;", "W", "currentDragPosition", "I", "previousRawDragOffset", "Landroidx/compose/ui/text/input/TextFieldValue;", "oldValue", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "previousSelectionLayout", "u", "Landroidx/compose/foundation/text/TextDragObserver;", "M", "touchSelectionObserver", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "()Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "mouseSelectionObserver", "N", "()Landroidx/compose/ui/text/AnnotatedString;", "transformedText", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldSelectionManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final UndoManager undoManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private LegacyTextFieldState state;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private ClipboardManager clipboardManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private TextToolbar textToolbar;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private HapticFeedback hapticFeedBack;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private FocusRequester focusRequester;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState editable;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableState enabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long dragBeginPosition;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Integer dragBeginOffsetInText;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private long dragTotalDistance;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final MutableState draggingHandle;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableState currentDragPosition;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int previousRawDragOffset;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private TextFieldValue oldValue;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private SelectionLayout previousSelectionLayout;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final TextDragObserver touchSelectionObserver;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final MouseSelectionObserver mouseSelectionObserver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private OffsetMapping offsetMapping = ValidatingOffsetMappingKt.m7411d();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function1 onValueChange = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$onValueChange$1
        /* JADX INFO: renamed from: b */
        public final void m8998b(TextFieldValue textFieldValue) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m8998b((TextFieldValue) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState value = SnapshotStateKt__SnapshotStateKt.m15856e(new TextFieldValue((String) null, 0, (TextRange) null, 7, (DefaultConstructorMarker) null), null, 2, null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private VisualTransformation visualTransformation = VisualTransformation.INSTANCE.m23168c();

    public TextFieldSelectionManager(UndoManager undoManager) {
        this.undoManager = undoManager;
        Boolean bool = Boolean.TRUE;
        this.editable = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.enabled = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        Offset.Companion companion = Offset.INSTANCE;
        this.dragBeginPosition = companion.m17474c();
        this.dragTotalDistance = companion.m17474c();
        this.draggingHandle = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.currentDragPosition = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.previousRawDragOffset = -1;
        this.oldValue = new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null);
        this.touchSelectionObserver = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1
            /* JADX INFO: renamed from: e */
            private final void m8999e() {
                this.f11873a.m8932Y(null);
                this.f11873a.m8931W(null);
                this.f11873a.m8947m0(true);
                this.f11873a.dragBeginOffsetInText = null;
                boolean zM22389h = TextRange.m22389h(this.f11873a.m8968O().getSelection());
                this.f11873a.m8936c0(zM22389h ? HandleState.Cursor : HandleState.Selection);
                LegacyTextFieldState state = this.f11873a.getState();
                if (state != null) {
                    state.m7137M(!zM22389h && TextFieldSelectionManagerKt.m9002c(this.f11873a, true));
                }
                LegacyTextFieldState state2 = this.f11873a.getState();
                if (state2 != null) {
                    state2.m7136L(!zM22389h && TextFieldSelectionManagerKt.m9002c(this.f11873a, false));
                }
                LegacyTextFieldState state3 = this.f11873a.getState();
                if (state3 == null) {
                    return;
                }
                state3.m7134J(zM22389h && TextFieldSelectionManagerKt.m9002c(this.f11873a, true));
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: a */
            public void mo7248a(long point) {
            }

            /* JADX WARN: Code duplicated, block: B:20:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:22:0x00bc  */
            /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: b */
            public void mo7249b(long delta) {
                TextLayoutResultProxy textLayoutResultProxyM7146j;
                Integer num;
                int iM7345d;
                long jM8948n0;
                if (!this.f11873a.m8958E() || this.f11873a.m8968O().m23114i().length() == 0) {
                    return;
                }
                TextFieldSelectionManager textFieldSelectionManager = this.f11873a;
                textFieldSelectionManager.dragTotalDistance = Offset.m17467r(textFieldSelectionManager.dragTotalDistance, delta);
                LegacyTextFieldState state = this.f11873a.getState();
                if (state != null && (textLayoutResultProxyM7146j = state.m7146j()) != null) {
                    TextFieldSelectionManager textFieldSelectionManager2 = this.f11873a;
                    textFieldSelectionManager2.m8931W(Offset.m17453d(Offset.m17467r(textFieldSelectionManager2.dragBeginPosition, textFieldSelectionManager2.dragTotalDistance)));
                    if (textFieldSelectionManager2.dragBeginOffsetInText == null) {
                        Offset offsetM8954A = textFieldSelectionManager2.m8954A();
                        Intrinsics.m151741g(offsetM8954A);
                        if (textLayoutResultProxyM7146j.m7347g(offsetM8954A.getPackedValue())) {
                            num = textFieldSelectionManager2.dragBeginOffsetInText;
                            if (num != null) {
                                iM7345d = num.intValue();
                            } else {
                                iM7345d = textLayoutResultProxyM7146j.m7345d(textFieldSelectionManager2.dragBeginPosition, false);
                            }
                            Offset offsetM8954A2 = textFieldSelectionManager2.m8954A();
                            Intrinsics.m151741g(offsetM8954A2);
                            int iM7345d2 = textLayoutResultProxyM7146j.m7345d(offsetM8954A2.getPackedValue(), false);
                            if (textFieldSelectionManager2.dragBeginOffsetInText != null && iM7345d == iM7345d2) {
                                return;
                            }
                            TextFieldValue textFieldValueM8968O = textFieldSelectionManager2.m8968O();
                            Offset offsetM8954A3 = textFieldSelectionManager2.m8954A();
                            Intrinsics.m151741g(offsetM8954A3);
                            jM8948n0 = textFieldSelectionManager2.m8948n0(textFieldValueM8968O, offsetM8954A3.getPackedValue(), false, false, SelectionAdjustment.INSTANCE.m8678o(), true);
                        } else {
                            int iMo7406a = textFieldSelectionManager2.getOffsetMapping().mo7406a(TextLayoutResultProxy.m7342e(textLayoutResultProxyM7146j, textFieldSelectionManager2.dragBeginPosition, false, 2, null));
                            OffsetMapping offsetMapping = textFieldSelectionManager2.getOffsetMapping();
                            Offset offsetM8954A4 = textFieldSelectionManager2.m8954A();
                            Intrinsics.m151741g(offsetM8954A4);
                            SelectionAdjustment selectionAdjustmentM8676m = iMo7406a == offsetMapping.mo7406a(TextLayoutResultProxy.m7342e(textLayoutResultProxyM7146j, offsetM8954A4.getPackedValue(), false, 2, null)) ? SelectionAdjustment.INSTANCE.m8676m() : SelectionAdjustment.INSTANCE.m8678o();
                            TextFieldValue textFieldValueM8968O2 = textFieldSelectionManager2.m8968O();
                            Offset offsetM8954A5 = textFieldSelectionManager2.m8954A();
                            Intrinsics.m151741g(offsetM8954A5);
                            jM8948n0 = textFieldSelectionManager2.m8948n0(textFieldValueM8968O2, offsetM8954A5.getPackedValue(), false, false, selectionAdjustmentM8676m, true);
                        }
                    } else {
                        num = textFieldSelectionManager2.dragBeginOffsetInText;
                        if (num != null) {
                            iM7345d = num.intValue();
                        } else {
                            iM7345d = textLayoutResultProxyM7146j.m7345d(textFieldSelectionManager2.dragBeginPosition, false);
                        }
                        Offset offsetM8954A6 = textFieldSelectionManager2.m8954A();
                        Intrinsics.m151741g(offsetM8954A6);
                        int iM7345d3 = textLayoutResultProxyM7146j.m7345d(offsetM8954A6.getPackedValue(), false);
                        if (textFieldSelectionManager2.dragBeginOffsetInText != null) {
                        }
                        TextFieldValue textFieldValueM8968O3 = textFieldSelectionManager2.m8968O();
                        Offset offsetM8954A7 = textFieldSelectionManager2.m8954A();
                        Intrinsics.m151741g(offsetM8954A7);
                        jM8948n0 = textFieldSelectionManager2.m8948n0(textFieldValueM8968O3, offsetM8954A7.getPackedValue(), false, false, SelectionAdjustment.INSTANCE.m8678o(), true);
                    }
                    TextRange.m22383b(jM8948n0);
                }
                this.f11873a.m8947m0(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: c */
            public void mo7250c(long startPoint) {
                TextLayoutResultProxy textLayoutResultProxyM7146j;
                TextLayoutResultProxy textLayoutResultProxyM7146j2;
                if (this.f11873a.m8958E() && this.f11873a.m8956C() == null) {
                    this.f11873a.m8932Y(Handle.SelectionEnd);
                    this.f11873a.previousRawDragOffset = -1;
                    this.f11873a.m8971R();
                    LegacyTextFieldState state = this.f11873a.getState();
                    if (state == null || (textLayoutResultProxyM7146j2 = state.m7146j()) == null || !textLayoutResultProxyM7146j2.m7347g(startPoint)) {
                        LegacyTextFieldState state2 = this.f11873a.getState();
                        if (state2 != null && (textLayoutResultProxyM7146j = state2.m7146j()) != null) {
                            TextFieldSelectionManager textFieldSelectionManager = this.f11873a;
                            int iMo7406a = textFieldSelectionManager.getOffsetMapping().mo7406a(TextLayoutResultProxy.m7342e(textLayoutResultProxyM7146j, startPoint, false, 2, null));
                            TextFieldValue textFieldValueM8950q = textFieldSelectionManager.m8950q(textFieldSelectionManager.m8968O().getText(), TextRangeKt.m22402b(iMo7406a, iMo7406a));
                            textFieldSelectionManager.m8994v(false);
                            HapticFeedback hapticFeedBack = textFieldSelectionManager.getHapticFeedBack();
                            if (hapticFeedBack != null) {
                                hapticFeedBack.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
                            }
                            textFieldSelectionManager.getOnValueChange().invoke(textFieldValueM8950q);
                        }
                    } else {
                        if (this.f11873a.m8968O().m23114i().length() == 0) {
                            return;
                        }
                        this.f11873a.m8994v(false);
                        TextFieldSelectionManager textFieldSelectionManager2 = this.f11873a;
                        this.f11873a.dragBeginOffsetInText = Integer.valueOf(TextRange.m22395n(textFieldSelectionManager2.m8948n0(TextFieldValue.m23107d(textFieldSelectionManager2.m8968O(), null, TextRange.INSTANCE.m22400a(), null, 5, null), startPoint, true, false, SelectionAdjustment.INSTANCE.m8678o(), true)));
                    }
                    this.f11873a.m8936c0(HandleState.None);
                    this.f11873a.dragBeginPosition = startPoint;
                    TextFieldSelectionManager textFieldSelectionManager3 = this.f11873a;
                    textFieldSelectionManager3.m8931W(Offset.m17453d(textFieldSelectionManager3.dragBeginPosition));
                    this.f11873a.dragTotalDistance = Offset.INSTANCE.m17474c();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: d */
            public void mo7251d() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
                m8999e();
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                m8999e();
            }
        };
        this.mouseSelectionObserver = new MouseSelectionObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$mouseSelectionObserver$1
            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: a */
            public boolean mo8296a(long dragPosition, SelectionAdjustment adjustment) {
                LegacyTextFieldState state;
                if (!this.f11867a.m8958E() || this.f11867a.m8968O().m23114i().length() == 0 || (state = this.f11867a.getState()) == null || state.m7146j() == null) {
                    return false;
                }
                m8997f(this.f11867a.m8968O(), dragPosition, false, adjustment);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: b */
            public void mo8297b() {
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: c */
            public boolean mo8298c(long dragPosition) {
                LegacyTextFieldState state;
                if (!this.f11867a.m8958E() || this.f11867a.m8968O().m23114i().length() == 0 || (state = this.f11867a.getState()) == null || state.m7146j() == null) {
                    return false;
                }
                m8997f(this.f11867a.m8968O(), dragPosition, false, SelectionAdjustment.INSTANCE.m8676m());
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: d */
            public boolean mo8299d(long downPosition, SelectionAdjustment adjustment) {
                LegacyTextFieldState state;
                if (!this.f11867a.m8958E() || this.f11867a.m8968O().m23114i().length() == 0 || (state = this.f11867a.getState()) == null || state.m7146j() == null) {
                    return false;
                }
                FocusRequester focusRequester = this.f11867a.getFocusRequester();
                if (focusRequester != null) {
                    focusRequester.m17307f();
                }
                this.f11867a.dragBeginPosition = downPosition;
                this.f11867a.previousRawDragOffset = -1;
                TextFieldSelectionManager.m8952w(this.f11867a, false, 1, null);
                m8997f(this.f11867a.m8968O(), this.f11867a.dragBeginPosition, true, adjustment);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: e */
            public boolean mo8300e(long downPosition) {
                LegacyTextFieldState state = this.f11867a.getState();
                if (state == null || state.m7146j() == null || !this.f11867a.m8958E()) {
                    return false;
                }
                this.f11867a.previousRawDragOffset = -1;
                m8997f(this.f11867a.m8968O(), downPosition, false, SelectionAdjustment.INSTANCE.m8676m());
                return true;
            }

            /* JADX INFO: renamed from: f */
            public final void m8997f(TextFieldValue value, long currentPosition, boolean isStartOfSelection, SelectionAdjustment adjustment) {
                this.f11867a.m8936c0(TextRange.m22389h(this.f11867a.m8948n0(value, currentPosition, isStartOfSelection, false, adjustment, false)) ? HandleState.Cursor : HandleState.Selection);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m8931W(Offset offset) {
        this.currentDragPosition.setValue(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final void m8932Y(Handle handle) {
        this.draggingHandle.setValue(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final void m8936c0(HandleState handleState) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.m7140d() == handleState) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                legacyTextFieldState.m7126B(handleState);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final void m8947m0(boolean show) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m7135K(show);
        }
        if (show) {
            m8988l0();
        } else {
            m8971R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final long m8948n0(TextFieldValue value, long currentPosition, boolean isStartOfSelection, boolean isStartHandle, SelectionAdjustment adjustment, boolean isTouchBasedSelection) {
        TextLayoutResultProxy textLayoutResultProxyM7146j;
        HapticFeedback hapticFeedback;
        int i3;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (textLayoutResultProxyM7146j = legacyTextFieldState.m7146j()) == null) {
            return TextRange.INSTANCE.m22400a();
        }
        long jM22402b = TextRangeKt.m22402b(this.offsetMapping.mo7407b(TextRange.m22395n(value.getSelection())), this.offsetMapping.mo7407b(TextRange.m22390i(value.getSelection())));
        boolean z2 = false;
        int iM7345d = textLayoutResultProxyM7146j.m7345d(currentPosition, false);
        int iM22395n = (isStartHandle || isStartOfSelection) ? iM7345d : TextRange.m22395n(jM22402b);
        int iM22390i = (!isStartHandle || isStartOfSelection) ? iM7345d : TextRange.m22390i(jM22402b);
        SelectionLayout selectionLayout = this.previousSelectionLayout;
        int i4 = -1;
        if (!isStartOfSelection && selectionLayout != null && (i3 = this.previousRawDragOffset) != -1) {
            i4 = i3;
        }
        SelectionLayout selectionLayoutM8763c = SelectionLayoutKt.m8763c(textLayoutResultProxyM7146j.getValue(), iM22395n, iM22390i, i4, jM22402b, isStartOfSelection, isStartHandle);
        if (!selectionLayoutM8763c.mo8606e(selectionLayout)) {
            return value.getSelection();
        }
        this.previousSelectionLayout = selectionLayoutM8763c;
        this.previousRawDragOffset = iM7345d;
        Selection selectionMo8663a = adjustment.mo8663a(selectionLayoutM8763c);
        long jM22402b2 = TextRangeKt.m22402b(this.offsetMapping.mo7406a(selectionMo8663a.getStart().getOffset()), this.offsetMapping.mo7406a(selectionMo8663a.getEnd().getOffset()));
        if (TextRange.m22388g(jM22402b2, value.getSelection())) {
            return value.getSelection();
        }
        boolean z3 = TextRange.m22394m(jM22402b2) != TextRange.m22394m(value.getSelection()) && TextRange.m22388g(TextRangeKt.m22402b(TextRange.m22390i(jM22402b2), TextRange.m22395n(jM22402b2)), value.getSelection());
        boolean z4 = TextRange.m22389h(jM22402b2) && TextRange.m22389h(value.getSelection());
        if (isTouchBasedSelection && value.m23114i().length() > 0 && !z3 && !z4 && (hapticFeedback = this.hapticFeedBack) != null) {
            hapticFeedback.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
        }
        this.onValueChange.invoke(m8950q(value.getText(), jM22402b2));
        if (!isTouchBasedSelection) {
            m8947m0(!TextRange.m22389h(jM22402b2));
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m7128D(isTouchBasedSelection);
        }
        LegacyTextFieldState legacyTextFieldState3 = this.state;
        if (legacyTextFieldState3 != null) {
            legacyTextFieldState3.m7137M(!TextRange.m22389h(jM22402b2) && TextFieldSelectionManagerKt.m9002c(this, true));
        }
        LegacyTextFieldState legacyTextFieldState4 = this.state;
        if (legacyTextFieldState4 != null) {
            legacyTextFieldState4.m7136L(!TextRange.m22389h(jM22402b2) && TextFieldSelectionManagerKt.m9002c(this, false));
        }
        LegacyTextFieldState legacyTextFieldState5 = this.state;
        if (legacyTextFieldState5 != null) {
            if (TextRange.m22389h(jM22402b2) && TextFieldSelectionManagerKt.m9002c(this, true)) {
                z2 = true;
            }
            legacyTextFieldState5.m7134J(z2);
        }
        return jM22402b2;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m8949p(TextFieldSelectionManager textFieldSelectionManager, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        textFieldSelectionManager.m8990o(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final TextFieldValue m8950q(AnnotatedString annotatedString, long selection) {
        return new TextFieldValue(annotatedString, selection, (TextRange) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m8951u(TextFieldSelectionManager textFieldSelectionManager, Offset offset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            offset = null;
        }
        textFieldSelectionManager.m8993t(offset);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m8952w(TextFieldSelectionManager textFieldSelectionManager, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        textFieldSelectionManager.m8994v(z2);
    }

    /* JADX INFO: renamed from: z */
    private final Rect m8953z() {
        float fM17463n;
        LayoutCoordinates layoutCoordinatesM7145i;
        TextLayoutResult value;
        Rect rectM22352e;
        LayoutCoordinates layoutCoordinatesM7145i2;
        TextLayoutResult value2;
        Rect rectM22352e2;
        LayoutCoordinates layoutCoordinatesM7145i3;
        LayoutCoordinates layoutCoordinatesM7145i4;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.getIsLayoutResultStale()) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                int iMo7407b = this.offsetMapping.mo7407b(TextRange.m22395n(m8968O().getSelection()));
                int iMo7407b2 = this.offsetMapping.mo7407b(TextRange.m22390i(m8968O().getSelection()));
                LegacyTextFieldState legacyTextFieldState2 = this.state;
                long jM17474c = (legacyTextFieldState2 == null || (layoutCoordinatesM7145i4 = legacyTextFieldState2.m7145i()) == null) ? Offset.INSTANCE.m17474c() : layoutCoordinatesM7145i4.mo19644C(m8960G(true));
                LegacyTextFieldState legacyTextFieldState3 = this.state;
                long jM17474c2 = (legacyTextFieldState3 == null || (layoutCoordinatesM7145i3 = legacyTextFieldState3.m7145i()) == null) ? Offset.INSTANCE.m17474c() : layoutCoordinatesM7145i3.mo19644C(m8960G(false));
                LegacyTextFieldState legacyTextFieldState4 = this.state;
                float fM17463n2 = 0.0f;
                if (legacyTextFieldState4 == null || (layoutCoordinatesM7145i2 = legacyTextFieldState4.m7145i()) == null) {
                    fM17463n = 0.0f;
                } else {
                    TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState.m7146j();
                    fM17463n = Offset.m17463n(layoutCoordinatesM7145i2.mo19644C(OffsetKt.m17475a(0.0f, (textLayoutResultProxyM7146j == null || (value2 = textLayoutResultProxyM7146j.getValue()) == null || (rectM22352e2 = value2.m22352e(iMo7407b)) == null) ? 0.0f : rectM22352e2.m17499r())));
                }
                LegacyTextFieldState legacyTextFieldState5 = this.state;
                if (legacyTextFieldState5 != null && (layoutCoordinatesM7145i = legacyTextFieldState5.m7145i()) != null) {
                    TextLayoutResultProxy textLayoutResultProxyM7146j2 = legacyTextFieldState.m7146j();
                    fM17463n2 = Offset.m17463n(layoutCoordinatesM7145i.mo19644C(OffsetKt.m17475a(0.0f, (textLayoutResultProxyM7146j2 == null || (value = textLayoutResultProxyM7146j2.getValue()) == null || (rectM22352e = value.m22352e(iMo7407b2)) == null) ? 0.0f : rectM22352e.m17499r())));
                }
                return new Rect(Math.min(Offset.m17462m(jM17474c), Offset.m17462m(jM17474c2)), Math.min(fM17463n, fM17463n2), Math.max(Offset.m17462m(jM17474c), Offset.m17462m(jM17474c2)), Math.max(Offset.m17463n(jM17474c), Offset.m17463n(jM17474c2)) + (C1840Dp.m23553h(25) * legacyTextFieldState.getTextDelegate().getDensity().getDensity()));
            }
        }
        return Rect.INSTANCE.m17508a();
    }

    /* JADX INFO: renamed from: A */
    public final Offset m8954A() {
        return (Offset) this.currentDragPosition.getValue();
    }

    /* JADX INFO: renamed from: B */
    public final long m8955B(Density density) {
        int iMo7407b = this.offsetMapping.mo7407b(TextRange.m22395n(m8968O().getSelection()));
        LegacyTextFieldState legacyTextFieldState = this.state;
        TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState != null ? legacyTextFieldState.m7146j() : null;
        Intrinsics.m151741g(textLayoutResultProxyM7146j);
        TextLayoutResult value = textLayoutResultProxyM7146j.getValue();
        Rect rectM22352e = value.m22352e(RangesKt.m151912m(iMo7407b, 0, value.getLayoutInput().getText().length()));
        return OffsetKt.m17475a(rectM22352e.m17496o() + (density.mo4383D1(TextFieldCursorKt.m7253b()) / 2), rectM22352e.m17490i());
    }

    /* JADX INFO: renamed from: C */
    public final Handle m8956C() {
        return (Handle) this.draggingHandle.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final boolean m8957D() {
        return ((Boolean) this.editable.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: E */
    public final boolean m8958E() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final FocusRequester getFocusRequester() {
        return this.focusRequester;
    }

    /* JADX INFO: renamed from: G */
    public final long m8960G(boolean isStartHandle) {
        TextLayoutResultProxy textLayoutResultProxyM7146j;
        TextLayoutResult value;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (textLayoutResultProxyM7146j = legacyTextFieldState.m7146j()) == null || (value = textLayoutResultProxyM7146j.getValue()) == null) {
            return Offset.INSTANCE.m17473b();
        }
        AnnotatedString annotatedStringM8967N = m8967N();
        if (annotatedStringM8967N == null) {
            return Offset.INSTANCE.m17473b();
        }
        if (!Intrinsics.m151739e(annotatedStringM8967N.getText(), value.getLayoutInput().getText().getText())) {
            return Offset.INSTANCE.m17473b();
        }
        long selection = m8968O().getSelection();
        return TextSelectionDelegateKt.m9027b(value, this.offsetMapping.mo7407b(isStartHandle ? TextRange.m22395n(selection) : TextRange.m22390i(selection)), isStartHandle, TextRange.m22394m(m8968O().getSelection()));
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final MouseSelectionObserver getMouseSelectionObserver() {
        return this.mouseSelectionObserver;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final OffsetMapping getOffsetMapping() {
        return this.offsetMapping;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final Function1 getOnValueChange() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final LegacyTextFieldState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final TextDragObserver getTouchSelectionObserver() {
        return this.touchSelectionObserver;
    }

    /* JADX INFO: renamed from: N */
    public final AnnotatedString m8967N() {
        TextDelegate textDelegate;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (textDelegate = legacyTextFieldState.getTextDelegate()) == null) {
            return null;
        }
        return textDelegate.getText();
    }

    /* JADX INFO: renamed from: O */
    public final TextFieldValue m8968O() {
        return (TextFieldValue) this.value.getValue();
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final VisualTransformation getVisualTransformation() {
        return this.visualTransformation;
    }

    /* JADX INFO: renamed from: Q */
    public final TextDragObserver m8970Q(final boolean isStartHandle) {
        return new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1
            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: a */
            public void mo7248a(long point) {
                TextLayoutResultProxy textLayoutResultProxyM7146j;
                this.f11865a.m8932Y(isStartHandle ? Handle.SelectionStart : Handle.SelectionEnd);
                long jM8746a = SelectionHandlesKt.m8746a(this.f11865a.m8960G(isStartHandle));
                LegacyTextFieldState state = this.f11865a.getState();
                if (state == null || (textLayoutResultProxyM7146j = state.m7146j()) == null) {
                    return;
                }
                long jM7351k = textLayoutResultProxyM7146j.m7351k(jM8746a);
                this.f11865a.dragBeginPosition = jM7351k;
                this.f11865a.m8931W(Offset.m17453d(jM7351k));
                this.f11865a.dragTotalDistance = Offset.INSTANCE.m17474c();
                this.f11865a.previousRawDragOffset = -1;
                LegacyTextFieldState state2 = this.f11865a.getState();
                if (state2 != null) {
                    state2.m7128D(true);
                }
                this.f11865a.m8947m0(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: b */
            public void mo7249b(long delta) {
                TextFieldSelectionManager textFieldSelectionManager = this.f11865a;
                textFieldSelectionManager.dragTotalDistance = Offset.m17467r(textFieldSelectionManager.dragTotalDistance, delta);
                TextFieldSelectionManager textFieldSelectionManager2 = this.f11865a;
                textFieldSelectionManager2.m8931W(Offset.m17453d(Offset.m17467r(textFieldSelectionManager2.dragBeginPosition, this.f11865a.dragTotalDistance)));
                TextFieldSelectionManager textFieldSelectionManager3 = this.f11865a;
                TextFieldValue textFieldValueM8968O = textFieldSelectionManager3.m8968O();
                Offset offsetM8954A = this.f11865a.m8954A();
                Intrinsics.m151741g(offsetM8954A);
                textFieldSelectionManager3.m8948n0(textFieldValueM8968O, offsetM8954A.getPackedValue(), false, isStartHandle, SelectionAdjustment.INSTANCE.m8675l(), true);
                this.f11865a.m8947m0(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: c */
            public void mo7250c(long startPoint) {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: d */
            public void mo7251d() {
                this.f11865a.m8932Y(null);
                this.f11865a.m8931W(null);
                this.f11865a.m8947m0(true);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                this.f11865a.m8932Y(null);
                this.f11865a.m8931W(null);
                this.f11865a.m8947m0(true);
            }
        };
    }

    /* JADX INFO: renamed from: R */
    public final void m8971R() {
        TextToolbar textToolbar;
        TextToolbar textToolbar2 = this.textToolbar;
        if ((textToolbar2 != null ? textToolbar2.getStatus() : null) != TextToolbarStatus.Shown || (textToolbar = this.textToolbar) == null) {
            return;
        }
        textToolbar.mo6911a();
    }

    /* JADX INFO: renamed from: S */
    public final boolean m8972S() {
        return !Intrinsics.m151739e(this.oldValue.m23114i(), m8968O().m23114i());
    }

    /* JADX INFO: renamed from: T */
    public final void m8973T() {
        AnnotatedString annotatedStringMo20811a;
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager == null || (annotatedStringMo20811a = clipboardManager.mo20811a()) == null) {
            return;
        }
        AnnotatedString annotatedStringM22004p = TextFieldValueKt.m23120c(m8968O(), m8968O().m23114i().length()).m22004p(annotatedStringMo20811a).m22004p(TextFieldValueKt.m23119b(m8968O(), m8968O().m23114i().length()));
        int iM22393l = TextRange.m22393l(m8968O().getSelection()) + annotatedStringMo20811a.length();
        this.onValueChange.invoke(m8950q(annotatedStringM22004p, TextRangeKt.m22402b(iM22393l, iM22393l)));
        m8936c0(HandleState.None);
        UndoManager undoManager = this.undoManager;
        if (undoManager != null) {
            undoManager.m7395a();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m8974U() {
        TextFieldValue textFieldValueM8950q = m8950q(m8968O().getText(), TextRangeKt.m22402b(0, m8968O().m23114i().length()));
        this.onValueChange.invoke(textFieldValueM8950q);
        this.oldValue = TextFieldValue.m23107d(this.oldValue, null, textFieldValueM8950q.getSelection(), null, 5, null);
        m8994v(true);
    }

    /* JADX INFO: renamed from: V */
    public final void m8975V(ClipboardManager clipboardManager) {
        this.clipboardManager = clipboardManager;
    }

    /* JADX INFO: renamed from: X */
    public final void m8976X(long range) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m7125A(range);
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m7133I(TextRange.INSTANCE.m22400a());
        }
        if (TextRange.m22389h(range)) {
            return;
        }
        m8995x();
    }

    /* JADX INFO: renamed from: Z */
    public final void m8977Z(boolean z2) {
        this.editable.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: a0 */
    public final void m8978a0(boolean z2) {
        this.enabled.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: b0 */
    public final void m8979b0(FocusRequester focusRequester) {
        this.focusRequester = focusRequester;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m8980d0(HapticFeedback hapticFeedback) {
        this.hapticFeedBack = hapticFeedback;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m8981e0(OffsetMapping offsetMapping) {
        this.offsetMapping = offsetMapping;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m8982f0(Function1 function1) {
        this.onValueChange = function1;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m8983g0(long range) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m7133I(range);
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.m7125A(TextRange.INSTANCE.m22400a());
        }
        if (TextRange.m22389h(range)) {
            return;
        }
        m8995x();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m8984h0(LegacyTextFieldState legacyTextFieldState) {
        this.state = legacyTextFieldState;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m8985i0(TextToolbar textToolbar) {
        this.textToolbar = textToolbar;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m8986j0(TextFieldValue textFieldValue) {
        this.value.setValue(textFieldValue);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m8987k0(VisualTransformation visualTransformation) {
        this.visualTransformation = visualTransformation;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m8988l0() {
        ClipboardManager clipboardManager;
        if (m8958E()) {
            LegacyTextFieldState legacyTextFieldState = this.state;
            if (legacyTextFieldState == null || legacyTextFieldState.m7161y()) {
                boolean z2 = this.visualTransformation instanceof PasswordVisualTransformation;
                Function0<Unit> function0 = (TextRange.m22389h(m8968O().getSelection()) || z2) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168164invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168164invoke() {
                        TextFieldSelectionManager.m8949p(this.f11869g, false, 1, null);
                        this.f11869g.m8971R();
                    }
                };
                Function0<Unit> function1 = (TextRange.m22389h(m8968O().getSelection()) || !m8957D() || z2) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168165invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168165invoke() {
                        this.f11870g.m8992s();
                        this.f11870g.m8971R();
                    }
                };
                Function0<Unit> function2 = (m8957D() && (clipboardManager = this.clipboardManager) != null && clipboardManager.mo20813c()) ? new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168166invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168166invoke() {
                        this.f11871g.m8973T();
                        this.f11871g.m8971R();
                    }
                } : null;
                Function0<Unit> function3 = TextRange.m22391j(m8968O().getSelection()) != m8968O().m23114i().length() ? new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168167invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168167invoke() {
                        this.f11872g.m8974U();
                    }
                } : null;
                TextToolbar textToolbar = this.textToolbar;
                if (textToolbar != null) {
                    textToolbar.mo6912b(m8953z(), function0, function2, function1, function3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m8989n() {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.m7125A(TextRange.INSTANCE.m22400a());
        }
        LegacyTextFieldState legacyTextFieldState2 = this.state;
        if (legacyTextFieldState2 == null) {
            return;
        }
        legacyTextFieldState2.m7133I(TextRange.INSTANCE.m22400a());
    }

    /* JADX INFO: renamed from: o */
    public final void m8990o(boolean cancelSelection) {
        if (TextRange.m22389h(m8968O().getSelection())) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.mo20814d(TextFieldValueKt.m23118a(m8968O()));
        }
        if (cancelSelection) {
            int iM22392k = TextRange.m22392k(m8968O().getSelection());
            this.onValueChange.invoke(m8950q(m8968O().getText(), TextRangeKt.m22402b(iM22392k, iM22392k)));
            m8936c0(HandleState.None);
        }
    }

    /* JADX INFO: renamed from: r */
    public final TextDragObserver m8991r() {
        return new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1
            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: a */
            public void mo7248a(long point) {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: b */
            public void mo7249b(long delta) {
                TextLayoutResultProxy textLayoutResultProxyM7146j;
                HapticFeedback hapticFeedBack;
                TextFieldSelectionManager textFieldSelectionManager = this.f11864a;
                textFieldSelectionManager.dragTotalDistance = Offset.m17467r(textFieldSelectionManager.dragTotalDistance, delta);
                LegacyTextFieldState state = this.f11864a.getState();
                if (state == null || (textLayoutResultProxyM7146j = state.m7146j()) == null) {
                    return;
                }
                TextFieldSelectionManager textFieldSelectionManager2 = this.f11864a;
                textFieldSelectionManager2.m8931W(Offset.m17453d(Offset.m17467r(textFieldSelectionManager2.dragBeginPosition, textFieldSelectionManager2.dragTotalDistance)));
                OffsetMapping offsetMapping = textFieldSelectionManager2.getOffsetMapping();
                Offset offsetM8954A = textFieldSelectionManager2.m8954A();
                Intrinsics.m151741g(offsetM8954A);
                int iMo7406a = offsetMapping.mo7406a(TextLayoutResultProxy.m7342e(textLayoutResultProxyM7146j, offsetM8954A.getPackedValue(), false, 2, null));
                long jM22402b = TextRangeKt.m22402b(iMo7406a, iMo7406a);
                if (TextRange.m22388g(jM22402b, textFieldSelectionManager2.m8968O().getSelection())) {
                    return;
                }
                LegacyTextFieldState state2 = textFieldSelectionManager2.getState();
                if ((state2 == null || state2.m7161y()) && (hapticFeedBack = textFieldSelectionManager2.getHapticFeedBack()) != null) {
                    hapticFeedBack.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
                }
                textFieldSelectionManager2.getOnValueChange().invoke(textFieldSelectionManager2.m8950q(textFieldSelectionManager2.m8968O().getText(), jM22402b));
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: c */
            public void mo7250c(long startPoint) {
                TextLayoutResultProxy textLayoutResultProxyM7146j;
                long jM8746a = SelectionHandlesKt.m8746a(this.f11864a.m8960G(true));
                LegacyTextFieldState state = this.f11864a.getState();
                if (state == null || (textLayoutResultProxyM7146j = state.m7146j()) == null) {
                    return;
                }
                long jM7351k = textLayoutResultProxyM7146j.m7351k(jM8746a);
                this.f11864a.dragBeginPosition = jM7351k;
                this.f11864a.m8931W(Offset.m17453d(jM7351k));
                this.f11864a.dragTotalDistance = Offset.INSTANCE.m17474c();
                this.f11864a.m8932Y(Handle.Cursor);
                this.f11864a.m8947m0(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: d */
            public void mo7251d() {
                this.f11864a.m8932Y(null);
                this.f11864a.m8931W(null);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                this.f11864a.m8932Y(null);
                this.f11864a.m8931W(null);
            }
        };
    }

    /* JADX INFO: renamed from: s */
    public final void m8992s() {
        if (TextRange.m22389h(m8968O().getSelection())) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.mo20814d(TextFieldValueKt.m23118a(m8968O()));
        }
        AnnotatedString annotatedStringM22004p = TextFieldValueKt.m23120c(m8968O(), m8968O().m23114i().length()).m22004p(TextFieldValueKt.m23119b(m8968O(), m8968O().m23114i().length()));
        int iM22393l = TextRange.m22393l(m8968O().getSelection());
        this.onValueChange.invoke(m8950q(annotatedStringM22004p, TextRangeKt.m22402b(iM22393l, iM22393l)));
        m8936c0(HandleState.None);
        UndoManager undoManager = this.undoManager;
        if (undoManager != null) {
            undoManager.m7395a();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m8993t(Offset position) {
        if (!TextRange.m22389h(m8968O().getSelection())) {
            LegacyTextFieldState legacyTextFieldState = this.state;
            TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState != null ? legacyTextFieldState.m7146j() : null;
            this.onValueChange.invoke(TextFieldValue.m23107d(m8968O(), null, TextRangeKt.m22401a((position == null || textLayoutResultProxyM7146j == null) ? TextRange.m22392k(m8968O().getSelection()) : this.offsetMapping.mo7406a(TextLayoutResultProxy.m7342e(textLayoutResultProxyM7146j, position.getPackedValue(), false, 2, null))), null, 5, null));
        }
        m8936c0((position == null || m8968O().m23114i().length() <= 0) ? HandleState.None : HandleState.Cursor);
        m8947m0(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m8994v(boolean showFloatingToolbar) {
        FocusRequester focusRequester;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null && !legacyTextFieldState.m7141e() && (focusRequester = this.focusRequester) != null) {
            focusRequester.m17307f();
        }
        this.oldValue = m8968O();
        m8947m0(showFloatingToolbar);
        m8936c0(HandleState.Selection);
    }

    /* JADX INFO: renamed from: x */
    public final void m8995x() {
        m8947m0(false);
        m8936c0(HandleState.None);
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final ClipboardManager getClipboardManager() {
        return this.clipboardManager;
    }
}
