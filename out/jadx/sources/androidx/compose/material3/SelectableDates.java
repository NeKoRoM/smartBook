package androidx.compose.material3;

import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Stable
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/material3/SelectableDates;", "", "", "utcTimeMillis", "", "a", "(J)Z", "", "year", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SelectableDates {
    /* JADX INFO: renamed from: a */
    boolean mo11406a(long utcTimeMillis);

    /* JADX INFO: renamed from: b */
    boolean mo11407b(int year);
}
