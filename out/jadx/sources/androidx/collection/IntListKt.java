package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u00032\n\u0010\u0007\u001a\u00020\u0006\"\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r¨\u0006\u000f"}, m150671d2 = {"", "element1", "element2", "Landroidx/collection/IntList;", "a", "(II)Landroidx/collection/IntList;", "", "elements", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I)Landroidx/collection/IntList;", "Landroidx/collection/MutableIntList;", "c", "(II)Landroidx/collection/MutableIntList;", "Landroidx/collection/IntList;", "EmptyIntList", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntListKt {

    /* JADX INFO: renamed from: a */
    private static final IntList f3959a = new MutableIntList(0);

    /* JADX INFO: renamed from: a */
    public static final IntList m2269a(int i3, int i4) {
        return m2271c(i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static final IntList m2270b(int... elements) {
        Intrinsics.m151744j(elements, "elements");
        MutableIntList mutableIntList = new MutableIntList(elements.length);
        mutableIntList.m2381l(elements);
        return mutableIntList;
    }

    /* JADX INFO: renamed from: c */
    public static final MutableIntList m2271c(int i3, int i4) {
        MutableIntList mutableIntList = new MutableIntList(2);
        mutableIntList.m2378i(i3);
        mutableIntList.m2378i(i4);
        return mutableIntList;
    }
}
