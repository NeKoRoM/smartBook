package com.unity3d.ads.core.extensions;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004¨\u0006\u0005"}, m150671d2 = {"toBuiltInMap", "", "", "", "Lorg/json/JSONObject;", "unity-ads_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class JSONObjectExtensionsKt {
    /* JADX WARN: Code duplicated, block: B:12:0x004d  */
    @NotNull
    public static final Map<String, Object> toBuiltInMap(@NotNull JSONObject jSONObject) {
        Intrinsics.m151744j(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.m151743i(itKeys, "keys()");
        Sequence sequenceC = SequencesKt.m157779c(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceC) {
            Object objOpt = jSONObject.opt((String) obj);
            if (objOpt != null) {
                Intrinsics.m151743i(objOpt, "opt(value)");
                if (Intrinsics.m151739e(String.valueOf(objOpt), "undefined") || Intrinsics.m151739e(String.valueOf(objOpt), "null")) {
                    objOpt = null;
                }
            } else {
                objOpt = null;
            }
            linkedHashMap.put(obj, objOpt);
        }
        return linkedHashMap;
    }
}
