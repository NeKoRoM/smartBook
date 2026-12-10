package com.yandex.div.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.templates.TemplateProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u001e\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/json/ParsingEnvironmentWrapper;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lcom/yandex/div/json/ParsingErrorLogger;", "a", "Lcom/yandex/div/json/ParsingErrorLogger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "Lcom/yandex/div/json/KeyWatchingTemplateProvider;", "Lcom/yandex/div/json/KeyWatchingTemplateProvider;", "_templates", "Lcom/yandex/div/json/templates/TemplateProvider;", "Lcom/yandex/div/json/JsonTemplate;", "()Lcom/yandex/div/json/templates/TemplateProvider;", "templates", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ParsingEnvironmentWrapper implements ParsingEnvironment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ParsingErrorLogger logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KeyWatchingTemplateProvider _templates;

    @Override // com.yandex.div.json.ParsingEnvironment
    /* JADX INFO: renamed from: a */
    public TemplateProvider getTemplates() {
        return this._templates;
    }

    @Override // com.yandex.div.json.ParsingEnvironment
    /* JADX INFO: renamed from: b, reason: from getter */
    public ParsingErrorLogger getLogger() {
        return this.logger;
    }
}
