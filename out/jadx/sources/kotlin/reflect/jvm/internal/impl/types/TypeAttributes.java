package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.util.ArrayMap;
import kotlin.reflect.jvm.internal.impl.util.AttributeArrayOwner;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class TypeAttributes extends AttributeArrayOwner<TypeAttribute<?>, TypeAttribute<?>> implements Iterable<TypeAttribute<?>>, KMappedMarker {

    /* JADX INFO: renamed from: c */
    public static final Companion f179844c = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final TypeAttributes f179845d = new TypeAttributes(CollectionsKt.m151042n());

    /* JADX INFO: loaded from: classes11.dex */
    @SourceDebugExtension
    public static final class Companion extends TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
        /* JADX INFO: renamed from: b */
        public int mo157304b(ConcurrentHashMap concurrentHashMap, String key, Function1 compute) {
            int iIntValue;
            Intrinsics.m151744j(concurrentHashMap, "<this>");
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(compute, "compute");
            Integer num = (Integer) concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(key);
                    if (num2 == null) {
                        Object objInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(((Number) objInvoke).intValue()));
                        num2 = (Integer) objInvoke;
                    }
                    Intrinsics.m151743i(num2, "this[key] ?: compute(key…is.putIfAbsent(key, it) }");
                    iIntValue = num2.intValue();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        /* JADX INFO: renamed from: g */
        public final TypeAttributes m157305g(List attributes) {
            Intrinsics.m151744j(attributes, "attributes");
            return attributes.isEmpty() ? m157306h() : new TypeAttributes(attributes, null);
        }

        /* JADX INFO: renamed from: h */
        public final TypeAttributes m157306h() {
            return TypeAttributes.f179845d;
        }
    }

    private TypeAttributes(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TypeAttribute typeAttribute = (TypeAttribute) it.next();
            m157657f(typeAttribute.mo157162b(), typeAttribute);
        }
    }

    public /* synthetic */ TypeAttributes(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    private TypeAttributes(TypeAttribute typeAttribute) {
        this(CollectionsKt.m151033e(typeAttribute));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    /* JADX INFO: renamed from: d */
    protected TypeRegistry mo157297d() {
        return f179844c;
    }

    /* JADX INFO: renamed from: h */
    public final TypeAttributes m157298h(TypeAttributes other) {
        TypeAttribute typeAttributeMo157161a;
        Intrinsics.m151744j(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f179844c.m157685e().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttribute typeAttribute = (TypeAttribute) mo157649b().get(iIntValue);
            TypeAttribute typeAttribute2 = (TypeAttribute) other.mo157649b().get(iIntValue);
            if (typeAttribute == null) {
                typeAttributeMo157161a = typeAttribute2 != null ? typeAttribute2.mo157161a(typeAttribute) : null;
            } else {
                typeAttributeMo157161a = typeAttribute.mo157161a(typeAttribute2);
            }
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, typeAttributeMo157161a);
        }
        return f179844c.m157305g(arrayList);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m157299j(TypeAttribute attribute) {
        Intrinsics.m151744j(attribute, "attribute");
        return mo157649b().get(f179844c.m157684d(attribute.mo157162b())) != null;
    }

    /* JADX INFO: renamed from: k */
    public final TypeAttributes m157300k(TypeAttributes other) {
        TypeAttribute typeAttributeMo157163c;
        Intrinsics.m151744j(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f179844c.m157685e().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TypeAttribute typeAttribute = (TypeAttribute) mo157649b().get(iIntValue);
            TypeAttribute typeAttribute2 = (TypeAttribute) other.mo157649b().get(iIntValue);
            if (typeAttribute == null) {
                typeAttributeMo157163c = typeAttribute2 != null ? typeAttribute2.mo157163c(typeAttribute) : null;
            } else {
                typeAttributeMo157163c = typeAttribute.mo157163c(typeAttribute2);
            }
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, typeAttributeMo157163c);
        }
        return f179844c.m157305g(arrayList);
    }

    /* JADX INFO: renamed from: l */
    public final TypeAttributes m157301l(TypeAttribute attribute) {
        Intrinsics.m151744j(attribute, "attribute");
        if (m157299j(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new TypeAttributes(attribute);
        }
        return f179844c.m157305g(CollectionsKt.m151107U0(CollectionsKt.m151137o1(this), attribute));
    }

    /* JADX INFO: renamed from: m */
    public final TypeAttributes m157302m(TypeAttribute attribute) {
        Intrinsics.m151744j(attribute, "attribute");
        if (isEmpty()) {
            return this;
        }
        ArrayMap arrayMapMo157649b = mo157649b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayMapMo157649b) {
            if (!Intrinsics.m151739e((TypeAttribute) obj, attribute)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() == mo157649b().mo157653b() ? this : f179844c.m157305g(arrayList);
    }
}
