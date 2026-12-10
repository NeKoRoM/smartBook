package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"E", "Landroidx/collection/ArraySet;", "", "hash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/collection/ArraySet;I)I", "", C14170v8.h.f104159W, "c", "(Landroidx/collection/ArraySet;Ljava/lang/Object;I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/collection/ArraySet;)I", "size", "", "a", "(Landroidx/collection/ArraySet;I)V", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ArraySetKt {
    /* JADX INFO: renamed from: a */
    public static final void m2197a(ArraySet arraySet, int i3) {
        Intrinsics.m151744j(arraySet, "<this>");
        arraySet.m2193k(new int[i3]);
        arraySet.m2192j(new Object[i3]);
    }

    /* JADX INFO: renamed from: b */
    public static final int m2198b(ArraySet arraySet, int i3) {
        Intrinsics.m151744j(arraySet, "<this>");
        try {
            return ContainerHelpersKt.m2659a(arraySet.getHashes(), arraySet.m2190g(), i3);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m2199c(ArraySet arraySet, Object obj, int i3) {
        Intrinsics.m151744j(arraySet, "<this>");
        int iM2190g = arraySet.m2190g();
        if (iM2190g == 0) {
            return -1;
        }
        int iM2198b = m2198b(arraySet, i3);
        if (iM2198b < 0 || Intrinsics.m151739e(obj, arraySet.getArray()[iM2198b])) {
            return iM2198b;
        }
        int i4 = iM2198b + 1;
        while (i4 < iM2190g && arraySet.getHashes()[i4] == i3) {
            if (Intrinsics.m151739e(obj, arraySet.getArray()[i4])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iM2198b - 1; i5 >= 0 && arraySet.getHashes()[i5] == i3; i5--) {
            if (Intrinsics.m151739e(obj, arraySet.getArray()[i5])) {
                return i5;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: d */
    public static final int m2200d(ArraySet arraySet) {
        Intrinsics.m151744j(arraySet, "<this>");
        return m2199c(arraySet, null, 0);
    }
}
