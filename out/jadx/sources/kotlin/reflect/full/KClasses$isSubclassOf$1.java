package kotlin.reflect.full;

import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final /* synthetic */ class KClasses$isSubclassOf$1 extends PropertyReference1 {

    /* JADX INFO: renamed from: b */
    public static final KClasses$isSubclassOf$1 f176124b = new KClasses$isSubclassOf$1();

    /* synthetic */ KClasses$isSubclassOf$1() {
    }

    @Override // kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return KClasses.m151974j((KClass) obj);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public String getName() {
        return "superclasses";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public KDeclarationContainer getOwner() {
        return Reflection.m151769d(KClasses.class, "kotlin-reflection");
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getSignature() {
        return "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;";
    }
}
