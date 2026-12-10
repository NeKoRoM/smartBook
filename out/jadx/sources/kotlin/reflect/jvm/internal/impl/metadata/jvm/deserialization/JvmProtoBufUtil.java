package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class JvmProtoBufUtil {

    /* JADX INFO: renamed from: a */
    public static final JvmProtoBufUtil f178743a = new JvmProtoBufUtil();

    /* JADX INFO: renamed from: b */
    private static final ExtensionRegistryLite f178744b;

    static {
        ExtensionRegistryLite extensionRegistryLiteM155884d = ExtensionRegistryLite.m155884d();
        JvmProtoBuf.m155422a(extensionRegistryLiteM155884d);
        Intrinsics.m151743i(extensionRegistryLiteM155884d, "newInstance().apply(JvmP…f::registerAllExtensions)");
        f178744b = extensionRegistryLiteM155884d;
    }

    private JvmProtoBufUtil() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ JvmMemberSignature.Field m155602d(JvmProtoBufUtil jvmProtoBufUtil, ProtoBuf.Property property, NameResolver nameResolver, TypeTable typeTable, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z2 = true;
        }
        return jvmProtoBufUtil.m155613c(property, nameResolver, typeTable, z2);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m155603f(ProtoBuf.Property proto) {
        Intrinsics.m151744j(proto, "proto");
        Flags.BooleanFlagField booleanFlagFieldM155589a = JvmFlags.f178721a.m155589a();
        Object objM155932r = proto.m155932r(JvmProtoBuf.f178630e);
        Intrinsics.m151743i(objM155932r, "proto.getExtension(JvmProtoBuf.flags)");
        Boolean boolMo155380d = booleanFlagFieldM155589a.mo155380d(((Number) objM155932r).intValue());
        Intrinsics.m151743i(boolMo155380d, "JvmFlags.IS_MOVED_FROM_I…nsion(JvmProtoBuf.flags))");
        return boolMo155380d.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    private final String m155604g(ProtoBuf.Type type, NameResolver nameResolver) {
        if (type.m155058j0()) {
            return ClassMapperLite.m155588b(nameResolver.mo155391a(type.m155044T()));
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final Pair m155605h(byte[] bytes, String[] strings) {
        Intrinsics.m151744j(bytes, "bytes");
        Intrinsics.m151744j(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair(f178743a.m155608k(byteArrayInputStream, strings), ProtoBuf.Class.m154442u1(byteArrayInputStream, f178744b));
    }

    /* JADX INFO: renamed from: i */
    public static final Pair m155606i(String[] data, String[] strings) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(strings, "strings");
        byte[] bArrM155585e = BitEncoding.m155585e(data);
        Intrinsics.m151743i(bArrM155585e, "decodeBytes(data)");
        return m155605h(bArrM155585e, strings);
    }

    /* JADX INFO: renamed from: j */
    public static final Pair m155607j(String[] data, String[] strings) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(BitEncoding.m155585e(data));
        return new Pair(f178743a.m155608k(byteArrayInputStream, strings), ProtoBuf.Function.m154704C0(byteArrayInputStream, f178744b));
    }

    /* JADX INFO: renamed from: k */
    private final JvmNameResolver m155608k(InputStream inputStream, String[] strArr) {
        JvmProtoBuf.StringTableTypes stringTableTypesM155510A = JvmProtoBuf.StringTableTypes.m155510A(inputStream, f178744b);
        Intrinsics.m151743i(stringTableTypesM155510A, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        return new JvmNameResolver(stringTableTypesM155510A, strArr);
    }

    /* JADX INFO: renamed from: l */
    public static final Pair m155609l(byte[] bytes, String[] strings) {
        Intrinsics.m151744j(bytes, "bytes");
        Intrinsics.m151744j(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair(f178743a.m155608k(byteArrayInputStream, strings), ProtoBuf.Package.m154796a0(byteArrayInputStream, f178744b));
    }

    /* JADX INFO: renamed from: m */
    public static final Pair m155610m(String[] data, String[] strings) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(strings, "strings");
        byte[] bArrM155585e = BitEncoding.m155585e(data);
        Intrinsics.m151743i(bArrM155585e, "decodeBytes(data)");
        return m155609l(bArrM155585e, strings);
    }

    /* JADX INFO: renamed from: a */
    public final ExtensionRegistryLite m155611a() {
        return f178744b;
    }

    /* JADX INFO: renamed from: b */
    public final JvmMemberSignature.Method m155612b(ProtoBuf.Constructor proto, NameResolver nameResolver, TypeTable typeTable) {
        String strE0;
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension constructorSignature = JvmProtoBuf.f178626a;
        Intrinsics.m151743i(constructorSignature, "constructorSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) ProtoBufUtilKt.m155394a(proto, constructorSignature);
        String string = (jvmMethodSignature == null || !jvmMethodSignature.m155461w()) ? "<init>" : nameResolver.getString(jvmMethodSignature.m155459u());
        if (jvmMethodSignature == null || !jvmMethodSignature.m155460v()) {
            List listM154553J = proto.m154553J();
            Intrinsics.m151743i(listM154553J, "proto.valueParameterList");
            List<ProtoBuf.ValueParameter> list = listM154553J;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (ProtoBuf.ValueParameter it : list) {
                JvmProtoBufUtil jvmProtoBufUtil = f178743a;
                Intrinsics.m151743i(it, "it");
                String strM155604g = jvmProtoBufUtil.m155604g(ProtoTypeTableUtilKt.m155412q(it, typeTable), nameResolver);
                if (strM155604g == null) {
                    return null;
                }
                arrayList.add(strM155604g);
            }
            strE0 = CollectionsKt.m151091E0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strE0 = nameResolver.getString(jvmMethodSignature.m155458t());
        }
        return new JvmMemberSignature.Method(string, strE0);
    }

    /* JADX INFO: renamed from: c */
    public final JvmMemberSignature.Field m155613c(ProtoBuf.Property proto, NameResolver nameResolver, TypeTable typeTable, boolean z2) {
        String strM155604g;
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f178629d;
        Intrinsics.m151743i(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m155394a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        JvmProtoBuf.JvmFieldSignature jvmFieldSignatureM155493x = jvmPropertySignature.m155486C() ? jvmPropertySignature.m155493x() : null;
        if (jvmFieldSignatureM155493x == null && z2) {
            return null;
        }
        int iM154899Z = (jvmFieldSignatureM155493x == null || !jvmFieldSignatureM155493x.m155436w()) ? proto.m154899Z() : jvmFieldSignatureM155493x.m155434u();
        if (jvmFieldSignatureM155493x == null || !jvmFieldSignatureM155493x.m155435v()) {
            strM155604g = m155604g(ProtoTypeTableUtilKt.m155409n(proto, typeTable), nameResolver);
            if (strM155604g == null) {
                return null;
            }
        } else {
            strM155604g = nameResolver.getString(jvmFieldSignatureM155493x.m155433t());
        }
        return new JvmMemberSignature.Field(nameResolver.getString(iM154899Z), strM155604g);
    }

    /* JADX INFO: renamed from: e */
    public final JvmMemberSignature.Method m155614e(ProtoBuf.Function proto, NameResolver nameResolver, TypeTable typeTable) {
        String string;
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension methodSignature = JvmProtoBuf.f178627b;
        Intrinsics.m151743i(methodSignature, "methodSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) ProtoBufUtilKt.m155394a(proto, methodSignature);
        int iM154735a0 = (jvmMethodSignature == null || !jvmMethodSignature.m155461w()) ? proto.m154735a0() : jvmMethodSignature.m155459u();
        if (jvmMethodSignature == null || !jvmMethodSignature.m155460v()) {
            List listR = CollectionsKt.m151046r(ProtoTypeTableUtilKt.m155406k(proto, typeTable));
            List listM154747n0 = proto.m154747n0();
            Intrinsics.m151743i(listM154747n0, "proto.valueParameterList");
            List<ProtoBuf.ValueParameter> list = listM154747n0;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (ProtoBuf.ValueParameter it : list) {
                Intrinsics.m151743i(it, "it");
                arrayList.add(ProtoTypeTableUtilKt.m155412q(it, typeTable));
            }
            List listT0 = CollectionsKt.m151106T0(listR, arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listT0, 10));
            Iterator it2 = listT0.iterator();
            while (it2.hasNext()) {
                String strM155604g = f178743a.m155604g((ProtoBuf.Type) it2.next(), nameResolver);
                if (strM155604g == null) {
                    return null;
                }
                arrayList2.add(strM155604g);
            }
            String strM155604g2 = m155604g(ProtoTypeTableUtilKt.m155408m(proto, typeTable), nameResolver);
            if (strM155604g2 == null) {
                return null;
            }
            string = CollectionsKt.m151091E0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strM155604g2;
        } else {
            string = nameResolver.getString(jvmMethodSignature.m155458t());
        }
        return new JvmMemberSignature.Method(nameResolver.getString(iM154735a0), string);
    }
}
