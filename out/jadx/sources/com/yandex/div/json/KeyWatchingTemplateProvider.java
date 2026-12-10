package com.yandex.div.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.templates.TemplateProvider;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p499z1.AbstractC28170a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001J\u001e\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/json/KeyWatchingTemplateProvider;", "Lcom/yandex/div/json/templates/TemplateProvider;", "Lcom/yandex/div/json/JsonTemplate;", "", "templateId", "get", "(Ljava/lang/String;)Lcom/yandex/div/json/JsonTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/templates/TemplateProvider;", "base", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "c", "Ljava/util/LinkedHashSet;", "_requestedKeys", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class KeyWatchingTemplateProvider implements TemplateProvider<JsonTemplate<?>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TemplateProvider base;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LinkedHashSet _requestedKeys;

    @Override // com.yandex.div.json.templates.TemplateProvider
    /* JADX INFO: renamed from: a */
    public /* synthetic */ JsonTemplate mo124141a(String str, JSONObject jSONObject) {
        return AbstractC28170a.m168077a(this, str, jSONObject);
    }

    @Override // com.yandex.div.json.templates.TemplateProvider
    public JsonTemplate get(String templateId) {
        Intrinsics.m151744j(templateId, "templateId");
        this._requestedKeys.add(templateId);
        return this.base.get(templateId);
    }
}
