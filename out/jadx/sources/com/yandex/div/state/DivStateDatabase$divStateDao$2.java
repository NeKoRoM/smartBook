package com.yandex.div.state;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.state.p351db.DivStateDaoImpl;
import com.yandex.div.state.p351db.DivStateDbOpenHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/yandex/div/state/db/DivStateDaoImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/state/db/DivStateDaoImpl;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class DivStateDatabase$divStateDao$2 extends Lambda implements Function0<DivStateDaoImpl> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Context f136374g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f136375h;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DivStateDaoImpl invoke() {
        SQLiteDatabase writableDatabase = new DivStateDbOpenHelper(this.f136374g, this.f136375h).getWritableDatabase();
        Intrinsics.m151743i(writableDatabase, "dbOpenHelper.writableDatabase");
        DivStateDaoImpl divStateDaoImpl = new DivStateDaoImpl(writableDatabase);
        divStateDaoImpl.m124247k(System.currentTimeMillis() - DivStateDatabase.f136372c);
        return divStateDaoImpl;
    }
}
