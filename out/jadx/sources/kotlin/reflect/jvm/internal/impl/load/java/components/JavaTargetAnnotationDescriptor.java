package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;

/* JADX INFO: loaded from: classes2.dex */
public final class JavaTargetAnnotationDescriptor extends JavaAnnotationDescriptor {

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ KProperty[] f177474h = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JavaTargetAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g */
    private final NotNullLazyValue f177475g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaTargetAnnotationDescriptor(JavaAnnotation annotation, LazyJavaResolverContext c3) {
        super(c3, annotation, StandardNames.FqNames.f176512H);
        Intrinsics.m151744j(annotation, "annotation");
        Intrinsics.m151744j(c3, "c");
        this.f177475g = c3.m153626e().mo157058e(new Function0<Map<Name, ? extends ConstantValue<? extends Object>>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaTargetAnnotationDescriptor$allValueArguments$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                ConstantValue constantValueM153536c;
                JavaAnnotationArgument javaAnnotationArgumentM153524b = this.f177476g.m153524b();
                if (javaAnnotationArgumentM153524b instanceof JavaArrayAnnotationArgument) {
                    constantValueM153536c = JavaAnnotationTargetMapper.f177462a.m153536c(((JavaArrayAnnotationArgument) this.f177476g.m153524b()).mo153237b());
                } else {
                    constantValueM153536c = javaAnnotationArgumentM153524b instanceof JavaEnumValueAnnotationArgument ? JavaAnnotationTargetMapper.f177462a.m153536c(CollectionsKt.m151033e(this.f177476g.m153524b())) : null;
                }
                Map mapG = constantValueM153536c != null ? MapsKt.m151196g(TuplesKt.m150704a(JavaAnnotationMapper.f177457a.m153532d(), constantValueM153536c)) : null;
                return mapG == null ? MapsKt.m151206k() : mapG;
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map mo152849a() {
        return (Map) StorageKt.m157096a(this.f177475g, this, f177474h[0]);
    }
}
