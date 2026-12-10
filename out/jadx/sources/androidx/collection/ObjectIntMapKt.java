package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\b¨\u0006\n"}, m150671d2 = {"K", "Landroidx/collection/ObjectIntMap;", "a", "()Landroidx/collection/ObjectIntMap;", "Landroidx/collection/MutableObjectIntMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/collection/MutableObjectIntMap;", "", "Landroidx/collection/MutableObjectIntMap;", "EmptyObjectIntMap", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ObjectIntMapKt {

    /* JADX INFO: renamed from: a */
    private static final MutableObjectIntMap f4129a = new MutableObjectIntMap(0);

    /* JADX INFO: renamed from: a */
    public static final ObjectIntMap m2565a() {
        MutableObjectIntMap mutableObjectIntMap = f4129a;
        Intrinsics.m151742h(mutableObjectIntMap, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        return mutableObjectIntMap;
    }

    /* JADX INFO: renamed from: b */
    public static final MutableObjectIntMap m2566b() {
        return new MutableObjectIntMap(0, 1, null);
    }
}
