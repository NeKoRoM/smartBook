package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionGroup;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/runtime/SlotTableGroup;", "Landroidx/compose/runtime/tooling/CompositionGroup;", "", "Landroidx/compose/runtime/SlotTable;", C13832nb.f102275Q, "", "group", "version", "<init>", "(Landroidx/compose/runtime/SlotTable;II)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "", "iterator", "()Ljava/util/Iterator;", "Landroidx/compose/runtime/SlotTable;", "getTable", "()Landroidx/compose/runtime/SlotTable;", "c", "I", "getGroup", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, MobileAdsBridge.versionMethodName, "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class SlotTableGroup implements CompositionGroup, Iterable<CompositionGroup>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SlotTable table;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int group;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int version;

    public SlotTableGroup(SlotTable slotTable, int i3, int i4) {
        this.table = slotTable;
        this.group = i3;
        this.version = i4;
    }

    /* JADX INFO: renamed from: b */
    private final void m15607b() {
        if (this.table.getVersion() != this.version) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<CompositionGroup> iterator() {
        m15607b();
        GroupSourceInformation groupSourceInformationM15588E = this.table.m15588E(this.group);
        if (groupSourceInformationM15588E != null) {
            SlotTable slotTable = this.table;
            int i3 = this.group;
            return new SourceInformationGroupIterator(slotTable, i3, groupSourceInformationM15588E, new AnchoredGroupPath(i3));
        }
        SlotTable slotTable2 = this.table;
        int i4 = this.group;
        return new GroupIterator(slotTable2, i4 + 1, i4 + SlotTableKt.m15616I(slotTable2.getGroups(), this.group));
    }
}
