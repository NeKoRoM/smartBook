package com.yandex.div.json.templates;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.JsonTemplate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p499z1.AbstractC28170a;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n*\u000e\b\u0000\u0010\u0002 \u0001*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003:\u0001\fJ\u001a\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00020\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/json/templates/TemplateProvider;", "Lcom/yandex/div/json/JsonTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "templateId", "get", "(Ljava/lang/String;)Lcom/yandex/div/json/JsonTemplate;", "Lorg/json/JSONObject;", "json", "a", "(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/yandex/div/json/JsonTemplate;", "Companion", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface TemplateProvider<T extends JsonTemplate<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f136359a;

    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\f\b\u0001\u0010\u0005*\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\f\b\u0001\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/json/templates/TemplateProvider$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/JsonTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/templates/TemplateProvider;", "a", "()Lcom/yandex/div/json/templates/TemplateProvider;", "", "", "map", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Map;)Lcom/yandex/div/json/templates/TemplateProvider;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f136359a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final TemplateProvider m124210a() {
            return new TemplateProvider<JsonTemplate<?>>() { // from class: com.yandex.div.json.templates.TemplateProvider$Companion$empty$1
                @Override // com.yandex.div.json.templates.TemplateProvider
                /* JADX INFO: renamed from: a */
                public /* synthetic */ JsonTemplate mo124141a(String str, JSONObject jSONObject) {
                    return AbstractC28170a.m168077a(this, str, jSONObject);
                }

                @Override // com.yandex.div.json.templates.TemplateProvider
                public JsonTemplate get(String templateId) {
                    Intrinsics.m151744j(templateId, "templateId");
                    return null;
                }
            };
        }

        /* JADX INFO: renamed from: b */
        public final TemplateProvider m124211b(final Map map) {
            Intrinsics.m151744j(map, "map");
            return new TemplateProvider<JsonTemplate<?>>() { // from class: com.yandex.div.json.templates.TemplateProvider$Companion$wrap$1
                @Override // com.yandex.div.json.templates.TemplateProvider
                /* JADX INFO: renamed from: a */
                public /* synthetic */ JsonTemplate mo124141a(String str, JSONObject jSONObject) {
                    return AbstractC28170a.m168077a(this, str, jSONObject);
                }

                @Override // com.yandex.div.json.templates.TemplateProvider
                public JsonTemplate get(String templateId) {
                    Intrinsics.m151744j(templateId, "templateId");
                    return (JsonTemplate) map.get(templateId);
                }
            };
        }
    }

    /* JADX INFO: renamed from: a */
    JsonTemplate mo124141a(String templateId, JSONObject json);

    JsonTemplate get(String templateId);
}
