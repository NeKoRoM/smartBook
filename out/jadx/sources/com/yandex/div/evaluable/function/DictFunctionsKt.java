package com.yandex.div.evaluable.function;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.yandex.div.evaluable.EvaluableExceptionKt;
import com.yandex.div.evaluable.EvaluableType;
import java.math.BigDecimal;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\n\u001a1\u0010\u0015\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"", C14170v8.f.f104064b, "", "", "args", "e", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "propName", "", "i", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/Void;", "Lcom/yandex/div/evaluable/EvaluableType;", "expected", "actual", "j", "(Ljava/lang/String;Ljava/util/List;Lcom/yandex/div/evaluable/EvaluableType;Ljava/lang/Object;)Ljava/lang/Void;", PglCryptUtils.KEY_MESSAGE, "h", "fallback", "", "defaultFallback", "f", "(Ljava/util/List;Ljava/lang/Object;Z)Ljava/lang/Object;", "div-evaluable"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DictFunctionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Object m122982e(String str, List list) {
        Object objM150685b;
        Object objM150685b2;
        JSONObject jSONObject = (JSONObject) CollectionsKt.m151148u0(list);
        int size = list.size() - 1;
        for (int i3 = 1; i3 < size; i3++) {
            Object obj = list.get(i3);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.m151741g(jSONObject);
                Object objOpt = jSONObject.opt(str2);
                jSONObject = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                objM150685b2 = Result.m150685b(Unit.f175455a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b2 = Result.m150685b(ResultKt.m150694a(th));
            }
            if (Result.m150688e(objM150685b2) != null) {
                m122986i(str, list, str2);
                throw new KotlinNothingValueException();
            }
        }
        Object objG0 = CollectionsKt.m151093G0(list);
        Intrinsics.m151742h(objG0, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) objG0;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Intrinsics.m151741g(jSONObject);
            objM150685b = Result.m150685b(jSONObject.get(str3));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th2));
        }
        if (Result.m150688e(objM150685b) == null) {
            Intrinsics.m151743i(objM150685b, "runCatching { dict!!.get…me, args, propName)\n    }");
            return objM150685b;
        }
        m122986i(str, list, str3);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Object m122983f(List list, Object obj, boolean z2) {
        int i3 = !z2 ? 1 : 0;
        Object obj2 = list.get(i3);
        JSONObject jSONObjectOptJSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
        if (jSONObjectOptJSONObject == null) {
            return obj;
        }
        int size = list.size() - 1;
        for (int i4 = i3 + 1; i4 < size; i4++) {
            Object obj3 = list.get(i4);
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.String");
            jSONObjectOptJSONObject = jSONObjectOptJSONObject.optJSONObject((String) obj3);
            if (jSONObjectOptJSONObject == null) {
                return obj;
            }
        }
        Object objG0 = CollectionsKt.m151093G0(list);
        Intrinsics.m151742h(objG0, "null cannot be cast to non-null type kotlin.String");
        return jSONObjectOptJSONObject.opt((String) objG0);
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ Object m122984g(List list, Object obj, boolean z2, int i3, Object obj2) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return m122983f(list, obj, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Void m122985h(String str, List list, String str2) {
        EvaluableExceptionKt.m122888e(CollectionsKt.m151091E0(list.subList(1, list.size()), null, str + "(<dict>, ", ")", 0, null, new Function1<Object, CharSequence>() { // from class: com.yandex.div.evaluable.function.DictFunctionsKt$throwException$signature$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return EvaluableExceptionKt.m122892i(it);
            }
        }, 25, null), str2, null, 4, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: i */
    private static final Void m122986i(String str, List list, String str2) {
        m122985h(str, list, "Missing property \"" + str2 + "\" in the dict.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Void m122987j(String str, List list, EvaluableType evaluableType, Object obj) {
        String simpleName;
        if (obj instanceof Integer ? true : obj instanceof Double ? true : obj instanceof BigDecimal) {
            simpleName = "Number";
        } else if (obj instanceof JSONObject) {
            simpleName = "Dict";
        } else {
            simpleName = obj instanceof JSONArray ? "Array" : obj.getClass().getSimpleName();
        }
        m122985h(str, list, "Incorrect value type: expected " + evaluableType.getTypeName() + ", got " + simpleName + '.');
        throw new KotlinNothingValueException();
    }
}
