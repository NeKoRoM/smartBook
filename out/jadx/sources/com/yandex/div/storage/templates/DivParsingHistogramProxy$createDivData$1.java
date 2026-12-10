package com.yandex.div.storage.templates;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div2.DivData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/yandex/div2/DivData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivData;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class DivParsingHistogramProxy$createDivData$1 extends Lambda implements Function0<DivData> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ParsingEnvironment f136627g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ JSONObject f136628h;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DivData invoke() {
        return DivData.INSTANCE.m125486a(this.f136627g, this.f136628h);
    }
}
