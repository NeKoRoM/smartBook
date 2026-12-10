package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Converter<A, B> implements Function<A, B> {

    /* JADX INFO: renamed from: b */
    private final boolean f85972b;

    /* JADX INFO: renamed from: com.google.common.base.Converter$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C110141 implements Iterable<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Iterable f85973b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Converter f85974c;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new Iterator<Object>() { // from class: com.google.common.base.Converter.1.1

                /* JADX INFO: renamed from: b */
                private final Iterator f85975b;

                {
                    this.f85975b = C110141.this.f85973b.iterator();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f85975b.hasNext();
                }

                @Override // java.util.Iterator
                public Object next() {
                    return C110141.this.f85974c.m79219a(this.f85975b.next());
                }

                @Override // java.util.Iterator
                public void remove() {
                    this.f85975b.remove();
                }
            };
        }
    }

    private static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {

        /* JADX INFO: renamed from: c */
        final Converter f85977c;

        /* JADX INFO: renamed from: d */
        final Converter f85978d;

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: b */
        Object mo79220b(Object obj) {
            return this.f85977c.mo79220b(this.f85978d.mo79220b(obj));
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: c */
        Object mo79221c(Object obj) {
            return this.f85978d.mo79221c(this.f85977c.mo79221c(obj));
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: d */
        protected Object mo79180d(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: e */
        protected Object mo79181e(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof ConverterComposition)) {
                return false;
            }
            ConverterComposition converterComposition = (ConverterComposition) obj;
            return this.f85977c.equals(converterComposition.f85977c) && this.f85978d.equals(converterComposition.f85978d);
        }

        public int hashCode() {
            return (this.f85977c.hashCode() * 31) + this.f85978d.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f85977c);
            String strValueOf2 = String.valueOf(this.f85978d);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 10 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(".andThen(");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {

        /* JADX INFO: renamed from: c */
        private final Function f85979c;

        /* JADX INFO: renamed from: d */
        private final Function f85980d;

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: d */
        protected Object mo79180d(Object obj) {
            return this.f85980d.apply(obj);
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: e */
        protected Object mo79181e(Object obj) {
            return this.f85979c.apply(obj);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof FunctionBasedConverter)) {
                return false;
            }
            FunctionBasedConverter functionBasedConverter = (FunctionBasedConverter) obj;
            return this.f85979c.equals(functionBasedConverter.f85979c) && this.f85980d.equals(functionBasedConverter.f85980d);
        }

        public int hashCode() {
            return (this.f85979c.hashCode() * 31) + this.f85980d.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f85979c);
            String strValueOf2 = String.valueOf(this.f85980d);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 18 + strValueOf2.length());
            sb.append("Converter.from(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {

        /* JADX INFO: renamed from: c */
        static final IdentityConverter f85981c = new IdentityConverter();

        private IdentityConverter() {
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: d */
        protected Object mo79180d(Object obj) {
            return obj;
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: e */
        protected Object mo79181e(Object obj) {
            return obj;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class ReverseConverter<A, B> extends Converter<B, A> implements Serializable {

        /* JADX INFO: renamed from: c */
        final Converter f85982c;

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: b */
        Object mo79220b(Object obj) {
            return this.f85982c.mo79221c(obj);
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: c */
        Object mo79221c(Object obj) {
            return this.f85982c.mo79220b(obj);
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: d */
        protected Object mo79180d(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: e */
        protected Object mo79181e(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof ReverseConverter) {
                return this.f85982c.equals(((ReverseConverter) obj).f85982c);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f85982c.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f85982c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 10);
            sb.append(strValueOf);
            sb.append(".reverse()");
            return sb.toString();
        }
    }

    protected Converter() {
        this(true);
    }

    Converter(boolean z2) {
        this.f85972b = z2;
    }

    /* JADX INFO: renamed from: f */
    private Object m79217f(Object obj) {
        return mo79180d(NullnessCasts.m79271a(obj));
    }

    /* JADX INFO: renamed from: g */
    private Object m79218g(Object obj) {
        return mo79181e(NullnessCasts.m79271a(obj));
    }

    /* JADX INFO: renamed from: a */
    public final Object m79219a(Object obj) {
        return mo79221c(obj);
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        return m79219a(obj);
    }

    /* JADX INFO: renamed from: b */
    Object mo79220b(Object obj) {
        if (!this.f85972b) {
            return m79217f(obj);
        }
        if (obj == null) {
            return null;
        }
        return Preconditions.m79303q(mo79180d(obj));
    }

    /* JADX INFO: renamed from: c */
    Object mo79221c(Object obj) {
        if (!this.f85972b) {
            return m79218g(obj);
        }
        if (obj == null) {
            return null;
        }
        return Preconditions.m79303q(mo79181e(obj));
    }

    /* JADX INFO: renamed from: d */
    protected abstract Object mo79180d(Object obj);

    /* JADX INFO: renamed from: e */
    protected abstract Object mo79181e(Object obj);

    @Override // com.google.common.base.Function
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
