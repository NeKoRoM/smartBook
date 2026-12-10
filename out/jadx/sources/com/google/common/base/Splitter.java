package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Splitter {

    /* JADX INFO: renamed from: a */
    private final CharMatcher f86057a;

    /* JADX INFO: renamed from: b */
    private final boolean f86058b;

    /* JADX INFO: renamed from: c */
    private final Strategy f86059c;

    /* JADX INFO: renamed from: d */
    private final int f86060d;

    /* JADX INFO: renamed from: com.google.common.base.Splitter$4 */
    /* JADX INFO: loaded from: classes14.dex */
    class C110314 implements Strategy {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f86067a;

        @Override // com.google.common.base.Splitter.Strategy
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SplittingIterator mo79345a(Splitter splitter, CharSequence charSequence) {
            return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.4.1
                @Override // com.google.common.base.Splitter.SplittingIterator
                /* JADX INFO: renamed from: e */
                public int mo79347e(int i3) {
                    return i3;
                }

                @Override // com.google.common.base.Splitter.SplittingIterator
                /* JADX INFO: renamed from: f */
                public int mo79348f(int i3) {
                    int i4 = i3 + C110314.this.f86067a;
                    if (i4 < this.f86071d.length()) {
                        return i4;
                    }
                    return -1;
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.Splitter$5 */
    /* JADX INFO: loaded from: classes11.dex */
    class C110325 implements Iterable<String> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CharSequence f86069b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Splitter f86070c;

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.f86070c.m79340l(this.f86069b);
        }

        public String toString() {
            Joiner joinerM79244i = Joiner.m79244i(", ");
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            StringBuilder sbM79246c = joinerM79244i.m79246c(sb, this);
            sbM79246c.append(']');
            return sbM79246c.toString();
        }
    }

    @Beta
    public static final class MapSplitter {
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static abstract class SplittingIterator extends AbstractIterator<String> {

        /* JADX INFO: renamed from: d */
        final CharSequence f86071d;

        /* JADX INFO: renamed from: f */
        final CharMatcher f86072f;

        /* JADX INFO: renamed from: g */
        final boolean f86073g;

        /* JADX INFO: renamed from: h */
        int f86074h = 0;

        /* JADX INFO: renamed from: i */
        int f86075i;

        protected SplittingIterator(Splitter splitter, CharSequence charSequence) {
            this.f86072f = splitter.f86057a;
            this.f86073g = splitter.f86058b;
            this.f86075i = splitter.f86060d;
            this.f86071d = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo79162a() {
            int i3 = this.f86074h;
            while (true) {
                int i4 = this.f86074h;
                if (i4 == -1) {
                    return (String) m79163b();
                }
                int iMo79348f = mo79348f(i4);
                if (iMo79348f == -1) {
                    iMo79348f = this.f86071d.length();
                    this.f86074h = -1;
                } else {
                    this.f86074h = mo79347e(iMo79348f);
                }
                int i5 = this.f86074h;
                if (i5 == i3) {
                    int i6 = i5 + 1;
                    this.f86074h = i6;
                    if (i6 > this.f86071d.length()) {
                        this.f86074h = -1;
                    }
                } else {
                    while (i3 < iMo79348f && this.f86072f.mo79202o(this.f86071d.charAt(i3))) {
                        i3++;
                    }
                    while (iMo79348f > i3 && this.f86072f.mo79202o(this.f86071d.charAt(iMo79348f - 1))) {
                        iMo79348f--;
                    }
                    if (!this.f86073g || i3 != iMo79348f) {
                        int i7 = this.f86075i;
                        if (i7 == 1) {
                            iMo79348f = this.f86071d.length();
                            this.f86074h = -1;
                            while (iMo79348f > i3 && this.f86072f.mo79202o(this.f86071d.charAt(iMo79348f - 1))) {
                                iMo79348f--;
                            }
                        } else {
                            this.f86075i = i7 - 1;
                        }
                        return this.f86071d.subSequence(i3, iMo79348f).toString();
                    }
                    i3 = this.f86074h;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        abstract int mo79347e(int i3);

        /* JADX INFO: renamed from: f */
        abstract int mo79348f(int i3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private interface Strategy {
        /* JADX INFO: renamed from: a */
        Iterator mo79345a(Splitter splitter, CharSequence charSequence);
    }

    private Splitter(Strategy strategy) {
        this(strategy, false, CharMatcher.m79193s(), Integer.MAX_VALUE);
    }

    private Splitter(Strategy strategy, boolean z2, CharMatcher charMatcher, int i3) {
        this.f86059c = strategy;
        this.f86058b = z2;
        this.f86057a = charMatcher;
        this.f86060d = i3;
    }

    /* JADX INFO: renamed from: f */
    public static Splitter m79335f(char c3) {
        return m79336g(CharMatcher.m79189k(c3));
    }

    /* JADX INFO: renamed from: g */
    public static Splitter m79336g(final CharMatcher charMatcher) {
        Preconditions.m79303q(charMatcher);
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.1
            @Override // com.google.common.base.Splitter.Strategy
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SplittingIterator mo79345a(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.1.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* JADX INFO: renamed from: e */
                    int mo79347e(int i3) {
                        return i3 + 1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* JADX INFO: renamed from: f */
                    int mo79348f(int i3) {
                        return charMatcher.mo79201j(this.f86071d, i3);
                    }
                };
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private static Splitter m79337h(final CommonPattern commonPattern) {
        Preconditions.m79296j(!commonPattern.mo79215b("").mo79212d(), "The pattern may not match the empty string: %s", commonPattern);
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.3
            @Override // com.google.common.base.Splitter.Strategy
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SplittingIterator mo79345a(Splitter splitter, CharSequence charSequence) {
                final CommonMatcher commonMatcherMo79215b = commonPattern.mo79215b(charSequence);
                return new SplittingIterator(this, splitter, charSequence) { // from class: com.google.common.base.Splitter.3.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* JADX INFO: renamed from: e */
                    public int mo79347e(int i3) {
                        return commonMatcherMo79215b.mo79209a();
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* JADX INFO: renamed from: f */
                    public int mo79348f(int i3) {
                        if (commonMatcherMo79215b.mo79211c(i3)) {
                            return commonMatcherMo79215b.mo79213e();
                        }
                        return -1;
                    }
                };
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static Splitter m79338i(final String str) {
        Preconditions.m79291e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? m79335f(str.charAt(0)) : new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.2
            @Override // com.google.common.base.Splitter.Strategy
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SplittingIterator mo79345a(Splitter splitter, CharSequence charSequence) {
                return new SplittingIterator(splitter, charSequence) { // from class: com.google.common.base.Splitter.2.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* JADX INFO: renamed from: e */
                    public int mo79347e(int i3) {
                        return i3 + str.length();
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /* JADX INFO: renamed from: f */
                    public int mo79348f(int i3) {
                        int length = str.length();
                        int length2 = this.f86071d.length() - length;
                        while (i3 <= length2) {
                            for (int i4 = 0; i4 < length; i4++) {
                                if (this.f86071d.charAt(i4 + i3) != str.charAt(i4)) {
                                    i3++;
                                }
                            }
                            return i3;
                        }
                        return -1;
                    }
                };
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static Splitter m79339j(String str) {
        return m79337h(Platform.m79279a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public Iterator m79340l(CharSequence charSequence) {
        return this.f86059c.mo79345a(this, charSequence);
    }

    /* JADX INFO: renamed from: e */
    public Splitter m79341e() {
        return new Splitter(this.f86059c, true, this.f86057a, this.f86060d);
    }

    /* JADX INFO: renamed from: k */
    public List m79342k(CharSequence charSequence) {
        Preconditions.m79303q(charSequence);
        Iterator itM79340l = m79340l(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itM79340l.hasNext()) {
            arrayList.add((String) itM79340l.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: m */
    public Splitter m79343m() {
        return m79344n(CharMatcher.m79196w());
    }

    /* JADX INFO: renamed from: n */
    public Splitter m79344n(CharMatcher charMatcher) {
        Preconditions.m79303q(charMatcher);
        return new Splitter(this.f86059c, this.f86058b, charMatcher, this.f86060d);
    }
}
