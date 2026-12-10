package com.yandex.div.core.util;

import androidx.collection.SparseArrayCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div/core/util/SparseArrayIterator;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Landroidx/collection/SparseArrayCompat;", "array", "<init>", "(Landroidx/collection/SparseArrayCompat;)V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/collection/SparseArrayCompat;", "", "c", "I", "index", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class SparseArrayIterator<T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SparseArrayCompat array;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int index;

    public SparseArrayIterator(SparseArrayCompat array) {
        Intrinsics.m151744j(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.array.m2648r() > this.index;
    }

    @Override // java.util.Iterator
    public Object next() {
        SparseArrayCompat sparseArrayCompat = this.array;
        int i3 = this.index;
        this.index = i3 + 1;
        return sparseArrayCompat.m2649s(i3);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
