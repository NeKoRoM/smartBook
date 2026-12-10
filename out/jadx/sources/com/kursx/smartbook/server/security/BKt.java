package com.kursx.smartbook.server.security;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.ReflectionKt;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lretrofit2/Retrofit;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "a", "(Lretrofit2/Retrofit;Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;)Lretrofit2/Retrofit;", "server_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BKt {
    /* JADX INFO: renamed from: a */
    public static final Retrofit m106511a(Retrofit retrofit, Context context, Preferences prefs) {
        Intrinsics.m151744j(retrofit, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        try {
            Signature signatureM106513a = C15349D.f114997a.m106513a(context);
            if (signatureM106513a != null) {
                Method[] methods = C15348A.class.getMethods();
                Intrinsics.m151743i(methods, "getMethods(...)");
                ArrayList arrayList = new ArrayList();
                for (Method method : methods) {
                    if (method.isVarArgs()) {
                        arrayList.add(method);
                    }
                }
                ((Method) arrayList.get(0)).invoke(C15348A.f114995a, new String[]{C15350F.f114998a.m106515b(signatureM106513a).toString()});
            }
        } catch (Throwable th) {
            try {
                LoggerKt.m108355b(th, C15351G.f115000a.m106518a(context));
            } catch (Throwable th2) {
                LoggerKt.m108356c(th2, null, 2, null);
            }
        }
        try {
            prefs.m104931C(SBKey.BACKEND_ID.f112574c, ReflectionKt.m108417b(Build.VERSION.SDK_INT, context));
        } catch (Throwable th3) {
            LoggerKt.m108356c(th3, null, 2, null);
        }
        return retrofit;
    }
}
