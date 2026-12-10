package co.touchlab.stately.collections;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006¨\u0006\f"}, m150671d2 = {"Lco/touchlab/stately/collections/MutableSetWrapper;", "E", "Lco/touchlab/stately/collections/MutableCollectionWrapper;", "", "set", "<init>", "(Ljava/util/Set;)V", "c", "Ljava/util/Set;", "getSet$stately_concurrent_collections", "()Ljava/util/Set;", "g", "stately-concurrent-collections"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class MutableSetWrapper<E> extends MutableCollectionWrapper<E> implements Set<E>, KMutableSet {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Set set;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableSetWrapper(Set set) {
        super(set);
        Intrinsics.m151744j(set, "set");
        this.set = set;
    }

    /* JADX INFO: renamed from: g */
    public final void m42786g(Set set) {
        Intrinsics.m151744j(set, "<set-?>");
        this.set = set;
    }
}
