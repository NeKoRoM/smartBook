package androidx.collection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\t¨\u0006\u000b"}, m150671d2 = {"E", "Landroidx/collection/MutableScatterSet;", "a", "()Landroidx/collection/MutableScatterSet;", "element1", "element2", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/MutableScatterSet;", "", "Landroidx/collection/MutableScatterSet;", "EmptyScatterSet", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ScatterSetKt {

    /* JADX INFO: renamed from: a */
    private static final MutableScatterSet f4198a = new MutableScatterSet(0);

    /* JADX INFO: renamed from: a */
    public static final MutableScatterSet m2622a() {
        return new MutableScatterSet(0, 1, null);
    }

    /* JADX INFO: renamed from: b */
    public static final MutableScatterSet m2623b(Object obj, Object obj2) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(2);
        mutableScatterSet.m2545x(obj);
        mutableScatterSet.m2545x(obj2);
        return mutableScatterSet;
    }
}
