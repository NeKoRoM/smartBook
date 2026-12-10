package com.yandex.div.storage.util;

import android.database.sqlite.SQLiteStatement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.database.DatabaseOpenHelper;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0005*\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0005*\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroid/database/sqlite/SQLiteStatement;", "", "index", "", "value", "", "a", "(Landroid/database/sqlite/SQLiteStatement;I[B)V", "Ljava/io/Closeable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/Closeable;)V", "Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;", "c", "(Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;)V", "div-storage_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SqlExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final void m124446a(SQLiteStatement sQLiteStatement, int i3, byte[] bArr) {
        Intrinsics.m151744j(sQLiteStatement, "<this>");
        if (bArr == null) {
            sQLiteStatement.bindNull(i3);
        } else {
            sQLiteStatement.bindBlob(i3, bArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m124447b(Closeable closeable) {
        Intrinsics.m151744j(closeable, "<this>");
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m124448c(DatabaseOpenHelper.Database database) {
        Intrinsics.m151744j(database, "<this>");
        try {
            database.mo124356D();
        } catch (IllegalStateException unused) {
        }
    }
}
