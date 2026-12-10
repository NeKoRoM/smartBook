package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorType extends SimpleType {

    /* JADX INFO: renamed from: c */
    private final TypeConstructor f179981c;

    /* JADX INFO: renamed from: d */
    private final MemberScope f179982d;

    /* JADX INFO: renamed from: f */
    private final ErrorTypeKind f179983f;

    /* JADX INFO: renamed from: g */
    private final List f179984g;

    /* JADX INFO: renamed from: h */
    private final boolean f179985h;

    /* JADX INFO: renamed from: i */
    private final String[] f179986i;

    /* JADX INFO: renamed from: j */
    private final String f179987j;

    public ErrorType(TypeConstructor constructor, MemberScope memberScope, ErrorTypeKind kind, List arguments, boolean z2, String... formatParams) {
        Intrinsics.m151744j(constructor, "constructor");
        Intrinsics.m151744j(memberScope, "memberScope");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(arguments, "arguments");
        Intrinsics.m151744j(formatParams, "formatParams");
        this.f179981c = constructor;
        this.f179982d = memberScope;
        this.f179983f = kind;
        this.f179984g = arguments;
        this.f179985h = z2;
        this.f179986i = formatParams;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String strM157573b = kind.m157573b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM157573b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m151743i(str, "format(format, *args)");
        this.f179987j = str;
    }

    public /* synthetic */ ErrorType(TypeConstructor typeConstructor, MemberScope memberScope, ErrorTypeKind errorTypeKind, List list, boolean z2, String[] strArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeConstructor, memberScope, errorTypeKind, (i3 & 8) != 0 ? CollectionsKt.m151042n() : list, (i3 & 16) != 0 ? false : z2, strArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return this.f179984g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return TypeAttributes.f179844c.m157306h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo156539J0() {
        return this.f179981c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return this.f179985h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153881N0(boolean z2) {
        TypeConstructor typeConstructorMo156539J0 = mo156539J0();
        MemberScope memberScopeMo153889q = mo153889q();
        ErrorTypeKind errorTypeKind = this.f179983f;
        List listMo156537H0 = mo156537H0();
        String[] strArr = this.f179986i;
        return new ErrorType(typeConstructorMo156539J0, memberScopeMo153889q, errorTypeKind, listMo156537H0, z2, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: R0 */
    public SimpleType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return this;
    }

    /* JADX INFO: renamed from: S0 */
    public final String m157566S0() {
        return this.f179987j;
    }

    /* JADX INFO: renamed from: T0 */
    public final ErrorTypeKind m157567T0() {
        return this.f179983f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public ErrorType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX INFO: renamed from: V0 */
    public final ErrorType m157569V0(List newArguments) {
        Intrinsics.m151744j(newArguments, "newArguments");
        TypeConstructor typeConstructorMo156539J0 = mo156539J0();
        MemberScope memberScopeMo153889q = mo153889q();
        ErrorTypeKind errorTypeKind = this.f179983f;
        boolean zMo153952K0 = mo153952K0();
        String[] strArr = this.f179986i;
        return new ErrorType(typeConstructorMo156539J0, memberScopeMo153889q, errorTypeKind, newArguments, zMo153952K0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return this.f179982d;
    }
}
