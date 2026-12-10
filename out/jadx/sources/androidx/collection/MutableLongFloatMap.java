package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\u000e"}, m150671d2 = {"Landroidx/collection/MutableLongFloatMap;", "Landroidx/collection/LongFloatMap;", "", "initialCapacity", "<init>", "(I)V", "", "h", "capacity", "g", "f", "()V", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableLongFloatMap extends LongFloatMap {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int growthLimit;

    public MutableLongFloatMap(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2419h(ScatterMapKt.m2611g(i3));
    }

    /* JADX INFO: renamed from: f */
    private final void m2417f() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: g */
    private final void m2418g(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = ScatterMapKt.f4180a;
        } else {
            jArr = new long[((capacity + 15) & (-8)) >> 3];
            ArraysKt.m150847B(jArr, -9187201950435737472L, 0, 0, 6, null);
        }
        this.metadata = jArr;
        int i3 = capacity >> 3;
        long j3 = 255 << ((capacity & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j3)) | j3;
        m2417f();
    }

    /* JADX INFO: renamed from: h */
    private final void m2419h(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2418g(iMax);
        this.keys = new long[iMax];
        this.values = new float[iMax];
    }
}
