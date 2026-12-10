package com.kursx.smartbook.p211db;

import android.widget.ImageView;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/db/ThumbnailDrawer;", "", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Landroid/widget/ImageView;", "imageView", "", "a", "(Lcom/kursx/smartbook/db/table/BookEntity;Landroid/widget/ImageView;)V", "", "thumbnail", "hash", "", "isXML", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;ZLandroid/widget/ImageView;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface ThumbnailDrawer {
    /* JADX INFO: renamed from: a */
    void mo100567a(BookEntity bookEntity, ImageView imageView);

    /* JADX INFO: renamed from: b */
    void mo100568b(String thumbnail, String hash, boolean isXML, ImageView imageView);
}
