package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Suppliers {

    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    static class ExpiringMemoizingSupplier<T> implements Supplier<T>, Serializable {

        /* JADX INFO: renamed from: b */
        final Supplier f86111b;

        /* JADX INFO: renamed from: c */
        final long f86112c;

        /* JADX INFO: renamed from: d */
        volatile transient Object f86113d;

        /* JADX INFO: renamed from: f */
        volatile transient long f86114f;

        @Override // com.google.common.base.Supplier
        public Object get() {
            long j3 = this.f86114f;
            long jM79285g = Platform.m79285g();
            if (j3 == 0 || jM79285g - j3 >= 0) {
                synchronized (this) {
                    try {
                        if (j3 == this.f86114f) {
                            Object obj = this.f86111b.get();
                            this.f86113d = obj;
                            long j4 = jM79285g + this.f86112c;
                            if (j4 == 0) {
                                j4 = 1;
                            }
                            this.f86114f = j4;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return NullnessCasts.m79271a(this.f86113d);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86111b);
            long j3 = this.f86112c;
            StringBuilder sb = new StringBuilder(strValueOf.length() + 62);
            sb.append("Suppliers.memoizeWithExpiration(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(j3);
            sb.append(", NANOS)");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @VisibleForTesting
    static class MemoizingSupplier<T> implements Supplier<T>, Serializable {

        /* JADX INFO: renamed from: b */
        final Supplier f86115b;

        /* JADX INFO: renamed from: c */
        volatile transient boolean f86116c;

        /* JADX INFO: renamed from: d */
        transient Object f86117d;

        MemoizingSupplier(Supplier supplier) {
            this.f86115b = (Supplier) Preconditions.m79303q(supplier);
        }

        @Override // com.google.common.base.Supplier
        public Object get() {
            if (!this.f86116c) {
                synchronized (this) {
                    try {
                        if (!this.f86116c) {
                            Object obj = this.f86115b.get();
                            this.f86117d = obj;
                            this.f86116c = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return NullnessCasts.m79271a(this.f86117d);
        }

        public String toString() {
            Object string;
            if (this.f86116c) {
                String strValueOf = String.valueOf(this.f86117d);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(strValueOf);
                sb.append(">");
                string = sb.toString();
            } else {
                string = this.f86115b;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @VisibleForTesting
    static class NonSerializableMemoizingSupplier<T> implements Supplier<T> {

        /* JADX INFO: renamed from: b */
        volatile Supplier f86118b;

        /* JADX INFO: renamed from: c */
        volatile boolean f86119c;

        /* JADX INFO: renamed from: d */
        Object f86120d;

        NonSerializableMemoizingSupplier(Supplier supplier) {
            this.f86118b = (Supplier) Preconditions.m79303q(supplier);
        }

        @Override // com.google.common.base.Supplier
        public Object get() {
            if (!this.f86119c) {
                synchronized (this) {
                    try {
                        if (!this.f86119c) {
                            Supplier supplier = this.f86118b;
                            java.util.Objects.requireNonNull(supplier);
                            Object obj = supplier.get();
                            this.f86120d = obj;
                            this.f86119c = true;
                            this.f86118b = null;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return NullnessCasts.m79271a(this.f86120d);
        }

        public String toString() {
            Object string = this.f86118b;
            if (string == null) {
                String strValueOf = String.valueOf(this.f86120d);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(strValueOf);
                sb.append(">");
                string = sb.toString();
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class SupplierComposition<F, T> implements Supplier<T>, Serializable {

        /* JADX INFO: renamed from: b */
        final Function f86121b;

        /* JADX INFO: renamed from: c */
        final Supplier f86122c;

        public boolean equals(Object obj) {
            if (!(obj instanceof SupplierComposition)) {
                return false;
            }
            SupplierComposition supplierComposition = (SupplierComposition) obj;
            return this.f86121b.equals(supplierComposition.f86121b) && this.f86122c.equals(supplierComposition.f86122c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.base.Supplier
        public Object get() {
            return this.f86121b.apply(this.f86122c.get());
        }

        public int hashCode() {
            return Objects.m79273b(this.f86121b, this.f86122c);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86121b);
            String strValueOf2 = String.valueOf(this.f86122c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
            sb.append("Suppliers.compose(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private interface SupplierFunction<T> extends Function<Supplier<T>, T> {
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum SupplierFunctionImpl implements SupplierFunction<Object> {
        INSTANCE;

        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object apply(Supplier supplier) {
            return supplier.get();
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class SupplierOfInstance<T> implements Supplier<T>, Serializable {

        /* JADX INFO: renamed from: b */
        final Object f86125b;

        SupplierOfInstance(Object obj) {
            this.f86125b = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return Objects.m79272a(this.f86125b, ((SupplierOfInstance) obj).f86125b);
            }
            return false;
        }

        @Override // com.google.common.base.Supplier
        public Object get() {
            return this.f86125b;
        }

        public int hashCode() {
            return Objects.m79273b(this.f86125b);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86125b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Suppliers.ofInstance(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class ThreadSafeSupplier<T> implements Supplier<T>, Serializable {

        /* JADX INFO: renamed from: b */
        final Supplier f86126b;

        @Override // com.google.common.base.Supplier
        public Object get() {
            Object obj;
            synchronized (this.f86126b) {
                obj = this.f86126b.get();
            }
            return obj;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86126b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("Suppliers.synchronizedSupplier(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Supplier m79369a(Supplier supplier) {
        if ((supplier instanceof NonSerializableMemoizingSupplier) || (supplier instanceof MemoizingSupplier)) {
            return supplier;
        }
        return supplier instanceof Serializable ? new MemoizingSupplier(supplier) : new NonSerializableMemoizingSupplier(supplier);
    }

    /* JADX INFO: renamed from: b */
    public static Supplier m79370b(Object obj) {
        return new SupplierOfInstance(obj);
    }
}
