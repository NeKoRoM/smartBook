package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.DeadKeyCombiner;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.KeyEventHelpers_androidKt;
import androidx.compose.foundation.text.KeyMapping;
import androidx.compose.foundation.text.KeyMapping_androidKt;
import androidx.compose.foundation.text.StringHelpers_jvmKt;
import androidx.compose.foundation.text.TextFieldKeyInput_androidKt;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.layout.AbstractC1623a;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.platform.SoftwareKeyboardController;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014JP\u0010\u001b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "", "a", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;)F", "Landroidx/compose/ui/input/key/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/ui/focus/FocusManager;", "focusManager", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "keyboardController", "", "c", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Z", "textLayoutState", "editable", "singleLine", "Lkotlin/Function0;", "", "onSubmit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;ZZLkotlin/jvm/functions/Function0;)Z", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "preparedSelectionState", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "deadKeyCombiner", "Landroidx/compose/foundation/text/KeyMapping;", "Landroidx/compose/foundation/text/KeyMapping;", "keyMapping", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class TextFieldKeyEventHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextFieldPreparedSelectionState preparedSelectionState = new TextFieldPreparedSelectionState();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DeadKeyCombiner deadKeyCombiner = new DeadKeyCombiner();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final KeyMapping keyMapping = KeyMapping_androidKt.m7094a();

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10986a;

        static {
            int[] iArr = new int[KeyCommand.values().length];
            try {
                iArr[KeyCommand.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KeyCommand.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KeyCommand.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KeyCommand.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KeyCommand.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KeyCommand.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[KeyCommand.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[KeyCommand.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[KeyCommand.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[KeyCommand.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[KeyCommand.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[KeyCommand.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[KeyCommand.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[KeyCommand.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[KeyCommand.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[KeyCommand.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[KeyCommand.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[KeyCommand.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[KeyCommand.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[KeyCommand.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[KeyCommand.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[KeyCommand.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[KeyCommand.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[KeyCommand.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[KeyCommand.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[KeyCommand.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[KeyCommand.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[KeyCommand.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[KeyCommand.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[KeyCommand.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[KeyCommand.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[KeyCommand.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[KeyCommand.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[KeyCommand.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[KeyCommand.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[KeyCommand.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[KeyCommand.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[KeyCommand.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[KeyCommand.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[KeyCommand.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[KeyCommand.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[KeyCommand.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[KeyCommand.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[KeyCommand.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[KeyCommand.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f10986a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    private final float m7955a(TextLayoutState textLayoutState) {
        LayoutCoordinates layoutCoordinatesM8030j = textLayoutState.m8030j();
        if (layoutCoordinatesM8030j != null) {
            Rect rectM19861a = null;
            if (!layoutCoordinatesM8030j.mo19647P()) {
                layoutCoordinatesM8030j = null;
            }
            if (layoutCoordinatesM8030j != null) {
                LayoutCoordinates layoutCoordinatesM8026e = textLayoutState.m8026e();
                if (layoutCoordinatesM8026e != null) {
                    if (!layoutCoordinatesM8026e.mo19647P()) {
                        layoutCoordinatesM8026e = null;
                    }
                    if (layoutCoordinatesM8026e != null) {
                        rectM19861a = AbstractC1623a.m19861a(layoutCoordinatesM8026e, layoutCoordinatesM8030j, false, 2, null);
                    }
                }
                if (rectM19861a != null) {
                    return Size.m17535g(rectM19861a.m17498q());
                }
            }
        }
        return Float.NaN;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: b */
    public boolean mo7569b(KeyEvent event, TransformedTextFieldState textFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, boolean editable, boolean singleLine, Function0 onSubmit) {
        TextRange textRangeM22383b;
        Integer numM7071a;
        boolean z2 = false;
        if (!KeyEventType.m19198f(KeyEvent_androidKt.m19206b(event), KeyEventType.INSTANCE.m19202a())) {
            return false;
        }
        if (TextFieldKeyInput_androidKt.m7305a(event) && (numM7071a = this.deadKeyCombiner.m7071a(event)) != null) {
            String string = StringHelpers_jvmKt.m7227a(new StringBuilder(2), numM7071a.intValue()).toString();
            if (!editable) {
                return false;
            }
            boolean z3 = !TextFieldKeyEventHandler_androidKt.m7960c(event);
            TextFieldState textFieldState2 = textFieldState.textFieldState;
            InputTransformation inputTransformation = textFieldState.inputTransformation;
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
            textFieldState2.getMainBuffer().getChangeTracker().m7599e();
            EditingBuffer mainBuffer = textFieldState2.getMainBuffer();
            mainBuffer.m7655c();
            EditCommandKt.m7643a(mainBuffer, string, 1);
            textFieldState2.m7487d(inputTransformation, z3, textFieldEditUndoBehavior);
            this.preparedSelectionState.m8205b();
            return true;
        }
        KeyCommand keyCommandMo7091a = this.keyMapping.mo7091a(event);
        if (keyCommandMo7091a != null && (!keyCommandMo7091a.getEditsText() || editable)) {
            TextFieldPreparedSelection textFieldPreparedSelection = new TextFieldPreparedSelection(textFieldState, textLayoutState.m8027f(), TextFieldKeyEventHandler_androidKt.m7960c(event), m7955a(textLayoutState), this.preparedSelectionState);
            switch (WhenMappings.f10986a[keyCommandMo7091a.ordinal()]) {
                case 1:
                    textFieldSelectionState.m8266E(false);
                    z2 = true;
                    break;
                case 2:
                    textFieldSelectionState.m8285o0();
                    z2 = true;
                    break;
                case 3:
                    textFieldSelectionState.m8270H();
                    z2 = true;
                    break;
                case 4:
                    textFieldPreparedSelection.m8193f(new Function1<TextFieldPreparedSelection, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m7956b(TextFieldPreparedSelection textFieldPreparedSelection2) {
                            textFieldPreparedSelection2.m8177D();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7956b((TextFieldPreparedSelection) obj);
                            return Unit.f175455a;
                        }
                    });
                    z2 = true;
                    break;
                case 5:
                    textFieldPreparedSelection.m8194g(new Function1<TextFieldPreparedSelection, Unit>() { // from class: androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m7957b(TextFieldPreparedSelection textFieldPreparedSelection2) {
                            textFieldPreparedSelection2.m8181L();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7957b((TextFieldPreparedSelection) obj);
                            return Unit.f175455a;
                        }
                    });
                    z2 = true;
                    break;
                case 6:
                    textFieldPreparedSelection.m8178E();
                    z2 = true;
                    break;
                case 7:
                    textFieldPreparedSelection.m8182M();
                    z2 = true;
                    break;
                case 8:
                    textFieldPreparedSelection.m8180J();
                    z2 = true;
                    break;
                case 9:
                    textFieldPreparedSelection.m8179G();
                    z2 = true;
                    break;
                case 10:
                    textFieldPreparedSelection.m8189T();
                    z2 = true;
                    break;
                case 11:
                    textFieldPreparedSelection.m8175B();
                    z2 = true;
                    break;
                case 12:
                    textFieldPreparedSelection.m8190U();
                    z2 = true;
                    break;
                case 13:
                    textFieldPreparedSelection.m8176C();
                    z2 = true;
                    break;
                case 14:
                    textFieldPreparedSelection.m8188S();
                    z2 = true;
                    break;
                case 15:
                    textFieldPreparedSelection.m8185P();
                    z2 = true;
                    break;
                case 16:
                    textFieldPreparedSelection.m8186Q();
                    z2 = true;
                    break;
                case 17:
                    textFieldPreparedSelection.m8187R();
                    z2 = true;
                    break;
                case 18:
                    textFieldPreparedSelection.m8184O();
                    z2 = true;
                    break;
                case 19:
                    textFieldPreparedSelection.m8183N();
                    z2 = true;
                    break;
                case 20:
                    if (TextRange.m22389h(textFieldPreparedSelection.getSelection())) {
                        Integer numValueOf = Integer.valueOf(textFieldPreparedSelection.m8201t());
                        if (numValueOf.intValue() == -1) {
                            numValueOf = null;
                        }
                        textRangeM22383b = numValueOf != null ? TextRange.m22383b(TextRangeKt.m22402b(numValueOf.intValue(), TextRange.m22390i(textFieldPreparedSelection.getSelection()))) : null;
                        if (textRangeM22383b != null) {
                            TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textRangeM22383b.getPackedValue(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                        }
                    } else {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textFieldPreparedSelection.getSelection(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    }
                    z2 = true;
                    break;
                case 21:
                    if (TextRange.m22389h(textFieldPreparedSelection.getSelection())) {
                        Integer numValueOf2 = Integer.valueOf(textFieldPreparedSelection.m8199p());
                        if (numValueOf2.intValue() == -1) {
                            numValueOf2 = null;
                        }
                        textRangeM22383b = numValueOf2 != null ? TextRange.m22383b(TextRangeKt.m22402b(TextRange.m22395n(textFieldPreparedSelection.getSelection()), numValueOf2.intValue())) : null;
                        if (textRangeM22383b != null) {
                            TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textRangeM22383b.getPackedValue(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                        }
                    } else {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textFieldPreparedSelection.getSelection(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    }
                    z2 = true;
                    break;
                case 22:
                    if (TextRange.m22389h(textFieldPreparedSelection.getSelection())) {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", TextRangeKt.m22402b(textFieldPreparedSelection.m8202w(), TextRange.m22390i(textFieldPreparedSelection.getSelection())), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textFieldPreparedSelection.getSelection(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    }
                    z2 = true;
                    break;
                case 23:
                    if (TextRange.m22389h(textFieldPreparedSelection.getSelection())) {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", TextRangeKt.m22402b(TextRange.m22395n(textFieldPreparedSelection.getSelection()), textFieldPreparedSelection.m8200q()), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textFieldPreparedSelection.getSelection(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    }
                    z2 = true;
                    break;
                case 24:
                    if (TextRange.m22389h(textFieldPreparedSelection.getSelection())) {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", TextRangeKt.m22402b(textFieldPreparedSelection.m8198m(), TextRange.m22390i(textFieldPreparedSelection.getSelection())), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textFieldPreparedSelection.getSelection(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    }
                    z2 = true;
                    break;
                case 25:
                    if (TextRange.m22389h(textFieldPreparedSelection.getSelection())) {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", TextRangeKt.m22402b(TextRange.m22395n(textFieldPreparedSelection.getSelection()), textFieldPreparedSelection.m8197j()), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    } else {
                        TransformedTextFieldState.m8050w(textFieldPreparedSelection.state, "", textFieldPreparedSelection.getSelection(), null, !textFieldPreparedSelection.isFromSoftKeyboard, 4, null);
                    }
                    z2 = true;
                    break;
                case 26:
                    if (singleLine) {
                        onSubmit.invoke();
                    } else {
                        TextFieldState textFieldState3 = textFieldState.textFieldState;
                        InputTransformation inputTransformation2 = textFieldState.inputTransformation;
                        TextFieldEditUndoBehavior textFieldEditUndoBehavior2 = TextFieldEditUndoBehavior.MergeIfPossible;
                        textFieldState3.getMainBuffer().getChangeTracker().m7599e();
                        EditingBuffer mainBuffer2 = textFieldState3.getMainBuffer();
                        mainBuffer2.m7655c();
                        EditCommandKt.m7643a(mainBuffer2, "\n", 1);
                        textFieldState3.m7487d(inputTransformation2, true, textFieldEditUndoBehavior2);
                    }
                    z2 = true;
                    break;
                case 27:
                    if (!singleLine) {
                        TextFieldState textFieldState4 = textFieldState.textFieldState;
                        InputTransformation inputTransformation3 = textFieldState.inputTransformation;
                        TextFieldEditUndoBehavior textFieldEditUndoBehavior3 = TextFieldEditUndoBehavior.MergeIfPossible;
                        textFieldState4.getMainBuffer().getChangeTracker().m7599e();
                        EditingBuffer mainBuffer3 = textFieldState4.getMainBuffer();
                        mainBuffer3.m7655c();
                        EditCommandKt.m7643a(mainBuffer3, "\t", 1);
                        textFieldState4.m7487d(inputTransformation3, true, textFieldEditUndoBehavior3);
                        z2 = true;
                    }
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    textFieldPreparedSelection.m8191V();
                    z2 = true;
                    break;
                case 29:
                    textFieldPreparedSelection.m8177D().m8192W();
                    z2 = true;
                    break;
                case 30:
                    textFieldPreparedSelection.m8181L().m8192W();
                    z2 = true;
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    textFieldPreparedSelection.m8178E().m8192W();
                    z2 = true;
                    break;
                case 32:
                    textFieldPreparedSelection.m8182M().m8192W();
                    z2 = true;
                    break;
                case 33:
                    textFieldPreparedSelection.m8180J().m8192W();
                    z2 = true;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    textFieldPreparedSelection.m8179G().m8192W();
                    z2 = true;
                    break;
                case C24020c9.f164483J /* 35 */:
                    textFieldPreparedSelection.m8188S().m8192W();
                    z2 = true;
                    break;
                case 36:
                    textFieldPreparedSelection.m8185P().m8192W();
                    z2 = true;
                    break;
                case 37:
                    textFieldPreparedSelection.m8186Q().m8192W();
                    z2 = true;
                    break;
                case C24020c9.f164484K /* 38 */:
                    textFieldPreparedSelection.m8187R().m8192W();
                    z2 = true;
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    textFieldPreparedSelection.m8189T().m8192W();
                    z2 = true;
                    break;
                case 40:
                    textFieldPreparedSelection.m8175B().m8192W();
                    z2 = true;
                    break;
                case 41:
                    textFieldPreparedSelection.m8190U().m8192W();
                    z2 = true;
                    break;
                case 42:
                    textFieldPreparedSelection.m8176C().m8192W();
                    z2 = true;
                    break;
                case 43:
                    textFieldPreparedSelection.m8184O().m8192W();
                    z2 = true;
                    break;
                case 44:
                    textFieldPreparedSelection.m8183N().m8192W();
                    z2 = true;
                    break;
                case 45:
                    textFieldPreparedSelection.m8195h();
                    z2 = true;
                    break;
                case 46:
                    textFieldState.m8052B();
                    z2 = true;
                    break;
                case 47:
                    textFieldState.m8067r();
                    z2 = true;
                    break;
                case 48:
                    KeyEventHelpers_androidKt.m7090b();
                    z2 = true;
                    break;
                default:
                    z2 = true;
                    break;
            }
            if (!TextRange.m22388g(textFieldPreparedSelection.getSelection(), textFieldPreparedSelection.getInitialValue().getSelection())) {
                textFieldState.m8072y(textFieldPreparedSelection.getSelection());
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo7570c(KeyEvent event, TransformedTextFieldState textFieldState, TextFieldSelectionState textFieldSelectionState, FocusManager focusManager, SoftwareKeyboardController keyboardController) {
        if (TextRange.m22389h(textFieldState.m8061l().getSelection()) || !KeyEventHelpers_androidKt.m7089a(event)) {
            return false;
        }
        textFieldSelectionState.m8271I();
        return true;
    }
}
