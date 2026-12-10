package com.applovin.exoplayer2.common.base;

import java.util.Arrays;
import java.util.BitSet;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes.dex */
public abstract class CharMatcher implements Predicate<Character> {

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C4036a extends CharMatcher {

        /* JADX INFO: renamed from: a */
        final CharMatcher f52494a;

        /* JADX INFO: renamed from: b */
        final CharMatcher f52495b;

        C4036a(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f52494a = (CharMatcher) Preconditions.checkNotNull(charMatcher);
            this.f52495b = (CharMatcher) Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return this.f52494a.matches(c3) && this.f52495b.matches(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f52494a.setBits(bitSet2);
            BitSet bitSet3 = new BitSet();
            this.f52495b.setBits(bitSet3);
            bitSet2.and(bitSet3);
            bitSet.or(bitSet2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.and(" + this.f52494a + ", " + this.f52495b + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$a0 */
    /* JADX INFO: loaded from: classes12.dex */
    static final class C4037a0 extends AbstractC4056t {

        /* JADX INFO: renamed from: b */
        static final int f52496b = Integer.numberOfLeadingZeros(31);

        /* JADX INFO: renamed from: c */
        static final C4037a0 f52497c = new C4037a0();

        C4037a0() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c3) >>> f52496b) == c3;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            for (int i3 = 0; i3 < 32; i3++) {
                bitSet.set("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt(i3));
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$b */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class C4038b extends AbstractC4056t {

        /* JADX INFO: renamed from: b */
        static final C4038b f52498b = new C4038b();

        private C4038b() {
            super("CharMatcher.any()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String collapseFrom(CharSequence charSequence, char c3) {
            return charSequence.length() == 0 ? "" : String.valueOf(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            return charSequence.length();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence, int i3) {
            int length = charSequence.length();
            Preconditions.checkPositionIndex(i3, length);
            if (i3 == length) {
                return -1;
            }
            return i3;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int lastIndexIn(CharSequence charSequence) {
            return charSequence.length() - 1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC4043g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.none();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* JADX INFO: renamed from: or */
        public CharMatcher mo45488or(CharMatcher charMatcher) {
            Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String removeFrom(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return "";
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c3) {
            char[] cArr = new char[charSequence.length()];
            Arrays.fill(cArr, c3);
            return new String(cArr);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            StringBuilder sb = new StringBuilder(charSequence.length() * charSequence2.length());
            for (int i3 = 0; i3 < charSequence.length(); i3++) {
                sb.append(charSequence2);
            }
            return sb.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimFrom(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return "";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$c */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C4039c extends CharMatcher {

        /* JADX INFO: renamed from: a */
        private final char[] f52499a;

        public C4039c(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.f52499a = charArray;
            Arrays.sort(charArray);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return Arrays.binarySearch(this.f52499a, c3) >= 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            for (char c3 : this.f52499a) {
                bitSet.set(c3);
            }
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c3 : this.f52499a) {
                sb.append(CharMatcher.showCharacter(c3));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$d */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C4040d extends AbstractC4056t {

        /* JADX INFO: renamed from: b */
        static final C4040d f52500b = new C4040d();

        C4040d() {
            super("CharMatcher.ascii()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return c3 <= 127;
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$e */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C4041e extends CharMatcher {

        /* JADX INFO: renamed from: a */
        static final CharMatcher f52501a = new C4041e();

        private C4041e() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            if (c3 != ' ' && c3 != 133 && c3 != 5760) {
                if (c3 == 8199) {
                    return false;
                }
                if (c3 != 8287 && c3 != 12288 && c3 != 8232 && c3 != 8233) {
                    switch (c3) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            return c3 >= 8192 && c3 <= 8202;
                    }
                }
            }
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$f */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C4042f extends C4061y {

        /* JADX INFO: renamed from: d */
        static final C4042f f52502d = new C4042f();

        private C4042f() {
            super("CharMatcher.digit()", m45490b(), m45489a());
        }

        /* JADX INFO: renamed from: a */
        private static char[] m45489a() {
            char[] cArr = new char[37];
            for (int i3 = 0; i3 < 37; i3++) {
                cArr[i3] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(i3) + '\t');
            }
            return cArr;
        }

        /* JADX INFO: renamed from: b */
        private static char[] m45490b() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$g */
    /* JADX INFO: loaded from: classes3.dex */
    static abstract class AbstractC4043g extends CharMatcher {
        AbstractC4043g() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return new C4058v(this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$h */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class C4044h extends CharMatcher {

        /* JADX INFO: renamed from: a */
        private final Predicate f52503a;

        C4044h(Predicate predicate) {
            this.f52503a = (Predicate) Preconditions.checkNotNull(predicate);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Character ch) {
            return this.f52503a.apply(Preconditions.checkNotNull(ch));
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return this.f52503a.apply(Character.valueOf(c3));
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.forPredicate(" + this.f52503a + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$i */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C4045i extends AbstractC4043g {

        /* JADX INFO: renamed from: a */
        private final char f52504a;

        /* JADX INFO: renamed from: b */
        private final char f52505b;

        C4045i(char c3, char c4) {
            Preconditions.checkArgument(c4 >= c3);
            this.f52504a = c3;
            this.f52505b = c4;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return this.f52504a <= c3 && c3 <= this.f52505b;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(this.f52504a, this.f52505b + 1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.inRange('" + CharMatcher.showCharacter(this.f52504a) + "', '" + CharMatcher.showCharacter(this.f52505b) + "')";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$j */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class C4046j extends C4061y {

        /* JADX INFO: renamed from: d */
        static final C4046j f52506d = new C4046j();

        private C4046j() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$k */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C4047k extends AbstractC4043g {

        /* JADX INFO: renamed from: a */
        private final char f52507a;

        C4047k(char c3) {
            this.f52507a = c3;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return charMatcher.matches(this.f52507a) ? this : CharMatcher.none();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return c3 == this.f52507a;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC4043g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.isNot(this.f52507a);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* JADX INFO: renamed from: or */
        public CharMatcher mo45488or(CharMatcher charMatcher) {
            return charMatcher.matches(this.f52507a) ? charMatcher : super.mo45488or(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c3) {
            return charSequence.toString().replace(this.f52507a, c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(this.f52507a);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.is('" + CharMatcher.showCharacter(this.f52507a) + "')";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$l */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C4048l extends AbstractC4043g {

        /* JADX INFO: renamed from: a */
        private final char f52508a;

        /* JADX INFO: renamed from: b */
        private final char f52509b;

        C4048l(char c3, char c4) {
            this.f52508a = c3;
            this.f52509b = c4;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return c3 == this.f52508a || c3 == this.f52509b;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(this.f52508a);
            bitSet.set(this.f52509b);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.anyOf(\"" + CharMatcher.showCharacter(this.f52508a) + CharMatcher.showCharacter(this.f52509b) + "\")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$m */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class C4049m extends AbstractC4043g {

        /* JADX INFO: renamed from: a */
        private final char f52510a;

        C4049m(char c3) {
            this.f52510a = c3;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            return charMatcher.matches(this.f52510a) ? super.and(charMatcher) : charMatcher;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return c3 != this.f52510a;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC4043g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.m45487is(this.f52510a);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* JADX INFO: renamed from: or */
        public CharMatcher mo45488or(CharMatcher charMatcher) {
            return charMatcher.matches(this.f52510a) ? CharMatcher.any() : this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            bitSet.set(0, this.f52510a);
            bitSet.set(this.f52510a + 1, 65536);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.isNot('" + CharMatcher.showCharacter(this.f52510a) + "')";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$n */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class C4050n extends CharMatcher {

        /* JADX INFO: renamed from: a */
        static final C4050n f52511a = new C4050n();

        private C4050n() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return Character.isDigit(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$o */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C4051o extends AbstractC4056t {

        /* JADX INFO: renamed from: b */
        static final C4051o f52512b = new C4051o();

        private C4051o() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return c3 <= 31 || (c3 >= 127 && c3 <= 159);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$p */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C4052p extends CharMatcher {

        /* JADX INFO: renamed from: a */
        static final C4052p f52513a = new C4052p();

        private C4052p() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return Character.isLetter(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$q */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class C4053q extends CharMatcher {

        /* JADX INFO: renamed from: a */
        static final C4053q f52514a = new C4053q();

        private C4053q() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return Character.isLetterOrDigit(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$r */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C4054r extends CharMatcher {

        /* JADX INFO: renamed from: a */
        static final C4054r f52515a = new C4054r();

        private C4054r() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return Character.isLowerCase(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$s */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class C4055s extends CharMatcher {

        /* JADX INFO: renamed from: a */
        static final C4055s f52516a = new C4055s();

        private C4055s() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return Character.isUpperCase(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$t */
    /* JADX INFO: loaded from: classes8.dex */
    static abstract class AbstractC4056t extends AbstractC4043g {

        /* JADX INFO: renamed from: a */
        private final String f52517a;

        AbstractC4056t(String str) {
            this.f52517a = (String) Preconditions.checkNotNull(str);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public final String toString() {
            return this.f52517a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$u */
    /* JADX INFO: loaded from: classes12.dex */
    private static class C4057u extends CharMatcher {

        /* JADX INFO: renamed from: a */
        final CharMatcher f52518a;

        C4057u(CharMatcher charMatcher) {
            this.f52518a = (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            return charSequence.length() - this.f52518a.countIn(charSequence);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return !this.f52518a.matches(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            return this.f52518a.matchesNoneOf(charSequence);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            return this.f52518a.matchesAllOf(charSequence);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return this.f52518a;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            BitSet bitSet2 = new BitSet();
            this.f52518a.setBits(bitSet2);
            bitSet2.flip(0, 65536);
            bitSet.or(bitSet2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return this.f52518a + ".negate()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$v */
    /* JADX INFO: loaded from: classes13.dex */
    static class C4058v extends C4057u {
        C4058v(CharMatcher charMatcher) {
            super(charMatcher);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$w */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C4059w extends AbstractC4056t {

        /* JADX INFO: renamed from: b */
        static final C4059w f52519b = new C4059w();

        private C4059w() {
            super("CharMatcher.none()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher charMatcher) {
            Preconditions.checkNotNull(charMatcher);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String collapseFrom(CharSequence charSequence, char c3) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence charSequence, int i3) {
            Preconditions.checkPositionIndex(i3, charSequence.length());
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int lastIndexIn(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.AbstractC4043g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.any();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        /* JADX INFO: renamed from: or */
        public CharMatcher mo45488or(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.checkNotNull(charMatcher);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String removeFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, char c3) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
            Preconditions.checkNotNull(charSequence2);
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimLeadingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimTrailingFrom(CharSequence charSequence) {
            return charSequence.toString();
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$x */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class C4060x extends CharMatcher {

        /* JADX INFO: renamed from: a */
        final CharMatcher f52520a;

        /* JADX INFO: renamed from: b */
        final CharMatcher f52521b;

        C4060x(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f52520a = (CharMatcher) Preconditions.checkNotNull(charMatcher);
            this.f52521b = (CharMatcher) Preconditions.checkNotNull(charMatcher2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            return this.f52520a.matches(c3) || this.f52521b.matches(c3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet bitSet) {
            this.f52520a.setBits(bitSet);
            this.f52521b.setBits(bitSet);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.or(" + this.f52520a + ", " + this.f52521b + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$y */
    /* JADX INFO: loaded from: classes5.dex */
    private static class C4061y extends CharMatcher {

        /* JADX INFO: renamed from: a */
        private final String f52522a;

        /* JADX INFO: renamed from: b */
        private final char[] f52523b;

        /* JADX INFO: renamed from: c */
        private final char[] f52524c;

        C4061y(String str, char[] cArr, char[] cArr2) {
            this.f52522a = str;
            this.f52523b = cArr;
            this.f52524c = cArr2;
            Preconditions.checkArgument(cArr.length == cArr2.length);
            int i3 = 0;
            while (i3 < cArr.length) {
                Preconditions.checkArgument(cArr[i3] <= cArr2[i3]);
                int i4 = i3 + 1;
                if (i4 < cArr.length) {
                    Preconditions.checkArgument(cArr2[i3] < cArr[i4]);
                }
                i3 = i4;
            }
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char c3) {
            int iBinarySearch = Arrays.binarySearch(this.f52523b, c3);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i3 = (~iBinarySearch) - 1;
            return i3 >= 0 && c3 <= this.f52524c[i3];
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return this.f52522a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.CharMatcher$z */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class C4062z extends C4061y {

        /* JADX INFO: renamed from: d */
        static final C4062z f52525d = new C4062z();

        private C4062z() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    protected CharMatcher() {
    }

    public static CharMatcher any() {
        return C4038b.f52498b;
    }

    public static CharMatcher anyOf(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return none();
        }
        if (length != 1) {
            return length != 2 ? new C4039c(charSequence) : isEither(charSequence.charAt(0), charSequence.charAt(1));
        }
        return m45487is(charSequence.charAt(0));
    }

    public static CharMatcher ascii() {
        return C4040d.f52500b;
    }

    public static CharMatcher breakingWhitespace() {
        return C4041e.f52501a;
    }

    @Deprecated
    public static CharMatcher digit() {
        return C4042f.f52502d;
    }

    private String finishCollapseFrom(CharSequence charSequence, int i3, int i4, char c3, StringBuilder sb, boolean z2) {
        while (i3 < i4) {
            char cCharAt = charSequence.charAt(i3);
            if (!matches(cCharAt)) {
                sb.append(cCharAt);
                z2 = false;
            } else if (!z2) {
                sb.append(c3);
                z2 = true;
            }
            i3++;
        }
        return sb.toString();
    }

    public static CharMatcher forPredicate(Predicate<? super Character> predicate) {
        return predicate instanceof CharMatcher ? (CharMatcher) predicate : new C4044h(predicate);
    }

    public static CharMatcher inRange(char c3, char c4) {
        return new C4045i(c3, c4);
    }

    @Deprecated
    public static CharMatcher invisible() {
        return C4046j.f52506d;
    }

    /* JADX INFO: renamed from: is */
    public static CharMatcher m45487is(char c3) {
        return new C4047k(c3);
    }

    private static C4048l isEither(char c3, char c4) {
        return new C4048l(c3, c4);
    }

    public static CharMatcher isNot(char c3) {
        return new C4049m(c3);
    }

    @Deprecated
    public static CharMatcher javaDigit() {
        return C4050n.f52511a;
    }

    public static CharMatcher javaIsoControl() {
        return C4051o.f52512b;
    }

    @Deprecated
    public static CharMatcher javaLetter() {
        return C4052p.f52513a;
    }

    @Deprecated
    public static CharMatcher javaLetterOrDigit() {
        return C4053q.f52514a;
    }

    @Deprecated
    public static CharMatcher javaLowerCase() {
        return C4054r.f52515a;
    }

    @Deprecated
    public static CharMatcher javaUpperCase() {
        return C4055s.f52516a;
    }

    public static CharMatcher none() {
        return C4059w.f52519b;
    }

    public static CharMatcher noneOf(CharSequence charSequence) {
        return anyOf(charSequence).negate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String showCharacter(char c3) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            cArr[5 - i3] = "0123456789ABCDEF".charAt(c3 & 15);
            c3 = (char) (c3 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public static CharMatcher singleWidth() {
        return C4062z.f52525d;
    }

    public static CharMatcher whitespace() {
        return C4037a0.f52497c;
    }

    public CharMatcher and(CharMatcher charMatcher) {
        return new C4036a(this, charMatcher);
    }

    @Override // com.applovin.exoplayer2.common.base.Predicate
    @Deprecated
    public boolean apply(Character ch) {
        return matches(ch.charValue());
    }

    public String collapseFrom(CharSequence charSequence, char c3) {
        int length = charSequence.length();
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (matches(cCharAt)) {
                if (cCharAt != c3 || (i3 != length - 1 && matches(charSequence.charAt(i3 + 1)))) {
                    StringBuilder sb = new StringBuilder(length);
                    sb.append(charSequence, 0, i3);
                    sb.append(c3);
                    return finishCollapseFrom(charSequence, i3 + 1, length, c3, sb, true);
                }
                i3++;
            }
            i3++;
        }
        return charSequence.toString();
    }

    public int countIn(CharSequence charSequence) {
        int i3 = 0;
        for (int i4 = 0; i4 < charSequence.length(); i4++) {
            if (matches(charSequence.charAt(i4))) {
                i3++;
            }
        }
        return i3;
    }

    public int indexIn(CharSequence charSequence) {
        return indexIn(charSequence, 0);
    }

    public int indexIn(CharSequence charSequence, int i3) {
        int length = charSequence.length();
        Preconditions.checkPositionIndex(i3, length);
        while (i3 < length) {
            if (matches(charSequence.charAt(i3))) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public int lastIndexIn(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (matches(charSequence.charAt(length))) {
                return length;
            }
        }
        return -1;
    }

    public abstract boolean matches(char c3);

    public boolean matchesAllOf(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesAnyOf(CharSequence charSequence) {
        return !matchesNoneOf(charSequence);
    }

    public boolean matchesNoneOf(CharSequence charSequence) {
        return indexIn(charSequence) == -1;
    }

    public CharMatcher negate() {
        return new C4057u(this);
    }

    /* JADX INFO: renamed from: or */
    public CharMatcher mo45488or(CharMatcher charMatcher) {
        return new C4060x(this, charMatcher);
    }

    public String removeFrom(CharSequence charSequence) {
        String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        int i3 = 1;
        while (true) {
            iIndexIn++;
            while (iIndexIn != charArray.length) {
                if (matches(charArray[iIndexIn])) {
                    i3++;
                } else {
                    charArray[iIndexIn - i3] = charArray[iIndexIn];
                    iIndexIn++;
                }
            }
            return new String(charArray, 0, iIndexIn - i3);
        }
    }

    public String replaceFrom(CharSequence charSequence, char c3) {
        String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        charArray[iIndexIn] = c3;
        while (true) {
            iIndexIn++;
            if (iIndexIn >= charArray.length) {
                return new String(charArray);
            }
            if (matches(charArray[iIndexIn])) {
                charArray[iIndexIn] = c3;
            }
        }
    }

    public String replaceFrom(CharSequence charSequence, CharSequence charSequence2) {
        int length = charSequence2.length();
        if (length == 0) {
            return removeFrom(charSequence);
        }
        int i3 = 0;
        if (length == 1) {
            return replaceFrom(charSequence, charSequence2.charAt(0));
        }
        String string = charSequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        int length2 = string.length();
        StringBuilder sb = new StringBuilder(((length2 * 3) / 2) + 16);
        do {
            sb.append((CharSequence) string, i3, iIndexIn);
            sb.append(charSequence2);
            i3 = iIndexIn + 1;
            iIndexIn = indexIn(string, i3);
        } while (iIndexIn != -1);
        sb.append((CharSequence) string, i3, length2);
        return sb.toString();
    }

    public String retainFrom(CharSequence charSequence) {
        return negate().removeFrom(charSequence);
    }

    void setBits(BitSet bitSet) {
        for (int i3 = Settings.DEFAULT_INITIAL_WINDOW_SIZE; i3 >= 0; i3--) {
            if (matches((char) i3)) {
                bitSet.set(i3);
            }
        }
    }

    public String toString() {
        return super.toString();
    }

    public String trimAndCollapseFrom(CharSequence charSequence, char c3) {
        int length = charSequence.length();
        int i3 = length - 1;
        int i4 = 0;
        while (i4 < length && matches(charSequence.charAt(i4))) {
            i4++;
        }
        int i5 = i3;
        while (i5 > i4 && matches(charSequence.charAt(i5))) {
            i5--;
        }
        if (i4 == 0 && i5 == i3) {
            return collapseFrom(charSequence, c3);
        }
        int i6 = i5 + 1;
        return finishCollapseFrom(charSequence, i4, i6, c3, new StringBuilder(i6 - i4), false);
    }

    public String trimFrom(CharSequence charSequence) {
        int length = charSequence.length();
        int i3 = 0;
        while (i3 < length && matches(charSequence.charAt(i3))) {
            i3++;
        }
        int i4 = length - 1;
        while (i4 > i3 && matches(charSequence.charAt(i4))) {
            i4--;
        }
        return charSequence.subSequence(i3, i4 + 1).toString();
    }

    public String trimLeadingFrom(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!matches(charSequence.charAt(i3))) {
                return charSequence.subSequence(i3, length).toString();
            }
        }
        return "";
    }

    public String trimTrailingFrom(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!matches(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1).toString();
            }
        }
        return "";
    }
}
