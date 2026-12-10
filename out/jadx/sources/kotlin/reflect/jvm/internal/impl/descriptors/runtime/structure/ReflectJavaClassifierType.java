package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class ReflectJavaClassifierType extends ReflectJavaType implements JavaClassifierType {

    /* JADX INFO: renamed from: b */
    private final Type f177227b;

    /* JADX INFO: renamed from: c */
    private final JavaClassifier f177228c;

    public ReflectJavaClassifierType(Type reflectType) {
        JavaClassifier reflectJavaClass;
        Intrinsics.m151744j(reflectType, "reflectType");
        this.f177227b = reflectType;
        Type typeMo153238P = mo153238P();
        if (typeMo153238P instanceof Class) {
            reflectJavaClass = new ReflectJavaClass((Class) typeMo153238P);
        } else if (typeMo153238P instanceof TypeVariable) {
            reflectJavaClass = new ReflectJavaTypeParameter((TypeVariable) typeMo153238P);
        } else {
            if (!(typeMo153238P instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeMo153238P.getClass() + "): " + typeMo153238P);
            }
            Type rawType = ((ParameterizedType) typeMo153238P).getRawType();
            Intrinsics.m151742h(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            reflectJavaClass = new ReflectJavaClass((Class) rawType);
        }
        this.f177228c = reflectJavaClass;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    /* JADX INFO: renamed from: G */
    public boolean mo153275G() {
        Type typeMo153238P = mo153238P();
        if (!(typeMo153238P instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) typeMo153238P).getTypeParameters();
        Intrinsics.m151743i(typeParameters, "getTypeParameters()");
        return !(typeParameters.length == 0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    /* JADX INFO: renamed from: P */
    public Type mo153238P() {
        return this.f177227b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: c */
    public JavaAnnotation mo153234c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    /* JADX INFO: renamed from: f */
    public JavaClassifier mo153276f() {
        return this.f177228c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    /* JADX INFO: renamed from: s */
    public List mo153277s() {
        List listM153217d = ReflectClassUtilKt.m153217d(mo153238P());
        ReflectJavaType.Factory factory = ReflectJavaType.f177239a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM153217d, 10));
        Iterator it = listM153217d.iterator();
        while (it.hasNext()) {
            arrayList.add(factory.m153302a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    /* JADX INFO: renamed from: x */
    public String mo153278x() {
        return mo153238P().toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    /* JADX INFO: renamed from: z */
    public String mo153279z() {
        throw new UnsupportedOperationException("Type not found: " + mo153238P());
    }
}
