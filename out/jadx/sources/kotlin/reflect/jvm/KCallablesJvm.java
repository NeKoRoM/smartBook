package kotlin.reflect.jvm;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.calls.Caller;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\",\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lkotlin/reflect/KCallable;", "", "value", "a", "(Lkotlin/reflect/KCallable;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KCallable;Z)V", "isAccessible", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
public final class KCallablesJvm {
    /* JADX INFO: renamed from: a */
    public static final boolean m151986a(KCallable kCallable) {
        Caller callerMo152076X;
        Intrinsics.m151744j(kCallable, "<this>");
        if (kCallable instanceof KMutableProperty) {
            KProperty kProperty = (KProperty) kCallable;
            Field fieldM151991b = ReflectJvmMapping.m151991b(kProperty);
            if (!(fieldM151991b != null ? fieldM151991b.isAccessible() : true)) {
                return false;
            }
            Method methodM151992c = ReflectJvmMapping.m151992c(kProperty);
            if (!(methodM151992c != null ? methodM151992c.isAccessible() : true)) {
                return false;
            }
            Method methodM151994e = ReflectJvmMapping.m151994e((KMutableProperty) kCallable);
            if (!(methodM151994e != null ? methodM151994e.isAccessible() : true)) {
                return false;
            }
        } else if (kCallable instanceof KProperty) {
            KProperty kProperty2 = (KProperty) kCallable;
            Field fieldM151991b2 = ReflectJvmMapping.m151991b(kProperty2);
            if (!(fieldM151991b2 != null ? fieldM151991b2.isAccessible() : true)) {
                return false;
            }
            Method methodM151992c2 = ReflectJvmMapping.m151992c(kProperty2);
            if (!(methodM151992c2 != null ? methodM151992c2.isAccessible() : true)) {
                return false;
            }
        } else if (kCallable instanceof KProperty.Getter) {
            Field fieldM151991b3 = ReflectJvmMapping.m151991b(((KProperty.Getter) kCallable).mo151937h());
            if (!(fieldM151991b3 != null ? fieldM151991b3.isAccessible() : true)) {
                return false;
            }
            Method methodM151993d = ReflectJvmMapping.m151993d((KFunction) kCallable);
            if (!(methodM151993d != null ? methodM151993d.isAccessible() : true)) {
                return false;
            }
        } else if (kCallable instanceof KMutableProperty.Setter) {
            Field fieldM151991b4 = ReflectJvmMapping.m151991b(((KMutableProperty.Setter) kCallable).mo151937h());
            if (!(fieldM151991b4 != null ? fieldM151991b4.isAccessible() : true)) {
                return false;
            }
            Method methodM151993d2 = ReflectJvmMapping.m151993d((KFunction) kCallable);
            if (!(methodM151993d2 != null ? methodM151993d2.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(kCallable instanceof KFunction)) {
                throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + ')');
            }
            KFunction kFunction = (KFunction) kCallable;
            Method methodM151993d3 = ReflectJvmMapping.m151993d(kFunction);
            if (!(methodM151993d3 != null ? methodM151993d3.isAccessible() : true)) {
                return false;
            }
            KCallableImpl kCallableImplM152280b = UtilKt.m152280b(kCallable);
            Member memberMo152301a = (kCallableImplM152280b == null || (callerMo152076X = kCallableImplM152280b.mo152076X()) == null) ? null : callerMo152076X.mo152301a();
            AccessibleObject accessibleObject = memberMo152301a instanceof AccessibleObject ? (AccessibleObject) memberMo152301a : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            Constructor constructorM151990a = ReflectJvmMapping.m151990a(kFunction);
            if (!(constructorM151990a != null ? constructorM151990a.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m151987b(KCallable kCallable, boolean z2) {
        Caller callerMo152076X;
        Intrinsics.m151744j(kCallable, "<this>");
        if (kCallable instanceof KMutableProperty) {
            KProperty kProperty = (KProperty) kCallable;
            Field fieldM151991b = ReflectJvmMapping.m151991b(kProperty);
            if (fieldM151991b != null) {
                fieldM151991b.setAccessible(z2);
            }
            Method methodM151992c = ReflectJvmMapping.m151992c(kProperty);
            if (methodM151992c != null) {
                methodM151992c.setAccessible(z2);
            }
            Method methodM151994e = ReflectJvmMapping.m151994e((KMutableProperty) kCallable);
            if (methodM151994e == null) {
                return;
            }
            methodM151994e.setAccessible(z2);
            return;
        }
        if (kCallable instanceof KProperty) {
            KProperty kProperty2 = (KProperty) kCallable;
            Field fieldM151991b2 = ReflectJvmMapping.m151991b(kProperty2);
            if (fieldM151991b2 != null) {
                fieldM151991b2.setAccessible(z2);
            }
            Method methodM151992c2 = ReflectJvmMapping.m151992c(kProperty2);
            if (methodM151992c2 == null) {
                return;
            }
            methodM151992c2.setAccessible(z2);
            return;
        }
        if (kCallable instanceof KProperty.Getter) {
            Field fieldM151991b3 = ReflectJvmMapping.m151991b(((KProperty.Getter) kCallable).mo151937h());
            if (fieldM151991b3 != null) {
                fieldM151991b3.setAccessible(z2);
            }
            Method methodM151993d = ReflectJvmMapping.m151993d((KFunction) kCallable);
            if (methodM151993d == null) {
                return;
            }
            methodM151993d.setAccessible(z2);
            return;
        }
        if (kCallable instanceof KMutableProperty.Setter) {
            Field fieldM151991b4 = ReflectJvmMapping.m151991b(((KMutableProperty.Setter) kCallable).mo151937h());
            if (fieldM151991b4 != null) {
                fieldM151991b4.setAccessible(z2);
            }
            Method methodM151993d2 = ReflectJvmMapping.m151993d((KFunction) kCallable);
            if (methodM151993d2 == null) {
                return;
            }
            methodM151993d2.setAccessible(z2);
            return;
        }
        if (!(kCallable instanceof KFunction)) {
            throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + ')');
        }
        KFunction kFunction = (KFunction) kCallable;
        Method methodM151993d3 = ReflectJvmMapping.m151993d(kFunction);
        if (methodM151993d3 != null) {
            methodM151993d3.setAccessible(z2);
        }
        KCallableImpl kCallableImplM152280b = UtilKt.m152280b(kCallable);
        Member memberMo152301a = (kCallableImplM152280b == null || (callerMo152076X = kCallableImplM152280b.mo152076X()) == null) ? null : callerMo152076X.mo152301a();
        AccessibleObject accessibleObject = memberMo152301a instanceof AccessibleObject ? (AccessibleObject) memberMo152301a : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        Constructor constructorM151990a = ReflectJvmMapping.m151990a(kFunction);
        if (constructorM151990a == null) {
            return;
        }
        constructorM151990a.setAccessible(z2);
    }
}
