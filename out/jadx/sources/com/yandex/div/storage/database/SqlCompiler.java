package com.yandex.div.storage.database;

import android.database.sqlite.SQLiteStatement;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0007\"\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/storage/database/SqlCompiler;", "", "", "sql", "Landroid/database/sqlite/SQLiteStatement;", "E", "(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;", "", "selectionArgs", "Lcom/yandex/div/storage/database/ReadState;", "a", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/yandex/div/storage/database/ReadState;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface SqlCompiler {
    /* JADX INFO: renamed from: E */
    SQLiteStatement mo124368E(String sql);

    /* JADX INFO: renamed from: a */
    ReadState mo124369a(String sql, String... selectionArgs);
}
