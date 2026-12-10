package com.kursx.smartbook.shared;

import android.content.Context;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"", ServiceProvider.NAMED_SDK, "Landroid/content/Context;", "context", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILandroid/content/Context;)Ljava/lang/String;", "", "sign", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILandroid/content/Context;)Ljava/lang/Object;", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "flag", "c", "(ILandroid/content/Context;Ljava/lang/String;I)Ljava/lang/Object;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReflectionKt {
    /* JADX INFO: renamed from: a */
    private static final Object m108416a(Object obj) throws IllegalAccessException, InvocationTargetException {
        Class<?> cls = obj.getClass();
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        Object objInvoke = cls.getMethod(aSCIISecrets.m108154w(), null).invoke(obj, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
        Object objInvoke2 = Class.forName(aSCIISecrets.m108135d()).getMethod(aSCIISecrets.m108139h(), String.class).invoke(null, aSCIISecrets.m108131A());
        Object objInvoke3 = objInvoke2.getClass().getMethod(aSCIISecrets.m108137f(), InputStream.class).invoke(objInvoke2, new ByteArrayInputStream((byte[]) objInvoke));
        Object objInvoke4 = objInvoke3.getClass().getMethod(aSCIISecrets.m108142k(), null).invoke(objInvoke3, null);
        Intrinsics.m151741g(objInvoke4);
        return objInvoke4;
    }

    /* JADX INFO: renamed from: b */
    public static final String m108417b(int i3, Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Intrinsics.m151744j(context, "context");
        Object objM108419d = m108419d(i3, context);
        Intrinsics.m151741g(objM108419d);
        return StringExtensionsKt.m108766e(m108416a(objM108419d).toString());
    }

    /* JADX INFO: renamed from: c */
    private static final Object m108418c(int i3, Context context, String str, int i4) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = context.getClass();
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        Method method = cls.getMethod(aSCIISecrets.m108141j(), null);
        Class<?> cls2 = Class.forName(aSCIISecrets.m108146o());
        Method method2 = i3 >= 33 ? cls2.getMethod(aSCIISecrets.m108140i(), String.class, Class.forName(aSCIISecrets.m108145n())) : cls2.getMethod(aSCIISecrets.m108140i(), String.class, Integer.TYPE);
        if (i3 >= 33) {
            Object objInvoke = method2.invoke(method.invoke(context, null), str, Class.forName(aSCIISecrets.m108145n()).getDeclaredMethod(aSCIISecrets.m108144m(), Long.TYPE).invoke(null, Long.valueOf(i4)));
            Intrinsics.m151741g(objInvoke);
            return objInvoke;
        }
        Object objInvoke2 = method2.invoke(method.invoke(context, null), str, Integer.valueOf(i4));
        Intrinsics.m151741g(objInvoke2);
        return objInvoke2;
    }

    /* JADX INFO: renamed from: d */
    private static final Object m108419d(int i3, Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Object objM150685b;
        Object[] objArr;
        if (i3 >= 28) {
            ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
            Object objM108418c = m108418c(i3, context, aSCIISecrets.m108147p(), 134217728);
            Object obj = objM108418c.getClass().getField(aSCIISecrets.m108151t()).get(objM108418c);
            Object objInvoke = obj.getClass().getMethod(aSCIISecrets.m108138g(), null).invoke(obj, null);
            Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            objArr = (Object[]) objInvoke;
        } else {
            try {
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                ASCIISecrets aSCIISecrets2 = ASCIISecrets.f117213a;
                Object objM108418c2 = m108418c(i3, context, aSCIISecrets2.m108147p(), 64);
                Object obj2 = objM108418c2.getClass().getField(aSCIISecrets2.m108150s()).get(objM108418c2);
                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.Array<*>");
                objM150685b = kotlin.Result.m150685b((Object[]) obj2);
            } catch (Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                objM150685b = kotlin.Result.m150685b(kotlin.ResultKt.m150694a(th));
            }
            if (kotlin.Result.m150690g(objM150685b)) {
                objM150685b = null;
            }
            objArr = (Object[]) objM150685b;
        }
        if (objArr != null) {
            return ArraysKt.m150996q0(objArr);
        }
        return null;
    }
}
