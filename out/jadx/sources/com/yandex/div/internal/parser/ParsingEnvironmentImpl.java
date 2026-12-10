package com.yandex.div.internal.parser;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.templates.TemplateProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/internal/parser/ParsingEnvironmentImpl;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lcom/yandex/div/json/templates/TemplateProvider;", "Lcom/yandex/div/json/JsonTemplate;", "templates", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "<init>", "(Lcom/yandex/div/json/templates/TemplateProvider;Lcom/yandex/div/json/ParsingErrorLogger;)V", "a", "Lcom/yandex/div/json/templates/TemplateProvider;", "()Lcom/yandex/div/json/templates/TemplateProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/ParsingErrorLogger;", "()Lcom/yandex/div/json/ParsingErrorLogger;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ParsingEnvironmentImpl implements ParsingEnvironment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TemplateProvider templates;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ParsingErrorLogger logger;

    public ParsingEnvironmentImpl(TemplateProvider templates, ParsingErrorLogger logger) {
        Intrinsics.m151744j(templates, "templates");
        Intrinsics.m151744j(logger, "logger");
        this.templates = templates;
        this.logger = logger;
    }

    @Override // com.yandex.div.json.ParsingEnvironment
    /* JADX INFO: renamed from: a, reason: from getter */
    public TemplateProvider getTemplates() {
        return this.templates;
    }

    @Override // com.yandex.div.json.ParsingEnvironment
    /* JADX INFO: renamed from: b, reason: from getter */
    public ParsingErrorLogger getLogger() {
        return this.logger;
    }
}
