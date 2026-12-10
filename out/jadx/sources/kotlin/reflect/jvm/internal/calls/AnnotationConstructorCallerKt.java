package kotlin.reflect.jvm.internal.calls;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00000\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u0016\u0010\u0016\u001a\u00020\u0005\"\b\b\u0000\u0010\r*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u0017\u001a\u00020\u0007\"\b\b\u0000\u0010\r*\u00020\u00008\nX\u008a\u0084\u0002"}, m150671d2 = {"", "Ljava/lang/Class;", "expectedType", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "", "index", "", "name", "expectedJvmType", "", "j", "(ILjava/lang/String;Ljava/lang/Class;)Ljava/lang/Void;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "annotationClass", "", "values", "", "Ljava/lang/reflect/Method;", "methods", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "hashCode", "toString", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnnotationConstructorCallerKt {
    /* JADX INFO: renamed from: d */
    public static final Object m152310d(final Class annotationClass, final Map values, final List methods) {
        Intrinsics.m151744j(annotationClass, "annotationClass");
        Intrinsics.m151744j(values, "values");
        Intrinsics.m151744j(methods, "methods");
        final Lazy lazyB = LazyKt.m150666b(new Function0<Integer>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                int iHashCode;
                int iHashCode2 = 0;
                for (Map.Entry entry : values.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof boolean[]) {
                        iHashCode = Arrays.hashCode((boolean[]) value);
                    } else if (value instanceof char[]) {
                        iHashCode = Arrays.hashCode((char[]) value);
                    } else if (value instanceof byte[]) {
                        iHashCode = Arrays.hashCode((byte[]) value);
                    } else if (value instanceof short[]) {
                        iHashCode = Arrays.hashCode((short[]) value);
                    } else if (value instanceof int[]) {
                        iHashCode = Arrays.hashCode((int[]) value);
                    } else if (value instanceof float[]) {
                        iHashCode = Arrays.hashCode((float[]) value);
                    } else if (value instanceof long[]) {
                        iHashCode = Arrays.hashCode((long[]) value);
                    } else if (value instanceof double[]) {
                        iHashCode = Arrays.hashCode((double[]) value);
                    } else {
                        iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
                    }
                    iHashCode2 += iHashCode ^ (str.hashCode() * 127);
                }
                return Integer.valueOf(iHashCode2);
            }
        });
        final Lazy lazyB2 = LazyKt.m150666b(new Function0<String>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$toString$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() throws IOException {
                Class cls = annotationClass;
                Map map = values;
                StringBuilder sb = new StringBuilder();
                sb.append('@');
                sb.append(cls.getCanonicalName());
                CollectionsKt___CollectionsKt.m151088B0(map.entrySet(), sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : ", ", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : "(", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? ")" : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : new Function1<Map.Entry<? extends String, ? extends Object>, CharSequence>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$toString$2$1$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final CharSequence invoke(Map.Entry entry) {
                        String string;
                        Intrinsics.m151744j(entry, "entry");
                        String str = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof boolean[]) {
                            string = Arrays.toString((boolean[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof char[]) {
                            string = Arrays.toString((char[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof byte[]) {
                            string = Arrays.toString((byte[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof short[]) {
                            string = Arrays.toString((short[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof int[]) {
                            string = Arrays.toString((int[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof float[]) {
                            string = Arrays.toString((float[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof long[]) {
                            string = Arrays.toString((long[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof double[]) {
                            string = Arrays.toString((double[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else if (value instanceof Object[]) {
                            string = Arrays.toString((Object[]) value);
                            Intrinsics.m151743i(string, "toString(this)");
                        } else {
                            string = value.toString();
                        }
                        return str + C13832nb.f102278T + string;
                    }
                });
                String string = sb.toString();
                Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
        });
        Object objNewProxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new InvocationHandler(annotationClass, values, lazyB2, lazyB, methods) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$0

            /* JADX INFO: renamed from: a */
            private final Class f176378a;

            /* JADX INFO: renamed from: b */
            private final Map f176379b;

            /* JADX INFO: renamed from: c */
            private final Lazy f176380c;

            /* JADX INFO: renamed from: d */
            private final Lazy f176381d;

            /* JADX INFO: renamed from: e */
            private final List f176382e;

            {
                this.f176378a = annotationClass;
                this.f176379b = values;
                this.f176380c = lazyB2;
                this.f176381d = lazyB;
                this.f176382e = methods;
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                return AnnotationConstructorCallerKt.m152315i(this.f176378a, this.f176379b, this.f176380c, this.f176381d, this.f176382e, obj, method, objArr);
            }
        });
        Intrinsics.m151742h(objNewProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return objNewProxyInstance;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m152311e(Class cls, Map map, List list, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list = arrayList;
        }
        return m152310d(cls, map, list);
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m152312f(Class cls, List list, Map map, Object obj) throws IllegalAccessException, InvocationTargetException {
        boolean zM151739e;
        boolean z2;
        KClass kClassM151689a;
        Annotation annotation = obj instanceof Annotation ? (Annotation) obj : null;
        if (!Intrinsics.m151739e((annotation == null || (kClassM151689a = JvmClassMappingKt.m151689a(annotation)) == null) ? null : JvmClassMappingKt.m151690b(kClassM151689a), cls)) {
            return false;
        }
        List<Method> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z2 = true;
        } else {
            for (Method method : list2) {
                Object obj2 = map.get(method.getName());
                Object objInvoke = method.invoke(obj, null);
                if (obj2 instanceof boolean[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                    zM151739e = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                } else if (obj2 instanceof char[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                    zM151739e = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                } else if (obj2 instanceof byte[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                    zM151739e = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                } else if (obj2 instanceof short[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                    zM151739e = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                } else if (obj2 instanceof int[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                    zM151739e = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                } else if (obj2 instanceof float[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                    zM151739e = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                } else if (obj2 instanceof long[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                    zM151739e = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                } else if (obj2 instanceof double[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                    zM151739e = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                } else if (obj2 instanceof Object[]) {
                    Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                    zM151739e = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                } else {
                    zM151739e = Intrinsics.m151739e(obj2, objInvoke);
                }
                if (!zM151739e) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: g */
    private static final int m152313g(Lazy lazy) {
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: renamed from: h */
    private static final String m152314h(Lazy lazy) {
        return (String) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Object m152315i(Class annotationClass, Map values, Lazy toString$delegate, Lazy hashCode$delegate, List methods, Object obj, Method method, Object[] args) {
        Intrinsics.m151744j(annotationClass, "$annotationClass");
        Intrinsics.m151744j(values, "$values");
        Intrinsics.m151744j(toString$delegate, "$toString$delegate");
        Intrinsics.m151744j(hashCode$delegate, "$hashCode$delegate");
        Intrinsics.m151744j(methods, "$methods");
        String name = method.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return annotationClass;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(m152313g(hashCode$delegate));
                }
            } else if (name.equals("toString")) {
                return m152314h(toString$delegate);
            }
        }
        if (Intrinsics.m151739e(name, "equals") && args != null && args.length == 1) {
            Intrinsics.m151743i(args, "args");
            return Boolean.valueOf(m152312f(annotationClass, methods, values, ArraysKt.m150975f1(args)));
        }
        if (values.containsKey(name)) {
            return values.get(name);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Method is not supported: ");
        sb.append(method);
        sb.append(" (args: ");
        if (args == null) {
            args = new Object[0];
        }
        sb.append(ArraysKt.m151013y1(args));
        sb.append(')');
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Void m152316j(int i3, String str, Class cls) {
        KClass kClassM151767b;
        String strMo151720u;
        if (Intrinsics.m151739e(cls, Class.class)) {
            kClassM151767b = Reflection.m151767b(KClass.class);
        } else {
            kClassM151767b = (cls.isArray() && Intrinsics.m151739e(cls.getComponentType(), Class.class)) ? Reflection.m151767b(KClass[].class) : JvmClassMappingKt.m151693e(cls);
        }
        if (Intrinsics.m151739e(kClassM151767b.mo151720u(), Reflection.m151767b(Object[].class).mo151720u())) {
            StringBuilder sb = new StringBuilder();
            sb.append(kClassM151767b.mo151720u());
            sb.append('<');
            Class<?> componentType = JvmClassMappingKt.m151690b(kClassM151767b).getComponentType();
            Intrinsics.m151743i(componentType, "kotlinClass.java.componentType");
            sb.append(JvmClassMappingKt.m151693e(componentType).mo151720u());
            sb.append('>');
            strMo151720u = sb.toString();
        } else {
            strMo151720u = kClassM151767b.mo151720u();
        }
        throw new IllegalArgumentException("Argument #" + i3 + ' ' + str + " is not of the required type " + strMo151720u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Object m152317k(Object obj, Class cls) {
        if (obj instanceof Class) {
            return null;
        }
        if (obj instanceof KClass) {
            obj = JvmClassMappingKt.m151690b((KClass) obj);
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Class[]) {
                return null;
            }
            if (objArr instanceof KClass[]) {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                KClass[] kClassArr = (KClass[]) obj;
                ArrayList arrayList = new ArrayList(kClassArr.length);
                for (KClass kClass : kClassArr) {
                    arrayList.add(JvmClassMappingKt.m151690b(kClass));
                }
                obj = arrayList.toArray(new Class[0]);
            } else {
                obj = objArr;
            }
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }
}
