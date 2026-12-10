package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.StrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes12.dex */
public abstract class KotlinType implements Annotated, KotlinTypeMarker {

    /* JADX INFO: renamed from: b */
    private int f179799b;

    private KotlinType() {
    }

    public /* synthetic */ KotlinType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: G0 */
    private final int m157218G0() {
        return KotlinTypeKt.m157237a(this) ? super.hashCode() : (((mo156539J0().hashCode() * 31) + mo156537H0().hashCode()) * 31) + (mo153952K0() ? 1 : 0);
    }

    /* JADX INFO: renamed from: H0 */
    public abstract List mo156537H0();

    /* JADX INFO: renamed from: I0 */
    public abstract TypeAttributes mo156538I0();

    /* JADX INFO: renamed from: J0 */
    public abstract TypeConstructor mo156539J0();

    /* JADX INFO: renamed from: K0 */
    public abstract boolean mo153952K0();

    /* JADX INFO: renamed from: L0 */
    public abstract KotlinType mo153880L0(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: M0 */
    public abstract UnwrappedType mo157219M0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KotlinType)) {
            return false;
        }
        KotlinType kotlinType = (KotlinType) obj;
        return mo153952K0() == kotlinType.mo153952K0() && StrictEqualityTypeChecker.f179938a.m157531a(mo157219M0(), kotlinType.mo157219M0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return AnnotationsTypeAttributeKt.m157167a(mo156538I0());
    }

    public final int hashCode() {
        int i3 = this.f179799b;
        if (i3 != 0) {
            return i3;
        }
        int iM157218G0 = m157218G0();
        this.f179799b = iM157218G0;
        return iM157218G0;
    }

    /* JADX INFO: renamed from: q */
    public abstract MemberScope mo153889q();
}
