package com.yandex.div.internal.parser;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J}\u0010\"\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000b2\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2.\u0010!\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f0\u001ej\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f` H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010%\u001a\u00020$2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J9\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f0'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b(\u0010\u000e¨\u0006)"}, m150671d2 = {"Lcom/yandex/div/internal/parser/JsonTopologicalSorting;", "", "<init>", "()V", "Lorg/json/JSONObject;", "json", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "", "", "", "c", "(Lorg/json/JSONObject;Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/json/ParsingEnvironment;)Ljava/util/Map;", "", "requireParent", "", "dependencies", "", "e", "(Lorg/json/JSONObject;ZLjava/util/List;Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/json/ParsingEnvironment;)V", "h", "(Lorg/json/JSONObject;Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/json/ParsingEnvironment;)Ljava/lang/String;", "f", "type", "types", "", "visited", "processed", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "sorted", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;Ljava/util/LinkedHashMap;)V", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/Void;", "", "j", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class JsonTopologicalSorting {

    /* JADX INFO: renamed from: a */
    public static final JsonTopologicalSorting f135628a = new JsonTopologicalSorting();

    private JsonTopologicalSorting() {
    }

    /* JADX INFO: renamed from: c */
    private final Map m123454c(JSONObject json, ParsingErrorLogger logger, ParsingEnvironment env) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap(json.length());
        Iterator<String> keys = json.keys();
        Intrinsics.m151743i(keys, "keys");
        while (keys.hasNext()) {
            String key = keys.next();
            Object obj = json.get(key);
            if (obj instanceof JSONObject) {
                Intrinsics.m151743i(key, "key");
                JSONObject jSONObject = (JSONObject) obj;
                ArrayList arrayList = new ArrayList();
                f135628a.m123456e(jSONObject, true, arrayList, new TemplateParsingErrorLogger(logger, key), env);
                linkedHashMap.put(key, arrayList);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    private final void m123455d(String type, Map types, Set visited, Set processed, LinkedHashMap sorted) throws CyclicDependencyException {
        List listN;
        if (visited.contains(type)) {
            m123461k(CollectionsKt.m151137o1(visited), type);
            throw new KotlinNothingValueException();
        }
        if (processed.contains(type)) {
            return;
        }
        List list = (List) types.get(type);
        if (list != null) {
            listN = new ArrayList();
            for (Object obj : list) {
                if (types.containsKey((String) obj)) {
                    listN.add(obj);
                }
            }
        } else {
            listN = null;
        }
        if (listN != null && !listN.isEmpty()) {
            visited.add(type);
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                m123455d((String) it.next(), types, visited, processed, sorted);
            }
            visited.remove(type);
        }
        processed.add(type);
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        sorted.put(type, CollectionsKt.m151147t1(listN));
    }

    /* JADX INFO: renamed from: e */
    private final void m123456e(JSONObject json, boolean requireParent, List dependencies, ParsingErrorLogger logger, ParsingEnvironment env) throws JSONException {
        String strM123459h = requireParent ? m123459h(json, logger, env) : m123457f(json, logger, env);
        if (strM123459h != null) {
            dependencies.add(strM123459h);
        }
        Iterator<String> keys = json.keys();
        Intrinsics.m151743i(keys, "keys");
        while (keys.hasNext()) {
            String key = keys.next();
            Object obj = json.get(key);
            if (obj instanceof JSONObject) {
                Intrinsics.m151743i(key, "key");
                f135628a.m123456e((JSONObject) obj, false, dependencies, logger, env);
            }
        }
        Iterator<String> keys2 = json.keys();
        Intrinsics.m151743i(keys2, "keys");
        while (keys2.hasNext()) {
            String key2 = keys2.next();
            Object obj2 = json.get(key2);
            if (obj2 instanceof JSONArray) {
                Intrinsics.m151743i(key2, "key");
                JSONArray jSONArray = (JSONArray) obj2;
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj3 = jSONArray.get(i3);
                    if (obj3 instanceof JSONObject) {
                        f135628a.m123456e((JSONObject) obj3, false, dependencies, logger, env);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final String m123457f(JSONObject json, ParsingErrorLogger logger, ParsingEnvironment env) {
        return (String) JsonParserKt.m123396c(json, "type", new ValueValidator() { // from class: com.yandex.div.internal.parser.j
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return JsonTopologicalSorting.m123458g((String) obj);
            }
        }, logger, env);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m123458g(String it) {
        Intrinsics.m151744j(it, "it");
        return it.length() > 0;
    }

    /* JADX INFO: renamed from: h */
    private final String m123459h(JSONObject json, ParsingErrorLogger logger, ParsingEnvironment env) {
        return (String) JsonParserKt.m123394a(json, "type", new ValueValidator() { // from class: com.yandex.div.internal.parser.i
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return JsonTopologicalSorting.m123460i((String) obj);
            }
        }, logger, env);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m123460i(String it) {
        Intrinsics.m151744j(it, "it");
        return it.length() > 0;
    }

    /* JADX INFO: renamed from: k */
    private final Void m123461k(List visited, String type) throws CyclicDependencyException {
        StringBuilder sb = new StringBuilder();
        int size = visited.size();
        for (int iIndexOf = visited.indexOf(type); iIndexOf < size; iIndexOf++) {
            sb.append((String) visited.get(iIndexOf));
            sb.append(" -> ");
        }
        sb.append(type);
        String string = sb.toString();
        Intrinsics.m151743i(string, "output.toString()");
        throw new CyclicDependencyException(string);
    }

    /* JADX INFO: renamed from: j */
    public final Map m123462j(JSONObject json, ParsingErrorLogger logger, ParsingEnvironment env) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(env, "env");
        Map mapM123454c = m123454c(json, logger, env);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = mapM123454c.keySet().iterator();
        while (it.hasNext()) {
            m123455d((String) it.next(), mapM123454c, linkedHashSet, linkedHashSet2, linkedHashMap);
        }
        return linkedHashMap;
    }
}
