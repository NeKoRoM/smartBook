package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/runtime/PrioritySet;", "", "", "", "list", "<init>", "(Ljava/util/List;)V", "value", "", "a", "(I)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "c", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PrioritySet {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List list;

    public PrioritySet(List list) {
        this.list = list;
    }

    public /* synthetic */ PrioritySet(List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX INFO: renamed from: a */
    public final void m15372a(int value) {
        if (!this.list.isEmpty()) {
            if (((Number) this.list.get(0)).intValue() == value) {
                return;
            }
            List list = this.list;
            if (((Number) list.get(list.size() - 1)).intValue() == value) {
                return;
            }
        }
        int size = this.list.size();
        this.list.add(Integer.valueOf(value));
        while (size > 0) {
            int i3 = ((size + 1) >>> 1) - 1;
            int iIntValue = ((Number) this.list.get(i3)).intValue();
            if (value <= iIntValue) {
                break;
            }
            this.list.set(size, Integer.valueOf(iIntValue));
            size = i3;
        }
        this.list.set(size, Integer.valueOf(value));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15373b() {
        return !this.list.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final int m15374c() {
        return ((Number) CollectionsKt.m151148u0(this.list)).intValue();
    }

    /* JADX INFO: renamed from: d */
    public final int m15375d() {
        int iIntValue;
        if (!(this.list.size() > 0)) {
            ComposerKt.m15097s("Set is empty");
        }
        int iIntValue2 = ((Number) this.list.get(0)).intValue();
        while (!this.list.isEmpty() && ((Number) this.list.get(0)).intValue() == iIntValue2) {
            List list = this.list;
            list.set(0, CollectionsKt.m151093G0(list));
            List list2 = this.list;
            list2.remove(list2.size() - 1);
            int size = this.list.size();
            int size2 = this.list.size() >>> 1;
            int i3 = 0;
            while (i3 < size2) {
                int iIntValue3 = ((Number) this.list.get(i3)).intValue();
                int i4 = (i3 + 1) * 2;
                int i5 = i4 - 1;
                int iIntValue4 = ((Number) this.list.get(i5)).intValue();
                if (i4 < size && (iIntValue = ((Number) this.list.get(i4)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    this.list.set(i3, Integer.valueOf(iIntValue));
                    this.list.set(i4, Integer.valueOf(iIntValue3));
                    i3 = i4;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    this.list.set(i3, Integer.valueOf(iIntValue4));
                    this.list.set(i5, Integer.valueOf(iIntValue3));
                    i3 = i5;
                }
            }
        }
        return iIntValue2;
    }
}
