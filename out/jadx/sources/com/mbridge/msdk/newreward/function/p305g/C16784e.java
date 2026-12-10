package com.mbridge.msdk.newreward.function.p305g;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.g.e */
/* JADX INFO: loaded from: classes.dex */
public final class C16784e implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    C16781b f124959a;

    /* JADX INFO: renamed from: b */
    private Object f124960b;

    public C16784e(Object obj, C16673e c16673e, C16727c c16727c) {
        this.f124960b = obj;
        try {
            this.f124959a = new C16781b(obj, c16673e, c16727c);
        } catch (Exception unused) {
            if (c16673e.m113682a() != null) {
                c16673e.m113682a().quitSafely();
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Object objInvoke;
        try {
            objInvoke = method.invoke(this.f124960b, objArr);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            objInvoke = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C16781b c16781b = this.f124959a;
        if (c16781b == null) {
            return objInvoke;
        }
        c16781b.m114202a(objInvoke, method, objArr);
        C16489af.m112967b("ReportHandler", "方法名：" + method.getName() + " 耗时为：" + String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return objInvoke;
    }
}
