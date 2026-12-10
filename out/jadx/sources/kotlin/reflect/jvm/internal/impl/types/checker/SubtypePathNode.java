package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes9.dex */
final class SubtypePathNode {

    /* JADX INFO: renamed from: a */
    private final KotlinType f179939a;

    /* JADX INFO: renamed from: b */
    private final SubtypePathNode f179940b;

    public SubtypePathNode(KotlinType type, SubtypePathNode subtypePathNode) {
        Intrinsics.m151744j(type, "type");
        this.f179939a = type;
        this.f179940b = subtypePathNode;
    }

    /* JADX INFO: renamed from: a */
    public final SubtypePathNode m157532a() {
        return this.f179940b;
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType m157533b() {
        return this.f179939a;
    }
}
