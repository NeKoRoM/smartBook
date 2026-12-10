package com.yandex.div.storage.database;

import android.database.Cursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroid/database/Cursor;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/database/Cursor;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class StorageStatements$captureTemplateIds$1 extends Lambda implements Function1<Cursor, Boolean> {

    /* JADX INFO: renamed from: g */
    public static final StorageStatements$captureTemplateIds$1 f136577g = new StorageStatements$captureTemplateIds$1();

    StorageStatements$captureTemplateIds$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(Cursor it) {
        Intrinsics.m151744j(it, "it");
        return Boolean.TRUE;
    }
}
