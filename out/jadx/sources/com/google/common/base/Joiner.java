package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class Joiner {

    /* JADX INFO: renamed from: a */
    private final String f86015a;

    /* JADX INFO: renamed from: com.google.common.base.Joiner$2 */
    /* JADX INFO: loaded from: classes3.dex */
    class C110182 extends Joiner {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Joiner f86018b;

        @Override // com.google.common.base.Joiner
        /* JADX INFO: renamed from: b */
        public Appendable mo79245b(Appendable appendable, Iterator it) throws IOException {
            Preconditions.m79304r(appendable, "appendable");
            Preconditions.m79304r(it, "parts");
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    appendable.append(this.f86018b.mo79251j(next));
                    break;
                }
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                if (next2 != null) {
                    appendable.append(this.f86018b.f86015a);
                    appendable.append(this.f86018b.mo79251j(next2));
                }
            }
            return appendable;
        }

        @Override // com.google.common.base.Joiner
        /* JADX INFO: renamed from: k */
        public Joiner mo79252k(String str) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // com.google.common.base.Joiner
        /* JADX INFO: renamed from: l */
        public MapJoiner mo79253l(String str) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.Joiner$3 */
    /* JADX INFO: loaded from: classes11.dex */
    class C110193 extends AbstractList<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object[] f86019b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f86020c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Object f86021d;

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i3) {
            if (i3 != 0) {
                return i3 != 1 ? this.f86019b[i3 - 2] : this.f86021d;
            }
            return this.f86020c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86019b.length + 2;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class MapJoiner {

        /* JADX INFO: renamed from: a */
        private final Joiner f86022a;

        /* JADX INFO: renamed from: b */
        private final String f86023b;

        private MapJoiner(Joiner joiner, String str) {
            this.f86022a = joiner;
            this.f86023b = (String) Preconditions.m79303q(str);
        }

        /* JADX INFO: renamed from: a */
        public Appendable m79254a(Appendable appendable, Iterator it) throws IOException {
            Preconditions.m79303q(appendable);
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                appendable.append(this.f86022a.mo79251j(entry.getKey()));
                appendable.append(this.f86023b);
                appendable.append(this.f86022a.mo79251j(entry.getValue()));
                while (it.hasNext()) {
                    appendable.append(this.f86022a.f86015a);
                    Map.Entry entry2 = (Map.Entry) it.next();
                    appendable.append(this.f86022a.mo79251j(entry2.getKey()));
                    appendable.append(this.f86023b);
                    appendable.append(this.f86022a.mo79251j(entry2.getValue()));
                }
            }
            return appendable;
        }

        /* JADX INFO: renamed from: b */
        public StringBuilder m79255b(StringBuilder sb, Iterable iterable) {
            return m79256c(sb, iterable.iterator());
        }

        /* JADX INFO: renamed from: c */
        public StringBuilder m79256c(StringBuilder sb, Iterator it) {
            try {
                m79254a(sb, it);
                return sb;
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }
    }

    private Joiner(Joiner joiner) {
        this.f86015a = joiner.f86015a;
    }

    private Joiner(String str) {
        this.f86015a = (String) Preconditions.m79303q(str);
    }

    /* JADX INFO: renamed from: h */
    public static Joiner m79243h(char c3) {
        return new Joiner(String.valueOf(c3));
    }

    /* JADX INFO: renamed from: i */
    public static Joiner m79244i(String str) {
        return new Joiner(str);
    }

    /* JADX INFO: renamed from: b */
    public Appendable mo79245b(Appendable appendable, Iterator it) throws IOException {
        Preconditions.m79303q(appendable);
        if (it.hasNext()) {
            appendable.append(mo79251j(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f86015a);
                appendable.append(mo79251j(it.next()));
            }
        }
        return appendable;
    }

    /* JADX INFO: renamed from: c */
    public final StringBuilder m79246c(StringBuilder sb, Iterable iterable) {
        return m79247d(sb, iterable.iterator());
    }

    /* JADX INFO: renamed from: d */
    public final StringBuilder m79247d(StringBuilder sb, Iterator it) {
        try {
            mo79245b(sb, it);
            return sb;
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m79248e(Iterable iterable) {
        return m79249f(iterable.iterator());
    }

    /* JADX INFO: renamed from: f */
    public final String m79249f(Iterator it) {
        return m79247d(new StringBuilder(), it).toString();
    }

    /* JADX INFO: renamed from: g */
    public final String m79250g(Object[] objArr) {
        return m79248e(Arrays.asList(objArr));
    }

    /* JADX INFO: renamed from: j */
    CharSequence mo79251j(Object obj) {
        java.util.Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: k */
    public Joiner mo79252k(final String str) {
        Preconditions.m79303q(str);
        return new Joiner(this) { // from class: com.google.common.base.Joiner.1
            @Override // com.google.common.base.Joiner
            /* JADX INFO: renamed from: j */
            CharSequence mo79251j(Object obj) {
                return obj == null ? str : Joiner.this.mo79251j(obj);
            }

            @Override // com.google.common.base.Joiner
            /* JADX INFO: renamed from: k */
            public Joiner mo79252k(String str2) {
                throw new UnsupportedOperationException("already specified useForNull");
            }
        };
    }

    /* JADX INFO: renamed from: l */
    public MapJoiner mo79253l(String str) {
        return new MapJoiner(str);
    }
}
