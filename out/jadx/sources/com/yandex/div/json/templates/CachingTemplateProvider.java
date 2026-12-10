package com.yandex.div.json.templates;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.JsonTemplate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;
import p499z1.AbstractC28170a;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/json/templates/CachingTemplateProvider;", "Lcom/yandex/div/json/JsonTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/templates/TemplateProvider;", "Lcom/yandex/div/json/templates/InMemoryTemplateProvider;", "cacheProvider", "fallbackProvider", "<init>", "(Lcom/yandex/div/json/templates/InMemoryTemplateProvider;Lcom/yandex/div/json/templates/TemplateProvider;)V", "", "templateId", "get", "(Ljava/lang/String;)Lcom/yandex/div/json/JsonTemplate;", "", "target", "", "c", "(Ljava/util/Map;)V", "", "parsed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/templates/InMemoryTemplateProvider;", "Lcom/yandex/div/json/templates/TemplateProvider;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class CachingTemplateProvider<T extends JsonTemplate<?>> implements TemplateProvider<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InMemoryTemplateProvider cacheProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private TemplateProvider fallbackProvider;

    public CachingTemplateProvider(InMemoryTemplateProvider cacheProvider, TemplateProvider fallbackProvider) {
        Intrinsics.m151744j(cacheProvider, "cacheProvider");
        Intrinsics.m151744j(fallbackProvider, "fallbackProvider");
        this.cacheProvider = cacheProvider;
        this.fallbackProvider = fallbackProvider;
    }

    @Override // com.yandex.div.json.templates.TemplateProvider
    /* JADX INFO: renamed from: a */
    public /* synthetic */ JsonTemplate mo124141a(String str, JSONObject jSONObject) {
        return AbstractC28170a.m168077a(this, str, jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public void m124206b(Map parsed) {
        Intrinsics.m151744j(parsed, "parsed");
        for (Map.Entry entry : parsed.entrySet()) {
            this.cacheProvider.m124208b((String) entry.getKey(), (JsonTemplate) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m124207c(Map target) {
        Intrinsics.m151744j(target, "target");
        this.cacheProvider.m124209c(target);
    }

    @Override // com.yandex.div.json.templates.TemplateProvider
    public JsonTemplate get(String templateId) {
        Intrinsics.m151744j(templateId, "templateId");
        JsonTemplate jsonTemplate = this.cacheProvider.get(templateId);
        if (jsonTemplate != null) {
            return jsonTemplate;
        }
        JsonTemplate jsonTemplate2 = this.fallbackProvider.get(templateId);
        if (jsonTemplate2 == null) {
            return null;
        }
        this.cacheProvider.m124208b(templateId, jsonTemplate2);
        return jsonTemplate2;
    }
}
