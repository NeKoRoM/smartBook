package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\b\u0000\u0010\u0005*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u000b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"", "index", "shift", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(II)I", "E", "", "", "element", "c", "([Ljava/lang/Object;ILjava/lang/Object;)[Ljava/lang/Object;", "cellIndex", "e", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TrieNodeKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Object[] m16394c(Object[] objArr, int i3, Object obj) {
        Object[] objArr2 = new Object[objArr.length + 1];
        ArraysKt.m150882s(objArr, objArr2, 0, 0, i3, 6, null);
        ArraysKt.m150878o(objArr, objArr2, i3 + 1, i3, objArr.length);
        objArr2[i3] = obj;
        return objArr2;
    }

    /* JADX INFO: renamed from: d */
    public static final int m16395d(int i3, int i4) {
        return (i3 >> i4) & 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Object[] m16396e(Object[] objArr, int i3) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ArraysKt.m150882s(objArr, objArr2, 0, 0, i3, 6, null);
        ArraysKt.m150878o(objArr, objArr2, i3, i3 + 1, objArr.length);
        return objArr2;
    }
}
