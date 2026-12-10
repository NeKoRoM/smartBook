package androidx.compose.foundation.text;

import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001#B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, m150671d2 = {"Landroidx/compose/foundation/text/UndoManager;", "", "", "maxStoredCharacters", "<init>", "(I)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Landroidx/compose/ui/text/input/TextFieldValue;", "value", "", "now", "e", "(Landroidx/compose/ui/text/input/TextFieldValue;J)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "g", "()Landroidx/compose/ui/text/input/TextFieldValue;", "c", "I", "getMaxStoredCharacters", "()I", "Landroidx/compose/foundation/text/UndoManager$Entry;", "Landroidx/compose/foundation/text/UndoManager$Entry;", "undoStack", "redoStack", "storedCharacters", "Ljava/lang/Long;", "lastSnapshot", "", "f", "Z", "forceNextSnapshot", "Entry", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class UndoManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int maxStoredCharacters;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Entry undoStack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Entry redoStack;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int storedCharacters;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Long lastSnapshot;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean forceNextSnapshot;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/foundation/text/UndoManager$Entry;", "", "next", "Landroidx/compose/ui/text/input/TextFieldValue;", "value", "<init>", "(Landroidx/compose/foundation/text/UndoManager$Entry;Landroidx/compose/ui/text/input/TextFieldValue;)V", "a", "Landroidx/compose/foundation/text/UndoManager$Entry;", "()Landroidx/compose/foundation/text/UndoManager$Entry;", "c", "(Landroidx/compose/foundation/text/UndoManager$Entry;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/input/TextFieldValue;", "()Landroidx/compose/ui/text/input/TextFieldValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Entry {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Entry next;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private TextFieldValue value;

        public Entry(Entry entry, TextFieldValue textFieldValue) {
            this.next = entry;
            this.value = textFieldValue;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Entry getNext() {
            return this.next;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextFieldValue getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: c */
        public final void m7402c(Entry entry) {
            this.next = entry;
        }

        /* JADX INFO: renamed from: d */
        public final void m7403d(TextFieldValue textFieldValue) {
            this.value = textFieldValue;
        }
    }

    public UndoManager(int i3) {
        this.maxStoredCharacters = i3;
    }

    public /* synthetic */ UndoManager(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? DefaultOggSeeker.MATCH_BYTE_RANGE : i3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX INFO: renamed from: d */
    private final void m7393d() {
        Entry next;
        Entry next2 = this.undoStack;
        if ((next2 != null ? next2.getNext() : null) == null) {
            return;
        }
        while (true) {
            if (next2 == null) {
                next = null;
            } else {
                Entry next3 = next2.getNext();
                if (next3 != null) {
                    next = next3.getNext();
                } else {
                    next = null;
                }
            }
            if (next == null) {
                break;
            } else {
                next2 = next2.getNext();
            }
        }
        if (next2 == null) {
            return;
        }
        next2.m7402c(null);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m7394f(UndoManager undoManager, TextFieldValue textFieldValue, long j3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j3 = UndoManager_jvmKt.m7405a();
        }
        undoManager.m7398e(textFieldValue, j3);
    }

    /* JADX INFO: renamed from: a */
    public final void m7395a() {
        this.forceNextSnapshot = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m7396b(TextFieldValue value) {
        TextFieldValue value2;
        this.forceNextSnapshot = false;
        Entry entry = this.undoStack;
        if (Intrinsics.m151739e(value, entry != null ? entry.getValue() : null)) {
            return;
        }
        String strM23114i = value.m23114i();
        Entry entry2 = this.undoStack;
        if (Intrinsics.m151739e(strM23114i, (entry2 == null || (value2 = entry2.getValue()) == null) ? null : value2.m23114i())) {
            Entry entry3 = this.undoStack;
            if (entry3 == null) {
                return;
            }
            entry3.m7403d(value);
            return;
        }
        this.undoStack = new Entry(this.undoStack, value);
        this.redoStack = null;
        int length = this.storedCharacters + value.m23114i().length();
        this.storedCharacters = length;
        if (length > this.maxStoredCharacters) {
            m7393d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final TextFieldValue m7397c() {
        Entry entry = this.redoStack;
        if (entry == null) {
            return null;
        }
        this.redoStack = entry.getNext();
        this.undoStack = new Entry(this.undoStack, entry.getValue());
        this.storedCharacters += entry.getValue().m23114i().length();
        return entry.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m7398e(TextFieldValue value, long now) {
        if (!this.forceNextSnapshot) {
            Long l2 = this.lastSnapshot;
            if (now <= (l2 != null ? l2.longValue() : 0L) + ((long) UndoManagerKt.m7404a())) {
                return;
            }
        }
        this.lastSnapshot = Long.valueOf(now);
        m7396b(value);
    }

    /* JADX INFO: renamed from: g */
    public final TextFieldValue m7399g() {
        Entry next;
        Entry entry = this.undoStack;
        if (entry == null || (next = entry.getNext()) == null) {
            return null;
        }
        this.undoStack = next;
        this.storedCharacters -= entry.getValue().m23114i().length();
        this.redoStack = new Entry(this.redoStack, entry.getValue());
        return next.getValue();
    }
}
