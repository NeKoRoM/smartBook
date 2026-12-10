package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class ReflectJavaClass extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaClass {

    /* JADX INFO: renamed from: a */
    private final Class f177217a;

    public ReflectJavaClass(Class klass) {
        Intrinsics.m151744j(klass, "klass");
        this.f177217a = klass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final boolean m153243W(Method method) {
        String name = method.getName();
        if (Intrinsics.m151739e(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics.m151743i(parameterTypes, "method.parameterTypes");
            if (parameterTypes.length == 0) {
                return true;
            }
        } else if (Intrinsics.m151739e(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: A */
    public LightClassOriginKind mo153244A() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: D */
    public Collection mo153245D() {
        Object[] objArrM153203d = Java16SealedRecordLoader.f177192a.m153203d(this.f177217a);
        if (objArrM153203d == null) {
            objArrM153203d = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrM153203d.length);
        for (Object obj : objArrM153203d) {
            arrayList.add(new ReflectJavaRecordComponent(obj));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: E */
    public boolean mo153246E() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM153204e = Java16SealedRecordLoader.f177192a.m153204e(this.f177217a);
        if (boolM153204e != null) {
            return boolM153204e.booleanValue();
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: F */
    public boolean mo153247F() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: I */
    public boolean mo153248I() {
        return this.f177217a.isEnum();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: J */
    public boolean mo153249J() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM153205f = Java16SealedRecordLoader.f177192a.m153205f(this.f177217a);
        if (boolM153205f != null) {
            return boolM153205f.booleanValue();
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: M */
    public boolean mo153250M() {
        return this.f177217a.isInterface();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public List mo153258g() {
        Constructor<?>[] declaredConstructors = this.f177217a.getDeclaredConstructors();
        Intrinsics.m151743i(declaredConstructors, "klass.declaredConstructors");
        return SequencesKt.m157807O(SequencesKt.m157796D(SequencesKt.m157816s(ArraysKt.m150968c0(declaredConstructors), ReflectJavaClass$constructors$1.f177218b), ReflectJavaClass$constructors$2.f177219b));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Class mo153233a() {
        return this.f177217a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public List getFields() {
        Field[] declaredFields = this.f177217a.getDeclaredFields();
        Intrinsics.m151743i(declaredFields, "klass.declaredFields");
        return SequencesKt.m157807O(SequencesKt.m157796D(SequencesKt.m157816s(ArraysKt.m150968c0(declaredFields), ReflectJavaClass$fields$1.f177220b), ReflectJavaClass$fields$2.f177221b));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public List mo153263t() {
        Class<?>[] declaredClasses = this.f177217a.getDeclaredClasses();
        Intrinsics.m151743i(declaredClasses, "klass.declaredClasses");
        return SequencesKt.m157807O(SequencesKt.m157798F(SequencesKt.m157816s(ArraysKt.m150968c0(declaredClasses), new Function1<Class<?>, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$innerClassNames$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Class cls) {
                String simpleName = cls.getSimpleName();
                Intrinsics.m151743i(simpleName, "it.simpleName");
                return Boolean.valueOf(simpleName.length() == 0);
            }
        }), new Function1<Class<?>, Name>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$innerClassNames$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Name invoke(Class cls) {
                String simpleName = cls.getSimpleName();
                if (!Name.m155664i(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return Name.m155663g(simpleName);
                }
                return null;
            }
        }));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public List mo153264u() {
        Method[] declaredMethods = this.f177217a.getDeclaredMethods();
        Intrinsics.m151743i(declaredMethods, "klass.declaredMethods");
        return SequencesKt.m157807O(SequencesKt.m157796D(SequencesKt.m157815r(ArraysKt.m150968c0(declaredMethods), new Function1<Method, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$methods$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:9:0x001e  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Method method) {
                boolean z2 = false;
                if (!method.isSynthetic()) {
                    if (this.f177224g.mo153248I()) {
                        ReflectJavaClass reflectJavaClass = this.f177224g;
                        Intrinsics.m151743i(method, "method");
                        if (!reflectJavaClass.m153243W(method)) {
                            z2 = true;
                        }
                    } else {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            }
        }), ReflectJavaClass$methods$2.f177225b));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass mo153261m() {
        Class<?> declaringClass = this.f177217a.getDeclaringClass();
        if (declaringClass != null) {
            return new ReflectJavaClass(declaringClass);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: c */
    public ReflectJavaAnnotation mo153234c(FqName fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.m151744j(fqName, "fqName");
        AnnotatedElement annotatedElementMo153233a = mo153233a();
        if (annotatedElementMo153233a == null || (declaredAnnotations = annotatedElementMo153233a.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ReflectJavaAnnotationOwnerKt.m153235a(declaredAnnotations, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ JavaAnnotation mo153234c(FqName fqName) {
        return mo153234c(fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: d */
    public FqName mo153257d() {
        FqName fqNameM155620b = ReflectClassUtilKt.m153214a(this.f177217a).m155620b();
        Intrinsics.m151743i(fqNameM155620b, "klass.classId.asSingleFqName()");
        return fqNameM155620b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaClass) && Intrinsics.m151739e(this.f177217a, ((ReflectJavaClass) obj).f177217a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listM153236b;
        AnnotatedElement annotatedElementMo153233a = mo153233a();
        return (annotatedElementMo153233a == null || (declaredAnnotations = annotatedElementMo153233a.getDeclaredAnnotations()) == null || (listM153236b = ReflectJavaAnnotationOwnerKt.m153236b(declaredAnnotations)) == null) ? CollectionsKt.m151042n() : listM153236b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaModifierListOwner
    public int getModifiers() {
        return this.f177217a.getModifiers();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaNamedElement
    public Name getName() {
        Name nameM155663g = Name.m155663g(this.f177217a.getSimpleName());
        Intrinsics.m151743i(nameM155663g, "identifier(klass.simpleName)");
        return nameM155663g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner
    public List getTypeParameters() {
        TypeVariable[] typeParameters = this.f177217a.getTypeParameters();
        Intrinsics.m151743i(typeParameters, "klass.typeParameters");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public Visibility getVisibility() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return Visibilities.Public.f176816c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return Visibilities.Private.f176813c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? JavaVisibilities.ProtectedStaticVisibility.f177168c : JavaVisibilities.ProtectedAndPackage.f177167c;
        }
        return JavaVisibilities.PackageVisibility.f177166c;
    }

    public int hashCode() {
        return this.f177217a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: i */
    public Collection mo153259i() {
        if (Intrinsics.m151739e(this.f177217a, Object.class)) {
            return CollectionsKt.m151042n();
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        Type genericSuperclass = this.f177217a.getGenericSuperclass();
        spreadBuilder.m151793a(genericSuperclass != null ? genericSuperclass : Object.class);
        Type[] genericInterfaces = this.f177217a.getGenericInterfaces();
        Intrinsics.m151743i(genericInterfaces, "klass.genericInterfaces");
        spreadBuilder.m151794b(genericInterfaces);
        List listQ = CollectionsKt.m151045q(spreadBuilder.m151796d(new Type[spreadBuilder.m151795c()]));
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReflectJavaClassifierType((Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    /* JADX INFO: renamed from: l */
    public boolean mo153260l() {
        return Modifier.isStatic(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: o */
    public boolean mo153262o() {
        return this.f177217a.isAnnotation();
    }

    public String toString() {
        return ReflectJavaClass.class.getName() + ": " + this.f177217a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* JADX INFO: renamed from: v */
    public Collection mo153265v() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArrM153202c = Java16SealedRecordLoader.f177192a.m153202c(this.f177217a);
        if (clsArrM153202c == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList(clsArrM153202c.length);
        for (Class cls : clsArrM153202c) {
            arrayList.add(new ReflectJavaClassifierType(cls));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return false;
    }
}
