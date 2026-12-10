package com.kursx.smartbook.server;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a)\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/Preferences;", "", "translator", "Lkotlin/Pair;", "a", "(Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;)Lkotlin/Pair;", "token", "", "c", "(Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;Ljava/lang/String;)V", "model", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "server_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AutomaticTextTranslatorKt {
    /* JADX INFO: renamed from: a */
    public static final Pair m106029a(Preferences preferences, String translator) {
        Intrinsics.m151744j(preferences, "<this>");
        Intrinsics.m151744j(translator, "translator");
        HashMap map = (HashMap) ((HashMap) new Gson().m87083n(preferences.m104947h(SBKey.AUTO_TRANSLATION_API_TOKENS.f112573c, JsonUtils.EMPTY_JSON), new TypeToken<HashMap<String, HashMap<String, String>>>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslatorKt$getApiTokenAndModel$type$1
        }.m87432d())).get(translator);
        if (map != null) {
            String str = (String) map.get("token");
            if (str == null || StringsKt.m158041n0(str)) {
                str = null;
            }
            String str2 = (String) map.get("model");
            if (str2 == null || StringsKt.m158041n0(str2)) {
                str2 = null;
            }
            Pair pairM150704a = TuplesKt.m150704a(str, str2);
            if (pairM150704a != null) {
                return pairM150704a;
            }
        }
        return TuplesKt.m150704a(null, null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m106030b(Preferences preferences, String translator, String model) {
        Intrinsics.m151744j(preferences, "<this>");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(model, "model");
        Type typeM87432d = new TypeToken<HashMap<String, HashMap<String, String>>>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslatorKt$saveApiModel$type$1
        }.m87432d();
        SBKey.AUTO_TRANSLATION_API_TOKENS auto_translation_api_tokens = SBKey.AUTO_TRANSLATION_API_TOKENS.f112573c;
        HashMap map = (HashMap) new Gson().m87083n(preferences.m104947h(auto_translation_api_tokens, JsonUtils.EMPTY_JSON), typeM87432d);
        HashMap map2 = (HashMap) map.get(translator);
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put("model", model);
        Intrinsics.m151741g(map);
        map.put(translator, map2);
        String strM87090v = new Gson().m87090v(map);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        preferences.m104931C(auto_translation_api_tokens, strM87090v);
    }

    /* JADX INFO: renamed from: c */
    public static final void m106031c(Preferences preferences, String translator, String token) {
        Intrinsics.m151744j(preferences, "<this>");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(token, "token");
        Type typeM87432d = new TypeToken<HashMap<String, HashMap<String, String>>>() { // from class: com.kursx.smartbook.server.AutomaticTextTranslatorKt$saveApiToken$type$1
        }.m87432d();
        SBKey.AUTO_TRANSLATION_API_TOKENS auto_translation_api_tokens = SBKey.AUTO_TRANSLATION_API_TOKENS.f112573c;
        HashMap map = (HashMap) new Gson().m87083n(preferences.m104947h(auto_translation_api_tokens, JsonUtils.EMPTY_JSON), typeM87432d);
        HashMap map2 = (HashMap) map.get(translator);
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put("token", token);
        Intrinsics.m151741g(map);
        map.put(translator, map2);
        String strM87090v = new Gson().m87090v(map);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        preferences.m104931C(auto_translation_api_tokens, strM87090v);
    }
}
