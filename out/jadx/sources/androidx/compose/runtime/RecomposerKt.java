package androidx.compose.runtime;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\u001aA\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\t\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0011"}, m150671d2 = {"K", "V", "", "", C14170v8.h.f104159W, "value", "", "c", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "", "a", "Ljava/lang/Object;", "ProduceAnotherFrame", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "FramePending", "runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RecomposerKt {

    /* JADX INFO: renamed from: a */
    private static final Object f24998a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Object f24999b = new Object();

    /* JADX INFO: renamed from: c */
    public static final boolean m15525c(Map map, Object obj, Object obj2) {
        Object arrayList = map.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(obj, arrayList);
        }
        return ((List) arrayList).add(obj2);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m15526d(Map map, Object obj) {
        List list = (List) map.get(obj);
        if (list == null) {
            return null;
        }
        Object objN = CollectionsKt.m151069N(list);
        if (!list.isEmpty()) {
            return objN;
        }
        map.remove(obj);
        return objN;
    }
}
