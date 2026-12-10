package androidx.collection.internal;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\fR0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a0\u00198F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Landroidx/collection/internal/LruHashMap;", "", "K", "V", "", "initialCapacity", "", "loadFactor", "<init>", "(IF)V", C14170v8.h.f104159W, "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "e", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "map", "", "c", "()Z", "isEmpty", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Set;", "entries", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LruHashMap<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LinkedHashMap map;

    public LruHashMap(int i3, float f3) {
        this.map = new LinkedHashMap(i3, f3, true);
    }

    /* JADX INFO: renamed from: a */
    public final Object m2665a(Object key) {
        Intrinsics.m151744j(key, "key");
        return this.map.get(key);
    }

    /* JADX INFO: renamed from: b */
    public final Set m2666b() {
        Set<Map.Entry<K, V>> setEntrySet = this.map.entrySet();
        Intrinsics.m151743i(setEntrySet, "map.entries");
        return setEntrySet;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2667c() {
        return this.map.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final Object m2668d(Object key, Object value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        return this.map.put(key, value);
    }

    /* JADX INFO: renamed from: e */
    public final Object m2669e(Object key) {
        Intrinsics.m151744j(key, "key");
        return this.map.remove(key);
    }
}
