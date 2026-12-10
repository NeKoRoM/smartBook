package com.kursx.smartbook.export.reword;

import android.database.Cursor;
import android.database.MergeCursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/RewordCursor;", "Landroid/database/MergeCursor;", "", "Landroid/database/Cursor;", "cursors", "<init>", "(Ljava/util/List;)V", "", "a", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RewordCursor extends MergeCursor {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List cursors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewordCursor(List cursors) {
        super((Cursor[]) cursors.toArray(new Cursor[0]));
        Intrinsics.m151744j(cursors, "cursors");
        this.cursors = cursors;
    }

    /* JADX INFO: renamed from: a */
    public final String m102782a() {
        int count = 0;
        for (Cursor cursor : this.cursors) {
            if (getPosition() < cursor.getCount() + count) {
                String string = cursor.getExtras().getString("language");
                Intrinsics.m151741g(string);
                return string;
            }
            count += cursor.getCount();
        }
        return "";
    }
}
