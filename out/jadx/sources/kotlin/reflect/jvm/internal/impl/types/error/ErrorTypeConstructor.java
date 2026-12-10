package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes9.dex */
public final class ErrorTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    private final ErrorTypeKind f179988a;

    /* JADX INFO: renamed from: b */
    private final String[] f179989b;

    /* JADX INFO: renamed from: c */
    private final String f179990c;

    public ErrorTypeConstructor(ErrorTypeKind kind, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(formatParams, "formatParams");
        this.f179988a = kind;
        this.f179989b = formatParams;
        String strM157558b = ErrorEntity.ERROR_TYPE.m157558b();
        String strM157573b = kind.m157573b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM157573b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m151743i(str, "format(this, *args)");
        String str2 = String.format(strM157558b, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.m151743i(str2, "format(this, *args)");
        this.f179990c = str2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: a */
    public TypeConstructor mo152895a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: d */
    public ClassifierDescriptor mo152538d() {
        return ErrorUtils.f180078a.m157585h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: e */
    public boolean mo152539e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final ErrorTypeKind m157570f() {
        return this.f179988a;
    }

    /* JADX INFO: renamed from: g */
    public final String m157571g(int i3) {
        return this.f179989b[i3];
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public List getParameters() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: i */
    public Collection mo152897i() {
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo152898o() {
        return DefaultBuiltIns.f176421h.m152355a();
    }

    public String toString() {
        return this.f179990c;
    }
}
