package com.yandex.div.data;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.ErrorsCollectorEnvironment;
import com.yandex.div.json.AbstractC19075c;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.templates.TemplateProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001e\u0010\u0011\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000b\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u000f\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/data/ErrorsCollectorEnvironment;", "Lcom/yandex/div/json/ParsingEnvironment;", "origin", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;)V", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "Lcom/yandex/div/json/ParsingErrorLogger;", "a", "Lcom/yandex/div/json/ParsingErrorLogger;", "originLogger", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "errors", "Lcom/yandex/div/json/templates/TemplateProvider;", "Lcom/yandex/div/json/JsonTemplate;", "c", "Lcom/yandex/div/json/templates/TemplateProvider;", "()Lcom/yandex/div/json/templates/TemplateProvider;", "templates", "()Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ErrorsCollectorEnvironment implements ParsingEnvironment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ParsingErrorLogger originLogger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List errors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TemplateProvider templates;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ParsingErrorLogger logger;

    public ErrorsCollectorEnvironment(ParsingEnvironment origin) {
        Intrinsics.m151744j(origin, "origin");
        this.originLogger = origin.getLogger();
        this.errors = new ArrayList();
        this.templates = origin.getTemplates();
        this.logger = new ParsingErrorLogger() { // from class: x1.b
            @Override // com.yandex.div.json.ParsingErrorLogger
            /* JADX INFO: renamed from: a */
            public final void mo123477a(Exception exc) {
                ErrorsCollectorEnvironment.m122795e(this.f195333c, exc);
            }

            @Override // com.yandex.div.json.ParsingErrorLogger
            /* JADX INFO: renamed from: b */
            public /* synthetic */ void mo123478b(Exception exc, String str) {
                AbstractC19075c.m124175a(this, exc, str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m122795e(ErrorsCollectorEnvironment this$0, Exception e3) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(e3, "e");
        this$0.errors.add(e3);
        this$0.originLogger.mo123477a(e3);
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

    /* JADX INFO: renamed from: d */
    public final List m122797d() {
        return CollectionsKt.m151137o1(this.errors);
    }
}
