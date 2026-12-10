package com.yandex.div.internal.parser;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.AbstractC19075c;
import com.yandex.div.json.ParsingErrorLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/internal/parser/TemplateParsingErrorLogger;", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "", "templateId", "<init>", "(Lcom/yandex/div/json/ParsingErrorLogger;Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "a", "(Ljava/lang/Exception;)V", "c", "Lcom/yandex/div/json/ParsingErrorLogger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TemplateParsingErrorLogger implements ParsingErrorLogger {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ParsingErrorLogger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String templateId;

    public TemplateParsingErrorLogger(ParsingErrorLogger logger, String templateId) {
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(templateId, "templateId");
        this.logger = logger;
        this.templateId = templateId;
    }

    @Override // com.yandex.div.json.ParsingErrorLogger
    /* JADX INFO: renamed from: a */
    public void mo123477a(Exception e3) {
        Intrinsics.m151744j(e3, "e");
        this.logger.mo123478b(e3, this.templateId);
    }

    @Override // com.yandex.div.json.ParsingErrorLogger
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo123478b(Exception exc, String str) {
        AbstractC19075c.m124175a(this, exc, str);
    }
}
