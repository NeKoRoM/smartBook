package androidx.compose.runtime.saveable;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002J\u001d\u0010\u0006\u001a\u0004\u0018\u00018\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/runtime/saveable/Saver;", "Original", "", "Saveable", "Landroidx/compose/runtime/saveable/SaverScope;", "value", "a", "(Landroidx/compose/runtime/saveable/SaverScope;Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Object;", "runtime-saveable_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface Saver<Original, Saveable> {
    /* JADX INFO: renamed from: a */
    Object mo7503a(SaverScope saverScope, Object obj);

    /* JADX INFO: renamed from: b */
    Object mo7504b(Object value);
}
