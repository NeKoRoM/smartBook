package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Functions {

    /* JADX INFO: loaded from: classes5.dex */
    private static class ConstantFunction<E> implements Function<Object, E>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Object f86001b;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return this.f86001b;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof ConstantFunction) {
                return Objects.m79272a(this.f86001b, ((ConstantFunction) obj).f86001b);
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.f86001b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86001b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
            sb.append("Functions.constant(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class ForMapWithDefault<K, V> implements Function<K, V>, Serializable {

        /* JADX INFO: renamed from: b */
        final Map f86002b;

        /* JADX INFO: renamed from: c */
        final Object f86003c;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            Object obj2 = this.f86002b.get(obj);
            return (obj2 != null || this.f86002b.containsKey(obj)) ? NullnessCasts.m79271a(obj2) : this.f86003c;
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof ForMapWithDefault)) {
                return false;
            }
            ForMapWithDefault forMapWithDefault = (ForMapWithDefault) obj;
            return this.f86002b.equals(forMapWithDefault.f86002b) && Objects.m79272a(this.f86003c, forMapWithDefault.f86003c);
        }

        public int hashCode() {
            return Objects.m79273b(this.f86002b, this.f86003c);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86002b);
            String strValueOf2 = String.valueOf(this.f86003c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
            sb.append("Functions.forMap(");
            sb.append(strValueOf);
            sb.append(", defaultValue=");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class FunctionComposition<A, B, C> implements Function<A, C>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Function f86004b;

        /* JADX INFO: renamed from: c */
        private final Function f86005c;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return this.f86004b.apply(this.f86005c.apply(obj));
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof FunctionComposition)) {
                return false;
            }
            FunctionComposition functionComposition = (FunctionComposition) obj;
            return this.f86005c.equals(functionComposition.f86005c) && this.f86004b.equals(functionComposition.f86004b);
        }

        public int hashCode() {
            return this.f86005c.hashCode() ^ this.f86004b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86004b);
            String strValueOf2 = String.valueOf(this.f86005c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append("(");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class FunctionForMapNoDefault<K, V> implements Function<K, V>, Serializable {

        /* JADX INFO: renamed from: b */
        final Map f86006b;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            Object obj2 = this.f86006b.get(obj);
            Preconditions.m79296j(obj2 != null || this.f86006b.containsKey(obj), "Key '%s' not present in map", obj);
            return NullnessCasts.m79271a(obj2);
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof FunctionForMapNoDefault) {
                return this.f86006b.equals(((FunctionForMapNoDefault) obj).f86006b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86006b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86006b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
            sb.append("Functions.forMap(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private enum IdentityFunction implements Function<Object, Object> {
        INSTANCE;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return obj;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.identity()";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class PredicateFunction<T> implements Function<T, Boolean>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Predicate f86009b;

        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Object obj) {
            return Boolean.valueOf(this.f86009b.apply(obj));
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof PredicateFunction) {
                return this.f86009b.equals(((PredicateFunction) obj).f86009b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86009b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86009b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
            sb.append("Functions.forPredicate(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class SupplierFunction<F, T> implements Function<F, T>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Supplier f86010b;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return this.f86010b.get();
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof SupplierFunction) {
                return this.f86010b.equals(((SupplierFunction) obj).f86010b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86010b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86010b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
            sb.append("Functions.forSupplier(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private enum ToStringFunction implements Function<Object, String> {
        INSTANCE;

        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String apply(Object obj) {
            Preconditions.m79303q(obj);
            return obj.toString();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }
    }
}
