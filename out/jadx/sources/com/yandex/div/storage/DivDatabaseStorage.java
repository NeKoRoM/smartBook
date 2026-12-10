package com.yandex.div.storage;

import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.annotations.PublicApi;
import java.io.Closeable;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\n\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/storage/DivDatabaseStorage;", "Lcom/yandex/div/storage/DivTemplateStorage;", "Ljava/io/Closeable;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Landroid/database/sqlite/SQLiteDatabase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "()Landroid/database/sqlite/SQLiteDatabase;", "database", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivDatabaseStorage implements DivTemplateStorage, Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy database;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final SQLiteDatabase m124254b() {
        Object value = this.database.getValue();
        Intrinsics.m151743i(value, "<get-database>(...)");
        return (SQLiteDatabase) value;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m124254b().close();
    }
}
