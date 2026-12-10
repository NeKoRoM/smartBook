package androidx.compose.foundation.text.selection;

import androidx.collection.LongIntMapKt;
import androidx.collection.LongObjectMap;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongIntMap;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusChangedModifierKt;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.focus.FocusRequesterModifierKt;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.hapticfeedback.HapticFeedback;
import androidx.compose.p005ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.p005ui.input.key.KeyEvent;
import androidx.compose.p005ui.input.key.KeyInputModifierKt;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.platform.AbstractC1728o0;
import androidx.compose.p005ui.platform.ClipboardManager;
import androidx.compose.p005ui.platform.TextToolbar;
import androidx.compose.p005ui.platform.TextToolbarStatus;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b \b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0012\u001a\u00020\u0006*\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u0014*\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010#\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$J*\u0010'\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020&2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0019H\u0000¢\u0006\u0004\b3\u00104J5\u0010:\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\n\u0012\b\u0012\u0004\u0012\u00020*09082\u0006\u00106\u001a\u0002052\b\u00107\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001fH\u0000¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0000¢\u0006\u0004\b>\u0010\bJ\u000f\u0010?\u001a\u00020\u001fH\u0000¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u00020\u001fH\u0000¢\u0006\u0004\b@\u0010=J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0000¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0006H\u0000¢\u0006\u0004\bD\u0010\bJ\r\u0010E\u001a\u00020\u0006¢\u0006\u0004\bE\u0010\bJ\u0015\u0010G\u001a\u00020F2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bG\u0010HJ4\u0010K\u001a\u00020\u001f2\b\u0010I\u001a\u0004\u0018\u00010\u00102\u0006\u0010J\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0000ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ2\u0010M\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0000ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u001fH\u0001¢\u0006\u0004\bO\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001f0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TRF\u0010_\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020\u00060\u000f2\u0014\u0010X\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020\u00060\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010g\u001a\u0004\u0018\u00010`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010o\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010w\u001a\u0004\u0018\u00010p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u007f\u001a\u00020x8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R1\u0010\u0085\u0001\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u00020\u001f8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0081\u0001\u0010T\u001a\u0005\b\u0082\u0001\u0010=\"\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010J\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R5\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u00104\"\u0006\b\u008c\u0001\u0010\u008d\u0001R8\u0010\u0094\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020\u00108@@BX\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0017\n\u0005\b\u008f\u0001\u0010T\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R8\u0010\u0098\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020\u00108@@BX\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0017\n\u0005\b\u0095\u0001\u0010T\u001a\u0006\b\u0096\u0001\u0010\u0091\u0001\"\u0006\b\u0097\u0001\u0010\u0093\u0001R;\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0004\b\u001c\u0010T\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R;\u0010 \u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0004\bD\u0010T\u001a\u0006\b\u009e\u0001\u0010\u009a\u0001\"\u0006\b\u009f\u0001\u0010\u009c\u0001R7\u0010¦\u0001\u001a\u0005\u0018\u00010¡\u00012\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010¡\u00018F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0004\b\u0012\u0010T\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R;\u0010©\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0004\b1\u0010T\u001a\u0006\b§\u0001\u0010\u009a\u0001\"\u0006\b¨\u0001\u0010\u009c\u0001R2\u0010°\u0001\u001a\u0004\u0018\u00010&8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b\u008b\u0001\u0010ª\u0001\u0012\u0005\b¯\u0001\u0010\b\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R/\u0010³\u0001\u001a\u00020\u001f2\u0007\u0010\u0088\u0001\u001a\u00020\u001f8\u0000@@X\u0080\u000e¢\u0006\u0015\n\u0004\b\f\u0010e\u001a\u0005\b±\u0001\u0010=\"\u0006\b²\u0001\u0010\u0084\u0001R\u0016\u0010µ\u0001\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010=R.\u0010º\u0001\u001a\u0004\u0018\u00010*2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010*8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R)\u0010½\u0001\u001a\u00020\u001f2\u0007\u0010\u0088\u0001\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b»\u0001\u0010=\"\u0006\b¼\u0001\u0010\u0084\u0001R\u0014\u0010À\u0001\u001a\u00020\u00148F¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Á\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/selection/SelectionManager;", "", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "selectionRegistrar", "<init>", "(Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;)V", "", "k0", "()V", "j0", "n0", "Landroidx/compose/ui/geometry/Rect;", "s", "()Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "onTap", TtmlNode.TAG_P, "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "block", "M", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutCoordinates", "offset", C13832nb.f102296q, "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", C14170v8.h.f104147L, "", "isStartHandle", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "adjustment", "i0", "(JZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)V", "previousHandlePosition", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "E", "(JJZ)Landroidx/compose/foundation/text/selection/SelectionLayout;", "selectionLayout", "Landroidx/compose/foundation/text/selection/Selection;", "newSelection", "R", "(Landroidx/compose/foundation/text/selection/SelectionLayout;Landroidx/compose/foundation/text/selection/Selection;)V", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "anchor", "Landroidx/compose/foundation/text/selection/Selectable;", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;)Landroidx/compose/foundation/text/selection/Selectable;", "O", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "", "selectableId", "previousSelection", "Lkotlin/Pair;", "Landroidx/collection/LongObjectMap;", "Q", "(JLandroidx/compose/foundation/text/selection/Selection;)Lkotlin/Pair;", "I", "()Z", "P", "L", "K", "Landroidx/compose/ui/text/AnnotatedString;", "C", "()Landroidx/compose/ui/text/AnnotatedString;", "o", "N", "Landroidx/compose/foundation/text/TextDragObserver;", "H", "(Z)Landroidx/compose/foundation/text/TextDragObserver;", "newPosition", "previousPosition", "m0", "(Landroidx/compose/ui/geometry/Offset;JZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "l0", "(JJZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "h0", "a", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "Landroidx/compose/runtime/MutableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "_selection", "c", "_isInTouchMode", "newOnSelectionChange", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "B", "()Lkotlin/jvm/functions/Function1;", "c0", "(Lkotlin/jvm/functions/Function1;)V", "onSelectionChange", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "e", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "Z", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", "hapticFeedBack", "Landroidx/compose/ui/platform/ClipboardManager;", "f", "Landroidx/compose/ui/platform/ClipboardManager;", "getClipboardManager", "()Landroidx/compose/ui/platform/ClipboardManager;", "S", "(Landroidx/compose/ui/platform/ClipboardManager;)V", "clipboardManager", "Landroidx/compose/ui/platform/TextToolbar;", "g", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "g0", "(Landroidx/compose/ui/platform/TextToolbar;)V", "textToolbar", "Landroidx/compose/ui/focus/FocusRequester;", "h", "Landroidx/compose/ui/focus/FocusRequester;", "y", "()Landroidx/compose/ui/focus/FocusRequester;", "setFocusRequester", "(Landroidx/compose/ui/focus/FocusRequester;)V", "focusRequester", "<set-?>", "i", "z", "a0", "(Z)V", "hasFocus", "j", "Landroidx/compose/ui/geometry/Offset;", "value", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/layout/LayoutCoordinates;", "r", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "containerLayoutCoordinates", "l", "u", "()J", "V", "(J)V", "dragBeginPosition", "m", "v", "W", "dragTotalDistance", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/compose/ui/geometry/Offset;", "f0", "(Landroidx/compose/ui/geometry/Offset;)V", "startHandlePosition", "x", "Y", "endHandlePosition", "Landroidx/compose/foundation/text/Handle;", "w", "()Landroidx/compose/foundation/text/Handle;", "X", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle", "t", "U", "currentDragPosition", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "getPreviousSelectionLayout$foundation_release", "()Landroidx/compose/foundation/text/selection/SelectionLayout;", "setPreviousSelectionLayout$foundation_release", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)V", "getPreviousSelectionLayout$foundation_release$annotations", "previousSelectionLayout", "getShowToolbar$foundation_release", "e0", "showToolbar", "F", "shouldShowMagnifier", "D", "()Landroidx/compose/foundation/text/selection/Selection;", "d0", "(Landroidx/compose/foundation/text/selection/Selection;)V", "selection", "J", "b0", "isInTouchMode", "A", "()Landroidx/compose/ui/Modifier;", "modifier", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectionManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SelectionRegistrarImpl selectionRegistrar;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private HapticFeedback hapticFeedBack;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ClipboardManager clipboardManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private TextToolbar textToolbar;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Offset previousPosition;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private LayoutCoordinates containerLayoutCoordinates;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableState dragBeginPosition;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState dragTotalDistance;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState startHandlePosition;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final MutableState endHandlePosition;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final MutableState draggingHandle;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableState currentDragPosition;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private SelectionLayout previousSelectionLayout;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean showToolbar;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState _selection = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState _isInTouchMode = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Function1 onSelectionChange = new Function1<Selection, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m8865b(Selection selection) {
            this.f11785g.m8835d0(selection);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m8865b((Selection) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private FocusRequester focusRequester = new FocusRequester();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState hasFocus = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    public SelectionManager(SelectionRegistrarImpl selectionRegistrarImpl) {
        this.selectionRegistrar = selectionRegistrarImpl;
        Offset.Companion companion = Offset.INSTANCE;
        this.dragBeginPosition = SnapshotStateKt__SnapshotStateKt.m15856e(Offset.m17453d(companion.m17474c()), null, 2, null);
        this.dragTotalDistance = SnapshotStateKt__SnapshotStateKt.m15856e(Offset.m17453d(companion.m17474c()), null, 2, null);
        this.startHandlePosition = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.endHandlePosition = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.draggingHandle = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.currentDragPosition = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        selectionRegistrarImpl.m8908p(new Function1<Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8851b(long j3) {
                if (SelectionManager.this.selectionRegistrar.mo8897f().m2313a(j3)) {
                    SelectionManager.this.m8808k0();
                    SelectionManager.this.m8812n0();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8851b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        });
        selectionRegistrarImpl.m8913u(new Function4<Boolean, LayoutCoordinates, Offset, SelectionAdjustment, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.2
            {
                super(4);
            }

            /* JADX INFO: renamed from: b */
            public final void m8852b(boolean z2, LayoutCoordinates layoutCoordinates, long j3, SelectionAdjustment selectionAdjustment) {
                long jMo19651a = layoutCoordinates.mo19651a();
                Rect rect = new Rect(0.0f, 0.0f, IntSize.m23637g(jMo19651a), IntSize.m23636f(jMo19651a));
                if (!SelectionManagerKt.m8872d(rect, j3)) {
                    j3 = TextLayoutStateKt.m8040a(j3, rect);
                }
                long jM8811n = SelectionManager.this.m8811n(layoutCoordinates, j3);
                if (OffsetKt.m17477c(jM8811n)) {
                    SelectionManager.this.m8833b0(z2);
                    SelectionManager.this.m8804i0(jM8811n, false, selectionAdjustment);
                    SelectionManager.this.getFocusRequester().m17307f();
                    SelectionManager.this.m8836e0(false);
                }
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                m8852b(((Boolean) obj).booleanValue(), (LayoutCoordinates) obj2, ((Offset) obj3).getPackedValue(), (SelectionAdjustment) obj4);
                return Unit.f175455a;
            }
        });
        selectionRegistrarImpl.m8912t(new Function2<Boolean, Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.3
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m8853b(boolean z2, long j3) {
                SelectionManager selectionManager = SelectionManager.this;
                Pair pairM8828Q = selectionManager.m8828Q(j3, selectionManager.m8818D());
                Selection selection = (Selection) pairM8828Q.getFirst();
                LongObjectMap longObjectMap = (LongObjectMap) pairM8828Q.getSecond();
                if (!Intrinsics.m151739e(selection, SelectionManager.this.m8818D())) {
                    SelectionManager.this.selectionRegistrar.m8914v(longObjectMap);
                    SelectionManager.this.getOnSelectionChange().invoke(selection);
                }
                SelectionManager.this.m8833b0(z2);
                SelectionManager.this.getFocusRequester().m17307f();
                SelectionManager.this.m8836e0(false);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m8853b(((Boolean) obj).booleanValue(), ((Number) obj2).longValue());
                return Unit.f175455a;
            }
        });
        selectionRegistrarImpl.m8910r(new Function6<Boolean, LayoutCoordinates, Offset, Offset, Boolean, SelectionAdjustment, Boolean>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.4
            {
                super(6);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m8854b(boolean z2, LayoutCoordinates layoutCoordinates, long j3, long j4, boolean z3, SelectionAdjustment selectionAdjustment) {
                long jM8811n = SelectionManager.this.m8811n(layoutCoordinates, j3);
                long jM8811n2 = SelectionManager.this.m8811n(layoutCoordinates, j4);
                SelectionManager.this.m8833b0(z2);
                return Boolean.valueOf(SelectionManager.this.m8840m0(Offset.m17453d(jM8811n), jM8811n2, z3, selectionAdjustment));
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return m8854b(((Boolean) obj).booleanValue(), (LayoutCoordinates) obj2, ((Offset) obj3).getPackedValue(), ((Offset) obj4).getPackedValue(), ((Boolean) obj5).booleanValue(), (SelectionAdjustment) obj6);
            }
        });
        selectionRegistrarImpl.m8911s(new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168160invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168160invoke() {
                SelectionManager.this.m8836e0(true);
                SelectionManager.this.m8792X(null);
                SelectionManager.this.m8789U(null);
            }
        });
        selectionRegistrarImpl.m8909q(new Function1<Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.6
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8855b(long j3) {
                if (SelectionManager.this.selectionRegistrar.mo8897f().m2313a(j3)) {
                    SelectionManager.this.m8825N();
                    SelectionManager.this.m8835d0(null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8855b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        });
        selectionRegistrarImpl.m8907o(new Function1<Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.7
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8856b(long j3) {
                Selection.AnchorInfo end;
                Selection.AnchorInfo start;
                Selection selectionM8818D = SelectionManager.this.m8818D();
                if (selectionM8818D != null && (start = selectionM8818D.getStart()) != null && j3 == start.getSelectableId()) {
                    SelectionManager.this.m8800f0(null);
                }
                Selection selectionM8818D2 = SelectionManager.this.m8818D();
                if (selectionM8818D2 != null && (end = selectionM8818D2.getEnd()) != null && j3 == end.getSelectableId()) {
                    SelectionManager.this.m8793Y(null);
                }
                if (SelectionManager.this.selectionRegistrar.mo8897f().m2313a(j3)) {
                    SelectionManager.this.m8812n0();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8856b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: E */
    private final SelectionLayout m8785E(long position, long previousHandlePosition, boolean isStartHandle) {
        LayoutCoordinates layoutCoordinatesM8826O = m8826O();
        List listM8915w = this.selectionRegistrar.m8915w(layoutCoordinatesM8826O);
        final MutableLongIntMap mutableLongIntMapM2305a = LongIntMapKt.m2305a();
        int size = listM8915w.size();
        for (int i3 = 0; i3 < size; i3++) {
            mutableLongIntMapM2305a.m2428n(((Selectable) listM8915w.get(i3)).mo8624i(), i3);
        }
        SelectionLayoutBuilder selectionLayoutBuilder = new SelectionLayoutBuilder(position, previousHandlePosition, layoutCoordinatesM8826O, isStartHandle, OffsetKt.m17478d(previousHandlePosition) ? null : m8818D(), new Comparator() { // from class: androidx.compose.foundation.text.selection.SelectionManager$getSelectionLayout-Wko1d7g$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Integer.valueOf(mutableLongIntMapM2305a.m2301b(((Number) obj).longValue())), Integer.valueOf(mutableLongIntMapM2305a.m2301b(((Number) obj2).longValue())));
            }
        }, null);
        int size2 = listM8915w.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((Selectable) listM8915w.get(i4)).mo8626k(selectionLayoutBuilder);
        }
        return selectionLayoutBuilder.m8754b();
    }

    /* JADX INFO: renamed from: F */
    private final boolean m8786F() {
        return (m8847w() == null || !m8822J() || m8824L()) ? false : true;
    }

    /* JADX INFO: renamed from: M */
    private final Modifier m8787M(Modifier modifier, Function0 function0) {
        return m8850z() ? SuspendingPointerInputFilterKt.m19501d(modifier, Unit.f175455a, new SelectionManager$onClearSelectionRequested$1(this, function0, null)) : modifier;
    }

    /* JADX INFO: renamed from: R */
    private final void m8788R(SelectionLayout selectionLayout, Selection newSelection) {
        HapticFeedback hapticFeedback;
        if (m8838h0() && (hapticFeedback = this.hapticFeedBack) != null) {
            hapticFeedback.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
        }
        this.selectionRegistrar.m8914v(selectionLayout.mo8613l(newSelection));
        this.onSelectionChange.invoke(newSelection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final void m8789U(Offset offset) {
        this.currentDragPosition.setValue(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final void m8790V(long j3) {
        this.dragBeginPosition.setValue(Offset.m17453d(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m8791W(long j3) {
        this.dragTotalDistance.setValue(Offset.m17453d(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final void m8792X(Handle handle) {
        this.draggingHandle.setValue(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final void m8793Y(Offset offset) {
        this.endHandlePosition.setValue(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final void m8800f0(Offset offset) {
        this.startHandlePosition.setValue(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m8804i0(long position, boolean isStartHandle, SelectionAdjustment adjustment) {
        this.previousSelectionLayout = null;
        m8839l0(position, Offset.INSTANCE.m17473b(), isStartHandle, adjustment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final void m8806j0() {
        m8841o();
        m8825N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX INFO: renamed from: k0 */
    public final void m8808k0() {
        Offset offsetM17453d;
        Selection.AnchorInfo end;
        Selection.AnchorInfo start;
        Selection selectionM8818D = m8818D();
        LayoutCoordinates layoutCoordinates = this.containerLayoutCoordinates;
        Offset offset = null;
        Selectable selectableM8842q = (selectionM8818D == null || (start = selectionM8818D.getStart()) == null) ? null : m8842q(start);
        Selectable selectableM8842q2 = (selectionM8818D == null || (end = selectionM8818D.getEnd()) == null) ? null : m8842q(end);
        LayoutCoordinates layoutCoordinatesMo8628q = selectableM8842q != null ? selectableM8842q.mo8628q() : null;
        LayoutCoordinates layoutCoordinatesMo8628q2 = selectableM8842q2 != null ? selectableM8842q2.mo8628q() : null;
        if (selectionM8818D == null || layoutCoordinates == null || !layoutCoordinates.mo19647P() || (layoutCoordinatesMo8628q == null && layoutCoordinatesMo8628q2 == null)) {
            m8800f0(null);
            m8793Y(null);
            return;
        }
        Rect rectM8877i = SelectionManagerKt.m8877i(layoutCoordinates);
        if (layoutCoordinatesMo8628q != null) {
            long jMo8621f = selectableM8842q.mo8621f(selectionM8818D, true);
            if (OffsetKt.m17478d(jMo8621f)) {
                offsetM17453d = null;
            } else {
                offsetM17453d = Offset.m17453d(layoutCoordinates.mo19645K(layoutCoordinatesMo8628q, jMo8621f));
                long packedValue = offsetM17453d.getPackedValue();
                if (m8847w() != Handle.SelectionStart && !SelectionManagerKt.m8872d(rectM8877i, packedValue)) {
                    offsetM17453d = null;
                }
            }
        } else {
            offsetM17453d = null;
        }
        m8800f0(offsetM17453d);
        if (layoutCoordinatesMo8628q2 != null) {
            long jMo8621f2 = selectableM8842q2.mo8621f(selectionM8818D, false);
            if (!OffsetKt.m17478d(jMo8621f2)) {
                Offset offsetM17453d2 = Offset.m17453d(layoutCoordinates.mo19645K(layoutCoordinatesMo8628q2, jMo8621f2));
                long packedValue2 = offsetM17453d2.getPackedValue();
                if (m8847w() == Handle.SelectionEnd || SelectionManagerKt.m8872d(rectM8877i, packedValue2)) {
                    offset = offsetM17453d2;
                }
            }
        }
        m8793Y(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final long m8811n(LayoutCoordinates layoutCoordinates, long offset) {
        LayoutCoordinates layoutCoordinates2 = this.containerLayoutCoordinates;
        return (layoutCoordinates2 == null || !layoutCoordinates2.mo19647P()) ? Offset.INSTANCE.m17473b() : m8826O().mo19645K(layoutCoordinates, offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final void m8812n0() {
        TextToolbar textToolbar;
        if (m8850z() && (textToolbar = this.textToolbar) != null) {
            if (!this.showToolbar || !m8822J()) {
                if (textToolbar.getStatus() == TextToolbarStatus.Shown) {
                    textToolbar.mo6911a();
                }
            } else {
                Rect rectM8814s = m8814s();
                if (rectM8814s == null) {
                    return;
                }
                AbstractC1728o0.m21563a(textToolbar, rectM8814s, m8823K() ? new SelectionManager$updateSelectionToolbar$1(this) : null, null, null, m8821I() ? null : new SelectionManager$updateSelectionToolbar$2(this), 12, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final Object m8813p(PointerInputScope pointerInputScope, Function1 function1, Continuation continuation) {
        Object objM4700d = ForEachGestureKt.m4700d(pointerInputScope, new SelectionManager$detectNonConsumingTap$2(function1, null), continuation);
        return objM4700d == IntrinsicsKt.m151432f() ? objM4700d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: s */
    private final Rect m8814s() {
        LayoutCoordinates layoutCoordinates;
        if (m8818D() == null || (layoutCoordinates = this.containerLayoutCoordinates) == null || !layoutCoordinates.mo19647P()) {
            return null;
        }
        List listM8915w = this.selectionRegistrar.m8915w(m8826O());
        ArrayList arrayList = new ArrayList(listM8915w.size());
        int size = listM8915w.size();
        for (int i3 = 0; i3 < size; i3++) {
            Selectable selectable = (Selectable) listM8915w.get(i3);
            Selection selection = (Selection) this.selectionRegistrar.mo8897f().m2315c(selectable.mo8624i());
            Pair pairM150704a = selection != null ? TuplesKt.m150704a(selectable, selection) : null;
            if (pairM150704a != null) {
                arrayList.add(pairM150704a);
            }
        }
        List listM8873e = SelectionManagerKt.m8873e(arrayList);
        if (listM8873e.isEmpty()) {
            return null;
        }
        Rect rectM8875g = SelectionManagerKt.m8875g(listM8873e, layoutCoordinates);
        if (Intrinsics.m151739e(rectM8875g, SelectionManagerKt.f11788a)) {
            return null;
        }
        Rect rectM17505x = SelectionManagerKt.m8877i(layoutCoordinates).m17505x(rectM8875g);
        if (rectM17505x.m17503v() < 0.0f || rectM17505x.m17495n() < 0.0f) {
            return null;
        }
        Rect rectM17483B = rectM17505x.m17483B(LayoutCoordinatesKt.m19660e(layoutCoordinates));
        return Rect.m17481h(rectM17483B, 0.0f, 0.0f, 0.0f, rectM17483B.m17490i() + (SelectionHandlesKt.m8747b() * 4), 7, null);
    }

    /* JADX INFO: renamed from: A */
    public final Modifier m8815A() {
        Modifier modifierM8880c = Modifier.INSTANCE;
        Modifier modifierM19213a = KeyInputModifierKt.m19213a(SelectionGesturesKt.m8730r(FocusableKt.m4063b(FocusChangedModifierKt.m17188a(FocusRequesterModifierKt.m17314a(OnGloballyPositionedModifierKt.m19765a(m8787M(modifierM8880c, new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168161invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168161invoke() {
                this.f11775g.m8825N();
            }
        }), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8859b(LayoutCoordinates layoutCoordinates) {
                this.f11776g.m8830T(layoutCoordinates);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8859b((LayoutCoordinates) obj);
                return Unit.f175455a;
            }
        }), this.focusRequester), new Function1<FocusState, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8860b(FocusState focusState) {
                if (!focusState.mo17333a() && this.f11777g.m8850z()) {
                    this.f11777g.m8825N();
                }
                this.f11777g.m8832a0(focusState.mo17333a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8860b((FocusState) obj);
                return Unit.f175455a;
            }
        }), false, null, 3, null), new Function1<Boolean, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$4
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8861b(boolean z2) {
                this.f11778g.m8833b0(z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8861b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }), new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$modifier$5
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m8862b(android.view.KeyEvent keyEvent) {
                boolean z2;
                if (SelectionManager_androidKt.m8879b(keyEvent)) {
                    this.f11779g.m8841o();
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m8862b(((KeyEvent) obj).getNativeKeyEvent());
            }
        });
        if (m8786F()) {
            modifierM8880c = SelectionManager_androidKt.m8880c(modifierM8880c, this);
        }
        return modifierM19213a.mo2732j0(modifierM8880c);
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Function1 getOnSelectionChange() {
        return this.onSelectionChange;
    }

    /* JADX INFO: renamed from: C */
    public final AnnotatedString m8817C() {
        if (m8818D() == null || this.selectionRegistrar.mo8897f().m2318f()) {
            return null;
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        List listM8915w = this.selectionRegistrar.m8915w(m8826O());
        int size = listM8915w.size();
        for (int i3 = 0; i3 < size; i3++) {
            Selectable selectable = (Selectable) listM8915w.get(i3);
            Selection selection = (Selection) this.selectionRegistrar.mo8897f().m2315c(selectable.mo8624i());
            if (selection != null) {
                AnnotatedString annotatedStringMo8617a = selectable.mo8617a();
                builder.m22012f(selection.getHandlesCrossed() ? annotatedStringMo8617a.subSequence(selection.getEnd().getOffset(), selection.getStart().getOffset()) : annotatedStringMo8617a.subSequence(selection.getStart().getOffset(), selection.getEnd().getOffset()));
            }
        }
        return builder.m22015i();
    }

    /* JADX INFO: renamed from: D */
    public final Selection m8818D() {
        return (Selection) this._selection.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final Offset m8819G() {
        return (Offset) this.startHandlePosition.getValue();
    }

    /* JADX INFO: renamed from: H */
    public final TextDragObserver m8820H(final boolean isStartHandle) {
        return new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.SelectionManager$handleDragObserver$1
            /* JADX INFO: renamed from: e */
            private final void m8858e() {
                this.m8836e0(true);
                this.m8792X(null);
                this.m8789U(null);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: a */
            public void mo7248a(long point) {
                LayoutCoordinates layoutCoordinatesMo8628q;
                Offset offsetM8819G = isStartHandle ? this.m8819G() : this.m8848x();
                if (offsetM8819G != null) {
                    offsetM8819G.getPackedValue();
                    Selection selectionM8818D = this.m8818D();
                    if (selectionM8818D == null) {
                        return;
                    }
                    Selectable selectableM8842q = this.m8842q(isStartHandle ? selectionM8818D.getStart() : selectionM8818D.getEnd());
                    if (selectableM8842q == null || (layoutCoordinatesMo8628q = selectableM8842q.mo8628q()) == null) {
                        return;
                    }
                    long jMo8621f = selectableM8842q.mo8621f(selectionM8818D, isStartHandle);
                    if (OffsetKt.m17478d(jMo8621f)) {
                        return;
                    }
                    long jM8746a = SelectionHandlesKt.m8746a(jMo8621f);
                    SelectionManager selectionManager = this;
                    selectionManager.m8789U(Offset.m17453d(selectionManager.m8826O().mo19645K(layoutCoordinatesMo8628q, jM8746a)));
                    this.m8792X(isStartHandle ? Handle.SelectionStart : Handle.SelectionEnd);
                    this.m8836e0(false);
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: b */
            public void mo7249b(long delta) {
                if (this.m8847w() == null) {
                    return;
                }
                SelectionManager selectionManager = this;
                selectionManager.m8791W(Offset.m17467r(selectionManager.m8846v(), delta));
                long jM17467r = Offset.m17467r(this.m8845u(), this.m8846v());
                if (this.m8840m0(Offset.m17453d(jM17467r), this.m8845u(), isStartHandle, SelectionAdjustment.INSTANCE.m8675l())) {
                    this.m8790V(jM17467r);
                    this.m8791W(Offset.INSTANCE.m17474c());
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: c */
            public void mo7250c(long startPoint) {
                if (this.m8847w() == null) {
                    return;
                }
                Selection selectionM8818D = this.m8818D();
                Intrinsics.m151741g(selectionM8818D);
                Object objM2315c = this.selectionRegistrar.m8905m().m2315c((isStartHandle ? selectionM8818D.getStart() : selectionM8818D.getEnd()).getSelectableId());
                if (objM2315c == null) {
                    throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds");
                }
                Selectable selectable = (Selectable) objM2315c;
                LayoutCoordinates layoutCoordinatesMo8628q = selectable.mo8628q();
                if (layoutCoordinatesMo8628q == null) {
                    throw new IllegalStateException("Current selectable should have layout coordinates.");
                }
                long jMo8621f = selectable.mo8621f(selectionM8818D, isStartHandle);
                if (OffsetKt.m17478d(jMo8621f)) {
                    return;
                }
                long jM8746a = SelectionHandlesKt.m8746a(jMo8621f);
                SelectionManager selectionManager = this;
                selectionManager.m8790V(selectionManager.m8826O().mo19645K(layoutCoordinatesMo8628q, jM8746a));
                this.m8791W(Offset.INSTANCE.m17474c());
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: d */
            public void mo7251d() {
                m8858e();
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
                m8858e();
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                m8858e();
            }
        };
    }

    /* JADX INFO: renamed from: I */
    public final boolean m8821I() {
        Selection selection;
        List listM8915w = this.selectionRegistrar.m8915w(m8826O());
        if (listM8915w.isEmpty()) {
            return true;
        }
        int size = listM8915w.size();
        for (int i3 = 0; i3 < size; i3++) {
            Selectable selectable = (Selectable) listM8915w.get(i3);
            AnnotatedString annotatedStringMo8617a = selectable.mo8617a();
            if (annotatedStringMo8617a.length() != 0 && ((selection = (Selection) this.selectionRegistrar.mo8897f().m2315c(selectable.mo8624i())) == null || Math.abs(selection.getStart().getOffset() - selection.getEnd().getOffset()) != annotatedStringMo8617a.length())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m8822J() {
        return ((Boolean) this._isInTouchMode.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: K */
    public final boolean m8823K() {
        Selection selectionM8818D = m8818D();
        if (selectionM8818D == null || Intrinsics.m151739e(selectionM8818D.getStart(), selectionM8818D.getEnd())) {
            return false;
        }
        if (selectionM8818D.getStart().getSelectableId() == selectionM8818D.getEnd().getSelectableId()) {
            return true;
        }
        List listM8915w = this.selectionRegistrar.m8915w(m8826O());
        int size = listM8915w.size();
        for (int i3 = 0; i3 < size; i3++) {
            Selection selection = (Selection) this.selectionRegistrar.mo8897f().m2315c(((Selectable) listM8915w.get(i3)).mo8624i());
            if (selection != null && selection.getStart().getOffset() != selection.getEnd().getOffset()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m8824L() {
        Selection selectionM8818D = m8818D();
        if (selectionM8818D == null) {
            return true;
        }
        return Intrinsics.m151739e(selectionM8818D.getStart(), selectionM8818D.getEnd());
    }

    /* JADX INFO: renamed from: N */
    public final void m8825N() {
        HapticFeedback hapticFeedback;
        this.selectionRegistrar.m8914v(LongObjectMapKt.m2319a());
        m8836e0(false);
        if (m8818D() != null) {
            this.onSelectionChange.invoke(null);
            if (!m8822J() || (hapticFeedback = this.hapticFeedBack) == null) {
                return;
            }
            hapticFeedback.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
        }
    }

    /* JADX INFO: renamed from: O */
    public final LayoutCoordinates m8826O() {
        LayoutCoordinates layoutCoordinates = this.containerLayoutCoordinates;
        if (layoutCoordinates == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if (layoutCoordinates.mo19647P()) {
            return layoutCoordinates;
        }
        throw new IllegalArgumentException("unattached coordinates");
    }

    /* JADX INFO: renamed from: P */
    public final void m8827P() {
        List listM8915w = this.selectionRegistrar.m8915w(m8826O());
        if (listM8915w.isEmpty()) {
            return;
        }
        MutableLongObjectMap mutableLongObjectMapM2321c = LongObjectMapKt.m2321c();
        int size = listM8915w.size();
        Selection selection = null;
        Selection selection2 = null;
        for (int i3 = 0; i3 < size; i3++) {
            Selectable selectable = (Selectable) listM8915w.get(i3);
            Selection selectionMo8625j = selectable.mo8625j();
            if (selectionMo8625j != null) {
                if (selection == null) {
                    selection = selectionMo8625j;
                }
                mutableLongObjectMapM2321c.m2441o(selectable.mo8624i(), selectionMo8625j);
                selection2 = selectionMo8625j;
            }
        }
        if (mutableLongObjectMapM2321c.m2318f()) {
            return;
        }
        if (selection != selection2) {
            Intrinsics.m151741g(selection);
            Selection.AnchorInfo start = selection.getStart();
            Intrinsics.m151741g(selection2);
            selection = new Selection(start, selection2.getEnd(), false);
        }
        this.selectionRegistrar.m8914v(mutableLongObjectMapM2321c);
        this.onSelectionChange.invoke(selection);
        this.previousSelectionLayout = null;
    }

    /* JADX INFO: renamed from: Q */
    public final Pair m8828Q(long selectableId, Selection previousSelection) {
        HapticFeedback hapticFeedback;
        MutableLongObjectMap mutableLongObjectMapM2321c = LongObjectMapKt.m2321c();
        List listM8915w = this.selectionRegistrar.m8915w(m8826O());
        int size = listM8915w.size();
        Selection selectionM8876h = null;
        for (int i3 = 0; i3 < size; i3++) {
            Selectable selectable = (Selectable) listM8915w.get(i3);
            Selection selectionMo8625j = selectable.mo8624i() == selectableId ? selectable.mo8625j() : null;
            if (selectionMo8625j != null) {
                mutableLongObjectMapM2321c.m2444s(selectable.mo8624i(), selectionMo8625j);
            }
            selectionM8876h = SelectionManagerKt.m8876h(selectionM8876h, selectionMo8625j);
        }
        if (m8822J() && !Intrinsics.m151739e(selectionM8876h, previousSelection) && (hapticFeedback = this.hapticFeedBack) != null) {
            hapticFeedback.mo19128a(HapticFeedbackType.INSTANCE.m19136b());
        }
        return new Pair(selectionM8876h, mutableLongObjectMapM2321c);
    }

    /* JADX INFO: renamed from: S */
    public final void m8829S(ClipboardManager clipboardManager) {
        this.clipboardManager = clipboardManager;
    }

    /* JADX INFO: renamed from: T */
    public final void m8830T(LayoutCoordinates layoutCoordinates) {
        this.containerLayoutCoordinates = layoutCoordinates;
        if (!m8850z() || m8818D() == null) {
            return;
        }
        Offset offsetM17453d = layoutCoordinates != null ? Offset.m17453d(LayoutCoordinatesKt.m19661f(layoutCoordinates)) : null;
        if (Intrinsics.m151739e(this.previousPosition, offsetM17453d)) {
            return;
        }
        this.previousPosition = offsetM17453d;
        m8808k0();
        m8812n0();
    }

    /* JADX INFO: renamed from: Z */
    public final void m8831Z(HapticFeedback hapticFeedback) {
        this.hapticFeedBack = hapticFeedback;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m8832a0(boolean z2) {
        this.hasFocus.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: b0 */
    public final void m8833b0(boolean z2) {
        if (((Boolean) this._isInTouchMode.getValue()).booleanValue() != z2) {
            this._isInTouchMode.setValue(Boolean.valueOf(z2));
            m8812n0();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m8834c0(final Function1 function1) {
        this.onSelectionChange = new Function1<Selection, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m8866b(Selection selection) {
                this.f11786g.m8835d0(selection);
                function1.invoke(selection);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m8866b((Selection) obj);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: d0 */
    public final void m8835d0(Selection selection) {
        this._selection.setValue(selection);
        if (selection != null) {
            m8808k0();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m8836e0(boolean z2) {
        this.showToolbar = z2;
        m8812n0();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m8837g0(TextToolbar textToolbar) {
        this.textToolbar = textToolbar;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m8838h0() {
        if (!m8822J()) {
            return false;
        }
        List list = this.selectionRegistrar.get_selectables();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((Selectable) list.get(i3)).mo8617a().length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m8839l0(long position, long previousHandlePosition, boolean isStartHandle, SelectionAdjustment adjustment) {
        m8792X(isStartHandle ? Handle.SelectionStart : Handle.SelectionEnd);
        m8789U(Offset.m17453d(position));
        SelectionLayout selectionLayoutM8785E = m8785E(position, previousHandlePosition, isStartHandle);
        if (!selectionLayoutM8785E.mo8606e(this.previousSelectionLayout)) {
            return false;
        }
        Selection selectionMo8663a = adjustment.mo8663a(selectionLayoutM8785E);
        if (!Intrinsics.m151739e(selectionMo8663a, m8818D())) {
            m8788R(selectionLayoutM8785E, selectionMo8663a);
        }
        this.previousSelectionLayout = selectionLayoutM8785E;
        return true;
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m8840m0(Offset newPosition, long previousPosition, boolean isStartHandle, SelectionAdjustment adjustment) {
        if (newPosition == null) {
            return false;
        }
        return m8839l0(newPosition.getPackedValue(), previousPosition, isStartHandle, adjustment);
    }

    /* JADX INFO: renamed from: o */
    public final void m8841o() {
        ClipboardManager clipboardManager;
        AnnotatedString annotatedStringM8817C = m8817C();
        if (annotatedStringM8817C != null) {
            if (annotatedStringM8817C.length() <= 0) {
                annotatedStringM8817C = null;
            }
            if (annotatedStringM8817C == null || (clipboardManager = this.clipboardManager) == null) {
                return;
            }
            clipboardManager.mo20814d(annotatedStringM8817C);
        }
    }

    /* JADX INFO: renamed from: q */
    public final Selectable m8842q(Selection.AnchorInfo anchor) {
        return (Selectable) this.selectionRegistrar.m8905m().m2315c(anchor.getSelectableId());
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final LayoutCoordinates getContainerLayoutCoordinates() {
        return this.containerLayoutCoordinates;
    }

    /* JADX INFO: renamed from: t */
    public final Offset m8844t() {
        return (Offset) this.currentDragPosition.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final long m8845u() {
        return ((Offset) this.dragBeginPosition.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: v */
    public final long m8846v() {
        return ((Offset) this.dragTotalDistance.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: w */
    public final Handle m8847w() {
        return (Handle) this.draggingHandle.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final Offset m8848x() {
        return (Offset) this.endHandlePosition.getValue();
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final FocusRequester getFocusRequester() {
        return this.focusRequester;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m8850z() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }
}
