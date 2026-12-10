package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class AbstractNullabilityChecker {

    /* JADX INFO: renamed from: a */
    public static final AbstractNullabilityChecker f179728a = new AbstractNullabilityChecker();

    private AbstractNullabilityChecker() {
    }

    /* JADX INFO: renamed from: c */
    private final boolean m157106c(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        if (typeSystemContextM157319j.mo156528y0(simpleTypeMarker)) {
            return true;
        }
        if (typeSystemContextM157319j.mo156509p(simpleTypeMarker)) {
            return false;
        }
        if (typeCheckerState.m157323n() && typeSystemContextM157319j.mo156515s(simpleTypeMarker)) {
            return true;
        }
        return typeSystemContextM157319j.mo156457F0(typeSystemContextM157319j.mo156487e(simpleTypeMarker), typeConstructorMarker);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m157107e(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        if (AbstractTypeChecker.f179735b) {
            if (!typeSystemContextM157319j.mo156483c(simpleTypeMarker) && !typeSystemContextM157319j.mo156465M(typeSystemContextM157319j.mo156487e(simpleTypeMarker))) {
                typeCheckerState.m157321l(simpleTypeMarker);
            }
            if (!typeSystemContextM157319j.mo156483c(simpleTypeMarker2)) {
                typeCheckerState.m157321l(simpleTypeMarker2);
            }
        }
        if (typeSystemContextM157319j.mo156509p(simpleTypeMarker2) || typeSystemContextM157319j.mo156456F(simpleTypeMarker) || typeSystemContextM157319j.mo156477Y(simpleTypeMarker)) {
            return true;
        }
        if ((simpleTypeMarker instanceof CapturedTypeMarker) && typeSystemContextM157319j.mo156471S((CapturedTypeMarker) simpleTypeMarker)) {
            return true;
        }
        AbstractNullabilityChecker abstractNullabilityChecker = f179728a;
        if (abstractNullabilityChecker.m157108a(typeCheckerState, simpleTypeMarker, TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f179861a)) {
            return true;
        }
        if (typeSystemContextM157319j.mo156456F(simpleTypeMarker2) || abstractNullabilityChecker.m157108a(typeCheckerState, simpleTypeMarker2, TypeCheckerState.SupertypesPolicy.UpperIfFlexible.f179863a) || typeSystemContextM157319j.mo156521v(simpleTypeMarker)) {
            return false;
        }
        return abstractNullabilityChecker.m157109b(typeCheckerState, simpleTypeMarker, typeSystemContextM157319j.mo156487e(simpleTypeMarker2));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m157108a(TypeCheckerState typeCheckerState, SimpleTypeMarker type, TypeCheckerState.SupertypesPolicy supertypesPolicy) {
        Intrinsics.m151744j(typeCheckerState, "<this>");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(supertypesPolicy, "supertypesPolicy");
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        if ((typeSystemContextM157319j.mo156521v(type) && !typeSystemContextM157319j.mo156509p(type)) || typeSystemContextM157319j.mo156456F(type)) {
            return true;
        }
        typeCheckerState.m157320k();
        ArrayDeque arrayDequeM157317h = typeCheckerState.m157317h();
        Intrinsics.m151741g(arrayDequeM157317h);
        Set setM157318i = typeCheckerState.m157318i();
        Intrinsics.m151741g(setM157318i);
        arrayDequeM157317h.push(type);
        while (!arrayDequeM157317h.isEmpty()) {
            if (setM157318i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt.m151091E0(setM157318i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = (SimpleTypeMarker) arrayDequeM157317h.pop();
            Intrinsics.m151743i(current, "current");
            if (setM157318i.add(current)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy2 = typeSystemContextM157319j.mo156509p(current) ? TypeCheckerState.SupertypesPolicy.None.f179862a : supertypesPolicy;
                if (Intrinsics.m151739e(supertypesPolicy2, TypeCheckerState.SupertypesPolicy.None.f179862a)) {
                    supertypesPolicy2 = null;
                }
                if (supertypesPolicy2 == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextM157319j2 = typeCheckerState.m157319j();
                    Iterator it = typeSystemContextM157319j2.mo156508o0(typeSystemContextM157319j2.mo156487e(current)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerMo157330a = supertypesPolicy2.mo157330a(typeCheckerState, (KotlinTypeMarker) it.next());
                        if ((typeSystemContextM157319j.mo156521v(simpleTypeMarkerMo157330a) && !typeSystemContextM157319j.mo156509p(simpleTypeMarkerMo157330a)) || typeSystemContextM157319j.mo156456F(simpleTypeMarkerMo157330a)) {
                            typeCheckerState.m157315e();
                            return true;
                        }
                        arrayDequeM157317h.add(simpleTypeMarkerMo157330a);
                    }
                }
            }
        }
        typeCheckerState.m157315e();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m157109b(TypeCheckerState state, SimpleTypeMarker start, TypeConstructorMarker end) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(start, "start");
        Intrinsics.m151744j(end, "end");
        TypeSystemContext typeSystemContextM157319j = state.m157319j();
        if (f179728a.m157106c(state, start, end)) {
            return true;
        }
        state.m157320k();
        ArrayDeque arrayDequeM157317h = state.m157317h();
        Intrinsics.m151741g(arrayDequeM157317h);
        Set setM157318i = state.m157318i();
        Intrinsics.m151741g(setM157318i);
        arrayDequeM157317h.push(start);
        while (!arrayDequeM157317h.isEmpty()) {
            if (setM157318i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + CollectionsKt.m151091E0(setM157318i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = (SimpleTypeMarker) arrayDequeM157317h.pop();
            Intrinsics.m151743i(current, "current");
            if (setM157318i.add(current)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy = typeSystemContextM157319j.mo156509p(current) ? TypeCheckerState.SupertypesPolicy.None.f179862a : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f179861a;
                if (Intrinsics.m151739e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f179862a)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextM157319j2 = state.m157319j();
                    Iterator it = typeSystemContextM157319j2.mo156508o0(typeSystemContextM157319j2.mo156487e(current)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerMo157330a = supertypesPolicy.mo157330a(state, (KotlinTypeMarker) it.next());
                        if (f179728a.m157106c(state, simpleTypeMarkerMo157330a, end)) {
                            state.m157315e();
                            return true;
                        }
                        arrayDequeM157317h.add(simpleTypeMarkerMo157330a);
                    }
                }
            }
        }
        state.m157315e();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m157110d(TypeCheckerState state, SimpleTypeMarker subType, SimpleTypeMarker superType) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superType, "superType");
        return m157107e(state, subType, superType);
    }
}
