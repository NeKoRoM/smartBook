package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u001a}\u0010\r\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*B\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00028\u00010\u0003j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0012*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001b\u001a\u00020\u0015\"\b\b\u0000\u0010\u0000*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0001¢\u0006\u0004\b\u001b\u0010\u001c*v\u0010\u001d\u001a\u0004\b\u0000\u0010\u0000\u001a\u0004\b\u0001\u0010\u0002\"2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00028\u00010\u000322\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00028\u00010\u0003*6\b\u0000\u0010\u001e\u001a\u0004\b\u0000\u0010\u0000\"\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00028\u00000\u00032\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u001f"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/JSONSerializable;", "R", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lkotlin/ParameterName;", "name", C13832nb.f102294o, "value", "Lcom/yandex/div/internal/parser/Creator;", "arg", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function2;Lcom/yandex/div/json/ParsingEnvironment;Ljava/lang/Object;Lcom/yandex/div/json/ParsingErrorLogger;)Lcom/yandex/div/json/JSONSerializable;", "Lorg/json/JSONObject;", "", C14170v8.h.f104159W, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Object;", "Lorg/json/JSONArray;", "", "index", "a", "(Lorg/json/JSONArray;I)Ljava/lang/Object;", "", "c", "(Ljava/util/List;)Lorg/json/JSONArray;", "Creator", "ItemReader", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class JsonParserInternalsKt {
    /* JADX INFO: renamed from: a */
    public static final Object m123390a(JSONArray jSONArray, int i3) {
        Intrinsics.m151744j(jSONArray, "<this>");
        Object objOpt = jSONArray.opt(i3);
        if (Intrinsics.m151739e(objOpt, JSONObject.NULL)) {
            return null;
        }
        return objOpt;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m123391b(JSONObject jSONObject, String key) {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Object objOpt = jSONObject.opt(key);
        if (Intrinsics.m151739e(objOpt, JSONObject.NULL)) {
            return null;
        }
        return objOpt;
    }

    /* JADX INFO: renamed from: c */
    public static final JSONArray m123392c(List list) {
        Intrinsics.m151744j(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((JSONSerializable) it.next()).mo124139u());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: d */
    public static final JSONSerializable m123393d(Function2 function2, ParsingEnvironment env, Object obj, ParsingErrorLogger logger) {
        Intrinsics.m151744j(function2, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(logger, "logger");
        try {
            return (JSONSerializable) function2.invoke(env, obj);
        } catch (ParsingException e3) {
            logger.mo123477a(e3);
            return null;
        }
    }
}
