package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol {

    /* JADX INFO: renamed from: r */
    public static final BuiltInSerializerProtocol f179549r = new BuiltInSerializerProtocol();

    /* JADX WARN: Illegal instructions before constructor call */
    private BuiltInSerializerProtocol() {
        ExtensionRegistryLite extensionRegistryLiteM155884d = ExtensionRegistryLite.m155884d();
        BuiltInsProtoBuf.m155369a(extensionRegistryLiteM155884d);
        Intrinsics.m151743i(extensionRegistryLiteM155884d, "newInstance().apply(Buil…f::registerAllExtensions)");
        GeneratedMessageLite.GeneratedExtension packageFqName = BuiltInsProtoBuf.f178557a;
        Intrinsics.m151743i(packageFqName, "packageFqName");
        GeneratedMessageLite.GeneratedExtension constructorAnnotation = BuiltInsProtoBuf.f178559c;
        Intrinsics.m151743i(constructorAnnotation, "constructorAnnotation");
        GeneratedMessageLite.GeneratedExtension classAnnotation = BuiltInsProtoBuf.f178558b;
        Intrinsics.m151743i(classAnnotation, "classAnnotation");
        GeneratedMessageLite.GeneratedExtension functionAnnotation = BuiltInsProtoBuf.f178560d;
        Intrinsics.m151743i(functionAnnotation, "functionAnnotation");
        GeneratedMessageLite.GeneratedExtension propertyAnnotation = BuiltInsProtoBuf.f178561e;
        Intrinsics.m151743i(propertyAnnotation, "propertyAnnotation");
        GeneratedMessageLite.GeneratedExtension propertyGetterAnnotation = BuiltInsProtoBuf.f178562f;
        Intrinsics.m151743i(propertyGetterAnnotation, "propertyGetterAnnotation");
        GeneratedMessageLite.GeneratedExtension propertySetterAnnotation = BuiltInsProtoBuf.f178563g;
        Intrinsics.m151743i(propertySetterAnnotation, "propertySetterAnnotation");
        GeneratedMessageLite.GeneratedExtension enumEntryAnnotation = BuiltInsProtoBuf.f178565i;
        Intrinsics.m151743i(enumEntryAnnotation, "enumEntryAnnotation");
        GeneratedMessageLite.GeneratedExtension compileTimeValue = BuiltInsProtoBuf.f178564h;
        Intrinsics.m151743i(compileTimeValue, "compileTimeValue");
        GeneratedMessageLite.GeneratedExtension parameterAnnotation = BuiltInsProtoBuf.f178566j;
        Intrinsics.m151743i(parameterAnnotation, "parameterAnnotation");
        GeneratedMessageLite.GeneratedExtension typeAnnotation = BuiltInsProtoBuf.f178567k;
        Intrinsics.m151743i(typeAnnotation, "typeAnnotation");
        GeneratedMessageLite.GeneratedExtension typeParameterAnnotation = BuiltInsProtoBuf.f178568l;
        Intrinsics.m151743i(typeParameterAnnotation, "typeParameterAnnotation");
        super(extensionRegistryLiteM155884d, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    /* JADX INFO: renamed from: s */
    private final String m156897s(FqName fqName) {
        if (fqName.m155633d()) {
            return "default-package";
        }
        String strM155666b = fqName.m155636g().m155666b();
        Intrinsics.m151743i(strM155666b, "fqName.shortName().asString()");
        return strM155666b;
    }

    /* JADX INFO: renamed from: q */
    public final String m156898q(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return m156897s(fqName) + ".kotlin_builtins";
    }

    /* JADX INFO: renamed from: r */
    public final String m156899r(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        StringBuilder sb = new StringBuilder();
        String strM155631b = fqName.m155631b();
        Intrinsics.m151743i(strM155631b, "fqName.asString()");
        sb.append(StringsKt.m157962I(strM155631b, '.', '/', false, 4, null));
        sb.append('/');
        sb.append(m156898q(fqName));
        return sb.toString();
    }
}
