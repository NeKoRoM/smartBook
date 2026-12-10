package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ProtoTypeTableUtilKt {
    /* JADX INFO: renamed from: a */
    public static final ProtoBuf.Type m155396a(ProtoBuf.Type type, TypeTable typeTable) {
        Intrinsics.m151744j(type, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (type.m155056g0()) {
            return type.m155039O();
        }
        if (type.m155057i0()) {
            return typeTable.m155416a(type.m155040P());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List m155397b(ProtoBuf.Class r3, TypeTable typeTable) {
        Intrinsics.m151744j(r3, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        List listM154497v0 = r3.m154497v0();
        if (listM154497v0.isEmpty()) {
            listM154497v0 = null;
        }
        if (listM154497v0 == null) {
            List contextReceiverTypeIdList = r3.m154496u0();
            Intrinsics.m151743i(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list = contextReceiverTypeIdList;
            listM154497v0 = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (Integer it : list) {
                Intrinsics.m151743i(it, "it");
                listM154497v0.add(typeTable.m155416a(it.intValue()));
            }
        }
        return listM154497v0;
    }

    /* JADX INFO: renamed from: c */
    public static final List m155398c(ProtoBuf.Function function, TypeTable typeTable) {
        Intrinsics.m151744j(function, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        List listM154731V = function.m154731V();
        if (listM154731V.isEmpty()) {
            listM154731V = null;
        }
        if (listM154731V == null) {
            List contextReceiverTypeIdList = function.m154730U();
            Intrinsics.m151743i(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list = contextReceiverTypeIdList;
            listM154731V = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (Integer it : list) {
                Intrinsics.m151743i(it, "it");
                listM154731V.add(typeTable.m155416a(it.intValue()));
            }
        }
        return listM154731V;
    }

    /* JADX INFO: renamed from: d */
    public static final List m155399d(ProtoBuf.Property property, TypeTable typeTable) {
        Intrinsics.m151744j(property, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        List listM154895U = property.m154895U();
        if (listM154895U.isEmpty()) {
            listM154895U = null;
        }
        if (listM154895U == null) {
            List contextReceiverTypeIdList = property.m154894T();
            Intrinsics.m151743i(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list = contextReceiverTypeIdList;
            listM154895U = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (Integer it : list) {
                Intrinsics.m151743i(it, "it");
                listM154895U.add(typeTable.m155416a(it.intValue()));
            }
        }
        return listM154895U;
    }

    /* JADX INFO: renamed from: e */
    public static final ProtoBuf.Type m155400e(ProtoBuf.TypeAlias typeAlias, TypeTable typeTable) {
        Intrinsics.m151744j(typeAlias, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (typeAlias.m155158a0()) {
            ProtoBuf.Type expandedType = typeAlias.m155148Q();
            Intrinsics.m151743i(expandedType, "expandedType");
            return expandedType;
        }
        if (typeAlias.m155159b0()) {
            return typeTable.m155416a(typeAlias.m155149R());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    /* JADX INFO: renamed from: f */
    public static final ProtoBuf.Type m155401f(ProtoBuf.Type type, TypeTable typeTable) {
        Intrinsics.m151744j(type, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (type.m155061m0()) {
            return type.m155048Y();
        }
        if (type.m155062n0()) {
            return typeTable.m155416a(type.m155049Z());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m155402g(ProtoBuf.Function function) {
        Intrinsics.m151744j(function, "<this>");
        return function.m154753t0() || function.m154754u0();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m155403h(ProtoBuf.Property property) {
        Intrinsics.m151744j(property, "<this>");
        return property.m154915q0() || property.m154916r0();
    }

    /* JADX INFO: renamed from: i */
    public static final ProtoBuf.Type m155404i(ProtoBuf.Class r2, TypeTable typeTable) {
        Intrinsics.m151744j(r2, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (r2.m154485m1()) {
            return r2.m154454H0();
        }
        if (r2.m154486n1()) {
            return typeTable.m155416a(r2.m154455I0());
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final ProtoBuf.Type m155405j(ProtoBuf.Type type, TypeTable typeTable) {
        Intrinsics.m151744j(type, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (type.m155064p0()) {
            return type.m155051b0();
        }
        if (type.m155065q0()) {
            return typeTable.m155416a(type.m155052c0());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final ProtoBuf.Type m155406k(ProtoBuf.Function function, TypeTable typeTable) {
        Intrinsics.m151744j(function, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (function.m154753t0()) {
            return function.m154737c0();
        }
        if (function.m154754u0()) {
            return typeTable.m155416a(function.m154738d0());
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final ProtoBuf.Type m155407l(ProtoBuf.Property property, TypeTable typeTable) {
        Intrinsics.m151744j(property, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (property.m154915q0()) {
            return property.m154901b0();
        }
        if (property.m154916r0()) {
            return typeTable.m155416a(property.m154902c0());
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final ProtoBuf.Type m155408m(ProtoBuf.Function function, TypeTable typeTable) {
        Intrinsics.m151744j(function, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (function.m154755v0()) {
            ProtoBuf.Type returnType = function.m154739e0();
            Intrinsics.m151743i(returnType, "returnType");
            return returnType;
        }
        if (function.m154756w0()) {
            return typeTable.m155416a(function.m154740f0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    /* JADX INFO: renamed from: n */
    public static final ProtoBuf.Type m155409n(ProtoBuf.Property property, TypeTable typeTable) {
        Intrinsics.m151744j(property, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (property.m154917s0()) {
            ProtoBuf.Type returnType = property.m154903d0();
            Intrinsics.m151743i(returnType, "returnType");
            return returnType;
        }
        if (property.m154918t0()) {
            return typeTable.m155416a(property.m154904e0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    /* JADX INFO: renamed from: o */
    public static final List m155410o(ProtoBuf.Class r3, TypeTable typeTable) {
        Intrinsics.m151744j(r3, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        List listM154471Y0 = r3.m154471Y0();
        if (listM154471Y0.isEmpty()) {
            listM154471Y0 = null;
        }
        if (listM154471Y0 == null) {
            List supertypeIdList = r3.m154470X0();
            Intrinsics.m151743i(supertypeIdList, "supertypeIdList");
            List<Integer> list = supertypeIdList;
            listM154471Y0 = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (Integer it : list) {
                Intrinsics.m151743i(it, "it");
                listM154471Y0.add(typeTable.m155416a(it.intValue()));
            }
        }
        return listM154471Y0;
    }

    /* JADX INFO: renamed from: p */
    public static final ProtoBuf.Type m155411p(ProtoBuf.Type.Argument argument, TypeTable typeTable) {
        Intrinsics.m151744j(argument, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (argument.m155087y()) {
            return argument.m155084v();
        }
        if (argument.m155088z()) {
            return typeTable.m155416a(argument.m155085w());
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final ProtoBuf.Type m155412q(ProtoBuf.ValueParameter valueParameter, TypeTable typeTable) {
        Intrinsics.m151744j(valueParameter, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (valueParameter.m155278P()) {
            ProtoBuf.Type type = valueParameter.m155272J();
            Intrinsics.m151743i(type, "type");
            return type;
        }
        if (valueParameter.m155279Q()) {
            return typeTable.m155416a(valueParameter.m155273K());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    /* JADX INFO: renamed from: r */
    public static final ProtoBuf.Type m155413r(ProtoBuf.TypeAlias typeAlias, TypeTable typeTable) {
        Intrinsics.m151744j(typeAlias, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (typeAlias.m155162e0()) {
            ProtoBuf.Type underlyingType = typeAlias.m155155X();
            Intrinsics.m151743i(underlyingType, "underlyingType");
            return underlyingType;
        }
        if (typeAlias.m155163f0()) {
            return typeTable.m155416a(typeAlias.m155156Y());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    /* JADX INFO: renamed from: s */
    public static final List m155414s(ProtoBuf.TypeParameter typeParameter, TypeTable typeTable) {
        Intrinsics.m151744j(typeParameter, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        List listM155205P = typeParameter.m155205P();
        if (listM155205P.isEmpty()) {
            listM155205P = null;
        }
        if (listM155205P == null) {
            List upperBoundIdList = typeParameter.m155204O();
            Intrinsics.m151743i(upperBoundIdList, "upperBoundIdList");
            List<Integer> list = upperBoundIdList;
            listM155205P = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (Integer it : list) {
                Intrinsics.m151743i(it, "it");
                listM155205P.add(typeTable.m155416a(it.intValue()));
            }
        }
        return listM155205P;
    }

    /* JADX INFO: renamed from: t */
    public static final ProtoBuf.Type m155415t(ProtoBuf.ValueParameter valueParameter, TypeTable typeTable) {
        Intrinsics.m151744j(valueParameter, "<this>");
        Intrinsics.m151744j(typeTable, "typeTable");
        if (valueParameter.m155280R()) {
            return valueParameter.m155274L();
        }
        if (valueParameter.m155281S()) {
            return typeTable.m155416a(valueParameter.m155275M());
        }
        return null;
    }
}
