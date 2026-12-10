package com.yandex.div.storage;

import android.database.Cursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.database.DatabaseOpenHelper;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "Landroid/database/Cursor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;)Landroid/database/Cursor;"}, m150672k = 3, m150673mv = {1, 5, 1})
@SourceDebugExtension
final class DivStorageImpl$readTemplates$readState$1 extends Lambda implements Function1<DatabaseOpenHelper.Database, Cursor> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Set f136501g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Cursor invoke(DatabaseOpenHelper.Database readStateFor) {
        Intrinsics.m151744j(readStateFor, "$this$readStateFor");
        return readStateFor.rawQuery("\n    SELECT t.template_hash, t.template_data\n    FROM templates AS t\n    WHERE t.template_hash in\n  " + DivStorageImpl.INSTANCE.m124304b(this.f136501g), new String[0]);
    }
}
