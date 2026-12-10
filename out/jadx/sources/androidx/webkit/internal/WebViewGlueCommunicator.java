package androidx.webkit.internal;

import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewGlueCommunicator {

    private static class LAZY_COMPAT_CONVERTER_HOLDER {

        /* JADX INFO: renamed from: a */
        static final WebkitToCompatConverter f48432a = new WebkitToCompatConverter(WebViewGlueCommunicator.m41568d().getWebkitToCompatConverter());
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class LAZY_FACTORY_HOLDER {

        /* JADX INFO: renamed from: a */
        static final WebViewProviderFactory f48433a = WebViewGlueCommunicator.m41565a();
    }

    /* JADX INFO: renamed from: a */
    static WebViewProviderFactory m41565a() {
        try {
            return new WebViewProviderFactoryAdapter((WebViewProviderFactoryBoundaryInterface) BoundaryInterfaceReflectionUtil.m163602a(WebViewProviderFactoryBoundaryInterface.class, m41566b()));
        } catch (ClassNotFoundException unused) {
            return new IncompatibleApkWebViewProviderFactory();
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    /* JADX INFO: renamed from: b */
    private static InvocationHandler m41566b() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, m41569e()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    /* JADX INFO: renamed from: c */
    public static WebkitToCompatConverter m41567c() {
        return LAZY_COMPAT_CONVERTER_HOLDER.f48432a;
    }

    /* JADX INFO: renamed from: d */
    public static WebViewProviderFactory m41568d() {
        return LAZY_FACTORY_HOLDER.f48433a;
    }

    /* JADX INFO: renamed from: e */
    public static ClassLoader m41569e() {
        return Build.VERSION.SDK_INT >= 28 ? ApiHelperForP.m41520b() : m41570f().getClass().getClassLoader();
    }

    /* JADX INFO: renamed from: f */
    private static Object m41570f() {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }
}
