package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u001a\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00028\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b%\u0010\u001cJ'\u0010&\u001a\u00020\n2\u0016\u0010\b\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b&\u0010\tJ!\u0010'\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b'\u0010\u001cJ\u0019\u0010(\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u001fJ!\u0010+\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010\u001cJ'\u0010+\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010,\u001a\u00028\u00012\u0006\u0010-\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b2\u0010\u0012J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u00100R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u001e\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010?R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010A¨\u0006B"}, m150671d2 = {"Landroidx/collection/SimpleArrayMap;", "K", "V", "", "", "capacity", "<init>", "(I)V", "map", "(Landroidx/collection/SimpleArrayMap;)V", "", "clear", "()V", "minimumCapacity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C14170v8.h.f104159W, "", "containsKey", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)I", "value", "a", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "defaultValue", "getOrDefault", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "index", "g", "(I)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "j", "(ILjava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "put", "h", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "i", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "size", "()I", "other", "equals", "hashCode", "", "toString", "()Ljava/lang/String;", "hash", "c", "(Ljava/lang/Object;I)I", "f", "", "[I", "hashes", "", "[Ljava/lang/Object;", "array", "I", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class SimpleArrayMap<K, V> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] hashes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object[] array;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int size;

    public SimpleArrayMap() {
        this(0, 1, null);
    }

    public SimpleArrayMap(int i3) {
        this.hashes = i3 == 0 ? ContainerHelpersKt.f4211a : new int[i3];
        this.array = i3 == 0 ? ContainerHelpersKt.f4213c : new Object[i3 << 1];
    }

    public /* synthetic */ SimpleArrayMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i3);
    }

    public SimpleArrayMap(SimpleArrayMap simpleArrayMap) {
        this(0, 1, null);
        if (simpleArrayMap != null) {
            m2630h(simpleArrayMap);
        }
    }

    /* JADX INFO: renamed from: c */
    private final int m2624c(Object key, int hash) {
        int i3 = this.size;
        if (i3 == 0) {
            return -1;
        }
        int iM2659a = ContainerHelpersKt.m2659a(this.hashes, i3, hash);
        if (iM2659a < 0 || Intrinsics.m151739e(key, this.array[iM2659a << 1])) {
            return iM2659a;
        }
        int i4 = iM2659a + 1;
        while (i4 < i3 && this.hashes[i4] == hash) {
            if (Intrinsics.m151739e(key, this.array[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iM2659a - 1; i5 >= 0 && this.hashes[i5] == hash; i5--) {
            if (Intrinsics.m151739e(key, this.array[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: f */
    private final int m2625f() {
        int i3 = this.size;
        if (i3 == 0) {
            return -1;
        }
        int iM2659a = ContainerHelpersKt.m2659a(this.hashes, i3, 0);
        if (iM2659a < 0 || this.array[iM2659a << 1] == null) {
            return iM2659a;
        }
        int i4 = iM2659a + 1;
        while (i4 < i3 && this.hashes[i4] == 0) {
            if (this.array[i4 << 1] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iM2659a - 1; i5 >= 0 && this.hashes[i5] == 0; i5--) {
            if (this.array[i5 << 1] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m2626a(Object value) {
        int i3 = this.size * 2;
        Object[] objArr = this.array;
        if (value == null) {
            for (int i4 = 1; i4 < i3; i4 += 2) {
                if (objArr[i4] == null) {
                    return i4 >> 1;
                }
            }
            return -1;
        }
        for (int i5 = 1; i5 < i3; i5 += 2) {
            if (Intrinsics.m151739e(value, objArr[i5])) {
                return i5 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public void m2627b(int minimumCapacity) {
        int i3 = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < minimumCapacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, minimumCapacity);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, minimumCapacity * 2);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
        }
        if (this.size != i3) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = ContainerHelpersKt.f4211a;
            this.array = ContainerHelpersKt.f4213c;
            this.size = 0;
        }
        if (this.size > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object key) {
        return m2628d(key) >= 0;
    }

    public boolean containsValue(Object value) {
        return m2626a(value) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public int m2628d(Object key) {
        return key == null ? m2625f() : m2624c(key, key.hashCode());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        try {
            if (other instanceof SimpleArrayMap) {
                if (getSize() != ((SimpleArrayMap) other).getSize()) {
                    return false;
                }
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) other;
                int i3 = this.size;
                for (int i4 = 0; i4 < i3; i4++) {
                    Object objM2629g = m2629g(i4);
                    Object objM2633k = m2633k(i4);
                    Object obj = simpleArrayMap.get(objM2629g);
                    if (objM2633k == null) {
                        if (obj != null || !simpleArrayMap.containsKey(objM2629g)) {
                            return false;
                        }
                    } else if (!Intrinsics.m151739e(objM2633k, obj)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(other instanceof Map) || getSize() != ((Map) other).size()) {
                return false;
            }
            int i5 = this.size;
            for (int i6 = 0; i6 < i5; i6++) {
                Object objM2629g2 = m2629g(i6);
                Object objM2633k2 = m2633k(i6);
                Object obj2 = ((Map) other).get(objM2629g2);
                if (objM2633k2 == null) {
                    if (obj2 != null || !((Map) other).containsKey(objM2629g2)) {
                        return false;
                    }
                } else if (!Intrinsics.m151739e(objM2633k2, obj2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public Object m2629g(int index) {
        boolean z2 = false;
        if (index >= 0 && index < this.size) {
            z2 = true;
        }
        if (!z2) {
            RuntimeHelpersKt.m2670a("Expected index to be within 0..size()-1, but was " + index);
        }
        return this.array[index << 1];
    }

    public Object get(Object key) {
        int iM2628d = m2628d(key);
        if (iM2628d >= 0) {
            return this.array[(iM2628d << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object key, Object defaultValue) {
        int iM2628d = m2628d(key);
        return iM2628d >= 0 ? this.array[(iM2628d << 1) + 1] : defaultValue;
    }

    /* JADX INFO: renamed from: h */
    public void m2630h(SimpleArrayMap map) {
        Intrinsics.m151744j(map, "map");
        int i3 = map.size;
        m2627b(this.size + i3);
        if (this.size != 0) {
            for (int i4 = 0; i4 < i3; i4++) {
                put(map.m2629g(i4), map.m2633k(i4));
            }
        } else if (i3 > 0) {
            ArraysKt.m150876m(map.hashes, this.hashes, 0, 0, i3);
            ArraysKt.m150878o(map.array, this.array, 0, 0, i3 << 1);
            this.size = i3;
        }
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i3 = this.size;
        int i4 = 1;
        int i5 = 0;
        int iHashCode = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i5];
            i5++;
            i4 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public Object m2631i(int index) {
        if (!(index >= 0 && index < this.size)) {
            RuntimeHelpersKt.m2670a("Expected index to be within 0..size()-1, but was " + index);
        }
        Object[] objArr = this.array;
        int i3 = index << 1;
        Object obj = objArr[i3 + 1];
        int i4 = this.size;
        if (i4 <= 1) {
            clear();
        } else {
            int i5 = i4 - 1;
            int[] iArr = this.hashes;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (index < i5) {
                    int i6 = index + 1;
                    ArraysKt.m150876m(iArr, iArr, index, i6, i4);
                    Object[] objArr2 = this.array;
                    ArraysKt.m150878o(objArr2, objArr2, i3, i6 << 1, i4 << 1);
                }
                Object[] objArr3 = this.array;
                int i7 = i5 << 1;
                objArr3[i7] = null;
                objArr3[i7 + 1] = null;
            } else {
                int i8 = i4 > 8 ? i4 + (i4 >> 1) : 8;
                int[] iArrCopyOf = Arrays.copyOf(iArr, i8);
                Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
                this.hashes = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.array, i8 << 1);
                Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
                this.array = objArrCopyOf;
                if (i4 != this.size) {
                    throw new ConcurrentModificationException();
                }
                if (index > 0) {
                    ArraysKt.m150876m(iArr, this.hashes, 0, 0, index);
                    ArraysKt.m150878o(objArr, this.array, 0, 0, i3);
                }
                if (index < i5) {
                    int i9 = index + 1;
                    ArraysKt.m150876m(iArr, this.hashes, index, i9, i4);
                    ArraysKt.m150878o(objArr, this.array, i3, i9 << 1, i4 << 1);
                }
            }
            if (i4 != this.size) {
                throw new ConcurrentModificationException();
            }
            this.size = i5;
        }
        return obj;
    }

    public boolean isEmpty() {
        return this.size <= 0;
    }

    /* JADX INFO: renamed from: j */
    public Object m2632j(int index, Object value) {
        boolean z2 = false;
        if (index >= 0 && index < this.size) {
            z2 = true;
        }
        if (!z2) {
            RuntimeHelpersKt.m2670a("Expected index to be within 0..size()-1, but was " + index);
        }
        int i3 = (index << 1) + 1;
        Object[] objArr = this.array;
        Object obj = objArr[i3];
        objArr[i3] = value;
        return obj;
    }

    /* JADX INFO: renamed from: k */
    public Object m2633k(int index) {
        boolean z2 = false;
        if (index >= 0 && index < this.size) {
            z2 = true;
        }
        if (!z2) {
            RuntimeHelpersKt.m2670a("Expected index to be within 0..size()-1, but was " + index);
        }
        return this.array[(index << 1) + 1];
    }

    public Object put(Object key, Object value) {
        int i3 = this.size;
        int iHashCode = key != null ? key.hashCode() : 0;
        int iM2624c = key != null ? m2624c(key, iHashCode) : m2625f();
        if (iM2624c >= 0) {
            int i4 = (iM2624c << 1) + 1;
            Object[] objArr = this.array;
            Object obj = objArr[i4];
            objArr[i4] = value;
            return obj;
        }
        int i5 = ~iM2624c;
        int[] iArr = this.hashes;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i6);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i6 << 1);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i3 != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr2 = this.hashes;
            int i7 = i5 + 1;
            ArraysKt.m150876m(iArr2, iArr2, i7, i5, i3);
            Object[] objArr2 = this.array;
            ArraysKt.m150878o(objArr2, objArr2, i7 << 1, i5 << 1, this.size << 1);
        }
        int i8 = this.size;
        if (i3 == i8) {
            int[] iArr3 = this.hashes;
            if (i5 < iArr3.length) {
                iArr3[i5] = iHashCode;
                Object[] objArr3 = this.array;
                int i9 = i5 << 1;
                objArr3[i9] = key;
                objArr3[i9 + 1] = value;
                this.size = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object key, Object value) {
        Object obj = get(key);
        return obj == null ? put(key, value) : obj;
    }

    public Object remove(Object key) {
        int iM2628d = m2628d(key);
        if (iM2628d >= 0) {
            return m2631i(iM2628d);
        }
        return null;
    }

    public boolean remove(Object key, Object value) {
        int iM2628d = m2628d(key);
        if (iM2628d < 0 || !Intrinsics.m151739e(value, m2633k(iM2628d))) {
            return false;
        }
        m2631i(iM2628d);
        return true;
    }

    public Object replace(Object key, Object value) {
        int iM2628d = m2628d(key);
        if (iM2628d >= 0) {
            return m2632j(iM2628d, value);
        }
        return null;
    }

    public boolean replace(Object key, Object oldValue, Object newValue) {
        int iM2628d = m2628d(key);
        if (iM2628d < 0 || !Intrinsics.m151739e(oldValue, m2633k(iM2628d))) {
            return false;
        }
        m2632j(iM2628d, newValue);
        return true;
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public int getSize() {
        return this.size;
    }

    public String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i3 = this.size;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object objM2629g = m2629g(i4);
            if (objM2629g != sb) {
                sb.append(objM2629g);
            } else {
                sb.append("(this Map)");
            }
            sb.append(C13832nb.f102278T);
            Object objM2633k = m2633k(i4);
            if (objM2633k != sb) {
                sb.append(objM2633k);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
