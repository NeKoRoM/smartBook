package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\r¨\u0006\u000f"}, m150671d2 = {"V", "Landroidx/collection/LongObjectMap;", "a", "()Landroidx/collection/LongObjectMap;", "", "key1", "value1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLjava/lang/Object;)Landroidx/collection/LongObjectMap;", "Landroidx/collection/MutableLongObjectMap;", "c", "()Landroidx/collection/MutableLongObjectMap;", "", "Landroidx/collection/MutableLongObjectMap;", "EmptyLongObjectMap", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LongObjectMapKt {

    /* JADX INFO: renamed from: a */
    private static final MutableLongObjectMap f4006a = new MutableLongObjectMap(0);

    /* JADX INFO: renamed from: a */
    public static final LongObjectMap m2319a() {
        MutableLongObjectMap mutableLongObjectMap = f4006a;
        Intrinsics.m151742h(mutableLongObjectMap, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>");
        return mutableLongObjectMap;
    }

    /* JADX INFO: renamed from: b */
    public static final LongObjectMap m2320b(long j3, Object obj) {
        MutableLongObjectMap mutableLongObjectMap = new MutableLongObjectMap(0, 1, null);
        mutableLongObjectMap.m2444s(j3, obj);
        return mutableLongObjectMap;
    }

    /* JADX INFO: renamed from: c */
    public static final MutableLongObjectMap m2321c() {
        return new MutableLongObjectMap(0, 1, null);
    }
}
