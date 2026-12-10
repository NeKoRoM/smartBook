package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class JavaAnnotationTargetMapper {

    /* JADX INFO: renamed from: a */
    public static final JavaAnnotationTargetMapper f177462a = new JavaAnnotationTargetMapper();

    /* JADX INFO: renamed from: b */
    private static final Map f177463b = MapsKt.m151210o(TuplesKt.m150704a("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), TuplesKt.m150704a("TYPE", EnumSet.of(KotlinTarget.f176916v, KotlinTarget.f176868I)), TuplesKt.m150704a("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.f176917w)), TuplesKt.m150704a("TYPE_PARAMETER", EnumSet.of(KotlinTarget.f176918x)), TuplesKt.m150704a("FIELD", EnumSet.of(KotlinTarget.f176920z)), TuplesKt.m150704a("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.f176860A)), TuplesKt.m150704a("PARAMETER", EnumSet.of(KotlinTarget.f176861B)), TuplesKt.m150704a("CONSTRUCTOR", EnumSet.of(KotlinTarget.f176862C)), TuplesKt.m150704a("METHOD", EnumSet.of(KotlinTarget.f176863D, KotlinTarget.f176864E, KotlinTarget.f176865F)), TuplesKt.m150704a("TYPE_USE", EnumSet.of(KotlinTarget.f176866G)));

    /* JADX INFO: renamed from: c */
    private static final Map f177464c = MapsKt.m151210o(TuplesKt.m150704a("RUNTIME", KotlinRetention.RUNTIME), TuplesKt.m150704a("CLASS", KotlinRetention.BINARY), TuplesKt.m150704a("SOURCE", KotlinRetention.SOURCE));

    private JavaAnnotationTargetMapper() {
    }

    /* JADX INFO: renamed from: a */
    public final ConstantValue m153534a(JavaAnnotationArgument javaAnnotationArgument) {
        JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = javaAnnotationArgument instanceof JavaEnumValueAnnotationArgument ? (JavaEnumValueAnnotationArgument) javaAnnotationArgument : null;
        if (javaEnumValueAnnotationArgument == null) {
            return null;
        }
        Map map = f177464c;
        Name nameMo153284e = javaEnumValueAnnotationArgument.mo153284e();
        KotlinRetention kotlinRetention = (KotlinRetention) map.get(nameMo153284e != null ? nameMo153284e.m155666b() : null);
        if (kotlinRetention == null) {
            return null;
        }
        ClassId classIdM155619m = ClassId.m155619m(StandardNames.FqNames.f176518K);
        Intrinsics.m151743i(classIdM155619m, "topLevel(StandardNames.F…ames.annotationRetention)");
        Name nameM155663g = Name.m155663g(kotlinRetention.name());
        Intrinsics.m151743i(nameM155663g, "identifier(retention.name)");
        return new EnumValue(classIdM155619m, nameM155663g);
    }

    /* JADX INFO: renamed from: b */
    public final Set m153535b(String str) {
        EnumSet enumSet = (EnumSet) f177463b.get(str);
        return enumSet != null ? enumSet : SetsKt.m151242e();
    }

    /* JADX INFO: renamed from: c */
    public final ConstantValue m153536c(List arguments) {
        Intrinsics.m151744j(arguments, "arguments");
        ArrayList<JavaEnumValueAnnotationArgument> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof JavaEnumValueAnnotationArgument) {
                arrayList.add(obj);
            }
        }
        ArrayList<KotlinTarget> arrayList2 = new ArrayList();
        for (JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument : arrayList) {
            JavaAnnotationTargetMapper javaAnnotationTargetMapper = f177462a;
            Name nameMo153284e = javaEnumValueAnnotationArgument.mo153284e();
            CollectionsKt.m151060E(arrayList2, javaAnnotationTargetMapper.m153535b(nameMo153284e != null ? nameMo153284e.m155666b() : null));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        for (KotlinTarget kotlinTarget : arrayList2) {
            ClassId classIdM155619m = ClassId.m155619m(StandardNames.FqNames.f176516J);
            Intrinsics.m151743i(classIdM155619m, "topLevel(StandardNames.FqNames.annotationTarget)");
            Name nameM155663g = Name.m155663g(kotlinTarget.name());
            Intrinsics.m151743i(nameM155663g, "identifier(kotlinTarget.name)");
            arrayList3.add(new EnumValue(classIdM155619m, nameM155663g));
        }
        return new ArrayValue(arrayList3, new Function1<ModuleDescriptor, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper$mapJavaTargetArguments$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke(ModuleDescriptor module) {
                Intrinsics.m151744j(module, "module");
                ValueParameterDescriptor valueParameterDescriptorM153516b = DescriptorResolverUtils.m153516b(JavaAnnotationMapper.f177457a.m153532d(), module.mo152775o().m152449o(StandardNames.FqNames.f176512H));
                KotlinType type = valueParameterDescriptorM153516b != null ? valueParameterDescriptorM153516b.getType() : null;
                return type == null ? ErrorUtils.m157577d(ErrorTypeKind.f180002F0, new String[0]) : type;
            }
        });
    }
}
