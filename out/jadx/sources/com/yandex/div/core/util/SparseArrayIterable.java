package com.yandex.div.core.util;

import androidx.collection.SparseArrayCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/core/util/SparseArrayIterable;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Landroidx/collection/SparseArrayCompat;", "array", "<init>", "(Landroidx/collection/SparseArrayCompat;)V", "", "iterator", "()Ljava/util/Iterator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/collection/SparseArrayCompat;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SparseArrayIterable<T> implements Iterable<T>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SparseArrayCompat array;

    public SparseArrayIterable(SparseArrayCompat array) {
        Intrinsics.m151744j(array, "array");
        this.array = array;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new SparseArrayIterator(this.array);
    }
}
