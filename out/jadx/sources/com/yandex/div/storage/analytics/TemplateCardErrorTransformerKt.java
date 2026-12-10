package com.yandex.div.storage.analytics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingException;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/json/ParsingException;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/ParsingException;)Ljava/lang/String;", "templateName", "div-storage_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TemplateCardErrorTransformerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final String m124350b(ParsingException parsingException) {
        String message = parsingException.getMessage();
        if (message == null) {
            return null;
        }
        return StringsKt.m157963J(StringsKt.m157963J(message, "Template '", "", false, 4, null), "' is missing!", "", false, 4, null);
    }
}
