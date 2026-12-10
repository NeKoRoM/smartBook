package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* JADX INFO: loaded from: classes4.dex */
public interface KotlinTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final KotlinTypeChecker f179909a = NewKotlinTypeChecker.f179929b.m157523a();

    /* JADX INFO: loaded from: classes7.dex */
    public interface TypeConstructorEquality {
        /* JADX INFO: renamed from: a */
        boolean mo156318a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2);
    }

    /* JADX INFO: renamed from: a */
    boolean mo157492a(KotlinType kotlinType, KotlinType kotlinType2);

    /* JADX INFO: renamed from: d */
    boolean mo157493d(KotlinType kotlinType, KotlinType kotlinType2);
}
