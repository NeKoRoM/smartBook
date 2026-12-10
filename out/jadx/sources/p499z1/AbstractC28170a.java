package p499z1;

import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingExceptionKt;
import com.yandex.div.json.templates.TemplateProvider;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: z1.a */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC28170a {
    /* JADX INFO: renamed from: a */
    public static JsonTemplate m168077a(TemplateProvider templateProvider, String templateId, JSONObject json) {
        Intrinsics.m151744j(templateId, "templateId");
        Intrinsics.m151744j(json, "json");
        JsonTemplate jsonTemplate = templateProvider.get(templateId);
        if (jsonTemplate != null) {
            return jsonTemplate;
        }
        throw ParsingExceptionKt.m124162r(json, templateId);
    }
}
