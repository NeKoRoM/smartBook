package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.p005ui.graphics.RectHelper_androidKt;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextGranularity;
import androidx.compose.p005ui.text.TextInclusionStrategy;
import androidx.compose.p005ui.text.TextLayoutInput;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.input.CommitTextCommand;
import androidx.compose.p005ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.p005ui.text.input.EditCommand;
import androidx.compose.p005ui.text.input.SetSelectionCommand;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010!\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b!\u0010\"J-\u0010$\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b$\u0010%J-\u0010'\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020&2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b'\u0010(J&\u0010-\u001a\u00020\f*\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0003ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020/H\u0003¢\u0006\u0004\b0\u00101J&\u00105\u001a\u00020\f*\u00020\u00042\u0006\u00102\u001a\u00020)2\u0006\u00104\u001a\u000203H\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00106J9\u0010=\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u0001082\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\b=\u0010>J%\u0010@\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\b@\u0010AJ7\u0010D\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020B2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bD\u0010EJ%\u0010F\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bF\u0010GJ9\u0010H\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u00142\b\u00109\u001a\u0004\u0018\u0001082\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bH\u0010IJ%\u0010J\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u00142\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bJ\u0010KJ7\u0010L\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010C\u001a\u00020B2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bL\u0010MJ%\u0010N\u001a\u00020\f*\u0002072\u0006\u0010\u0006\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u000108H\u0003¢\u0006\u0004\bN\u0010OJA\u0010P\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020B2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bP\u0010QJ9\u0010R\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020#2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bR\u0010SJA\u0010T\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020&2\u0006\u0010C\u001a\u00020B2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bT\u0010UJ3\u0010X\u001a\u00020\f2\u0006\u0010V\u001a\u00020\t2\u0006\u0010C\u001a\u00020W2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\bX\u0010YJ8\u0010Z\u001a\u00020\f2\u0006\u00102\u001a\u00020)2\b\u00109\u001a\u0004\u0018\u0001082\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003ø\u0001\u0000¢\u0006\u0004\bZ\u0010[J>\u0010\\\u001a\u00020\f2\u0006\u00102\u001a\u00020)2\u0006\u0010C\u001a\u00020B2\u0006\u0010,\u001a\u00020+2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003ø\u0001\u0000¢\u0006\u0004\b\\\u0010]J+\u0010^\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020/2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0003¢\u0006\u0004\b^\u0010_J\u0019\u0010a\u001a\u00020`*\u00020\tH\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\ba\u0010bJ-\u0010d\u001a\u00020\t*\u00020\u00042\u0006\u0010c\u001a\u00020/2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0001¢\u0006\u0004\bd\u0010eJ-\u0010i\u001a\u00020+*\u00020\u00042\u0006\u0010c\u001a\u00020f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010h\u001a\u0004\u0018\u00010gH\u0001¢\u0006\u0004\bi\u0010jJC\u0010k\u001a\u00020\t*\u0002072\u0006\u0010\u0006\u001a\u00020/2\b\u0010?\u001a\u0004\u0018\u0001082\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0:H\u0001¢\u0006\u0004\bk\u0010lJ/\u0010m\u001a\u00020+*\u0002072\u0006\u0010\u0006\u001a\u00020f2\b\u0010?\u001a\u0004\u0018\u0001082\b\u0010h\u001a\u0004\u0018\u00010gH\u0001¢\u0006\u0004\bm\u0010n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006o"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/HandwritingGestureApi34;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "Landroid/view/inputmethod/SelectGesture;", "gesture", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "layoutState", "", "v", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "", "I", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/DeleteGesture;", "g", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "A", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/SelectRangeGesture;", "x", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "K", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/DeleteRangeGesture;", "i", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)I", "C", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "Landroid/view/inputmethod/JoinOrSplitGesture;", "Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "r", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/JoinOrSplitGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/ViewConfiguration;)I", "Landroid/view/inputmethod/InsertGesture;", "o", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/ViewConfiguration;)I", "Landroid/view/inputmethod/RemoveSpaceGesture;", "t", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/RemoveSpaceGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/ViewConfiguration;)I", "Landroidx/compose/ui/text/TextRange;", "rangeInTransformedText", "", "adjustRange", "j", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JZ)V", "Landroid/view/inputmethod/HandwritingGesture;", "c", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/HandwritingGesture;)I", "range", "Landroidx/compose/foundation/text/input/TextHighlightType;", "type", "e", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;JI)V", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "textSelectionManager", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/EditCommand;", "editCommandConsumer", "u", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function1;)I", "textFieldSelectionManager", "H", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", "Landroidx/compose/ui/text/AnnotatedString;", "text", "f", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/ui/text/AnnotatedString;Lkotlin/jvm/functions/Function1;)I", "z", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", "w", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function1;)I", "J", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", "h", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/ui/text/AnnotatedString;Lkotlin/jvm/functions/Function1;)I", "B", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/JoinOrSplitGesture;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/platform/ViewConfiguration;Lkotlin/jvm/functions/Function1;)I", C13832nb.f102296q, "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/ui/platform/ViewConfiguration;Lkotlin/jvm/functions/Function1;)I", "s", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/RemoveSpaceGesture;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/platform/ViewConfiguration;Lkotlin/jvm/functions/Function1;)I", "offset", "", TtmlNode.TAG_P, "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "y", "(JLandroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function1;)V", CampaignEx.JSON_KEY_AD_K, "(JLandroidx/compose/ui/text/AnnotatedString;ZLkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I", "Landroidx/compose/ui/text/TextGranularity;", "L", "(I)I", "handwritingGesture", "m", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/platform/ViewConfiguration;)I", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "E", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroid/os/CancellationSignal;)Z", "l", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/ui/platform/ViewConfiguration;Lkotlin/jvm/functions/Function1;)I", "D", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroid/os/CancellationSignal;)Z", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RequiresApi
@SourceDebugExtension
public final class HandwritingGestureApi34 {

    /* JADX INFO: renamed from: a */
    public static final HandwritingGestureApi34 f10729a = new HandwritingGestureApi34();

    private HandwritingGestureApi34() {
    }

    @DoNotInline
    /* JADX INFO: renamed from: A */
    private final void m7686A(TransformedTextFieldState transformedTextFieldState, DeleteGesture deleteGesture, TextLayoutState textLayoutState) {
        m7700e(transformedTextFieldState, HandwritingGesture_androidKt.m7754w(textLayoutState, RectHelper_androidKt.m18088f(deleteGesture.getDeletionArea()), m7695L(deleteGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()), TextHighlightType.INSTANCE.m7517a());
    }

    @DoNotInline
    /* JADX INFO: renamed from: B */
    private final void m7687B(LegacyTextFieldState legacyTextFieldState, DeleteRangeGesture deleteRangeGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m8976X(HandwritingGesture_androidKt.m7755x(legacyTextFieldState, RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionEndArea()), m7695L(deleteRangeGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()));
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: C */
    private final void m7688C(TransformedTextFieldState transformedTextFieldState, DeleteRangeGesture deleteRangeGesture, TextLayoutState textLayoutState) {
        m7700e(transformedTextFieldState, HandwritingGesture_androidKt.m7756y(textLayoutState, RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionEndArea()), m7695L(deleteRangeGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()), TextHighlightType.INSTANCE.m7517a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final void m7689F(TransformedTextFieldState transformedTextFieldState) {
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        textFieldState.getMainBuffer().m7654b();
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final void m7690G(TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m8989n();
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: H */
    private final void m7691H(LegacyTextFieldState legacyTextFieldState, SelectGesture selectGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m8983g0(HandwritingGesture_androidKt.m7753v(legacyTextFieldState, RectHelper_androidKt.m18088f(selectGesture.getSelectionArea()), m7695L(selectGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()));
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: I */
    private final void m7692I(TransformedTextFieldState transformedTextFieldState, SelectGesture selectGesture, TextLayoutState textLayoutState) {
        m7700e(transformedTextFieldState, HandwritingGesture_androidKt.m7754w(textLayoutState, RectHelper_androidKt.m18088f(selectGesture.getSelectionArea()), m7695L(selectGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()), TextHighlightType.INSTANCE.m7518b());
    }

    @DoNotInline
    /* JADX INFO: renamed from: J */
    private final void m7693J(LegacyTextFieldState legacyTextFieldState, SelectRangeGesture selectRangeGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m8983g0(HandwritingGesture_androidKt.m7755x(legacyTextFieldState, RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionEndArea()), m7695L(selectRangeGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()));
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: K */
    private final void m7694K(TransformedTextFieldState transformedTextFieldState, SelectRangeGesture selectRangeGesture, TextLayoutState textLayoutState) {
        m7700e(transformedTextFieldState, HandwritingGesture_androidKt.m7756y(textLayoutState, RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionEndArea()), m7695L(selectRangeGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()), TextHighlightType.INSTANCE.m7518b());
    }

    @DoNotInline
    /* JADX INFO: renamed from: L */
    private final int m7695L(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? TextGranularity.INSTANCE.m22321a() : TextGranularity.INSTANCE.m22321a();
        }
        return TextGranularity.INSTANCE.m22322b();
    }

    @DoNotInline
    /* JADX INFO: renamed from: c */
    private final int m7698c(TransformedTextFieldState transformedTextFieldState, HandwritingGesture handwritingGesture) {
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        textFieldState.getMainBuffer().m7654b();
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        TransformedTextFieldState.m8049u(transformedTextFieldState, fallbackText, true, null, 4, null);
        return 5;
    }

    @DoNotInline
    /* JADX INFO: renamed from: d */
    private final int m7699d(HandwritingGesture gesture, Function1<? super EditCommand, Unit> editCommandConsumer) {
        String fallbackText = gesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        editCommandConsumer.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    /* JADX INFO: renamed from: e */
    private final void m7700e(TransformedTextFieldState transformedTextFieldState, long j3, int i3) {
        if (!TextRange.m22389h(j3)) {
            transformedTextFieldState.m8062m(i3, j3);
            return;
        }
        TextFieldState textFieldState = transformedTextFieldState.textFieldState;
        InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
        textFieldState.getMainBuffer().getChangeTracker().m7599e();
        textFieldState.getMainBuffer().m7654b();
        textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
    }

    @DoNotInline
    /* JADX INFO: renamed from: f */
    private final int m7701f(LegacyTextFieldState legacyTextFieldState, DeleteGesture deleteGesture, AnnotatedString annotatedString, Function1<? super EditCommand, Unit> function1) {
        int iM7695L = m7695L(deleteGesture.getGranularity());
        long jM7753v = HandwritingGesture_androidKt.m7753v(legacyTextFieldState, RectHelper_androidKt.m18088f(deleteGesture.getDeletionArea()), iM7695L, TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7753v)) {
            return f10729a.m7699d(AbstractC0882b1.m8091a(deleteGesture), function1);
        }
        m7706k(jM7753v, annotatedString, TextGranularity.m22317e(iM7695L, TextGranularity.INSTANCE.m22322b()), function1);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: g */
    private final int m7702g(TransformedTextFieldState transformedTextFieldState, DeleteGesture deleteGesture, TextLayoutState textLayoutState) {
        int iM7695L = m7695L(deleteGesture.getGranularity());
        long jM7754w = HandwritingGesture_androidKt.m7754w(textLayoutState, RectHelper_androidKt.m18088f(deleteGesture.getDeletionArea()), iM7695L, TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7754w)) {
            return f10729a.m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(deleteGesture));
        }
        m7705j(transformedTextFieldState, jM7754w, TextGranularity.m22317e(iM7695L, TextGranularity.INSTANCE.m22322b()));
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: h */
    private final int m7703h(LegacyTextFieldState legacyTextFieldState, DeleteRangeGesture deleteRangeGesture, AnnotatedString annotatedString, Function1<? super EditCommand, Unit> function1) {
        int iM7695L = m7695L(deleteRangeGesture.getGranularity());
        long jM7755x = HandwritingGesture_androidKt.m7755x(legacyTextFieldState, RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionEndArea()), iM7695L, TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7755x)) {
            return f10729a.m7699d(AbstractC0882b1.m8091a(deleteRangeGesture), function1);
        }
        m7706k(jM7755x, annotatedString, TextGranularity.m22317e(iM7695L, TextGranularity.INSTANCE.m22322b()), function1);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: i */
    private final int m7704i(TransformedTextFieldState transformedTextFieldState, DeleteRangeGesture deleteRangeGesture, TextLayoutState textLayoutState) {
        int iM7695L = m7695L(deleteRangeGesture.getGranularity());
        long jM7756y = HandwritingGesture_androidKt.m7756y(textLayoutState, RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionStartArea()), RectHelper_androidKt.m18088f(deleteRangeGesture.getDeletionEndArea()), iM7695L, TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7756y)) {
            return f10729a.m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(deleteRangeGesture));
        }
        m7705j(transformedTextFieldState, jM7756y, TextGranularity.m22317e(iM7695L, TextGranularity.INSTANCE.m22322b()));
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: j */
    private final void m7705j(TransformedTextFieldState transformedTextFieldState, long j3, boolean z2) {
        if (z2) {
            j3 = HandwritingGesture_androidKt.m7744m(j3, transformedTextFieldState.m8061l());
        }
        TransformedTextFieldState.m8050w(transformedTextFieldState, "", j3, null, false, 12, null);
    }

    @DoNotInline
    /* JADX INFO: renamed from: k */
    private final void m7706k(long range, AnnotatedString text, boolean adjustRange, Function1<? super EditCommand, Unit> editCommandConsumer) {
        if (adjustRange) {
            range = HandwritingGesture_androidKt.m7744m(range, text);
        }
        editCommandConsumer.invoke(HandwritingGesture_androidKt.m7745n(new SetSelectionCommand(TextRange.m22390i(range), TextRange.m22390i(range)), new DeleteSurroundingTextCommand(TextRange.m22391j(range), 0)));
    }

    @DoNotInline
    /* JADX INFO: renamed from: n */
    private final int m7707n(LegacyTextFieldState legacyTextFieldState, InsertGesture insertGesture, ViewConfiguration viewConfiguration, Function1<? super EditCommand, Unit> function1) {
        TextLayoutResultProxy textLayoutResultProxyM7146j;
        TextLayoutResult value;
        if (viewConfiguration == null) {
            return m7699d(AbstractC0882b1.m8091a(insertGesture), function1);
        }
        int iM7748q = HandwritingGesture_androidKt.m7748q(legacyTextFieldState, HandwritingGesture_androidKt.m7731F(insertGesture.getInsertionPoint()), viewConfiguration);
        if (iM7748q == -1 || !((textLayoutResultProxyM7146j = legacyTextFieldState.m7146j()) == null || (value = textLayoutResultProxyM7146j.getValue()) == null || !HandwritingGesture_androidKt.m7757z(value, iM7748q))) {
            return m7699d(AbstractC0882b1.m8091a(insertGesture), function1);
        }
        m7709p(iM7748q, insertGesture.getTextToInsert(), function1);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: o */
    private final int m7708o(TransformedTextFieldState transformedTextFieldState, InsertGesture insertGesture, TextLayoutState textLayoutState, ViewConfiguration viewConfiguration) {
        int iM7749r = HandwritingGesture_androidKt.m7749r(textLayoutState, HandwritingGesture_androidKt.m7731F(insertGesture.getInsertionPoint()), viewConfiguration);
        if (iM7749r == -1) {
            return m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(insertGesture));
        }
        TransformedTextFieldState.m8050w(transformedTextFieldState, insertGesture.getTextToInsert(), TextRangeKt.m22401a(iM7749r), null, false, 12, null);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: p */
    private final void m7709p(int offset, String text, Function1<? super EditCommand, Unit> editCommandConsumer) {
        editCommandConsumer.invoke(HandwritingGesture_androidKt.m7745n(new SetSelectionCommand(offset, offset), new CommitTextCommand(text, 1)));
    }

    @DoNotInline
    /* JADX INFO: renamed from: q */
    private final int m7710q(LegacyTextFieldState legacyTextFieldState, JoinOrSplitGesture joinOrSplitGesture, AnnotatedString annotatedString, ViewConfiguration viewConfiguration, Function1<? super EditCommand, Unit> function1) {
        TextLayoutResultProxy textLayoutResultProxyM7146j;
        TextLayoutResult value;
        if (viewConfiguration == null) {
            return m7699d(AbstractC0882b1.m8091a(joinOrSplitGesture), function1);
        }
        int iM7748q = HandwritingGesture_androidKt.m7748q(legacyTextFieldState, HandwritingGesture_androidKt.m7731F(joinOrSplitGesture.getJoinOrSplitPoint()), viewConfiguration);
        if (iM7748q == -1 || !((textLayoutResultProxyM7146j = legacyTextFieldState.m7146j()) == null || (value = textLayoutResultProxyM7146j.getValue()) == null || !HandwritingGesture_androidKt.m7757z(value, iM7748q))) {
            return m7699d(AbstractC0882b1.m8091a(joinOrSplitGesture), function1);
        }
        long jM7730E = HandwritingGesture_androidKt.m7730E(annotatedString, iM7748q);
        if (TextRange.m22389h(jM7730E)) {
            m7709p(TextRange.m22395n(jM7730E), " ", function1);
        } else {
            m7706k(jM7730E, annotatedString, false, function1);
        }
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: r */
    private final int m7711r(TransformedTextFieldState transformedTextFieldState, JoinOrSplitGesture joinOrSplitGesture, TextLayoutState textLayoutState, ViewConfiguration viewConfiguration) {
        TextLayoutResult textLayoutResultM8027f;
        if (transformedTextFieldState.m8058i() != transformedTextFieldState.m8060k()) {
            return 3;
        }
        int iM7749r = HandwritingGesture_androidKt.m7749r(textLayoutState, HandwritingGesture_androidKt.m7731F(joinOrSplitGesture.getJoinOrSplitPoint()), viewConfiguration);
        if (iM7749r == -1 || ((textLayoutResultM8027f = textLayoutState.m8027f()) != null && HandwritingGesture_androidKt.m7757z(textLayoutResultM8027f, iM7749r))) {
            return m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(joinOrSplitGesture));
        }
        long jM7730E = HandwritingGesture_androidKt.m7730E(transformedTextFieldState.m8061l(), iM7749r);
        if (TextRange.m22389h(jM7730E)) {
            TransformedTextFieldState.m8050w(transformedTextFieldState, " ", jM7730E, null, false, 12, null);
        } else {
            m7705j(transformedTextFieldState, jM7730E, false);
        }
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: s */
    private final int m7712s(LegacyTextFieldState legacyTextFieldState, RemoveSpaceGesture removeSpaceGesture, AnnotatedString annotatedString, ViewConfiguration viewConfiguration, Function1<? super EditCommand, Unit> function1) {
        TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState.m7146j();
        long jM7751t = HandwritingGesture_androidKt.m7751t(textLayoutResultProxyM7146j != null ? textLayoutResultProxyM7146j.getValue() : null, HandwritingGesture_androidKt.m7731F(removeSpaceGesture.getStartPoint()), HandwritingGesture_androidKt.m7731F(removeSpaceGesture.getEndPoint()), legacyTextFieldState.m7145i(), viewConfiguration);
        if (TextRange.m22389h(jM7751t)) {
            return f10729a.m7699d(AbstractC0882b1.m8091a(removeSpaceGesture), function1);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f175967b = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f175967b = -1;
        String strM157913k = new Regex("\\s+").m157913k(TextRangeKt.m22405e(annotatedString, jM7751t), new Function1<MatchResult, CharSequence>() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(MatchResult matchResult) {
                Ref.IntRef intRef3 = intRef;
                if (intRef3.f175967b == -1) {
                    intRef3.f175967b = matchResult.mo157893d().getFirst();
                }
                intRef2.f175967b = matchResult.mo157893d().getLast() + 1;
                return "";
            }
        });
        if (intRef.f175967b == -1 || intRef2.f175967b == -1) {
            return m7699d(AbstractC0882b1.m8091a(removeSpaceGesture), function1);
        }
        int iM22395n = TextRange.m22395n(jM7751t) + intRef.f175967b;
        int iM22395n2 = TextRange.m22395n(jM7751t) + intRef2.f175967b;
        String strSubstring = strM157913k.substring(intRef.f175967b, strM157913k.length() - (TextRange.m22391j(jM7751t) - intRef2.f175967b));
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        function1.invoke(HandwritingGesture_androidKt.m7745n(new SetSelectionCommand(iM22395n, iM22395n2), new CommitTextCommand(strSubstring, 1)));
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: t */
    private final int m7713t(TransformedTextFieldState transformedTextFieldState, RemoveSpaceGesture removeSpaceGesture, TextLayoutState textLayoutState, ViewConfiguration viewConfiguration) {
        long jM7751t = HandwritingGesture_androidKt.m7751t(textLayoutState.m8027f(), HandwritingGesture_androidKt.m7731F(removeSpaceGesture.getStartPoint()), HandwritingGesture_androidKt.m7731F(removeSpaceGesture.getEndPoint()), textLayoutState.m8030j(), viewConfiguration);
        if (TextRange.m22389h(jM7751t)) {
            return f10729a.m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(removeSpaceGesture));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f175967b = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f175967b = -1;
        String strM157913k = new Regex("\\s+").m157913k(TextRangeKt.m22405e(transformedTextFieldState.m8061l(), jM7751t), new Function1<MatchResult, CharSequence>() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$performRemoveSpaceGesture$newText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(MatchResult matchResult) {
                Ref.IntRef intRef3 = intRef;
                if (intRef3.f175967b == -1) {
                    intRef3.f175967b = matchResult.mo157893d().getFirst();
                }
                intRef2.f175967b = matchResult.mo157893d().getLast() + 1;
                return "";
            }
        });
        if (intRef.f175967b == -1 || intRef2.f175967b == -1) {
            return m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(removeSpaceGesture));
        }
        long jM22402b = TextRangeKt.m22402b(TextRange.m22395n(jM7751t) + intRef.f175967b, TextRange.m22395n(jM7751t) + intRef2.f175967b);
        String strSubstring = strM157913k.substring(intRef.f175967b, strM157913k.length() - (TextRange.m22391j(jM7751t) - intRef2.f175967b));
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        TransformedTextFieldState.m8050w(transformedTextFieldState, strSubstring, jM22402b, null, false, 12, null);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: u */
    private final int m7714u(LegacyTextFieldState legacyTextFieldState, SelectGesture selectGesture, TextFieldSelectionManager textFieldSelectionManager, Function1<? super EditCommand, Unit> function1) {
        long jM7753v = HandwritingGesture_androidKt.m7753v(legacyTextFieldState, RectHelper_androidKt.m18088f(selectGesture.getSelectionArea()), m7695L(selectGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7753v)) {
            return f10729a.m7699d(AbstractC0882b1.m8091a(selectGesture), function1);
        }
        m7718y(jM7753v, textFieldSelectionManager, function1);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: v */
    private final int m7715v(TransformedTextFieldState transformedTextFieldState, SelectGesture selectGesture, TextLayoutState textLayoutState) {
        long jM7754w = HandwritingGesture_androidKt.m7754w(textLayoutState, RectHelper_androidKt.m18088f(selectGesture.getSelectionArea()), m7695L(selectGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7754w)) {
            return f10729a.m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(selectGesture));
        }
        transformedTextFieldState.m8072y(jM7754w);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: w */
    private final int m7716w(LegacyTextFieldState legacyTextFieldState, SelectRangeGesture selectRangeGesture, TextFieldSelectionManager textFieldSelectionManager, Function1<? super EditCommand, Unit> function1) {
        long jM7755x = HandwritingGesture_androidKt.m7755x(legacyTextFieldState, RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionEndArea()), m7695L(selectRangeGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7755x)) {
            return f10729a.m7699d(AbstractC0882b1.m8091a(selectRangeGesture), function1);
        }
        m7718y(jM7755x, textFieldSelectionManager, function1);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: x */
    private final int m7717x(TransformedTextFieldState transformedTextFieldState, SelectRangeGesture selectRangeGesture, TextLayoutState textLayoutState) {
        long jM7756y = HandwritingGesture_androidKt.m7756y(textLayoutState, RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionStartArea()), RectHelper_androidKt.m18088f(selectRangeGesture.getSelectionEndArea()), m7695L(selectRangeGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h());
        if (TextRange.m22389h(jM7756y)) {
            return f10729a.m7698c(transformedTextFieldState, AbstractC0882b1.m8091a(selectRangeGesture));
        }
        transformedTextFieldState.m8072y(jM7756y);
        return 1;
    }

    @DoNotInline
    /* JADX INFO: renamed from: y */
    private final void m7718y(long range, TextFieldSelectionManager textSelectionManager, Function1<? super EditCommand, Unit> editCommandConsumer) {
        editCommandConsumer.invoke(new SetSelectionCommand(TextRange.m22395n(range), TextRange.m22390i(range)));
        if (textSelectionManager != null) {
            textSelectionManager.m8994v(true);
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: z */
    private final void m7719z(LegacyTextFieldState legacyTextFieldState, DeleteGesture deleteGesture, TextFieldSelectionManager textFieldSelectionManager) {
        if (textFieldSelectionManager != null) {
            textFieldSelectionManager.m8976X(HandwritingGesture_androidKt.m7753v(legacyTextFieldState, RectHelper_androidKt.m18088f(deleteGesture.getDeletionArea()), m7695L(deleteGesture.getGranularity()), TextInclusionStrategy.INSTANCE.m22331h()));
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: D */
    public final boolean m7720D(@NotNull LegacyTextFieldState legacyTextFieldState, @NotNull PreviewableHandwritingGesture previewableHandwritingGesture, @Nullable final TextFieldSelectionManager textFieldSelectionManager, @Nullable CancellationSignal cancellationSignal) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        AnnotatedString untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return false;
        }
        TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState.m7146j();
        if (!Intrinsics.m151739e(untransformedText, (textLayoutResultProxyM7146j == null || (value = textLayoutResultProxyM7146j.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (AbstractC0885c1.m8094a(previewableHandwritingGesture)) {
            m7691H(legacyTextFieldState, AbstractC0888d1.m8097a(previewableHandwritingGesture), textFieldSelectionManager);
        } else if (AbstractC0878a0.m8088a(previewableHandwritingGesture)) {
            m7719z(legacyTextFieldState, AbstractC0881b0.m8090a(previewableHandwritingGesture), textFieldSelectionManager);
        } else if (AbstractC0884c0.m8093a(previewableHandwritingGesture)) {
            m7693J(legacyTextFieldState, AbstractC0887d0.m8096a(previewableHandwritingGesture), textFieldSelectionManager);
        } else {
            if (!AbstractC0890e0.m8098a(previewableHandwritingGesture)) {
                return false;
            }
            m7687B(legacyTextFieldState, AbstractC0893f0.m8099a(previewableHandwritingGesture), textFieldSelectionManager);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.e1
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                HandwritingGestureApi34.m7690G(textFieldSelectionManager);
            }
        });
        return true;
    }

    @DoNotInline
    /* JADX INFO: renamed from: E */
    public final boolean m7721E(@NotNull final TransformedTextFieldState transformedTextFieldState, @NotNull PreviewableHandwritingGesture previewableHandwritingGesture, @NotNull TextLayoutState textLayoutState, @Nullable CancellationSignal cancellationSignal) {
        if (AbstractC0885c1.m8094a(previewableHandwritingGesture)) {
            m7692I(transformedTextFieldState, AbstractC0888d1.m8097a(previewableHandwritingGesture), textLayoutState);
        } else if (AbstractC0878a0.m8088a(previewableHandwritingGesture)) {
            m7686A(transformedTextFieldState, AbstractC0881b0.m8090a(previewableHandwritingGesture), textLayoutState);
        } else if (AbstractC0884c0.m8093a(previewableHandwritingGesture)) {
            m7694K(transformedTextFieldState, AbstractC0887d0.m8096a(previewableHandwritingGesture), textLayoutState);
        } else {
            if (!AbstractC0890e0.m8098a(previewableHandwritingGesture)) {
                return false;
            }
            m7688C(transformedTextFieldState, AbstractC0893f0.m8099a(previewableHandwritingGesture), textLayoutState);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.f1
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                HandwritingGestureApi34.m7689F(transformedTextFieldState);
            }
        });
        return true;
    }

    @DoNotInline
    /* JADX INFO: renamed from: l */
    public final int m7722l(@NotNull LegacyTextFieldState legacyTextFieldState, @NotNull HandwritingGesture handwritingGesture, @Nullable TextFieldSelectionManager textFieldSelectionManager, @Nullable ViewConfiguration viewConfiguration, @NotNull Function1<? super EditCommand, Unit> function1) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        AnnotatedString untransformedText = legacyTextFieldState.getUntransformedText();
        if (untransformedText == null) {
            return 3;
        }
        TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState.m7146j();
        if (!Intrinsics.m151739e(untransformedText, (textLayoutResultProxyM7146j == null || (value = textLayoutResultProxyM7146j.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (AbstractC0885c1.m8094a(handwritingGesture)) {
            return m7714u(legacyTextFieldState, AbstractC0888d1.m8097a(handwritingGesture), textFieldSelectionManager, function1);
        }
        if (AbstractC0878a0.m8088a(handwritingGesture)) {
            return m7701f(legacyTextFieldState, AbstractC0881b0.m8090a(handwritingGesture), untransformedText, function1);
        }
        if (AbstractC0884c0.m8093a(handwritingGesture)) {
            return m7716w(legacyTextFieldState, AbstractC0887d0.m8096a(handwritingGesture), textFieldSelectionManager, function1);
        }
        if (AbstractC0890e0.m8098a(handwritingGesture)) {
            return m7703h(legacyTextFieldState, AbstractC0893f0.m8099a(handwritingGesture), untransformedText, function1);
        }
        if (AbstractC0912n0.m8117a(handwritingGesture)) {
            return m7710q(legacyTextFieldState, AbstractC0914o0.m8119a(handwritingGesture), untransformedText, viewConfiguration, function1);
        }
        if (AbstractC0902i0.m8107a(handwritingGesture)) {
            return m7707n(legacyTextFieldState, AbstractC0904j0.m8109a(handwritingGesture), viewConfiguration, function1);
        }
        if (AbstractC0908l0.m8113a(handwritingGesture)) {
            return m7712s(legacyTextFieldState, AbstractC0910m0.m8115a(handwritingGesture), untransformedText, viewConfiguration, function1);
        }
        return 2;
    }

    @DoNotInline
    /* JADX INFO: renamed from: m */
    public final int m7723m(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull HandwritingGesture handwritingGesture, @NotNull TextLayoutState textLayoutState, @Nullable ViewConfiguration viewConfiguration) {
        if (AbstractC0885c1.m8094a(handwritingGesture)) {
            return m7715v(transformedTextFieldState, AbstractC0888d1.m8097a(handwritingGesture), textLayoutState);
        }
        if (AbstractC0878a0.m8088a(handwritingGesture)) {
            return m7702g(transformedTextFieldState, AbstractC0881b0.m8090a(handwritingGesture), textLayoutState);
        }
        if (AbstractC0884c0.m8093a(handwritingGesture)) {
            return m7717x(transformedTextFieldState, AbstractC0887d0.m8096a(handwritingGesture), textLayoutState);
        }
        if (AbstractC0890e0.m8098a(handwritingGesture)) {
            return m7704i(transformedTextFieldState, AbstractC0893f0.m8099a(handwritingGesture), textLayoutState);
        }
        if (AbstractC0912n0.m8117a(handwritingGesture)) {
            return m7711r(transformedTextFieldState, AbstractC0914o0.m8119a(handwritingGesture), textLayoutState, viewConfiguration);
        }
        if (AbstractC0902i0.m8107a(handwritingGesture)) {
            return m7708o(transformedTextFieldState, AbstractC0904j0.m8109a(handwritingGesture), textLayoutState, viewConfiguration);
        }
        if (AbstractC0908l0.m8113a(handwritingGesture)) {
            return m7713t(transformedTextFieldState, AbstractC0910m0.m8115a(handwritingGesture), textLayoutState, viewConfiguration);
        }
        return 2;
    }
}
