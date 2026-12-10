package androidx.compose.animation.core;

import androidx.collection.IntList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a/\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/collection/IntList;", "", "element", "fromIndex", "toIndex", "a", "(Landroidx/collection/IntList;III)I", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntListExtensionKt {
    /* JADX INFO: renamed from: a */
    public static final int m3401a(IntList intList, int i3, int i4, int i5) {
        if (!(i4 <= i5)) {
            PreconditionsKt.m3443a("fromIndex(" + i4 + ") > toIndex(" + i5 + ')');
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException("Index out of range: " + i4);
        }
        if (i5 > intList.get_size()) {
            throw new IndexOutOfBoundsException("Index out of range: " + i5);
        }
        int i6 = i5 - 1;
        while (i4 <= i6) {
            int i7 = (i4 + i6) >>> 1;
            int iM2263a = intList.m2263a(i7);
            if (iM2263a < i3) {
                i4 = i7 + 1;
            } else {
                if (iM2263a <= i3) {
                    return i7;
                }
                i6 = i7 - 1;
            }
        }
        return -(i4 + 1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m3402b(IntList intList, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 4) != 0) {
            i5 = intList.get_size();
        }
        return m3401a(intList, i3, i4, i5);
    }
}
