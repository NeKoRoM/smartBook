package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes6.dex */
public interface TypeSystemCommonBackendContext extends TypeSystemContext {
    /* JADX INFO: renamed from: P */
    boolean mo156468P(KotlinTypeMarker kotlinTypeMarker, FqName fqName);

    /* JADX INFO: renamed from: R */
    KotlinTypeMarker mo156470R(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: c0 */
    boolean mo156484c0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: g0 */
    PrimitiveType mo156492g0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: h */
    boolean mo156493h(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: m0 */
    PrimitiveType mo156504m0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: u0 */
    FqNameUnsafe mo156520u0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: w0 */
    KotlinTypeMarker mo156524w0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: y */
    KotlinTypeMarker mo156527y(TypeParameterMarker typeParameterMarker);
}
