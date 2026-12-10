package com.applovin.exoplayer2.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Splitter {
    private final int limit;
    private final boolean omitEmptyStrings;
    private final InterfaceC4089e strategy;
    private final CharMatcher trimmer;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$a */
    class C4085a implements InterfaceC4089e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CharMatcher f52560a;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$a$a */
        /* JADX INFO: loaded from: classes9.dex */
        class a extends AbstractC4088d {
            a(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC4088d
            /* JADX INFO: renamed from: a */
            int mo45507a(int i3) {
                return i3 + 1;
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC4088d
            /* JADX INFO: renamed from: b */
            int mo45508b(int i3) {
                return C4085a.this.f52560a.indexIn(this.f52566c, i3);
            }
        }

        C4085a(CharMatcher charMatcher) {
            this.f52560a = charMatcher;
        }

        @Override // com.applovin.exoplayer2.common.base.Splitter.InterfaceC4089e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC4088d mo45505a(Splitter splitter, CharSequence charSequence) {
            return new a(splitter, charSequence);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$b */
    /* JADX INFO: loaded from: classes5.dex */
    class C4086b implements InterfaceC4089e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f52562a;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$b$a */
        /* JADX INFO: loaded from: classes11.dex */
        class a extends AbstractC4088d {
            a(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC4088d
            /* JADX INFO: renamed from: a */
            public int mo45507a(int i3) {
                return i3 + C4086b.this.f52562a.length();
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC4088d
            /* JADX INFO: renamed from: b */
            public int mo45508b(int i3) {
                int length = C4086b.this.f52562a.length();
                int length2 = this.f52566c.length() - length;
                while (i3 <= length2) {
                    for (int i4 = 0; i4 < length; i4++) {
                        if (this.f52566c.charAt(i4 + i3) != C4086b.this.f52562a.charAt(i4)) {
                            i3++;
                        }
                    }
                    return i3;
                }
                return -1;
            }
        }

        C4086b(String str) {
            this.f52562a = str;
        }

        @Override // com.applovin.exoplayer2.common.base.Splitter.InterfaceC4089e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC4088d mo45505a(Splitter splitter, CharSequence charSequence) {
            return new a(splitter, charSequence);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$c */
    /* JADX INFO: loaded from: classes13.dex */
    class C4087c implements InterfaceC4089e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f52564a;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$c$a */
        /* JADX INFO: loaded from: classes12.dex */
        class a extends AbstractC4088d {
            a(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC4088d
            /* JADX INFO: renamed from: a */
            public int mo45507a(int i3) {
                return i3;
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC4088d
            /* JADX INFO: renamed from: b */
            public int mo45508b(int i3) {
                int i4 = i3 + C4087c.this.f52564a;
                if (i4 < this.f52566c.length()) {
                    return i4;
                }
                return -1;
            }
        }

        C4087c(int i3) {
            this.f52564a = i3;
        }

        @Override // com.applovin.exoplayer2.common.base.Splitter.InterfaceC4089e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC4088d mo45505a(Splitter splitter, CharSequence charSequence) {
            return new a(splitter, charSequence);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$d */
    /* JADX INFO: loaded from: classes8.dex */
    private static abstract class AbstractC4088d extends AbstractC4092b {

        /* JADX INFO: renamed from: c */
        final CharSequence f52566c;

        /* JADX INFO: renamed from: d */
        final CharMatcher f52567d;

        /* JADX INFO: renamed from: f */
        final boolean f52568f;

        /* JADX INFO: renamed from: g */
        int f52569g = 0;

        /* JADX INFO: renamed from: h */
        int f52570h;

        protected AbstractC4088d(Splitter splitter, CharSequence charSequence) {
            this.f52567d = splitter.trimmer;
            this.f52568f = splitter.omitEmptyStrings;
            this.f52570h = splitter.limit;
            this.f52566c = charSequence;
        }

        /* JADX INFO: renamed from: a */
        abstract int mo45507a(int i3);

        /* JADX INFO: renamed from: b */
        abstract int mo45508b(int i3);

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.applovin.exoplayer2.common.base.AbstractC4092b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo45495a() {
            int i3 = this.f52569g;
            while (true) {
                int i4 = this.f52569g;
                if (i4 == -1) {
                    return (String) m45514b();
                }
                int iMo45508b = mo45508b(i4);
                if (iMo45508b == -1) {
                    iMo45508b = this.f52566c.length();
                    this.f52569g = -1;
                } else {
                    this.f52569g = mo45507a(iMo45508b);
                }
                int i5 = this.f52569g;
                if (i5 == i3) {
                    int i6 = i5 + 1;
                    this.f52569g = i6;
                    if (i6 > this.f52566c.length()) {
                        this.f52569g = -1;
                    }
                } else {
                    while (i3 < iMo45508b && this.f52567d.matches(this.f52566c.charAt(i3))) {
                        i3++;
                    }
                    while (iMo45508b > i3 && this.f52567d.matches(this.f52566c.charAt(iMo45508b - 1))) {
                        iMo45508b--;
                    }
                    if (!this.f52568f || i3 != iMo45508b) {
                        int i7 = this.f52570h;
                        if (i7 == 1) {
                            iMo45508b = this.f52566c.length();
                            this.f52569g = -1;
                            while (iMo45508b > i3 && this.f52567d.matches(this.f52566c.charAt(iMo45508b - 1))) {
                                iMo45508b--;
                            }
                        } else {
                            this.f52570h = i7 - 1;
                        }
                        return this.f52566c.subSequence(i3, iMo45508b).toString();
                    }
                    i3 = this.f52569g;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$e */
    /* JADX INFO: loaded from: classes11.dex */
    private interface InterfaceC4089e {
        /* JADX INFO: renamed from: a */
        Iterator mo45505a(Splitter splitter, CharSequence charSequence);
    }

    private Splitter(InterfaceC4089e interfaceC4089e) {
        this(interfaceC4089e, false, CharMatcher.none(), Integer.MAX_VALUE);
    }

    private Splitter(InterfaceC4089e interfaceC4089e, boolean z2, CharMatcher charMatcher, int i3) {
        this.strategy = interfaceC4089e;
        this.omitEmptyStrings = z2;
        this.trimmer = charMatcher;
        this.limit = i3;
    }

    public static Splitter fixedLength(int i3) {
        Preconditions.checkArgument(i3 > 0, "The length may not be less than 1");
        return new Splitter(new C4087c(i3));
    }

    /* JADX INFO: renamed from: on */
    public static Splitter m45502on(char c3) {
        return m45503on(CharMatcher.m45487is(c3));
    }

    /* JADX INFO: renamed from: on */
    public static Splitter m45503on(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(new C4085a(charMatcher));
    }

    /* JADX INFO: renamed from: on */
    public static Splitter m45504on(String str) {
        Preconditions.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? m45502on(str.charAt(0)) : new Splitter(new C4086b(str));
    }

    private Iterator<String> splittingIterator(CharSequence charSequence) {
        return this.strategy.mo45505a(this, charSequence);
    }

    public Splitter limit(int i3) {
        Preconditions.checkArgument(i3 > 0, "must be greater than zero: %s", i3);
        return new Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, i3);
    }

    public Splitter omitEmptyStrings() {
        return new Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public List<String> splitToList(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        Iterator<String> itSplittingIterator = splittingIterator(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itSplittingIterator.hasNext()) {
            arrayList.add(itSplittingIterator.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Splitter trimResults() {
        return trimResults(CharMatcher.whitespace());
    }

    public Splitter trimResults(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(this.strategy, this.omitEmptyStrings, charMatcher, this.limit);
    }
}
