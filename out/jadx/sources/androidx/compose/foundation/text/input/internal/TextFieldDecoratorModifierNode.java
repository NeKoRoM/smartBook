package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.content.MediaType;
import androidx.compose.foundation.content.ReceiveContentListener;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.content.TransferableContent_androidKt;
import androidx.compose.foundation.content.internal.DragAndDropRequestPermission_androidKt;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.handwriting.StylusHandwritingNode;
import androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.p005ui.draganddrop.DragAndDropEvent;
import androidx.compose.p005ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.p005ui.focus.FocusEventModifierNode;
import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.focus.FocusRequesterModifierNode;
import androidx.compose.p005ui.focus.FocusRequesterModifierNodeKt;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.key.KeyInputModifierNode;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.modifier.AbstractC1633a;
import androidx.compose.p005ui.modifier.ModifierLocal;
import androidx.compose.p005ui.modifier.ModifierLocalMap;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNode;
import androidx.compose.p005ui.node.AbstractC1641b;
import androidx.compose.p005ui.node.AbstractC1644e;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.p005ui.node.LayoutAwareModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.node.SemanticsModifierNodeKt;
import androidx.compose.p005ui.platform.ClipEntry;
import androidx.compose.p005ui.platform.ClipMetadata;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.PlatformTextInputModifierNode;
import androidx.compose.p005ui.platform.SoftwareKeyboardController;
import androidx.compose.p005ui.platform.WindowInfo;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.KeyboardType;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14207w8;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f*\u0002¢\u0001\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\fB[\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010#J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020!H\u0002¢\u0006\u0004\b+\u0010#J\u001a\u0010.\u001a\u00020!2\u0006\u0010-\u001a\u00020,H\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010/Ja\u00100\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b0\u0010 J\u0013\u00102\u001a\u00020!*\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020!2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020!H\u0016¢\u0006\u0004\b8\u0010#J\u000f\u00109\u001a\u00020!H\u0016¢\u0006\u0004\b9\u0010#J\u0017\u0010<\u001a\u00020!2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J*\u0010D\u001a\u00020!2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0016ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020!H\u0016¢\u0006\u0004\bF\u0010#J\u001a\u0010I\u001a\u00020\u00152\u0006\u0010H\u001a\u00020GH\u0016ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u001a\u0010K\u001a\u00020\u00152\u0006\u0010H\u001a\u00020GH\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020!H\u0016¢\u0006\u0004\bL\u0010#R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010&R\"\u0010\u0017\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010f\u001a\u0004\bk\u0010h\"\u0004\bl\u0010&R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010f\u001a\u0004\bt\u0010h\"\u0004\bu\u0010&R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001e\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u0082\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010\u0081\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\u0019\u001a\u00020\u00182\u0007\u0010\u008f\u0001\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010fR\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0017\u0010¤\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010£\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u009c\u0001R \u0010ª\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¨\u00010§\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010©\u0001R\u0016\u0010¬\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010hR\u001f\u0010¯\u0001\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010|8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010±\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010hR\u0016\u0010³\u0001\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010h\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006´\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/platform/PlatformTextInputModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/InputTransformation;", "filter", "", "enabled", "readOnly", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardOptions", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "keyboardActionHandler", "singleLine", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/InputTransformation;ZZLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;)V", "", "W2", "()V", "fromTap", "Z2", "(Z)V", "J2", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "Y2", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "K2", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "X2", "(I)V", "a3", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/focus/FocusState;", "focusState", "B", "(Landroidx/compose/ui/focus/FocusState;)V", "b2", "c2", "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "Landroidx/compose/ui/unit/IntSize;", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "u0", "Landroidx/compose/ui/input/key/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "i0", "(Landroid/view/KeyEvent;)Z", "u1", "Y0", "r", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "T2", "()Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "setTextFieldState", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;)V", "s", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "U2", "()Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "setTextLayoutState", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "t", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "S2", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "setTextFieldSelectionState", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;)V", "u", "Landroidx/compose/foundation/text/input/InputTransformation;", "getFilter", "()Landroidx/compose/foundation/text/input/InputTransformation;", "setFilter", "(Landroidx/compose/foundation/text/input/InputTransformation;)V", "v", "Z", "M2", "()Z", "setEnabled", "w", "P2", "setReadOnly", "x", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "getKeyboardActionHandler", "()Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "setKeyboardActionHandler", "(Landroidx/compose/foundation/text/input/KeyboardActionHandler;)V", "y", "Q2", "setSingleLine", "z", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "N2", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "setInteractionSource", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "A", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "backingStylusHandwritingTrigger", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "pointerInputNode", "Landroidx/compose/foundation/text/handwriting/StylusHandwritingNode;", "C", "Landroidx/compose/foundation/text/handwriting/StylusHandwritingNode;", "stylusHandwritingNode", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "D", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "dragEnterEvent", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "E", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "dragAndDropNode", "<set-?>", "F", "Landroidx/compose/foundation/text/KeyboardOptions;", "O2", "()Landroidx/compose/foundation/text/KeyboardOptions;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "isElementFocused", "Landroidx/compose/ui/platform/WindowInfo;", "H", "Landroidx/compose/ui/platform/WindowInfo;", "windowInfo", "Lkotlinx/coroutines/Job;", "I", "Lkotlinx/coroutines/Job;", "observeChangesJob", "Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "J", "Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "textFieldKeyEventHandler", "androidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1", "Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1;", "keyboardActionScope", "L", "inputSessionJob", "Lkotlin/Function0;", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "Lkotlin/jvm/functions/Function0;", "receiveContentConfigurationProvider", "L2", "editable", "R2", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "stylusHandwritingTrigger", "V2", "isFocused", "I0", "shouldMergeDescendantSemantics", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldDecoratorModifierNode extends DelegatingNode implements PlatformTextInputModifierNode, SemanticsModifierNode, FocusRequesterModifierNode, FocusEventModifierNode, GlobalPositionAwareModifierNode, PointerInputModifierNode, KeyInputModifierNode, CompositionLocalConsumerModifierNode, ModifierLocalModifierNode, ObserverModifierNode, LayoutAwareModifierNode {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private MutableSharedFlow backingStylusHandwritingTrigger;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final StylusHandwritingNode stylusHandwritingNode;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private HoverInteraction.Enter dragEnterEvent;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private KeyboardOptions keyboardOptions;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean isElementFocused;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private WindowInfo windowInfo;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Job observeChangesJob;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final TextFieldKeyEventHandler textFieldKeyEventHandler;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final TextFieldDecoratorModifierNode$keyboardActionScope$1 keyboardActionScope;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private Job inputSessionJob;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final Function0 receiveContentConfigurationProvider;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private TransformedTextFieldState textFieldState;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private TextLayoutState textLayoutState;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private TextFieldSelectionState textFieldSelectionState;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private InputTransformation filter;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private boolean readOnly;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private KeyboardActionHandler keyboardActionHandler;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean singleLine;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private MutableInteractionSource interactionSource;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode pointerInputNode = (SuspendingPointerInputModifierNode) m20001r2(SuspendingPointerInputFilterKt.m19498a(new TextFieldDecoratorModifierNode$pointerInputNode$1(this, null)));

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final DragAndDropModifierNode dragAndDropNode = (DragAndDropModifierNode) m20001r2(TextFieldDragAndDropNode_androidKt.m7952a(new Function0<Set<? extends MediaType>>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            return ReceiveContentConfigurationKt.m4298b(this.f10928g) != null ? TextFieldDecoratorModifierKt.f10894b : TextFieldDecoratorModifierKt.f10893a;
        }
    }, new Function2<ClipEntry, ClipMetadata, Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$2
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ClipEntry clipEntry, ClipMetadata clipMetadata) {
            ClipEntry clipEntry2;
            this.f10929g.m7915K2();
            this.f10929g.getTextFieldSelectionState().m8264D();
            String strM4288a = TransferableContent_androidKt.m4288a(clipEntry);
            ReceiveContentConfiguration receiveContentConfigurationM4298b = ReceiveContentConfigurationKt.m4298b(this.f10929g);
            if (receiveContentConfigurationM4298b != null) {
                TransferableContent transferableContentMo4269c = receiveContentConfigurationM4298b.getReceiveContentListener().mo4269c(new TransferableContent(clipEntry, clipMetadata, TransferableContent.Source.INSTANCE.m4286b(), null, 8, null));
                strM4288a = (transferableContentMo4269c == null || (clipEntry2 = transferableContentMo4269c.getClipEntry()) == null) ? null : TransferableContent_androidKt.m4288a(clipEntry2);
            }
            String str = strM4288a;
            if (str != null) {
                TransformedTextFieldState.m8049u(this.f10929g.getTextFieldState(), str, false, null, 6, null);
            }
            return Boolean.TRUE;
        }
    }, new Function1<DragAndDropEvent, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$3
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m7941b(DragAndDropEvent dragAndDropEvent) {
            if (ReceiveContentConfigurationKt.m4298b(this.f10930g) != null) {
                DragAndDropRequestPermission_androidKt.m4290b(this.f10930g, dragAndDropEvent);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m7941b((DragAndDropEvent) obj);
            return Unit.f175455a;
        }
    }, (72 & 8) != 0 ? null : null, (72 & 16) != 0 ? null : new Function1<DragAndDropEvent, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$4
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m7942b(DragAndDropEvent dragAndDropEvent) {
            ReceiveContentListener receiveContentListener;
            TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.f10931g;
            HoverInteraction.Enter enter = new HoverInteraction.Enter();
            this.f10931g.getInteractionSource().mo4969a(enter);
            textFieldDecoratorModifierNode.dragEnterEvent = enter;
            ReceiveContentConfiguration receiveContentConfigurationM4298b = ReceiveContentConfigurationKt.m4298b(this.f10931g);
            if (receiveContentConfigurationM4298b == null || (receiveContentListener = receiveContentConfigurationM4298b.getReceiveContentListener()) == null) {
                return;
            }
            receiveContentListener.mo4267a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m7942b((DragAndDropEvent) obj);
            return Unit.f175455a;
        }
    }, (72 & 32) != 0 ? null : new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$5
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m7943b(long j3) {
            long jM8043d = TextLayoutStateKt.m8043d(this.f10932g.getTextLayoutState(), j3);
            this.f10932g.getTextFieldState().m8072y(TextRangeKt.m22401a(TextLayoutState.m8022i(this.f10932g.getTextLayoutState(), jM8043d, false, 2, null)));
            this.f10932g.getTextFieldSelectionState().m8268F0(Handle.Cursor, jM8043d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m7943b(((Offset) obj).getPackedValue());
            return Unit.f175455a;
        }
    }, (72 & 64) != 0 ? null : null, (72 & 128) != 0 ? null : new Function1<DragAndDropEvent, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$6
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m7944b(DragAndDropEvent dragAndDropEvent) {
            ReceiveContentListener receiveContentListener;
            this.f10933g.m7915K2();
            this.f10933g.getTextFieldSelectionState().m8264D();
            ReceiveContentConfiguration receiveContentConfigurationM4298b = ReceiveContentConfigurationKt.m4298b(this.f10933g);
            if (receiveContentConfigurationM4298b == null || (receiveContentListener = receiveContentConfigurationM4298b.getReceiveContentListener()) == null) {
                return;
            }
            receiveContentListener.mo4271e();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m7944b((DragAndDropEvent) obj);
            return Unit.f175455a;
        }
    }, (72 & 256) != 0 ? null : new Function1<DragAndDropEvent, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$7
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m7945b(DragAndDropEvent dragAndDropEvent) {
            this.f10934g.m7915K2();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m7945b((DragAndDropEvent) obj);
            return Unit.f175455a;
        }
    }));

    public TextFieldDecoratorModifierNode(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation inputTransformation, boolean z2, boolean z3, final KeyboardOptions keyboardOptions, KeyboardActionHandler keyboardActionHandler, boolean z4, MutableInteractionSource mutableInteractionSource) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.filter = inputTransformation;
        this.enabled = z2;
        this.readOnly = z3;
        this.keyboardActionHandler = keyboardActionHandler;
        this.singleLine = z4;
        this.interactionSource = mutableInteractionSource;
        this.stylusHandwritingNode = (StylusHandwritingNode) m20001r2(new StylusHandwritingNode(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$stylusHandwritingNode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                MutableSharedFlow mutableSharedFlowM7917R2;
                if (!this.f10972g.m7918V2()) {
                    FocusRequesterModifierNodeKt.m17316b(this.f10972g);
                }
                int keyboardType = keyboardOptions.getKeyboardType();
                KeyboardType.Companion companion = KeyboardType.INSTANCE;
                if (!KeyboardType.m23075n(keyboardType, companion.m23084f()) && !KeyboardType.m23075n(keyboardOptions.getKeyboardType(), companion.m23083e()) && (mutableSharedFlowM7917R2 = this.f10972g.m7917R2()) != null) {
                    mutableSharedFlowM7917R2.mo159240c(Unit.f175455a);
                }
                return Boolean.TRUE;
            }
        }));
        InputTransformation inputTransformation2 = this.filter;
        this.keyboardOptions = keyboardOptions.m7116c(inputTransformation2 != null ? inputTransformation2.getKeyboardOptions() : null);
        this.textFieldKeyEventHandler = TextFieldKeyEventHandler_androidKt.m7959b();
        this.keyboardActionScope = new TextFieldDecoratorModifierNode$keyboardActionScope$1(this);
        this.receiveContentConfigurationProvider = new Function0<ReceiveContentConfiguration>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$receiveContentConfigurationProvider$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ReceiveContentConfiguration invoke() {
                return ReceiveContentConfigurationKt.m4298b(this.f10964g);
            }
        };
    }

    /* JADX INFO: renamed from: J2 */
    private final void m7914J2() {
        Job job = this.inputSessionJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.inputSessionJob = null;
        MutableSharedFlow mutableSharedFlowM7917R2 = m7917R2();
        if (mutableSharedFlowM7917R2 != null) {
            mutableSharedFlowM7917R2.mo159239b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K2 */
    public final void m7915K2() {
        HoverInteraction.Enter enter = this.dragEnterEvent;
        if (enter != null) {
            this.interactionSource.mo4969a(new HoverInteraction.Exit(enter));
            this.dragEnterEvent = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L2 */
    public final boolean m7916L2() {
        return this.enabled && !this.readOnly;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R2 */
    public final MutableSharedFlow m7917R2() {
        MutableSharedFlow mutableSharedFlow = this.backingStylusHandwritingTrigger;
        if (mutableSharedFlow != null) {
            return mutableSharedFlow;
        }
        if (!StylusHandwriting_androidKt.m7446a()) {
            return null;
        }
        MutableSharedFlow mutableSharedFlowM159283b = SharedFlowKt.m159283b(1, 0, BufferOverflow.DROP_LATEST, 2, null);
        this.backingStylusHandwritingTrigger = mutableSharedFlowM159283b;
        return mutableSharedFlowM159283b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V2 */
    public final boolean m7918V2() {
        WindowInfo windowInfo = this.windowInfo;
        return this.isElementFocused && (windowInfo != null && windowInfo.mo21445a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W2 */
    public final void m7919W2() {
        this.textFieldSelectionState.m8290v0(m7918V2());
        if (m7918V2() && this.observeChangesJob == null) {
            this.observeChangesJob = BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new TextFieldDecoratorModifierNode$onFocusChange$1(this, null), 3, null);
        } else {
            if (m7918V2()) {
                return;
            }
            Job job = this.observeChangesJob;
            if (job != null) {
                Job.DefaultImpls.m158513a(job, null, 1, null);
            }
            this.observeChangesJob = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X2 */
    public final void m7920X2(final int imeAction) {
        KeyboardActionHandler keyboardActionHandler;
        ImeAction.Companion companion = ImeAction.INSTANCE;
        if (ImeAction.m23008m(imeAction, companion.m23016e()) || ImeAction.m23008m(imeAction, companion.m23012a()) || (keyboardActionHandler = this.keyboardActionHandler) == null) {
            this.keyboardActionScope.m7947a(imeAction);
        } else if (keyboardActionHandler != null) {
            keyboardActionHandler.m7448a(new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onImeActionPerformed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168141invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168141invoke() {
                    this.f10938g.keyboardActionScope.m7947a(imeAction);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y2 */
    public final SoftwareKeyboardController m7921Y2() {
        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) CompositionLocalConsumerModifierNodeKt.m19983a(this, CompositionLocalsKt.m21169o());
        if (softwareKeyboardController != null) {
            return softwareKeyboardController;
        }
        throw new IllegalStateException("No software keyboard controller");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z2 */
    public final void m7922Z2(boolean fromTap) {
        if (fromTap || this.keyboardOptions.m7119j()) {
            this.inputSessionJob = BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new TextFieldDecoratorModifierNode$startInputSession$1(this, ReceiveContentConfigurationKt.m4298b(this), null), 3, null);
        }
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: A1 */
    public /* synthetic */ void mo3774A1() {
        AbstractC1644e.m20763b(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusEventModifierNode
    /* JADX INFO: renamed from: B */
    public void mo3775B(FocusState focusState) {
        if (this.isElementFocused == focusState.mo17333a()) {
            return;
        }
        this.isElementFocused = focusState.mo17333a();
        m7919W2();
        if (!focusState.mo17333a()) {
            m7914J2();
            TransformedTextFieldState transformedTextFieldState = this.textFieldState;
            TextFieldState textFieldState = transformedTextFieldState.textFieldState;
            InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
            textFieldState.getMainBuffer().getChangeTracker().m7599e();
            EditCommandKt.m7647e(textFieldState.getMainBuffer());
            textFieldState.m7487d(inputTransformation, true, textFieldEditUndoBehavior);
            this.textFieldState.m8055f();
        } else if (m7916L2()) {
            m7922Z2(false);
        }
        this.stylusHandwritingNode.mo3775B(focusState);
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: C */
    public /* synthetic */ void mo4376C(long j3) {
        AbstractC1641b.m20756b(this, j3);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public boolean getMergeDescendants() {
        return true;
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: J1 */
    public /* synthetic */ boolean mo3780J1() {
        return AbstractC1644e.m20765d(this);
    }

    @Override // androidx.compose.p005ui.node.GlobalPositionAwareModifierNode
    /* JADX INFO: renamed from: K */
    public void mo4068K(LayoutCoordinates coordinates) {
        this.textLayoutState.m8034n(coordinates);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: L1 */
    public /* synthetic */ void mo3783L1() {
        AbstractC1644e.m20764c(this);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        TextFieldCharSequence textFieldCharSequenceM8058i = this.textFieldState.m8058i();
        long selection = textFieldCharSequenceM8058i.getSelection();
        SemanticsPropertiesKt.m21881d0(semanticsPropertyReceiver, new AnnotatedString(textFieldCharSequenceM8058i.toString(), null, null, 6, null));
        SemanticsPropertiesKt.m21919w0(semanticsPropertyReceiver, selection);
        if (!this.enabled) {
            SemanticsPropertiesKt.m21896l(semanticsPropertyReceiver);
        }
        SemanticsPropertiesKt.m21879c0(semanticsPropertyReceiver, m7916L2());
        SemanticsPropertiesKt.m21914u(semanticsPropertyReceiver, null, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List list) {
                TextLayoutResult textLayoutResultM8027f = this.f10917g.getTextLayoutState().m8027f();
                return Boolean.valueOf(textLayoutResultM8027f != null ? list.add(textLayoutResultM8027f) : false);
            }
        }, 1, null);
        if (m7916L2()) {
            SemanticsPropertiesKt.m21917v0(semanticsPropertyReceiver, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(AnnotatedString annotatedString) {
                    if (!this.f10919g.m7916L2()) {
                        return Boolean.FALSE;
                    }
                    this.f10919g.getTextFieldState().m8068s(annotatedString);
                    return Boolean.TRUE;
                }
            }, 1, null);
            SemanticsPropertiesKt.m21920x(semanticsPropertyReceiver, null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(AnnotatedString annotatedString) {
                    if (!this.f10920g.m7916L2()) {
                        return Boolean.FALSE;
                    }
                    TransformedTextFieldState.m8049u(this.f10920g.getTextFieldState(), annotatedString, true, null, 4, null);
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        SemanticsPropertiesKt.m21905p0(semanticsPropertyReceiver, null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$4
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m7938b(int i3, int i4, boolean z2) {
                TextFieldCharSequence textFieldCharSequenceM8060k = z2 ? this.f10921g.getTextFieldState().m8060k() : this.f10921g.getTextFieldState().m8061l();
                long selection2 = textFieldCharSequenceM8060k.getSelection();
                if (!this.f10921g.getEnabled() || Math.min(i3, i4) < 0 || Math.max(i3, i4) > textFieldCharSequenceM8060k.length()) {
                    return Boolean.FALSE;
                }
                if (i3 == TextRange.m22395n(selection2) && i4 == TextRange.m22390i(selection2)) {
                    return Boolean.TRUE;
                }
                long jM22402b = TextRangeKt.m22402b(i3, i4);
                if (z2 || i3 == i4) {
                    this.f10921g.getTextFieldSelectionState().m8272I0(TextToolbarState.None);
                } else {
                    this.f10921g.getTextFieldSelectionState().m8272I0(TextToolbarState.Selection);
                }
                if (z2) {
                    this.f10921g.getTextFieldState().m8073z(jM22402b);
                } else {
                    this.f10921g.getTextFieldState().m8072y(jM22402b);
                }
                return Boolean.TRUE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m7938b(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }
        }, 1, null);
        final int iM7117g = this.keyboardOptions.m7117g();
        SemanticsPropertiesKt.m21844B(semanticsPropertyReceiver, iM7117g, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.f10922g.m7920X2(iM7117g);
                return Boolean.TRUE;
            }
        }, 2, null);
        SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                if (!this.f10924g.m7918V2()) {
                    FocusRequesterModifierNodeKt.m17316b(this.f10924g);
                } else if (!this.f10924g.getReadOnly()) {
                    this.f10924g.m7921Y2().show();
                }
                return Boolean.TRUE;
            }
        }, 1, null);
        SemanticsPropertiesKt.m21848D(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                if (!this.f10925g.m7918V2()) {
                    FocusRequesterModifierNodeKt.m17316b(this.f10925g);
                }
                this.f10925g.getTextFieldSelectionState().m8272I0(TextToolbarState.Selection);
                return Boolean.TRUE;
            }
        }, 1, null);
        if (!TextRange.m22389h(selection)) {
            SemanticsPropertiesKt.m21888h(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$8
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    TextFieldSelectionState.m8210F(this.f10926g.getTextFieldSelectionState(), false, 1, null);
                    return Boolean.TRUE;
                }
            }, 1, null);
            if (this.enabled && !this.readOnly) {
                SemanticsPropertiesKt.m21892j(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$9
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        this.f10927g.getTextFieldSelectionState().m8270H();
                        return Boolean.TRUE;
                    }
                }, 1, null);
            }
        }
        if (m7916L2()) {
            SemanticsPropertiesKt.m21862O(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$10
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    this.f10918g.getTextFieldSelectionState().m8285o0();
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        InputTransformation inputTransformation = this.filter;
        if (inputTransformation != null) {
            inputTransformation.mo7203M(semanticsPropertyReceiver);
        }
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final KeyboardOptions getKeyboardOptions() {
        return this.keyboardOptions;
    }

    /* JADX INFO: renamed from: P2, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* JADX INFO: renamed from: Q2, reason: from getter */
    public final boolean getSingleLine() {
        return this.singleLine;
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: R0 */
    public void mo3789R0(PointerEvent pointerEvent, PointerEventPass pass, long bounds) {
        this.stylusHandwritingNode.mo3789R0(pointerEvent, pass, bounds);
        this.pointerInputNode.mo3789R0(pointerEvent, pass, bounds);
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public final TextFieldSelectionState getTextFieldSelectionState() {
        return this.textFieldSelectionState;
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ boolean getIsClearingSemantics() {
        return AbstractC1645f.m20766a(this);
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public final TransformedTextFieldState getTextFieldState() {
        return this.textFieldState;
    }

    /* JADX INFO: renamed from: U2, reason: from getter */
    public final TextLayoutState getTextLayoutState() {
        return this.textLayoutState;
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: W */
    public /* synthetic */ boolean mo3791W() {
        return AbstractC1644e.m20762a(this);
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onObservedReadsChanged$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168143invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168143invoke() {
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.f10941g;
                textFieldDecoratorModifierNode.windowInfo = (WindowInfo) CompositionLocalConsumerModifierNodeKt.m19983a(textFieldDecoratorModifierNode, CompositionLocalsKt.m21173s());
                this.f10941g.m7919W2();
            }
        });
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: Z */
    public /* synthetic */ ModifierLocalMap getProvidedValues() {
        return AbstractC1633a.m19901b(this);
    }

    /* JADX INFO: renamed from: a3 */
    public final void m7934a3(TransformedTextFieldState textFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation filter, boolean enabled, boolean readOnly, KeyboardOptions keyboardOptions, KeyboardActionHandler keyboardActionHandler, boolean singleLine, MutableInteractionSource interactionSource) {
        boolean z2 = this.enabled;
        boolean z3 = z2 && !this.readOnly;
        boolean z4 = enabled && !readOnly;
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        KeyboardOptions keyboardOptions2 = this.keyboardOptions;
        TextFieldSelectionState textFieldSelectionState2 = this.textFieldSelectionState;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        this.textFieldState = textFieldState;
        this.textLayoutState = textLayoutState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.filter = filter;
        this.enabled = enabled;
        this.readOnly = readOnly;
        this.keyboardOptions = keyboardOptions.m7116c(filter != null ? filter.getKeyboardOptions() : null);
        this.keyboardActionHandler = keyboardActionHandler;
        this.singleLine = singleLine;
        this.interactionSource = interactionSource;
        if (z4 != z3 || !Intrinsics.m151739e(textFieldState, transformedTextFieldState) || !Intrinsics.m151739e(this.keyboardOptions, keyboardOptions2)) {
            if (z4 && m7918V2()) {
                m7922Z2(false);
            } else if (!z4) {
                m7914J2();
            }
        }
        if (z2 != enabled) {
            SemanticsModifierNodeKt.m20726b(this);
        }
        if (!Intrinsics.m151739e(textFieldSelectionState, textFieldSelectionState2)) {
            this.pointerInputNode.mo19504i1();
            this.stylusHandwritingNode.m7440i1();
            if (getIsAttached()) {
                textFieldSelectionState.m8292y0(this.receiveContentConfigurationProvider);
            }
        }
        if (Intrinsics.m151739e(interactionSource, mutableInteractionSource)) {
            return;
        }
        this.pointerInputNode.mo19504i1();
        this.stylusHandwritingNode.m7440i1();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        mo3859Y0();
        this.textFieldSelectionState.m8292y0(this.receiveContentConfigurationProvider);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        m7914J2();
        this.textFieldSelectionState.m8292y0(null);
    }

    @Override // androidx.compose.p005ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: i0 */
    public boolean mo3793i0(KeyEvent event) {
        return this.textFieldKeyEventHandler.mo7570c(event, this.textFieldState, this.textFieldSelectionState, (FocusManager) CompositionLocalConsumerModifierNodeKt.m19983a(this, CompositionLocalsKt.m21160f()), m7921Y2());
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo4377n(LayoutCoordinates layoutCoordinates) {
        AbstractC1641b.m20755a(this, layoutCoordinates);
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode, androidx.compose.p005ui.modifier.ModifierLocalReadScope
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object mo2966p(ModifierLocal modifierLocal) {
        return AbstractC1633a.m19900a(this, modifierLocal);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: u0 */
    public void mo3794u0() {
        this.stylusHandwritingNode.mo3794u0();
        this.pointerInputNode.mo3794u0();
    }

    @Override // androidx.compose.p005ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: u1 */
    public boolean mo3795u1(KeyEvent event) {
        return this.textFieldKeyEventHandler.mo7569b(event, this.textFieldState, this.textLayoutState, this.textFieldSelectionState, this.enabled && !this.readOnly, this.singleLine, new Function0<Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onKeyEvent$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168142invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168142invoke() {
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.f10940g;
                textFieldDecoratorModifierNode.m7920X2(textFieldDecoratorModifierNode.getKeyboardOptions().m7117g());
            }
        });
    }
}
