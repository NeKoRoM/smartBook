package com.yandex.div.evaluable.function;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.evaluable.EvaluableExceptionKt;
import com.yandex.div.evaluable.EvaluableType;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.evaluable.types.Url;
import java.math.BigDecimal;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\r\u0010\f\u001a%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m150671d2 = {"", "Lcom/yandex/div/evaluable/types/Color;", "h", "(Ljava/lang/String;)Lcom/yandex/div/evaluable/types/Color;", "Lcom/yandex/div/evaluable/types/Url;", "i", "(Ljava/lang/String;)Ljava/lang/String;", C14170v8.f.f104064b, "", "", "args", "f", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", "g", "", "e", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/yandex/div/evaluable/EvaluableType;", "expected", "actual", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;Ljava/util/List;Lcom/yandex/div/evaluable/EvaluableType;Ljava/lang/Object;)V", PglCryptUtils.KEY_MESSAGE, "", "j", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/Void;", "div-evaluable"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ArrayFunctionsKt {
    /* JADX INFO: renamed from: e */
    private static final void m122954e(String str, List list) {
        Object obj = list.get(0);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type org.json.JSONArray");
        int length = ((JSONArray) obj).length();
        Object obj2 = list.get(1);
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) obj2).longValue();
        if (jLongValue < length) {
            return;
        }
        m122959j(str, list, "Requested index (" + jLongValue + ") out of bounds array size (" + length + ").");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Object m122955f(String str, List list) throws JSONException {
        m122954e(str, list);
        Object obj = list.get(0);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type org.json.JSONArray");
        Object obj2 = list.get(1);
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Long");
        Object obj3 = ((JSONArray) obj).get((int) ((Long) obj2).longValue());
        Intrinsics.m151743i(obj3, "array.get(index.toInt())");
        return obj3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Object m122956g(String str, List list) {
        Object objM150685b;
        try {
            Result.Companion companion = Result.INSTANCE;
            m122954e(str, list);
            Object obj = list.get(0);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type org.json.JSONArray");
            Object obj2 = list.get(1);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Long");
            objM150685b = Result.m150685b(((JSONArray) obj).get((int) ((Long) obj2).longValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            return null;
        }
        return objM150685b;
    }

    /* JADX INFO: renamed from: h */
    public static final Color m122957h(String str) {
        Object objM150685b;
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Color.m123105c(Color.INSTANCE.m123115b(str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return (Color) (Result.m150690g(objM150685b) ? null : objM150685b);
    }

    /* JADX INFO: renamed from: i */
    public static final String m122958i(String str) {
        Object objM150685b;
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Url.m123123a(Url.INSTANCE.m123131a(str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        Url url = (Url) objM150685b;
        if (url != null) {
            return url.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Void m122959j(String str, List list, String str2) {
        EvaluableExceptionKt.m122888e(CollectionsKt.m151091E0(list.subList(1, list.size()), null, str + "(<array>, ", ")", 0, null, new Function1<Object, CharSequence>() { // from class: com.yandex.div.evaluable.function.ArrayFunctionsKt$throwException$signature$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return EvaluableExceptionKt.m122892i(it);
            }
        }, 25, null), str2, null, 4, null);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m122960k(String str, List list, EvaluableType evaluableType, Object obj) {
        String simpleName;
        if (obj instanceof Integer ? true : obj instanceof Double ? true : obj instanceof BigDecimal) {
            simpleName = "Number";
        } else if (obj instanceof JSONObject) {
            simpleName = "Dict";
        } else {
            simpleName = obj instanceof JSONArray ? "Array" : obj.getClass().getSimpleName();
        }
        m122959j(str, list, "Incorrect value type: expected " + evaluableType.getTypeName() + ", got " + simpleName + '.');
        throw new KotlinNothingValueException();
    }
}
