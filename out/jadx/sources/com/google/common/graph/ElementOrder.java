package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.errorprone.annotations.Immutable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes14.dex */
@Immutable
@Beta
@ElementTypesAreNonnullByDefault
public final class ElementOrder<T> {

    /* JADX INFO: renamed from: a */
    private final Type f87552a;

    /* JADX INFO: renamed from: b */
    private final Comparator f87553b;

    /* JADX INFO: renamed from: com.google.common.graph.ElementOrder$1 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C112941 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87554a;

        static {
            int[] iArr = new int[Type.values().length];
            f87554a = iArr;
            try {
                iArr[Type.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87554a[Type.INSERTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87554a[Type.STABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87554a[Type.SORTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public enum Type {
        UNORDERED,
        STABLE,
        INSERTION,
        SORTED
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElementOrder)) {
            return false;
        }
        ElementOrder elementOrder = (ElementOrder) obj;
        return this.f87552a == elementOrder.f87552a && Objects.m79272a(this.f87553b, elementOrder.f87553b);
    }

    public int hashCode() {
        return Objects.m79273b(this.f87552a, this.f87553b);
    }

    public String toString() {
        MoreObjects.ToStringHelper toStringHelperM79269d = MoreObjects.m79259c(this).m79269d("type", this.f87552a);
        Comparator comparator = this.f87553b;
        if (comparator != null) {
            toStringHelperM79269d.m79269d("comparator", comparator);
        }
        return toStringHelperM79269d.toString();
    }
}
