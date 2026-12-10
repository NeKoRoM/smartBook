package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.input.CommitTextCommand;
import androidx.compose.p005ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.p005ui.text.input.EditCommand;
import androidx.compose.p005ui.text.input.EditProcessor;
import androidx.compose.p005ui.text.input.FinishComposingTextCommand;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.OffsetMapping;
import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\b\u0000\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u0016*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0016*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001c\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&J(\u0010*\u001a\u00020\u00162\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b(H\u0002¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"ø\u0001\u0000¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010;\u001a\u0004\b>\u0010=R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b4\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010HR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010IR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010JR\u001a\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b,\u0010K\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, m150671d2 = {"Landroidx/compose/foundation/text/TextFieldKeyInput;", "", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "state", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "selectionManager", "Landroidx/compose/ui/text/input/TextFieldValue;", "value", "", "editable", "singleLine", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "preparedSelectionState", "Landroidx/compose/ui/text/input/OffsetMapping;", "offsetMapping", "Landroidx/compose/foundation/text/UndoManager;", "undoManager", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "keyCombiner", "Landroidx/compose/foundation/text/KeyMapping;", "keyMapping", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "<init>", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/ui/text/input/TextFieldValue;ZZLandroidx/compose/foundation/text/selection/TextPreparedSelectionState;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/UndoManager;Landroidx/compose/foundation/text/DeadKeyCombiner;Landroidx/compose/foundation/text/KeyMapping;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/text/input/EditCommand;", "f", "(Ljava/util/List;)V", "e", "(Landroidx/compose/ui/text/input/EditCommand;)V", "Landroidx/compose/ui/input/key/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "Landroidx/compose/ui/text/input/CommitTextCommand;", "m", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/text/input/CommitTextCommand;", "Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "Lkotlin/ExtensionFunctionType;", "block", "g", "(Lkotlin/jvm/functions/Function1;)V", "l", "(Landroid/view/KeyEvent;)Z", "a", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "j", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "h", "()Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "c", "Landroidx/compose/ui/text/input/TextFieldValue;", "getValue", "()Landroidx/compose/ui/text/input/TextFieldValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "getEditable", "()Z", "i", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "getPreparedSelectionState", "()Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "Landroidx/compose/ui/text/input/OffsetMapping;", "getOffsetMapping", "()Landroidx/compose/ui/text/input/OffsetMapping;", "Landroidx/compose/foundation/text/UndoManager;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/foundation/text/UndoManager;", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "Landroidx/compose/foundation/text/KeyMapping;", "Lkotlin/jvm/functions/Function1;", "I", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldKeyInput {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LegacyTextFieldState state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextFieldSelectionManager selectionManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextFieldValue value;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean editable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TextPreparedSelectionState preparedSelectionState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final OffsetMapping offsetMapping;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final UndoManager undoManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final DeadKeyCombiner keyCombiner;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final KeyMapping keyMapping;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Function1 onValueChange;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final int imeAction;

    private TextFieldKeyInput(LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, boolean z2, boolean z3, TextPreparedSelectionState textPreparedSelectionState, OffsetMapping offsetMapping, UndoManager undoManager, DeadKeyCombiner deadKeyCombiner, KeyMapping keyMapping, Function1 function1, int i3) {
        this.state = legacyTextFieldState;
        this.selectionManager = textFieldSelectionManager;
        this.value = textFieldValue;
        this.editable = z2;
        this.singleLine = z3;
        this.preparedSelectionState = textPreparedSelectionState;
        this.offsetMapping = offsetMapping;
        this.undoManager = undoManager;
        this.keyCombiner = deadKeyCombiner;
        this.keyMapping = keyMapping;
        this.onValueChange = function1;
        this.imeAction = i3;
    }

    public /* synthetic */ TextFieldKeyInput(LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, boolean z2, boolean z3, TextPreparedSelectionState textPreparedSelectionState, OffsetMapping offsetMapping, UndoManager undoManager, DeadKeyCombiner deadKeyCombiner, KeyMapping keyMapping, Function1 function1, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(legacyTextFieldState, textFieldSelectionManager, (i4 & 4) != 0 ? new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null) : textFieldValue, (i4 & 8) != 0 ? true : z2, (i4 & 16) != 0 ? false : z3, textPreparedSelectionState, (i4 & 64) != 0 ? OffsetMapping.INSTANCE.m23093a() : offsetMapping, (i4 & 128) != 0 ? null : undoManager, deadKeyCombiner, (i4 & 512) != 0 ? KeyMapping_androidKt.m7094a() : keyMapping, (i4 & 1024) != 0 ? new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput.1
            /* JADX INFO: renamed from: b */
            public final void m7291b(TextFieldValue textFieldValue2) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7291b((TextFieldValue) obj);
                return Unit.f175455a;
            }
        } : function1, i3, null);
    }

    public /* synthetic */ TextFieldKeyInput(LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, boolean z2, boolean z3, TextPreparedSelectionState textPreparedSelectionState, OffsetMapping offsetMapping, UndoManager undoManager, DeadKeyCombiner deadKeyCombiner, KeyMapping keyMapping, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(legacyTextFieldState, textFieldSelectionManager, textFieldValue, z2, z3, textPreparedSelectionState, offsetMapping, undoManager, deadKeyCombiner, keyMapping, function1, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m7282e(EditCommand editCommand) {
        m7283f(CollectionsKt.m151033e(editCommand));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m7283f(List list) {
        EditProcessor processor = this.state.getProcessor();
        List listR1 = CollectionsKt.m151143r1(list);
        listR1.add(0, new FinishComposingTextCommand());
        this.onValueChange.invoke(processor.m22962b(listR1));
    }

    /* JADX INFO: renamed from: g */
    private final void m7284g(Function1 block) {
        TextFieldPreparedSelection textFieldPreparedSelection = new TextFieldPreparedSelection(this.value, this.offsetMapping, this.state.m7146j(), this.preparedSelectionState);
        block.invoke(textFieldPreparedSelection);
        if (TextRange.m22388g(textFieldPreparedSelection.getSelection(), this.value.getSelection()) && Intrinsics.m151739e(textFieldPreparedSelection.getAnnotatedString(), this.value.getText())) {
            return;
        }
        this.onValueChange.invoke(textFieldPreparedSelection.m8928Z());
    }

    /* JADX INFO: renamed from: m */
    private final CommitTextCommand m7285m(KeyEvent event) {
        Integer numM7071a;
        if (TextFieldKeyInput_androidKt.m7305a(event) && (numM7071a = this.keyCombiner.m7071a(event)) != null) {
            return new CommitTextCommand(StringHelpers_jvmKt.m7227a(new StringBuilder(), numM7071a.intValue()).toString(), 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextFieldSelectionManager getSelectionManager() {
        return this.selectionManager;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getSingleLine() {
        return this.singleLine;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final LegacyTextFieldState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final UndoManager getUndoManager() {
        return this.undoManager;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m7290l(KeyEvent event) {
        final KeyCommand keyCommandMo7091a;
        CommitTextCommand commitTextCommandM7285m = m7285m(event);
        if (commitTextCommandM7285m != null) {
            if (!this.editable) {
                return false;
            }
            m7282e(commitTextCommandM7285m);
            this.preparedSelectionState.m9019b();
            return true;
        }
        if (!KeyEventType.m19198f(KeyEvent_androidKt.m19206b(event), KeyEventType.INSTANCE.m19202a()) || (keyCommandMo7091a = this.keyMapping.mo7091a(event)) == null || (keyCommandMo7091a.getEditsText() && !this.editable)) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f175962b = true;
        m7284g(new Function1<TextFieldPreparedSelection, Unit>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2

            /* JADX INFO: loaded from: classes9.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f10399a;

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
                    f10399a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7292b(TextFieldPreparedSelection textFieldPreparedSelection) {
                TextFieldValue textFieldValueM7399g;
                TextFieldValue textFieldValueM7397c;
                switch (WhenMappings.f10399a[keyCommandMo7091a.ordinal()]) {
                    case 1:
                        this.getSelectionManager().m8990o(false);
                        break;
                    case 2:
                        this.getSelectionManager().m8973T();
                        break;
                    case 3:
                        this.getSelectionManager().m8992s();
                        break;
                    case 4:
                        textFieldPreparedSelection.m8567b(new Function1<TextFieldPreparedSelection, Unit>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.1
                            /* JADX INFO: renamed from: b */
                            public final void m7293b(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                textFieldPreparedSelection2.m8550A();
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7293b((TextFieldPreparedSelection) obj);
                                return Unit.f175455a;
                            }
                        });
                        break;
                    case 5:
                        textFieldPreparedSelection.m8568c(new Function1<TextFieldPreparedSelection, Unit>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.2
                            /* JADX INFO: renamed from: b */
                            public final void m7294b(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                textFieldPreparedSelection2.m8554I();
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m7294b((TextFieldPreparedSelection) obj);
                                return Unit.f175455a;
                            }
                        });
                        break;
                    case 6:
                        textFieldPreparedSelection.m8551B();
                        break;
                    case 7:
                        textFieldPreparedSelection.m8555J();
                        break;
                    case 8:
                        textFieldPreparedSelection.m8553G();
                        break;
                    case 9:
                        textFieldPreparedSelection.m8552D();
                        break;
                    case 10:
                        textFieldPreparedSelection.m8562Q();
                        break;
                    case 11:
                        textFieldPreparedSelection.m8581z();
                        break;
                    case 12:
                        textFieldPreparedSelection.m8930c0();
                        break;
                    case 13:
                        textFieldPreparedSelection.m8929b0();
                        break;
                    case 14:
                        textFieldPreparedSelection.m8561P();
                        break;
                    case 15:
                        textFieldPreparedSelection.m8558M();
                        break;
                    case 16:
                        textFieldPreparedSelection.m8559N();
                        break;
                    case 17:
                        textFieldPreparedSelection.m8560O();
                        break;
                    case 18:
                        textFieldPreparedSelection.m8557L();
                        break;
                    case 19:
                        textFieldPreparedSelection.m8556K();
                        break;
                    case 20:
                        List listM8927Y = textFieldPreparedSelection.m8927Y(new Function1<TextFieldPreparedSelection, EditCommand>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final EditCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                return new DeleteSurroundingTextCommand(TextRange.m22390i(textFieldPreparedSelection2.getSelection()) - textFieldPreparedSelection2.m8576q(), 0);
                            }
                        });
                        if (listM8927Y != null) {
                            this.m7283f(listM8927Y);
                        }
                        break;
                    case 21:
                        List listM8927Y2 = textFieldPreparedSelection.m8927Y(new Function1<TextFieldPreparedSelection, EditCommand>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final EditCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                int iM8573l = textFieldPreparedSelection2.m8573l();
                                if (iM8573l != -1) {
                                    return new DeleteSurroundingTextCommand(0, iM8573l - TextRange.m22390i(textFieldPreparedSelection2.getSelection()));
                                }
                                return null;
                            }
                        });
                        if (listM8927Y2 != null) {
                            this.m7283f(listM8927Y2);
                        }
                        break;
                    case 22:
                        List listM8927Y3 = textFieldPreparedSelection.m8927Y(new Function1<TextFieldPreparedSelection, EditCommand>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final EditCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                Integer numM8577t = textFieldPreparedSelection2.m8577t();
                                if (numM8577t == null) {
                                    return null;
                                }
                                return new DeleteSurroundingTextCommand(TextRange.m22390i(textFieldPreparedSelection2.getSelection()) - numM8577t.intValue(), 0);
                            }
                        });
                        if (listM8927Y3 != null) {
                            this.m7283f(listM8927Y3);
                        }
                        break;
                    case 23:
                        List listM8927Y4 = textFieldPreparedSelection.m8927Y(new Function1<TextFieldPreparedSelection, EditCommand>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final EditCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                Integer numM8574m = textFieldPreparedSelection2.m8574m();
                                if (numM8574m != null) {
                                    return new DeleteSurroundingTextCommand(0, numM8574m.intValue() - TextRange.m22390i(textFieldPreparedSelection2.getSelection()));
                                }
                                return null;
                            }
                        });
                        if (listM8927Y4 != null) {
                            this.m7283f(listM8927Y4);
                        }
                        break;
                    case 24:
                        List listM8927Y5 = textFieldPreparedSelection.m8927Y(new Function1<TextFieldPreparedSelection, EditCommand>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final EditCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                Integer numM8572i = textFieldPreparedSelection2.m8572i();
                                if (numM8572i == null) {
                                    return null;
                                }
                                return new DeleteSurroundingTextCommand(TextRange.m22390i(textFieldPreparedSelection2.getSelection()) - numM8572i.intValue(), 0);
                            }
                        });
                        if (listM8927Y5 != null) {
                            this.m7283f(listM8927Y5);
                        }
                        break;
                    case 25:
                        List listM8927Y6 = textFieldPreparedSelection.m8927Y(new Function1<TextFieldPreparedSelection, EditCommand>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$process$2.8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final EditCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection2) {
                                Integer numM8571f = textFieldPreparedSelection2.m8571f();
                                if (numM8571f != null) {
                                    return new DeleteSurroundingTextCommand(0, numM8571f.intValue() - TextRange.m22390i(textFieldPreparedSelection2.getSelection()));
                                }
                                return null;
                            }
                        });
                        if (listM8927Y6 != null) {
                            this.m7283f(listM8927Y6);
                        }
                        break;
                    case 26:
                        if (!this.getSingleLine()) {
                            this.m7282e(new CommitTextCommand("\n", 1));
                        } else {
                            this.getState().getOnImeActionPerformed().invoke(ImeAction.m23005j(this.imeAction));
                        }
                        break;
                    case 27:
                        if (!this.getSingleLine()) {
                            this.m7282e(new CommitTextCommand("\t", 1));
                        } else {
                            booleanRef.f175962b = false;
                        }
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        textFieldPreparedSelection.m8563R();
                        break;
                    case 29:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8550A()).m8564S();
                        break;
                    case 30:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8554I()).m8564S();
                        break;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8551B()).m8564S();
                        break;
                    case 32:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8555J()).m8564S();
                        break;
                    case 33:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8553G()).m8564S();
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8552D()).m8564S();
                        break;
                    case C24020c9.f164483J /* 35 */:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8561P()).m8564S();
                        break;
                    case 36:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8558M()).m8564S();
                        break;
                    case 37:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8559N()).m8564S();
                        break;
                    case C24020c9.f164484K /* 38 */:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8560O()).m8564S();
                        break;
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8562Q()).m8564S();
                        break;
                    case 40:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8581z()).m8564S();
                        break;
                    case 41:
                        textFieldPreparedSelection.m8930c0().m8564S();
                        break;
                    case 42:
                        textFieldPreparedSelection.m8929b0().m8564S();
                        break;
                    case 43:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8557L()).m8564S();
                        break;
                    case 44:
                        ((TextFieldPreparedSelection) textFieldPreparedSelection.m8556K()).m8564S();
                        break;
                    case 45:
                        textFieldPreparedSelection.m8569d();
                        break;
                    case 46:
                        UndoManager undoManager = this.getUndoManager();
                        if (undoManager != null) {
                            undoManager.m7396b(textFieldPreparedSelection.m8928Z());
                        }
                        UndoManager undoManager2 = this.getUndoManager();
                        if (undoManager2 != null && (textFieldValueM7399g = undoManager2.m7399g()) != null) {
                            this.onValueChange.invoke(textFieldValueM7399g);
                            break;
                        }
                        break;
                    case 47:
                        UndoManager undoManager3 = this.getUndoManager();
                        if (undoManager3 != null && (textFieldValueM7397c = undoManager3.m7397c()) != null) {
                            this.onValueChange.invoke(textFieldValueM7397c);
                            break;
                        }
                        break;
                    case 48:
                        KeyEventHelpers_androidKt.m7090b();
                        break;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7292b((TextFieldPreparedSelection) obj);
                return Unit.f175455a;
            }
        });
        UndoManager undoManager = this.undoManager;
        if (undoManager != null) {
            undoManager.m7395a();
        }
        return booleanRef.f175962b;
    }
}
