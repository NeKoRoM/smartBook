package com.yandex.div.storage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.p352db.TemplateDaoImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/yandex/div/storage/db/TemplateDaoImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/storage/db/TemplateDaoImpl;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class DivDatabaseStorage$templateDao$2 extends Lambda implements Function0<TemplateDaoImpl> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ DivDatabaseStorage f136442g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final TemplateDaoImpl invoke() {
        return new TemplateDaoImpl(this.f136442g.m124254b());
    }
}
