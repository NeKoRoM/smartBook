package com.yandex.div.data;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.DivParsingEnvironment;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.TemplateParsingEnvironment;
import com.yandex.div.json.templates.CachingTemplateProvider;
import com.yandex.div.json.templates.InMemoryTemplateProvider;
import com.yandex.div.json.templates.TemplateProvider;
import com.yandex.div2.DivTemplate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/data/DivParsingEnvironment;", "Lcom/yandex/div/json/TemplateParsingEnvironment;", "Lcom/yandex/div2/DivTemplate;", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "Lcom/yandex/div/json/templates/CachingTemplateProvider;", "templateProvider", "<init>", "(Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/json/templates/CachingTemplateProvider;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/json/templates/CachingTemplateProvider;", "h", "()Lcom/yandex/div/json/templates/CachingTemplateProvider;", "templates", "Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateFactory;", "e", "Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateFactory;", "c", "()Lcom/yandex/div/json/TemplateParsingEnvironment$TemplateFactory;", "templateFactory", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivParsingEnvironment extends TemplateParsingEnvironment<DivTemplate> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CachingTemplateProvider templates;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final TemplateParsingEnvironment.TemplateFactory templateFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivParsingEnvironment(ParsingErrorLogger logger, CachingTemplateProvider templateProvider) {
        super(logger, templateProvider);
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(templateProvider, "templateProvider");
        this.templates = templateProvider;
        this.templateFactory = new TemplateParsingEnvironment.TemplateFactory() { // from class: x1.a
            @Override // com.yandex.div.json.TemplateParsingEnvironment.TemplateFactory
            /* JADX INFO: renamed from: a */
            public final Object mo124173a(ParsingEnvironment parsingEnvironment, boolean z2, JSONObject jSONObject) {
                return DivParsingEnvironment.m122790i(parsingEnvironment, z2, jSONObject);
            }
        };
    }

    public /* synthetic */ DivParsingEnvironment(ParsingErrorLogger parsingErrorLogger, CachingTemplateProvider cachingTemplateProvider, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingErrorLogger, (i3 & 2) != 0 ? new CachingTemplateProvider(new InMemoryTemplateProvider(), TemplateProvider.INSTANCE.m124210a()) : cachingTemplateProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final DivTemplate m122790i(ParsingEnvironment env, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        return DivTemplate.INSTANCE.m128844b(env, z2, json);
    }

    @Override // com.yandex.div.json.TemplateParsingEnvironment
    /* JADX INFO: renamed from: c, reason: from getter */
    public TemplateParsingEnvironment.TemplateFactory getTemplateFactory() {
        return this.templateFactory;
    }

    @Override // com.yandex.div.json.TemplateParsingEnvironment, com.yandex.div.json.ParsingEnvironment
    /* JADX INFO: renamed from: h, reason: from getter */
    public CachingTemplateProvider getTemplates() {
        return this.templates;
    }
}
