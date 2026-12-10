package androidx.core.util;

import android.util.LongSparseArray;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.collections.LongIterator;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroid/util/LongSparseArray;", "Lkotlin/collections/LongIterator;", "a", "(Landroid/util/LongSparseArray;)Lkotlin/collections/LongIterator;", "core-ktx_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LongSparseArrayKt {
    /* JADX INFO: renamed from: a */
    public static final LongIterator m27651a(final LongSparseArray longSparseArray) {
        return new LongIterator() { // from class: androidx.core.util.LongSparseArrayKt$keyIterator$1

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private int index;

            @Override // kotlin.collections.LongIterator
            /* JADX INFO: renamed from: a */
            public long mo2342a() {
                LongSparseArray longSparseArray2 = longSparseArray;
                int i3 = this.index;
                this.index = i3 + 1;
                return longSparseArray2.keyAt(i3);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < longSparseArray.size();
            }
        };
    }
}
