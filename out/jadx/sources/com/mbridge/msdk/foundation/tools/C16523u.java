package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.C16466i;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.u */
/* JADX INFO: loaded from: classes2.dex */
public class C16523u {
    public static void mia(Context context, String str) {
        String str2 = null;
        try {
            Object objInvoke = context.getClass().getMethod(C16528z.m113184a("HF5TNFK/J75/JczQhFKsJr5B"), null).invoke(context, null);
            if (objInvoke != null) {
                Method method = objInvoke.getClass().getMethod(C16528z.m113184a("HF5T5dQMHN=="), Uri.class);
                StringBuilder sb = new StringBuilder();
                sb.append(C16528z.m113184a("DFK/J75/JaEXWFfXYZPsD+utH7j/DkP3hrKuHoP7hrQQYrxNhrKFLkxQhl==ybfXJ+zUHnT="));
                if (TextUtils.isEmpty(str)) {
                    str = C16528z.m113184a("n+xg");
                }
                sb.append(str);
                str2 = (String) method.invoke(objInvoke, Uri.parse(sb.toString()));
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("MiaUtil", th.getMessage());
            }
        }
        C16466i.m112833b(str2);
    }
}
