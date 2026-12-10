package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;

/* JADX INFO: loaded from: classes6.dex */
public interface TypeProjection extends TypeArgumentMarker {
    /* JADX INFO: renamed from: a */
    TypeProjection mo157262a(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: b */
    boolean mo157263b();

    /* JADX INFO: renamed from: c */
    Variance mo157264c();

    KotlinType getType();
}
