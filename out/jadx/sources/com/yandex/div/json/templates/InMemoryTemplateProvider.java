package com.yandex.div.json.templates;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.util.CollectionsKt;
import com.yandex.div.json.JsonTemplate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p499z1.AbstractC28170a;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/json/templates/InMemoryTemplateProvider;", "Lcom/yandex/div/json/JsonTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/templates/TemplateProvider;", "<init>", "()V", "", "templateId", "get", "(Ljava/lang/String;)Lcom/yandex/div/json/JsonTemplate;", "jsonTemplate", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lcom/yandex/div/json/JsonTemplate;)V", "", "target", "c", "(Ljava/util/Map;)V", "Ljava/util/Map;", "templatesMap", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class InMemoryTemplateProvider<T extends JsonTemplate<?>> implements TemplateProvider<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map templatesMap = CollectionsKt.m123527b();

    @Override // com.yandex.div.json.templates.TemplateProvider
    /* JADX INFO: renamed from: a */
    public /* synthetic */ JsonTemplate mo124141a(String str, JSONObject jSONObject) {
        return AbstractC28170a.m168077a(this, str, jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public final void m124208b(String templateId, JsonTemplate jsonTemplate) {
        Intrinsics.m151744j(templateId, "templateId");
        Intrinsics.m151744j(jsonTemplate, "jsonTemplate");
        this.templatesMap.put(templateId, jsonTemplate);
    }

    /* JADX INFO: renamed from: c */
    public final void m124209c(Map target) {
        Intrinsics.m151744j(target, "target");
        target.putAll(this.templatesMap);
    }

    @Override // com.yandex.div.json.templates.TemplateProvider
    public JsonTemplate get(String templateId) {
        Intrinsics.m151744j(templateId, "templateId");
        return (JsonTemplate) this.templatesMap.get(templateId);
    }
}
