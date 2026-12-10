package com.yandex.div.storage.templates;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.DivParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.templates.CachingTemplateProvider;
import com.yandex.div.json.templates.InMemoryTemplateProvider;
import com.yandex.div.json.templates.TemplateProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004*\f\b\u0002\u0010\u0006\"\u00020\u00052\u00020\u0005*\f\b\u0002\u0010\u0007\"\u00020\u00052\u00020\u0005*\f\b\u0002\u0010\b\"\u00020\u00052\u00020\u0005¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "Lcom/yandex/div/data/DivParsingEnvironment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/ParsingErrorLogger;)Lcom/yandex/div/data/DivParsingEnvironment;", "", "GroupId", "TemplateHash", "TemplateId", "div-storage_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TemplatesContainerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final DivParsingEnvironment m124441b(ParsingErrorLogger parsingErrorLogger) {
        return new DivParsingEnvironment(parsingErrorLogger, new CachingTemplateProvider(new InMemoryTemplateProvider(), TemplateProvider.INSTANCE.m124210a()));
    }
}
