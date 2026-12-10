package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"E", "Landroidx/collection/SparseArrayCompat;", "", C14170v8.h.f104159W, "c", "(Landroidx/collection/SparseArrayCompat;I)Ljava/lang/Object;", "defaultValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)Ljava/lang/Object;", "", "e", "(Landroidx/collection/SparseArrayCompat;)V", "", "a", "Ljava/lang/Object;", "DELETED", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SparseArrayCompatKt {

    /* JADX INFO: renamed from: a */
    private static final Object f4206a = new Object();

    /* JADX INFO: renamed from: c */
    public static final Object m2652c(SparseArrayCompat sparseArrayCompat, int i3) {
        Object obj;
        Intrinsics.m151744j(sparseArrayCompat, "<this>");
        int iM2659a = ContainerHelpersKt.m2659a(sparseArrayCompat.keys, sparseArrayCompat.size, i3);
        if (iM2659a < 0 || (obj = sparseArrayCompat.values[iM2659a]) == f4206a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m2653d(SparseArrayCompat sparseArrayCompat, int i3, Object obj) {
        Object obj2;
        Intrinsics.m151744j(sparseArrayCompat, "<this>");
        int iM2659a = ContainerHelpersKt.m2659a(sparseArrayCompat.keys, sparseArrayCompat.size, i3);
        return (iM2659a < 0 || (obj2 = sparseArrayCompat.values[iM2659a]) == f4206a) ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m2654e(SparseArrayCompat sparseArrayCompat) {
        int i3 = sparseArrayCompat.size;
        int[] iArr = sparseArrayCompat.keys;
        Object[] objArr = sparseArrayCompat.values;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = objArr[i5];
            if (obj != f4206a) {
                if (i5 != i4) {
                    iArr[i4] = iArr[i5];
                    objArr[i4] = obj;
                    objArr[i5] = null;
                }
                i4++;
            }
        }
        sparseArrayCompat.garbage = false;
        sparseArrayCompat.size = i4;
    }
}
