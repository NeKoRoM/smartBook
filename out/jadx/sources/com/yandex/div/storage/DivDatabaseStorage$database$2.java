package com.yandex.div.storage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.p352db.DatabaseOpenHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroid/database/sqlite/SQLiteDatabase;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/database/sqlite/SQLiteDatabase;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class DivDatabaseStorage$database$2 extends Lambda implements Function0<SQLiteDatabase> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Context f136440g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f136441h;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SQLiteDatabase invoke() {
        return new DatabaseOpenHelper(this.f136440g, this.f136441h).getWritableDatabase();
    }
}
