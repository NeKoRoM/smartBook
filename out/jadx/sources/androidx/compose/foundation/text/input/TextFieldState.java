package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.EditingBuffer;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.Snapshot;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002XYB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0001¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b'\u0010&J4\u0010-\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0001ø\u0001\u0000¢\u0006\u0004\b-\u0010.R\u001a\u00103\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R(\u0010<\u001a\u0002048\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b;\u0010\"\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R+\u0010?\u001a\u00020\r2\u0006\u0010=\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR+\u0010G\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\u00148@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010>\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR \u0010M\u001a\u00020H8GX\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010I\u0012\u0004\bL\u0010\"\u001a\u0004\bJ\u0010KR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020#0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010OR\u0011\u0010T\u001a\u00020Q8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0017\u0010W\u001a\u00020\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bU\u0010V\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldState;", "", "", "initialText", "Landroidx/compose/ui/text/TextRange;", "initialSelection", "Landroidx/compose/foundation/text/input/TextUndoManager;", "initialTextUndoManager", "<init>", "(Ljava/lang/String;JLandroidx/compose/foundation/text/input/TextUndoManager;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/text/input/InputTransformation;", "inputTransformation", "", "restartImeIfContentChanges", "Landroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;", "undoBehavior", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/text/input/InputTransformation;ZLandroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;)V", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "oldValue", "newValue", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/TextFieldCharSequence;Z)V", "previousValue", "postValue", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "changes", "l", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;Landroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;)V", "toString", "()Ljava/lang/String;", "e", "()V", "Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;", "notifyImeListener", "c", "(Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;)V", "m", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "textFieldBuffer", "newComposition", "textChanged", "selectionChanged", TtmlNode.TAG_P, "(Landroidx/compose/foundation/text/input/TextFieldBuffer;Landroidx/compose/ui/text/TextRange;ZZ)V", "a", "Landroidx/compose/foundation/text/input/TextUndoManager;", "i", "()Landroidx/compose/foundation/text/input/TextUndoManager;", "textUndoManager", "Landroidx/compose/foundation/text/input/internal/EditingBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "f", "()Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "setMainBuffer$foundation_release", "(Landroidx/compose/foundation/text/input/internal/EditingBuffer;)V", "getMainBuffer$foundation_release$annotations", "mainBuffer", "<set-?>", "Landroidx/compose/runtime/MutableState;", "isEditing", "()Z", C13832nb.f102296q, "(Z)V", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "o", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;)V", "value", "Landroidx/compose/foundation/text/input/UndoState;", "Landroidx/compose/foundation/text/input/UndoState;", "j", "()Landroidx/compose/foundation/text/input/UndoState;", "getUndoState$annotations", "undoState", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "notifyImeListeners", "", "h", "()Ljava/lang/CharSequence;", "text", "g", "()J", "selection", "NotifyImeListener", "Saver", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextUndoManager textUndoManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private EditingBuffer mainBuffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState isEditing;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState value;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final UndoState undoState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableVector notifyImeListeners;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;", "", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "oldValue", "newValue", "", "restartImeIfContentChanges", "", "a", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;Landroidx/compose/foundation/text/input/TextFieldCharSequence;Z)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface NotifyImeListener {
        /* JADX INFO: renamed from: a */
        void mo7502a(TextFieldCharSequence oldValue, TextFieldCharSequence newValue, boolean restartImeIfContentChanges);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldState$Saver;", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/input/TextFieldState;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/SaverScope;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/foundation/text/input/TextFieldState;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/TextFieldState;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Saver implements androidx.compose.runtime.saveable.Saver<TextFieldState, Object> {

        /* JADX INFO: renamed from: a */
        public static final Saver f10591a = new Saver();

        private Saver() {
        }

        @Override // androidx.compose.runtime.saveable.Saver
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public TextFieldState mo7504b(Object value) {
            Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) value;
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            Object obj3 = list.get(2);
            Object obj4 = list.get(3);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.Int");
            long jM22402b = TextRangeKt.m22402b(iIntValue, ((Integer) obj3).intValue());
            TextUndoManager.Companion.Saver saver = TextUndoManager.Companion.Saver.f10608a;
            Intrinsics.m151741g(obj4);
            TextUndoManager textUndoManagerMo7504b = saver.mo7504b(obj4);
            Intrinsics.m151741g(textUndoManagerMo7504b);
            return new TextFieldState(str, jM22402b, textUndoManagerMo7504b, null);
        }

        @Override // androidx.compose.runtime.saveable.Saver
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object mo7503a(SaverScope saverScope, TextFieldState textFieldState) {
            return CollectionsKt.m151045q(textFieldState.m7496h().toString(), Integer.valueOf(TextRange.m22395n(textFieldState.m7495g())), Integer.valueOf(TextRange.m22390i(textFieldState.m7495g())), TextUndoManager.Companion.Saver.f10608a.mo7503a(saverScope, textFieldState.getTextUndoManager()));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10592a;

        static {
            int[] iArr = new int[TextFieldEditUndoBehavior.values().length];
            try {
                iArr[TextFieldEditUndoBehavior.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextFieldEditUndoBehavior.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextFieldEditUndoBehavior.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10592a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TextFieldState(String str, long j3) {
        this(str, j3, new TextUndoManager(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), null);
    }

    private TextFieldState(String str, long j3, TextUndoManager textUndoManager) {
        this.textUndoManager = textUndoManager;
        this.mainBuffer = new EditingBuffer(str, TextRangeKt.m22403c(j3, 0, str.length()), (DefaultConstructorMarker) null);
        this.isEditing = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
        this.value = SnapshotStateKt__SnapshotStateKt.m15856e(new TextFieldCharSequence(str, j3, null, null, 12, null), null, 2, null);
        this.undoState = new UndoState(this);
        this.notifyImeListeners = new MutableVector(new NotifyImeListener[16], 0);
    }

    public /* synthetic */ TextFieldState(String str, long j3, TextUndoManager textUndoManager, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j3, textUndoManager);
    }

    public /* synthetic */ TextFieldState(String str, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m7487d(InputTransformation inputTransformation, boolean restartImeIfContentChanges, TextFieldEditUndoBehavior undoBehavior) {
        TextFieldBuffer textFieldBuffer;
        TextFieldCharSequence textFieldCharSequenceM7499k = m7499k();
        if (this.mainBuffer.getChangeTracker().mo7469c() == 0 && TextRange.m22388g(textFieldCharSequenceM7499k.getSelection(), this.mainBuffer.m7665m())) {
            if (Intrinsics.m151739e(textFieldCharSequenceM7499k.getComposition(), this.mainBuffer.m7659g()) && Intrinsics.m151739e(textFieldCharSequenceM7499k.getHighlight(), this.mainBuffer.getHighlight())) {
                return;
            }
            m7491q(m7499k(), new TextFieldCharSequence(this.mainBuffer.toString(), this.mainBuffer.m7665m(), this.mainBuffer.m7659g(), this.mainBuffer.getHighlight(), null), restartImeIfContentChanges);
            return;
        }
        TextFieldCharSequence textFieldCharSequence = new TextFieldCharSequence(this.mainBuffer.toString(), this.mainBuffer.m7665m(), this.mainBuffer.m7659g(), this.mainBuffer.getHighlight(), null);
        if (inputTransformation == null) {
            m7491q(textFieldCharSequenceM7499k, textFieldCharSequence, restartImeIfContentChanges);
            m7488l(textFieldCharSequenceM7499k, textFieldCharSequence, this.mainBuffer.getChangeTracker(), undoBehavior);
            return;
        }
        TextFieldBuffer textFieldBuffer2 = new TextFieldBuffer(textFieldCharSequence, this.mainBuffer.getChangeTracker(), textFieldCharSequenceM7499k, null, 8, null);
        inputTransformation.mo7204N(textFieldBuffer2);
        boolean zV = StringsKt.m157976v(textFieldBuffer2.m7455a(), textFieldCharSequence);
        boolean z2 = !zV;
        boolean zM22388g = TextRange.m22388g(textFieldBuffer2.getSelectionInChars(), textFieldCharSequence.getSelection());
        boolean z3 = !zM22388g;
        if (zV && zM22388g) {
            textFieldBuffer = textFieldBuffer2;
            m7491q(textFieldCharSequenceM7499k, TextFieldBuffer.m7454q(textFieldBuffer2, 0L, textFieldCharSequence.getComposition(), 1, null), restartImeIfContentChanges);
        } else {
            textFieldBuffer = textFieldBuffer2;
            m7501p(textFieldBuffer, null, z2, z3);
        }
        m7488l(textFieldCharSequenceM7499k, m7499k(), textFieldBuffer.m7456d(), undoBehavior);
    }

    /* JADX INFO: renamed from: l */
    private final void m7488l(TextFieldCharSequence previousValue, TextFieldCharSequence postValue, TextFieldBuffer.ChangeList changes, TextFieldEditUndoBehavior undoBehavior) {
        int i3 = WhenMappings.f10592a[undoBehavior.ordinal()];
        if (i3 == 1) {
            this.textUndoManager.m7534c();
        } else if (i3 == 2) {
            TextUndoManagerKt.m7546c(this.textUndoManager, previousValue, postValue, changes, true);
        } else {
            if (i3 != 3) {
                return;
            }
            TextUndoManagerKt.m7546c(this.textUndoManager, previousValue, postValue, changes, false);
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m7489n(boolean z2) {
        this.isEditing.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: o */
    private final void m7490o(TextFieldCharSequence textFieldCharSequence) {
        this.value.setValue(textFieldCharSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m7491q(TextFieldCharSequence oldValue, TextFieldCharSequence newValue, boolean restartImeIfContentChanges) {
        m7490o(newValue);
        m7493e();
        MutableVector mutableVector = this.notifyImeListeners;
        int size = mutableVector.getSize();
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i3 = 0;
            do {
                ((NotifyImeListener) content[i3]).mo7502a(oldValue, newValue, restartImeIfContentChanges);
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7492c(NotifyImeListener notifyImeListener) {
        this.notifyImeListeners.m16059b(notifyImeListener);
    }

    /* JADX INFO: renamed from: e */
    public final void m7493e() {
        m7489n(false);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final EditingBuffer getMainBuffer() {
        return this.mainBuffer;
    }

    /* JADX INFO: renamed from: g */
    public final long m7495g() {
        return m7499k().getSelection();
    }

    /* JADX INFO: renamed from: h */
    public final CharSequence m7496h() {
        return m7499k().getText();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextUndoManager getTextUndoManager() {
        return this.textUndoManager;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final UndoState getUndoState() {
        return this.undoState;
    }

    /* JADX INFO: renamed from: k */
    public final TextFieldCharSequence m7499k() {
        return (TextFieldCharSequence) this.value.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final void m7500m(NotifyImeListener notifyImeListener) {
        this.notifyImeListeners.m16077t(notifyImeListener);
    }

    /* JADX INFO: renamed from: p */
    public final void m7501p(TextFieldBuffer textFieldBuffer, TextRange newComposition, boolean textChanged, boolean selectionChanged) {
        String string = this.mainBuffer.toString();
        TextFieldCharSequence textFieldCharSequence = new TextFieldCharSequence(string, this.mainBuffer.m7665m(), this.mainBuffer.m7659g(), null, 8, null);
        boolean zM151739e = Intrinsics.m151739e(newComposition, this.mainBuffer.m7659g());
        if (textChanged) {
            this.mainBuffer = new EditingBuffer(textFieldBuffer.toString(), textFieldBuffer.getSelectionInChars(), (DefaultConstructorMarker) null);
        } else if (selectionChanged) {
            this.mainBuffer.m7673u(TextRange.m22395n(textFieldBuffer.getSelectionInChars()), TextRange.m22390i(textFieldBuffer.getSelectionInChars()));
        }
        if (newComposition == null || TextRange.m22389h(newComposition.getPackedValue())) {
            this.mainBuffer.m7655c();
        } else {
            this.mainBuffer.m7670r(TextRange.m22393l(newComposition.getPackedValue()), TextRange.m22392k(newComposition.getPackedValue()));
        }
        if (textChanged || (!selectionChanged && !zM151739e)) {
            this.mainBuffer.m7655c();
        }
        if (textChanged) {
            string = textFieldBuffer.toString();
        }
        m7491q(textFieldCharSequence, new TextFieldCharSequence(string, this.mainBuffer.m7665m(), this.mainBuffer.m7659g(), null, 8, null), true);
    }

    public String toString() {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            return "TextFieldState(selection=" + ((Object) TextRange.m22398q(m7495g())) + ", text=\"" + ((Object) m7496h()) + "\")";
        } finally {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
        }
    }
}
