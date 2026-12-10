package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001$B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0014\u0010#\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "initialChanges", "<init>", "(Landroidx/compose/foundation/text/input/internal/ChangeTracker;)V", "Landroidx/compose/foundation/text/input/internal/ChangeTracker$Change;", "mergedOverlappingChange", "", "preMin", "preMax", "postDelta", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/text/input/internal/ChangeTracker$Change;III)V", "preStart", "preEnd", "postLength", "f", "(III)V", "e", "()V", "changeIndex", "Landroidx/compose/ui/text/TextRange;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)J", "a", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "_changes", "_changesTemp", "c", "()I", "changeCount", "Change", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChangeTracker implements TextFieldBuffer.ChangeList {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MutableVector _changes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private MutableVector _changesTemp;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u001a\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/ChangeTracker$Change;", "", "", "preStart", "preEnd", "originalStart", "originalEnd", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "g", "f", "e", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final /* data */ class Change {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private int preStart;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private int preEnd;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private int originalStart;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private int originalEnd;

        public Change(int i3, int i4, int i5, int i6) {
            this.preStart = i3;
            this.preEnd = i4;
            this.originalStart = i5;
            this.originalEnd = i6;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getOriginalEnd() {
            return this.originalEnd;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getOriginalStart() {
            return this.originalStart;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getPreEnd() {
            return this.preEnd;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getPreStart() {
            return this.preStart;
        }

        /* JADX INFO: renamed from: e */
        public final void m7605e(int i3) {
            this.originalEnd = i3;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Change)) {
                return false;
            }
            Change change = (Change) other;
            return this.preStart == change.preStart && this.preEnd == change.preEnd && this.originalStart == change.originalStart && this.originalEnd == change.originalEnd;
        }

        /* JADX INFO: renamed from: f */
        public final void m7606f(int i3) {
            this.originalStart = i3;
        }

        /* JADX INFO: renamed from: g */
        public final void m7607g(int i3) {
            this.preEnd = i3;
        }

        /* JADX INFO: renamed from: h */
        public final void m7608h(int i3) {
            this.preStart = i3;
        }

        public int hashCode() {
            return (((((this.preStart * 31) + this.preEnd) * 31) + this.originalStart) * 31) + this.originalEnd;
        }

        public String toString() {
            return "Change(preStart=" + this.preStart + ", preEnd=" + this.preEnd + ", originalStart=" + this.originalStart + ", originalEnd=" + this.originalEnd + ')';
        }
    }

    public ChangeTracker(ChangeTracker changeTracker) {
        MutableVector mutableVector;
        int size;
        int i3 = 0;
        this._changes = new MutableVector(new Change[16], 0);
        this._changesTemp = new MutableVector(new Change[16], 0);
        if (changeTracker == null || (mutableVector = changeTracker._changes) == null || (size = mutableVector.getSize()) <= 0) {
            return;
        }
        Object[] content = mutableVector.getContent();
        do {
            Change change = (Change) content[i3];
            this._changes.m16059b(new Change(change.getPreStart(), change.getPreEnd(), change.getOriginalStart(), change.getOriginalEnd()));
            i3++;
        } while (i3 < size);
    }

    public /* synthetic */ ChangeTracker(ChangeTracker changeTracker, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : changeTracker);
    }

    /* JADX INFO: renamed from: d */
    private final void m7598d(Change mergedOverlappingChange, int preMin, int preMax, int postDelta) {
        int preEnd;
        if (this._changesTemp.m16073p()) {
            preEnd = 0;
        } else {
            Change change = (Change) this._changesTemp.m16075r();
            preEnd = change.getPreEnd() - change.getOriginalEnd();
        }
        if (mergedOverlappingChange == null) {
            int i3 = preMin - preEnd;
            mergedOverlappingChange = new Change(preMin, preMax + postDelta, i3, (preMax - preMin) + i3);
        } else {
            if (mergedOverlappingChange.getPreStart() > preMin) {
                mergedOverlappingChange.m7608h(preMin);
                mergedOverlappingChange.m7606f(preMin);
            }
            if (preMax > mergedOverlappingChange.getPreEnd()) {
                int preEnd2 = mergedOverlappingChange.getPreEnd() - mergedOverlappingChange.getOriginalEnd();
                mergedOverlappingChange.m7607g(preMax);
                mergedOverlappingChange.m7605e(preMax - preEnd2);
            }
            mergedOverlappingChange.m7607g(mergedOverlappingChange.getPreEnd() + postDelta);
        }
        this._changesTemp.m16059b(mergedOverlappingChange);
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    /* JADX INFO: renamed from: a */
    public long mo7467a(int changeIndex) {
        Change change = (Change) this._changes.getContent()[changeIndex];
        return TextRangeKt.m22402b(change.getOriginalStart(), change.getOriginalEnd());
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    /* JADX INFO: renamed from: b */
    public long mo7468b(int changeIndex) {
        Change change = (Change) this._changes.getContent()[changeIndex];
        return TextRangeKt.m22402b(change.getPreStart(), change.getPreEnd());
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    /* JADX INFO: renamed from: c */
    public int mo7469c() {
        return this._changes.getSize();
    }

    /* JADX INFO: renamed from: e */
    public final void m7599e() {
        this._changes.m16065h();
    }

    /* JADX INFO: renamed from: f */
    public final void m7600f(int preStart, int preEnd, int postLength) {
        int preEnd2;
        if (preStart == preEnd && postLength == 0) {
            return;
        }
        int iMin = Math.min(preStart, preEnd);
        int iMax = Math.max(preStart, preEnd);
        int i3 = postLength - (iMax - iMin);
        Change change = null;
        boolean z2 = false;
        for (int i4 = 0; i4 < this._changes.getSize(); i4++) {
            Change change2 = (Change) this._changes.getContent()[i4];
            int preStart2 = change2.getPreStart();
            if ((iMin > preStart2 || preStart2 > iMax) && (iMin > (preEnd2 = change2.getPreEnd()) || preEnd2 > iMax)) {
                if (change2.getPreStart() > iMax && !z2) {
                    m7598d(change, iMin, iMax, i3);
                    z2 = true;
                }
                if (z2) {
                    change2.m7608h(change2.getPreStart() + i3);
                    change2.m7607g(change2.getPreEnd() + i3);
                }
                this._changesTemp.m16059b(change2);
            } else if (change == null) {
                change = change2;
            } else {
                change.m7607g(change2.getPreEnd());
                change.m7605e(change2.getOriginalEnd());
            }
        }
        if (!z2) {
            m7598d(change, iMin, iMax, i3);
        }
        MutableVector mutableVector = this._changes;
        this._changes = this._changesTemp;
        this._changesTemp = mutableVector;
        mutableVector.m16065h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChangeList(changes=[");
        MutableVector mutableVector = this._changes;
        int size = mutableVector.getSize();
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i3 = 0;
            do {
                Change change = (Change) content[i3];
                sb.append('(' + change.getOriginalStart() + ',' + change.getOriginalEnd() + ")->(" + change.getPreStart() + ',' + change.getPreEnd() + ')');
                if (i3 < mo7469c() - 1) {
                    sb.append(", ");
                }
                i3++;
            } while (i3 < size);
        }
        sb.append("])");
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
