package retrofit2;

import android.annotation.TargetApi;
import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes4.dex */
class Reflection {

    /* JADX INFO: loaded from: classes9.dex */
    @TargetApi(24)
    @IgnoreJRERequirement
    static final class Android24 extends Reflection {
        Android24() {
        }

        @Override // retrofit2.Reflection
        /* JADX INFO: renamed from: b */
        Object mo165488b(Method method, Class cls, Object obj, Object[] objArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                return DefaultMethodSupport.m165453a(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }

        @Override // retrofit2.Reflection
        /* JADX INFO: renamed from: c */
        boolean mo165489c(Method method) {
            return method.isDefault();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @IgnoreJRERequirement
    static class Java8 extends Reflection {
        Java8() {
        }

        @Override // retrofit2.Reflection
        /* JADX INFO: renamed from: a */
        String mo165487a(Method method, int i3) {
            Parameter parameter = method.getParameters()[i3];
            if (!parameter.isNamePresent()) {
                return super.mo165487a(method, i3);
            }
            return "parameter '" + parameter.getName() + '\'';
        }

        @Override // retrofit2.Reflection
        /* JADX INFO: renamed from: b */
        Object mo165488b(Method method, Class cls, Object obj, Object[] objArr) {
            return DefaultMethodSupport.m165453a(method, cls, obj, objArr);
        }

        @Override // retrofit2.Reflection
        /* JADX INFO: renamed from: c */
        boolean mo165489c(Method method) {
            return method.isDefault();
        }
    }

    Reflection() {
    }

    /* JADX INFO: renamed from: a */
    String mo165487a(Method method, int i3) {
        return "parameter #" + (i3 + 1);
    }

    /* JADX INFO: renamed from: b */
    Object mo165488b(Method method, Class cls, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: c */
    boolean mo165489c(Method method) {
        return false;
    }
}
