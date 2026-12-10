package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.p346my.target.common.MyTargetConfig;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.f2 */
/* JADX INFO: loaded from: classes14.dex */
public class C17788f2 extends AbstractC17987q1 {

    /* JADX INFO: renamed from: a */
    public Map f128094a;

    /* JADX INFO: renamed from: a */
    public synchronized Map m116751a(MyTargetConfig myTargetConfig, final Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117087a("HuaweiOAIdDataProvider: You must not call collectData method from main thread");
            return new HashMap();
        }
        if (this.f128094a != null) {
            return new HashMap(this.f128094a);
        }
        this.f128094a = new HashMap();
        C17702a8 c17702a8M116432a = C17702a8.m116432a(context);
        try {
            Class.forName("com.huawei.hms.ads.identifier.AdvertisingIdClient");
            String strM116445e = c17702a8M116432a.m116445e();
            String strM116443d = c17702a8M116432a.m116443d();
            if (TextUtils.isEmpty(strM116445e)) {
                m116752a(context);
            } else {
                this.f128094a.put(CommonUrlParts.HUAWEI_OAID, strM116445e);
                this.f128094a.put("oaid_tracking_enabled", strM116443d);
                AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.zb
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f129675b.m116752a(context);
                    }
                });
            }
            return new HashMap(this.f128094a);
        } catch (Throwable unused) {
            c17702a8M116432a.m116444d(null);
            c17702a8M116432a.m116446e(null);
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void m116752a(Context context) {
        String str;
        Object objInvoke;
        String str2;
        String str3 = null;
        try {
            Class<?> cls = Class.forName("com.huawei.hms.ads.identifier.AdvertisingIdClient");
            AbstractC17864ja.m117087a("HuaweiOAIdDataProvider: Send huawei AId");
            Method method = cls.getMethod("getAdvertisingIdInfo", Context.class);
            if (method == null || (objInvoke = method.invoke(null, context)) == null) {
                str = null;
            } else {
                Method method2 = objInvoke.getClass().getMethod("getId", null);
                if (method2 != null) {
                    str2 = (String) method2.invoke(objInvoke, null);
                    try {
                        AbstractC17864ja.m117087a("HuaweiOAIdDataProvider: Huawei AId - " + str2);
                    } catch (Throwable unused) {
                    }
                } else {
                    str2 = null;
                }
                Method method3 = objInvoke.getClass().getMethod(C14170v8.i.f104227M, null);
                if (method3 != null) {
                    Boolean bool = (Boolean) method3.invoke(objInvoke, null);
                    str3 = (!bool.booleanValue() ? 1 : 0) + "";
                    StringBuilder sb = new StringBuilder();
                    sb.append("HuaweiOAIdDataProvider: Huawei ad tracking enabled - ");
                    sb.append(!bool.booleanValue());
                    AbstractC17864ja.m117087a(sb.toString());
                }
                str = str3;
                str3 = str2;
            }
        } catch (Throwable unused2) {
        }
        synchronized (this) {
            try {
                if (str3 == null) {
                    this.f128094a.remove(CommonUrlParts.HUAWEI_OAID);
                } else {
                    this.f128094a.put(CommonUrlParts.HUAWEI_OAID, str3);
                }
                if (str == null) {
                    this.f128094a.remove("oaid_tracking_enabled");
                } else {
                    this.f128094a.put("oaid_tracking_enabled", str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C17702a8.m116432a(context).m116444d(str3);
        C17702a8.m116432a(context).m116446e(str);
    }
}
