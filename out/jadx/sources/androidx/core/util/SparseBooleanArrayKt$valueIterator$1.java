package androidx.core.util;

import android.util.SparseBooleanArray;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.BooleanIterator;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"androidx/core/util/SparseBooleanArrayKt$valueIterator$1", "Lkotlin/collections/BooleanIterator;", "", "hasNext", "()Z", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getIndex", "()I", "setIndex", "(I)V", "index", "core-ktx_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SparseBooleanArrayKt$valueIterator$1 extends BooleanIterator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int index;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ SparseBooleanArray f35894c;

    @Override // kotlin.collections.BooleanIterator
    /* JADX INFO: renamed from: a */
    public boolean mo27680a() {
        SparseBooleanArray sparseBooleanArray = this.f35894c;
        int i3 = this.index;
        this.index = i3 + 1;
        return sparseBooleanArray.valueAt(i3);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.f35894c.size();
    }
}
