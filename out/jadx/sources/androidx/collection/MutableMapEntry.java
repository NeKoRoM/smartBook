package androidx.collection;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B/\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00028\u00008VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00028\u00018VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u001a¨\u0006!"}, m150671d2 = {"Landroidx/collection/MutableMapEntry;", "K", "V", "", "", "", "keys", "values", "", "index", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;I)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/Object;", "getKeys", "()[Ljava/lang/Object;", "c", "getValues", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getIndex", "()I", "getKey", "()Ljava/lang/Object;", "getKey$annotations", "()V", C14170v8.h.f104159W, "getValue", "getValue$annotations", "value", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class MutableMapEntry<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object[] keys;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object[] values;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int index;

    public MutableMapEntry(Object[] keys, Object[] values, int i3) {
        Intrinsics.m151744j(keys, "keys");
        Intrinsics.m151744j(values, "values");
        this.keys = keys;
        this.values = values;
        this.index = i3;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.keys[this.index];
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.values[this.index];
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object newValue) {
        Object[] objArr = this.values;
        int i3 = this.index;
        Object obj = objArr[i3];
        objArr[i3] = newValue;
        return obj;
    }
}
