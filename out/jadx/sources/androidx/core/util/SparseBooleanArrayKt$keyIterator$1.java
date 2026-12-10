package androidx.core.util;

import android.util.SparseBooleanArray;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.IntIterator;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"androidx/core/util/SparseBooleanArrayKt$keyIterator$1", "Lkotlin/collections/IntIterator;", "", "hasNext", "()Z", "", "a", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getIndex", "setIndex", "(I)V", "index", "core-ktx_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SparseBooleanArrayKt$keyIterator$1 extends IntIterator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int index;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ SparseBooleanArray f35892c;

    @Override // kotlin.collections.IntIterator
    /* JADX INFO: renamed from: a */
    public int mo2657a() {
        SparseBooleanArray sparseBooleanArray = this.f35892c;
        int i3 = this.index;
        this.index = i3 + 1;
        return sparseBooleanArray.keyAt(i3);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.f35892c.size();
    }
}
