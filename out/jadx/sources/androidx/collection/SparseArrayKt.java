package androidx.collection;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/collection/SparseArrayCompat;", "Lkotlin/collections/IntIterator;", "a", "(Landroidx/collection/SparseArrayCompat;)Lkotlin/collections/IntIterator;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/collection/SparseArrayCompat;)Ljava/util/Iterator;", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SparseArrayKt {
    /* JADX INFO: renamed from: a */
    public static final IntIterator m2655a(final SparseArrayCompat sparseArrayCompat) {
        Intrinsics.m151744j(sparseArrayCompat, "<this>");
        return new IntIterator() { // from class: androidx.collection.SparseArrayKt$keyIterator$1

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private int index;

            @Override // kotlin.collections.IntIterator
            /* JADX INFO: renamed from: a */
            public int mo2657a() {
                SparseArrayCompat sparseArrayCompat2 = sparseArrayCompat;
                int i3 = this.index;
                this.index = i3 + 1;
                return sparseArrayCompat2.m2644n(i3);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < sparseArrayCompat.m2648r();
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static final Iterator m2656b(SparseArrayCompat sparseArrayCompat) {
        Intrinsics.m151744j(sparseArrayCompat, "<this>");
        return new SparseArrayKt$valueIterator$1(sparseArrayCompat);
    }
}
