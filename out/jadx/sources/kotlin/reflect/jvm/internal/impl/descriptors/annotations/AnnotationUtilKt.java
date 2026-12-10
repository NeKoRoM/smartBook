package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public final class AnnotationUtilKt {

    /* JADX INFO: renamed from: a */
    private static final Name f176835a;

    /* JADX INFO: renamed from: b */
    private static final Name f176836b;

    /* JADX INFO: renamed from: c */
    private static final Name f176837c;

    /* JADX INFO: renamed from: d */
    private static final Name f176838d;

    /* JADX INFO: renamed from: e */
    private static final Name f176839e;

    static {
        Name nameM155663g = Name.m155663g(PglCryptUtils.KEY_MESSAGE);
        Intrinsics.m151743i(nameM155663g, "identifier(\"message\")");
        f176835a = nameM155663g;
        Name nameM155663g2 = Name.m155663g("replaceWith");
        Intrinsics.m151743i(nameM155663g2, "identifier(\"replaceWith\")");
        f176836b = nameM155663g2;
        Name nameM155663g3 = Name.m155663g(AppLovinEventTypes.USER_COMPLETED_LEVEL);
        Intrinsics.m151743i(nameM155663g3, "identifier(\"level\")");
        f176837c = nameM155663g3;
        Name nameM155663g4 = Name.m155663g("expression");
        Intrinsics.m151743i(nameM155663g4, "identifier(\"expression\")");
        f176838d = nameM155663g4;
        Name nameM155663g5 = Name.m155663g("imports");
        Intrinsics.m151743i(nameM155663g5, "identifier(\"imports\")");
        f176839e = nameM155663g5;
    }

    /* JADX INFO: renamed from: a */
    public static final AnnotationDescriptor m152856a(final KotlinBuiltIns kotlinBuiltIns, String message, String replaceWith, String level) {
        Intrinsics.m151744j(kotlinBuiltIns, "<this>");
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(replaceWith, "replaceWith");
        Intrinsics.m151744j(level, "level");
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor = new BuiltInAnnotationDescriptor(kotlinBuiltIns, StandardNames.FqNames.f176500B, MapsKt.m151210o(TuplesKt.m150704a(f176838d, new StringValue(replaceWith)), TuplesKt.m150704a(f176839e, new ArrayValue(CollectionsKt.m151042n(), new Function1<ModuleDescriptor, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt$createDeprecatedAnnotation$replaceWithAnnotation$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke(ModuleDescriptor module) {
                Intrinsics.m151744j(module, "module");
                SimpleType simpleTypeM152446l = module.mo152775o().m152446l(Variance.INVARIANT, kotlinBuiltIns.m152436W());
                Intrinsics.m151743i(simpleTypeM152446l, "module.builtIns.getArray…ce.INVARIANT, stringType)");
                return simpleTypeM152446l;
            }
        }))));
        FqName fqName = StandardNames.FqNames.f176583y;
        Pair pairM150704a = TuplesKt.m150704a(f176835a, new StringValue(message));
        Pair pairM150704a2 = TuplesKt.m150704a(f176836b, new AnnotationValue(builtInAnnotationDescriptor));
        Name name = f176837c;
        ClassId classIdM155619m = ClassId.m155619m(StandardNames.FqNames.f176498A);
        Intrinsics.m151743i(classIdM155619m, "topLevel(StandardNames.FqNames.deprecationLevel)");
        Name nameM155663g = Name.m155663g(level);
        Intrinsics.m151743i(nameM155663g, "identifier(level)");
        return new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, MapsKt.m151210o(pairM150704a, pairM150704a2, TuplesKt.m150704a(name, new EnumValue(classIdM155619m, nameM155663g))));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AnnotationDescriptor m152857b(KotlinBuiltIns kotlinBuiltIns, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = "";
        }
        if ((i3 & 4) != 0) {
            str3 = "WARNING";
        }
        return m152856a(kotlinBuiltIns, str, str2, str3);
    }
}
