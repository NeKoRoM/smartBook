package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0083@\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0004¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/runtime/MutableScatterMultiMap;", "K", "", "V", "Landroidx/collection/MutableScatterMap;", "map", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/collection/MutableScatterMap;)Landroidx/collection/MutableScatterMap;", C14170v8.h.f104159W, "value", "", "f", "(Landroidx/collection/MutableScatterMap;Ljava/lang/Object;Ljava/lang/Object;)V", "e", "(Landroidx/collection/MutableScatterMap;Ljava/lang/Object;)Ljava/lang/Object;", "", "g", "(Landroidx/collection/MutableScatterMap;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/collection/MutableScatterMap;)I", "other", "", "c", "(Landroidx/collection/MutableScatterMap;Ljava/lang/Object;)Z", "a", "Landroidx/collection/MutableScatterMap;", "getMap", "()Landroidx/collection/MutableScatterMap;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
final class MutableScatterMultiMap<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableScatterMap map;

    private /* synthetic */ MutableScatterMultiMap(MutableScatterMap mutableScatterMap) {
        this.map = mutableScatterMap;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ MutableScatterMultiMap m15330a(MutableScatterMap mutableScatterMap) {
        return new MutableScatterMultiMap(mutableScatterMap);
    }

    /* JADX INFO: renamed from: b */
    public static MutableScatterMap m15331b(MutableScatterMap mutableScatterMap) {
        return mutableScatterMap;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m15332c(MutableScatterMap mutableScatterMap, Object obj) {
        return (obj instanceof MutableScatterMultiMap) && Intrinsics.m151739e(mutableScatterMap, ((MutableScatterMultiMap) obj).getMap());
    }

    /* JADX INFO: renamed from: d */
    public static int m15333d(MutableScatterMap mutableScatterMap) {
        return mutableScatterMap.hashCode();
    }

    /* JADX INFO: renamed from: e */
    public static final Object m15334e(MutableScatterMap mutableScatterMap, Object obj) {
        Object objM2595d = mutableScatterMap.m2595d(obj);
        if (objM2595d == null) {
            return null;
        }
        if (TypeIntrinsics.m151810n(objM2595d)) {
            List listM151799c = TypeIntrinsics.m151799c(objM2595d);
            Object objRemove = listM151799c.remove(0);
            if (listM151799c.isEmpty()) {
                mutableScatterMap.m2514r(obj);
            }
            objM2595d = objRemove;
        } else {
            mutableScatterMap.m2514r(obj);
        }
        Intrinsics.m151742h(objM2595d, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
        return objM2595d;
    }

    /* JADX INFO: renamed from: f */
    public static final void m15335f(MutableScatterMap mutableScatterMap, Object obj, Object obj2) {
        int iM2512m = mutableScatterMap.m2512m(obj);
        boolean z2 = iM2512m < 0;
        Object obj3 = z2 ? null : mutableScatterMap.values[iM2512m];
        if (obj3 != null) {
            if (TypeIntrinsics.m151810n(obj3)) {
                Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.collections.MutableList<V of androidx.compose.runtime.MutableScatterMultiMap.put_impl$lambda$0>");
                List listM151799c = TypeIntrinsics.m151799c(obj3);
                listM151799c.add(obj2);
                obj2 = listM151799c;
            } else {
                obj2 = CollectionsKt.m151048t(obj3, obj2);
            }
        }
        if (!z2) {
            mutableScatterMap.values[iM2512m] = obj2;
            return;
        }
        int i3 = ~iM2512m;
        mutableScatterMap.keys[i3] = obj;
        mutableScatterMap.values[i3] = obj2;
    }

    /* JADX INFO: renamed from: g */
    public static String m15336g(MutableScatterMap mutableScatterMap) {
        return "MutableScatterMultiMap(map=" + mutableScatterMap + ')';
    }

    public boolean equals(Object obj) {
        return m15332c(this.map, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ MutableScatterMap getMap() {
        return this.map;
    }

    public int hashCode() {
        return m15333d(this.map);
    }

    public String toString() {
        return m15336g(this.map);
    }
}
