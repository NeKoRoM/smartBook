package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fR\u0017\u0010\u001d\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR6\u0010%\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001ej\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {"Landroidx/compose/runtime/GroupSourceInformation;", "", "f", "()Landroidx/compose/runtime/GroupSourceInformation;", "group", "", "a", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/Anchor;", "anchor", "", "e", "(Landroidx/compose/runtime/Anchor;)Z", "Landroidx/compose/runtime/SlotWriter;", "writer", "", "i", "(Landroidx/compose/runtime/SlotWriter;I)V", "Landroidx/compose/runtime/SlotTable;", C13832nb.f102275Q, "h", "(Landroidx/compose/runtime/SlotTable;I)V", "predecessor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/SlotWriter;II)V", "g", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", C14170v8.h.f104159W, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "setGroups", "(Ljava/util/ArrayList;)V", "groups", "Z", "getClosed", "()Z", "setClosed", "(Z)V", "closed", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GroupSourceInformation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ArrayList groups;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: a */
    private final void m15247a(Object group) {
        ArrayList arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        this.groups = arrayList;
        arrayList.add(group);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m15248e(Anchor anchor) {
        ArrayList arrayList = this.groups;
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            if (Intrinsics.m151739e(obj, anchor) || ((obj instanceof GroupSourceInformation) && ((GroupSourceInformation) obj).m15248e(anchor))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private final GroupSourceInformation m15249f() {
        Object obj;
        GroupSourceInformation groupSourceInformationM15249f;
        ArrayList arrayList = this.groups;
        if (arrayList == null) {
            obj = null;
            break;
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                obj = null;
                break;
            }
            obj = arrayList.get(size);
            if ((obj instanceof GroupSourceInformation) && !((GroupSourceInformation) obj).closed) {
                break;
            }
            size--;
        }
        GroupSourceInformation groupSourceInformation = obj instanceof GroupSourceInformation ? (GroupSourceInformation) obj : null;
        return (groupSourceInformation == null || (groupSourceInformationM15249f = groupSourceInformation.m15249f()) == null) ? this : groupSourceInformationM15249f;
    }

    /* JADX INFO: renamed from: b */
    public final void m15250b(SlotWriter writer, int predecessor, int group) {
        Anchor anchorM15779o1;
        ArrayList arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.groups = arrayList;
        }
        int i3 = 0;
        if (predecessor >= 0 && (anchorM15779o1 = writer.m15779o1(predecessor)) != null) {
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                if (!Intrinsics.m151739e(obj, anchorM15779o1) && (!(obj instanceof GroupSourceInformation) || !((GroupSourceInformation) obj).m15248e(anchorM15779o1))) {
                    i3++;
                }
            }
            i3 = -1;
        }
        arrayList.add(i3, writer.m15733E(group));
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ArrayList getGroups() {
        return this.groups;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15253g(Anchor anchor) {
        ArrayList arrayList = this.groups;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof Anchor) {
                    if (Intrinsics.m151739e(obj, anchor)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof GroupSourceInformation) && !((GroupSourceInformation) obj).m15253g(anchor)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.groups = null;
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m15254h(SlotTable table, int group) {
        m15249f().m15247a(table.m15589a(group));
    }

    /* JADX INFO: renamed from: i */
    public final void m15255i(SlotWriter writer, int group) {
        m15249f().m15247a(writer.m15733E(group));
    }
}
