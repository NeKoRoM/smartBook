package com.json;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sj, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0000\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u001a$\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lorg/json/JSONObject;", "lhs", "rhs", "", "a", "Lorg/json/JSONArray;", "", "depth", "", "I", "DEPTH_LIMIT", "mediationsdk_release"}, m150672k = 2, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C28435sj {

    /* JADX INFO: renamed from: a */
    private static final int f103574a = 100;

    /* JADX INFO: renamed from: a */
    private static final boolean m98240a(Object obj, Object obj2, int i3) {
        if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
            return m98244a((JSONObject) obj, (JSONObject) obj2, i3 + 1);
        }
        if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
            return m98242a((JSONArray) obj, (JSONArray) obj2, i3 + 1);
        }
        if ((obj instanceof Number) && (obj2 instanceof Number)) {
            return ((Number) obj).doubleValue() == ((Number) obj2).doubleValue();
        }
        return Intrinsics.m151739e(obj, obj2);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m98241a(@NotNull JSONArray lhs, @NotNull JSONArray rhs) {
        Intrinsics.m151744j(lhs, "lhs");
        Intrinsics.m151744j(rhs, "rhs");
        return m98242a(lhs, rhs, 0);
    }

    /* JADX INFO: renamed from: a */
    private static final boolean m98242a(JSONArray jSONArray, JSONArray jSONArray2, int i3) {
        if (jSONArray == jSONArray2) {
            return true;
        }
        if (jSONArray.length() != jSONArray2.length() || i3 > 100) {
            return false;
        }
        Iterable iterableU = RangesKt.m151920u(0, jSONArray.length());
        if ((iterableU instanceof Collection) && ((Collection) iterableU).isEmpty()) {
            return true;
        }
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            int iMo2657a = ((IntIterator) it).mo2657a();
            if (!m98240a(jSONArray.get(iMo2657a), jSONArray2.get(iMo2657a), i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m98243a(@NotNull JSONObject lhs, @NotNull JSONObject rhs) {
        Intrinsics.m151744j(lhs, "lhs");
        Intrinsics.m151744j(rhs, "rhs");
        return m98244a(lhs, rhs, 0);
    }

    /* JADX INFO: renamed from: a */
    private static final boolean m98244a(JSONObject jSONObject, JSONObject jSONObject2, int i3) {
        if (jSONObject == jSONObject2) {
            return true;
        }
        if (jSONObject.length() != jSONObject2.length() || i3 > 100) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.m151743i(itKeys, "lhs.keys()");
        for (String str : SequencesKt.m157779c(itKeys)) {
            if (!jSONObject2.has(str) || !m98240a(jSONObject.get(str), jSONObject2.get(str), i3)) {
                return false;
            }
        }
        return true;
    }
}
