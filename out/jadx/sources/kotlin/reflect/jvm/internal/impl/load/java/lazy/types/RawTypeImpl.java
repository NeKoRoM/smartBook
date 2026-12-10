package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class RawTypeImpl extends FlexibleType implements RawType {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RawTypeImpl(SimpleType lowerBound, SimpleType upperBound) {
        this(lowerBound, upperBound, false);
        Intrinsics.m151744j(lowerBound, "lowerBound");
        Intrinsics.m151744j(upperBound, "upperBound");
    }

    private RawTypeImpl(SimpleType simpleType, SimpleType simpleType2, boolean z2) {
        super(simpleType, simpleType2);
        if (z2) {
            return;
        }
        KotlinTypeChecker.f179909a.mo157493d(simpleType, simpleType2);
    }

    /* JADX INFO: renamed from: W0 */
    private static final boolean m153877W0(String str, String str2) {
        return Intrinsics.m151739e(str, StringsKt.m157984D0(str2, "out ")) || Intrinsics.m151739e(str2, "*");
    }

    /* JADX INFO: renamed from: X0 */
    private static final List m153878X0(DescriptorRenderer descriptorRenderer, KotlinType kotlinType) {
        List listMo156537H0 = kotlinType.mo156537H0();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo156537H0, 10));
        Iterator it = listMo156537H0.iterator();
        while (it.hasNext()) {
            arrayList.add(descriptorRenderer.mo156053x((TypeProjection) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Y0 */
    private static final String m153879Y0(String str, String str2) {
        if (!StringsKt.m158005V(str, '<', false, 2, null)) {
            return str;
        }
        return StringsKt.m158030h1(str, '<', null, 2, null) + '<' + str2 + '>' + StringsKt.m158022d1(str, '>', null, 2, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153884Q0() {
        return m157194R0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: T0 */
    public String mo153885T0(DescriptorRenderer renderer, DescriptorRendererOptions options) {
        Pair pair;
        Intrinsics.m151744j(renderer, "renderer");
        Intrinsics.m151744j(options, "options");
        String strMo156052w = renderer.mo156052w(m157194R0());
        String strMo156052w2 = renderer.mo156052w(m157195S0());
        if (options.getDebugMode()) {
            return "raw (" + strMo156052w + ".." + strMo156052w2 + ')';
        }
        if (m157195S0().mo156537H0().isEmpty()) {
            return renderer.mo156049t(strMo156052w, strMo156052w2, TypeUtilsKt.m157608i(this));
        }
        List listM153878X0 = m153878X0(renderer, m157194R0());
        List listM153878X1 = m153878X0(renderer, m157195S0());
        List list = listM153878X0;
        String strE0 = CollectionsKt.m151091E0(list, ", ", null, null, 0, null, new Function1<String, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl$render$newArgs$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(String it) {
                Intrinsics.m151744j(it, "it");
                return "(raw) " + it;
            }
        }, 30, null);
        List listY1 = CollectionsKt.m151157y1(list, listM153878X1);
        if (!(listY1 instanceof Collection) || !listY1.isEmpty()) {
            Iterator it = listY1.iterator();
            do {
                if (!it.hasNext()) {
                    strMo156052w2 = m153879Y0(strMo156052w2, strE0);
                    break;
                }
                pair = (Pair) it.next();
            } while (m153877W0((String) pair.m150681e(), (String) pair.m150682f()));
        } else {
            strMo156052w2 = m153879Y0(strMo156052w2, strE0);
            break;
        }
        String strM153879Y0 = m153879Y0(strMo156052w, strE0);
        return Intrinsics.m151739e(strM153879Y0, strMo156052w2) ? strM153879Y0 : renderer.mo156049t(strM153879Y0, strMo156052w2, TypeUtilsKt.m157608i(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl mo153881N0(boolean z2) {
        return new RawTypeImpl(m157194R0().mo153881N0(z2), m157195S0().mo153881N0(z2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public FlexibleType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType kotlinTypeMo157160a = kotlinTypeRefiner.mo157160a(m157194R0());
        Intrinsics.m151742h(kotlinTypeMo157160a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType kotlinTypeMo157160a2 = kotlinTypeRefiner.mo157160a(m157195S0());
        Intrinsics.m151742h(kotlinTypeMo157160a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new RawTypeImpl((SimpleType) kotlinTypeMo157160a, (SimpleType) kotlinTypeMo157160a2, true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public RawTypeImpl mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return new RawTypeImpl(m157194R0().mo153883P0(newAttributes), m157195S0().mo153883P0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        ClassifierDescriptor classifierDescriptorMo152538d = mo156539J0().mo152538d();
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = null;
        Object[] objArr = 0;
        ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
        if (classDescriptor != null) {
            MemberScope memberScopeMo152685v0 = classDescriptor.mo152685v0(new RawSubstitution(typeParameterUpperBoundEraser, 1, objArr == true ? 1 : 0));
            Intrinsics.m151743i(memberScopeMo152685v0, "classDescriptor.getMemberScope(RawSubstitution())");
            return memberScopeMo152685v0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo156539J0().mo152538d()).toString());
    }
}
