package com.yandex.div.core.util.mask;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div2.PhoneMasks;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskKey;", "a", "Ljava/util/List;", "()Ljava/util/List;", "DEFAULT_DECODING_MASK_KEY", "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", "()Lcom/yandex/div/core/util/mask/BaseInputMask$MaskData;", "DEFAULT_MASK_DATA", "", "c", "(Ljava/lang/String;)Ljava/lang/String;", "phoneMaskPattern", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class PhoneInputMaskKt {

    /* JADX INFO: renamed from: a */
    private static final List f132435a;

    /* JADX INFO: renamed from: b */
    private static final BaseInputMask.MaskData f132436b;

    static {
        List listE = CollectionsKt.m151033e(new BaseInputMask.MaskKey('0', "\\d", '_'));
        f132435a = listE;
        f132436b = new BaseInputMask.MaskData(m120876c(""), listE, false);
    }

    /* JADX INFO: renamed from: a */
    public static final List m120874a() {
        return f132435a;
    }

    /* JADX INFO: renamed from: b */
    public static final BaseInputMask.MaskData m120875b() {
        return f132436b;
    }

    /* JADX INFO: renamed from: c */
    public static final String m120876c(String str) throws JSONException {
        Intrinsics.m151744j(str, "<this>");
        if (StringsKt.m158041n0(str)) {
            return "000000000000000";
        }
        JSONObject jSONObjectM129793a = PhoneMasks.INSTANCE.m129793a();
        int i3 = 0;
        while (!jSONObjectM129793a.has("value")) {
            String str2 = "*";
            if (i3 >= str.length()) {
                Object obj = jSONObjectM129793a.get("*");
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type org.json.JSONObject");
                jSONObjectM129793a = (JSONObject) obj;
                break;
            }
            int i4 = i3 + 1;
            String strValueOf = String.valueOf(str.charAt(i3));
            if (jSONObjectM129793a.has(strValueOf)) {
                str2 = strValueOf;
            }
            Object obj2 = jSONObjectM129793a.get(str2);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type org.json.JSONObject");
            jSONObjectM129793a = (JSONObject) obj2;
            i3 = i4;
        }
        return jSONObjectM129793a.getString("value") + "00";
    }
}
