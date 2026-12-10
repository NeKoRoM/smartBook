package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"V", "Landroidx/collection/IntObjectMap;", "a", "()Landroidx/collection/IntObjectMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/collection/MutableIntObjectMap;", "c", "()Landroidx/collection/MutableIntObjectMap;", "", "key1", "value1", "key2", "value2", "key3", "value3", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/MutableIntObjectMap;", "", "Landroidx/collection/MutableIntObjectMap;", "EmptyIntObjectMap", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class IntObjectMapKt {

    /* JADX INFO: renamed from: a */
    private static final MutableIntObjectMap f3971a = new MutableIntObjectMap(0);

    /* JADX INFO: renamed from: a */
    public static final IntObjectMap m2284a() {
        MutableIntObjectMap mutableIntObjectMap = f3971a;
        Intrinsics.m151742h(mutableIntObjectMap, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
        return mutableIntObjectMap;
    }

    /* JADX INFO: renamed from: b */
    public static final IntObjectMap m2285b() {
        MutableIntObjectMap mutableIntObjectMap = f3971a;
        Intrinsics.m151742h(mutableIntObjectMap, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        return mutableIntObjectMap;
    }

    /* JADX INFO: renamed from: c */
    public static final MutableIntObjectMap m2286c() {
        return new MutableIntObjectMap(0, 1, null);
    }

    /* JADX INFO: renamed from: d */
    public static final MutableIntObjectMap m2287d(int i3, Object obj, int i4, Object obj2, int i5, Object obj3) {
        MutableIntObjectMap mutableIntObjectMap = new MutableIntObjectMap(0, 1, null);
        mutableIntObjectMap.m2401t(i3, obj);
        mutableIntObjectMap.m2401t(i4, obj2);
        mutableIntObjectMap.m2401t(i5, obj3);
        return mutableIntObjectMap;
    }
}
