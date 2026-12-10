package com.mbridge.msdk.newreward.function.p305g;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.retention.BridgeParameter;
import com.mbridge.msdk.newreward.function.command.retention.ReportAnnotation;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.g.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C16781b {

    /* JADX INFO: renamed from: a */
    Handler f124945a;

    /* JADX INFO: renamed from: b */
    private WeakReference<Object> f124946b;

    /* JADX INFO: renamed from: c */
    private C16673e f124947c;

    /* JADX INFO: renamed from: d */
    private C16727c f124948d;

    public C16781b(Object obj, C16673e c16673e, C16727c c16727c) {
        HandlerThread handlerThread;
        this.f124946b = new WeakReference<>(obj);
        this.f124947c = c16673e;
        this.f124948d = c16727c;
        if (c16673e == null) {
            handlerThread = new HandlerThread("HandlerReportMessage");
            handlerThread.start();
        } else if (c16673e.m113682a() == null) {
            handlerThread = new HandlerThread("HandlerReportMessage");
            c16673e.m113686a(handlerThread);
            handlerThread.start();
        } else {
            handlerThread = c16673e.m113682a();
        }
        this.f124945a = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: a */
    private Map m114200a(Object obj, String str, Object[] objArr) {
        HashMap map = new HashMap();
        try {
            int length = objArr.length;
            Class<?>[] clsArr = new Class[length];
            for (int i3 = 0; i3 < length; i3++) {
                Object obj2 = objArr[i3];
                if (obj2 instanceof Integer) {
                    clsArr[i3] = Integer.TYPE;
                } else {
                    clsArr[i3] = obj2.getClass();
                }
            }
            Method method = obj.getClass().getMethod(str, clsArr);
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            for (int i4 = 0; i4 < parameterAnnotations.length; i4++) {
                int i5 = 0;
                while (true) {
                    Annotation[] annotationArr = parameterAnnotations[i4];
                    if (i5 < annotationArr.length) {
                        Annotation annotation = annotationArr[i5];
                        if (annotation instanceof BridgeParameter) {
                            String strKey = ((BridgeParameter) annotation).key();
                            Object obj3 = objArr[i4];
                            StringBuilder sb = new StringBuilder();
                            sb.append("ioc上报参数为：第");
                            int i6 = i4 + 1;
                            sb.append(i6);
                            sb.append("参数，第");
                            int i7 = i5 + 1;
                            sb.append(i7);
                            sb.append("个注解,Annotation.parametersKey=");
                            sb.append(strKey);
                            sb.append(", methodName->");
                            sb.append(method.getName());
                            C16489af.m112967b("HandlerReportMessage", sb.toString());
                            C16489af.m112967b("HandlerReportMessage", "ioc上报参数为：第" + i6 + "参数，第" + i7 + "个注解,Parameter.value=" + obj3);
                            map.put(strKey, obj3);
                        }
                        i5++;
                    }
                }
            }
            return map;
        } catch (Exception e3) {
            C16489af.m112967b("HandlerReportMessage", e3.getMessage());
            return map;
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114201a(C16781b c16781b, Object obj, Method method, Object[] objArr) throws NoSuchMethodException {
        ReportAnnotation.MethodInfo methodInfo;
        if (c16781b.f124948d != null && method.isAnnotationPresent(ReportAnnotation.MethodInfo.class)) {
            if (((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) || (methodInfo = (ReportAnnotation.MethodInfo) method.getAnnotation(ReportAnnotation.MethodInfo.class)) == null) {
                return;
            }
            String strKey = methodInfo.key();
            String strReportType = methodInfo.reportType();
            strReportType.hashCode();
            Map<String, String> mapM114200a = null;
            switch (strReportType) {
                case "1":
                    boolean zIsParameter = methodInfo.isParameter();
                    if (zIsParameter && c16781b.f124946b.get() != null) {
                        mapM114200a = c16781b.m114200a(c16781b.f124946b.get(), method.getName(), objArr);
                    }
                    C16489af.m112967b("HandlerReportMessage", "开始上报，方法名：" + method.getName() + ", isParameter-->" + zIsParameter + ",BuildType-->1");
                    C16727c c16727c = c16781b.f124948d;
                    c16727c.m114001a(c16727c.m113995a("adapter_model", c16781b.f124947c, "metrics_data", mapM114200a, "metrics_report_key", strKey), "ReportReceiver");
                    break;
                case "2":
                    try {
                        String strClassName = methodInfo.className();
                        String strMethodName = methodInfo.methodName();
                        C16783d[] c16783dArrM114206a = c16781b.f124947c.m113717c().m114206a();
                        if (!TextUtils.isEmpty(strClassName) && !TextUtils.isEmpty(strMethodName) && c16783dArrM114206a != null && c16783dArrM114206a.length != 0) {
                            for (C16783d c16783d : c16783dArrM114206a) {
                                if (c16783d.m114207a().equals(strClassName) && c16783d.m114208b().equals(strMethodName)) {
                                    String strM114209c = c16783d.m114209c();
                                    if (!TextUtils.isEmpty(strM114209c)) {
                                        C16727c c16727c2 = c16781b.f124948d;
                                        c16727c2.m114001a(c16727c2.m113995a("adapter_model", c16781b.f124947c, "metrics_report_key", strM114209c), "ReportReceiver");
                                    }
                                }
                            }
                        }
                        break;
                    } catch (Exception e3) {
                        C16489af.m112967b("HandlerReportMessage", e3.getMessage());
                        return;
                    }
                    break;
                case "3":
                    C16489af.m112967b("HandlerReportMessage", "开始上报，方法名：" + method.getName() + ",BuildType-->3");
                    String str = (String) objArr[0];
                    if (str.equals("onCreate")) {
                        str = "2000129";
                    }
                    if (str.equals("onDestroy")) {
                        str = "2000151";
                    }
                    try {
                        if (methodInfo.isParameter() && c16781b.f124946b.get() != null && objArr.length > 1) {
                            Object obj2 = objArr[1];
                            if (obj2 instanceof C16458e) {
                                mapM114200a = ((C16458e) obj2).m112756a();
                            }
                        }
                        break;
                    } catch (Exception e4) {
                        if (MBridgeConstans.DEBUG) {
                            e4.printStackTrace();
                        }
                    }
                    C16727c c16727c3 = c16781b.f124948d;
                    c16727c3.m114001a(c16727c3.m113995a("adapter_model", c16781b.f124947c, "metrics_data", mapM114200a, "metrics_report_key", str), "ReportReceiver");
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114202a(final Object obj, final Method method, final Object[] objArr) {
        CampaignEx campaignEx;
        Handler handler = this.f124945a;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.mbridge.msdk.newreward.function.g.b.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C16781b.m114201a(C16781b.this, obj, method, objArr);
                } catch (NoSuchMethodException e3) {
                    C16489af.m112967b("HandlerReportMessage", e3.getMessage());
                }
            }
        });
        try {
            C16673e c16673e = this.f124947c;
            if (c16673e != null && c16673e.m113659D() != null && this.f124947c.m113659D().m114133a() != null && !this.f124947c.m113659D().m114133a().isEmpty()) {
                List<CampaignEx> listM114133a = this.f124947c.m113659D().m114133a();
                if (listM114133a.isEmpty() || (campaignEx = listM114133a.get(0)) == null || !campaignEx.isActiveOm()) {
                    return;
                }
                C16727c c16727c = this.f124948d;
                C16673e c16673e2 = this.f124947c;
                WeakReference<Object> weakReference = this.f124946b;
                c16727c.m114001a(c16727c.m113995a("adapter_model", c16673e2, "methodName", method, "methodRep", obj, "args", objArr, "target", weakReference == null ? null : weakReference.get()), "OMSDKReceiver");
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
