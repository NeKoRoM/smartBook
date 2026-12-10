package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class CharMatcher implements Predicate<Character> {

    /* JADX INFO: renamed from: com.google.common.base.CharMatcher$1 */
    /* JADX INFO: loaded from: classes11.dex */
    class C110111 extends NegatedFastMatcher {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f85932c;

        @Override // com.google.common.base.CharMatcher.Negated, com.google.common.base.CharMatcher
        public String toString() {
            return this.f85932c;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class And extends CharMatcher {

        /* JADX INFO: renamed from: b */
        final CharMatcher f85933b;

        /* JADX INFO: renamed from: c */
        final CharMatcher f85934c;

        And(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f85933b = (CharMatcher) Preconditions.m79303q(charMatcher);
            this.f85934c = (CharMatcher) Preconditions.m79303q(charMatcher2);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return this.f85933b.mo79202o(c3) && this.f85934c.mo79202o(c3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strValueOf = String.valueOf(this.f85933b);
            String strValueOf2 = String.valueOf(this.f85934c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 19 + strValueOf2.length());
            sb.append("CharMatcher.and(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class Any extends NamedFastMatcher {

        /* JADX INFO: renamed from: c */
        static final Any f85935c = new Any();

        private Any() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: b */
        public CharMatcher mo79197b(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.m79303q(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: g */
        public int mo79199g(CharSequence charSequence) {
            return charSequence.length();
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: i */
        public int mo79200i(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: j */
        public int mo79201j(CharSequence charSequence, int i3) {
            int length = charSequence.length();
            Preconditions.m79306t(i3, length);
            if (i3 == length) {
                return -1;
            }
            return i3;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: p */
        public boolean mo79203p(CharSequence charSequence) {
            Preconditions.m79303q(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: q */
        public boolean mo79204q(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: r */
        public CharMatcher mo79205r() {
            return CharMatcher.m79193s();
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: u */
        public CharMatcher mo79206u(CharMatcher charMatcher) {
            Preconditions.m79303q(charMatcher);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class AnyOf extends CharMatcher {

        /* JADX INFO: renamed from: b */
        private final char[] f85936b;

        public AnyOf(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.f85936b = charArray;
            Arrays.sort(charArray);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return Arrays.binarySearch(this.f85936b, c3) >= 0;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c3 : this.f85936b) {
                sb.append(CharMatcher.m79195v(c3));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Ascii extends NamedFastMatcher {

        /* JADX INFO: renamed from: c */
        static final Ascii f85937c = new Ascii();

        Ascii() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return c3 <= 127;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @GwtIncompatible
    private static final class BitSetMatcher extends NamedFastMatcher {

        /* JADX INFO: renamed from: c */
        private final BitSet f85938c;

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return this.f85938c.get(c3);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class BreakingWhitespace extends CharMatcher {

        /* JADX INFO: renamed from: b */
        static final CharMatcher f85939b = new BreakingWhitespace();

        private BreakingWhitespace() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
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

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class Digit extends RangesMatcher {

        /* JADX INFO: renamed from: f */
        static final Digit f85940f = new Digit();

        private Digit() {
            super("CharMatcher.digit()", m79208y(), m79207x());
        }

        /* JADX INFO: renamed from: x */
        private static char[] m79207x() {
            char[] cArr = new char[37];
            for (int i3 = 0; i3 < 37; i3++) {
                cArr[i3] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(i3) + '\t');
            }
            return cArr;
        }

        /* JADX INFO: renamed from: y */
        private static char[] m79208y() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static abstract class FastMatcher extends CharMatcher {
        FastMatcher() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: r */
        public CharMatcher mo79205r() {
            return new NegatedFastMatcher(this);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class ForPredicate extends CharMatcher {

        /* JADX INFO: renamed from: b */
        private final Predicate f85941b;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean apply(Character ch) {
            return this.f85941b.apply(Preconditions.m79303q(ch));
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return this.f85941b.apply(Character.valueOf(c3));
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strValueOf = String.valueOf(this.f85941b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 26);
            sb.append("CharMatcher.forPredicate(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class InRange extends FastMatcher {

        /* JADX INFO: renamed from: b */
        private final char f85942b;

        /* JADX INFO: renamed from: c */
        private final char f85943c;

        InRange(char c3, char c4) {
            Preconditions.m79290d(c4 >= c3);
            this.f85942b = c3;
            this.f85943c = c4;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return this.f85942b <= c3 && c3 <= this.f85943c;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strM79195v = CharMatcher.m79195v(this.f85942b);
            String strM79195v2 = CharMatcher.m79195v(this.f85943c);
            StringBuilder sb = new StringBuilder(String.valueOf(strM79195v).length() + 27 + String.valueOf(strM79195v2).length());
            sb.append("CharMatcher.inRange('");
            sb.append(strM79195v);
            sb.append("', '");
            sb.append(strM79195v2);
            sb.append("')");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class Invisible extends RangesMatcher {

        /* JADX INFO: renamed from: f */
        static final Invisible f85944f = new Invisible();

        private Invisible() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u0890\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u0891\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.CharMatcher$Is */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C11012Is extends FastMatcher {

        /* JADX INFO: renamed from: b */
        private final char f85945b;

        C11012Is(char c3) {
            this.f85945b = c3;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: b */
        public CharMatcher mo79197b(CharMatcher charMatcher) {
            return charMatcher.mo79202o(this.f85945b) ? this : CharMatcher.m79193s();
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return c3 == this.f85945b;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: r */
        public CharMatcher mo79205r() {
            return CharMatcher.m79191m(this.f85945b);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strM79195v = CharMatcher.m79195v(this.f85945b);
            StringBuilder sb = new StringBuilder(String.valueOf(strM79195v).length() + 18);
            sb.append("CharMatcher.is('");
            sb.append(strM79195v);
            sb.append("')");
            return sb.toString();
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: u */
        public CharMatcher mo79206u(CharMatcher charMatcher) {
            return charMatcher.mo79202o(this.f85945b) ? charMatcher : super.mo79206u(charMatcher);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class IsEither extends FastMatcher {

        /* JADX INFO: renamed from: b */
        private final char f85946b;

        /* JADX INFO: renamed from: c */
        private final char f85947c;

        IsEither(char c3, char c4) {
            this.f85946b = c3;
            this.f85947c = c4;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return c3 == this.f85946b || c3 == this.f85947c;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strM79195v = CharMatcher.m79195v(this.f85946b);
            String strM79195v2 = CharMatcher.m79195v(this.f85947c);
            StringBuilder sb = new StringBuilder(String.valueOf(strM79195v).length() + 21 + String.valueOf(strM79195v2).length());
            sb.append("CharMatcher.anyOf(\"");
            sb.append(strM79195v);
            sb.append(strM79195v2);
            sb.append("\")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class IsNot extends FastMatcher {

        /* JADX INFO: renamed from: b */
        private final char f85948b;

        IsNot(char c3) {
            this.f85948b = c3;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: b */
        public CharMatcher mo79197b(CharMatcher charMatcher) {
            return charMatcher.mo79202o(this.f85948b) ? super.mo79197b(charMatcher) : charMatcher;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return c3 != this.f85948b;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: r */
        public CharMatcher mo79205r() {
            return CharMatcher.m79189k(this.f85948b);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strM79195v = CharMatcher.m79195v(this.f85948b);
            StringBuilder sb = new StringBuilder(String.valueOf(strM79195v).length() + 21);
            sb.append("CharMatcher.isNot('");
            sb.append(strM79195v);
            sb.append("')");
            return sb.toString();
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: u */
        public CharMatcher mo79206u(CharMatcher charMatcher) {
            return charMatcher.mo79202o(this.f85948b) ? CharMatcher.m79185c() : this;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class JavaDigit extends CharMatcher {

        /* JADX INFO: renamed from: b */
        static final JavaDigit f85949b = new JavaDigit();

        private JavaDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return Character.isDigit(c3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class JavaIsoControl extends NamedFastMatcher {

        /* JADX INFO: renamed from: c */
        static final JavaIsoControl f85950c = new JavaIsoControl();

        private JavaIsoControl() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return c3 <= 31 || (c3 >= 127 && c3 <= 159);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class JavaLetter extends CharMatcher {

        /* JADX INFO: renamed from: b */
        static final JavaLetter f85951b = new JavaLetter();

        private JavaLetter() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return Character.isLetter(c3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class JavaLetterOrDigit extends CharMatcher {

        /* JADX INFO: renamed from: b */
        static final JavaLetterOrDigit f85952b = new JavaLetterOrDigit();

        private JavaLetterOrDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return Character.isLetterOrDigit(c3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class JavaLowerCase extends CharMatcher {

        /* JADX INFO: renamed from: b */
        static final JavaLowerCase f85953b = new JavaLowerCase();

        private JavaLowerCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return Character.isLowerCase(c3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class JavaUpperCase extends CharMatcher {

        /* JADX INFO: renamed from: b */
        static final JavaUpperCase f85954b = new JavaUpperCase();

        private JavaUpperCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return Character.isUpperCase(c3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static abstract class NamedFastMatcher extends FastMatcher {

        /* JADX INFO: renamed from: b */
        private final String f85955b;

        NamedFastMatcher(String str) {
            this.f85955b = (String) Preconditions.m79303q(str);
        }

        @Override // com.google.common.base.CharMatcher
        public final String toString() {
            return this.f85955b;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class Negated extends CharMatcher {

        /* JADX INFO: renamed from: b */
        final CharMatcher f85956b;

        Negated(CharMatcher charMatcher) {
            this.f85956b = (CharMatcher) Preconditions.m79303q(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: g */
        public int mo79199g(CharSequence charSequence) {
            return charSequence.length() - this.f85956b.mo79199g(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return !this.f85956b.mo79202o(c3);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: p */
        public boolean mo79203p(CharSequence charSequence) {
            return this.f85956b.mo79204q(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: q */
        public boolean mo79204q(CharSequence charSequence) {
            return this.f85956b.mo79203p(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: r */
        public CharMatcher mo79205r() {
            return this.f85956b;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strValueOf = String.valueOf(this.f85956b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 9);
            sb.append(strValueOf);
            sb.append(".negate()");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class NegatedFastMatcher extends Negated {
        NegatedFastMatcher(CharMatcher charMatcher) {
            super(charMatcher);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class None extends NamedFastMatcher {

        /* JADX INFO: renamed from: c */
        static final None f85957c = new None();

        private None() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: b */
        public CharMatcher mo79197b(CharMatcher charMatcher) {
            Preconditions.m79303q(charMatcher);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: g */
        public int mo79199g(CharSequence charSequence) {
            Preconditions.m79303q(charSequence);
            return 0;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: i */
        public int mo79200i(CharSequence charSequence) {
            Preconditions.m79303q(charSequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: j */
        public int mo79201j(CharSequence charSequence, int i3) {
            Preconditions.m79306t(i3, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: p */
        public boolean mo79203p(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: q */
        public boolean mo79204q(CharSequence charSequence) {
            Preconditions.m79303q(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: r */
        public CharMatcher mo79205r() {
            return CharMatcher.m79185c();
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: u */
        public CharMatcher mo79206u(CharMatcher charMatcher) {
            return (CharMatcher) Preconditions.m79303q(charMatcher);
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.CharMatcher$Or */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class C11013Or extends CharMatcher {

        /* JADX INFO: renamed from: b */
        final CharMatcher f85958b;

        /* JADX INFO: renamed from: c */
        final CharMatcher f85959c;

        C11013Or(CharMatcher charMatcher, CharMatcher charMatcher2) {
            this.f85958b = (CharMatcher) Preconditions.m79303q(charMatcher);
            this.f85959c = (CharMatcher) Preconditions.m79303q(charMatcher2);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return this.f85958b.mo79202o(c3) || this.f85959c.mo79202o(c3);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            String strValueOf = String.valueOf(this.f85958b);
            String strValueOf2 = String.valueOf(this.f85959c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 18 + strValueOf2.length());
            sb.append("CharMatcher.or(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class RangesMatcher extends CharMatcher {

        /* JADX INFO: renamed from: b */
        private final String f85960b;

        /* JADX INFO: renamed from: c */
        private final char[] f85961c;

        /* JADX INFO: renamed from: d */
        private final char[] f85962d;

        RangesMatcher(String str, char[] cArr, char[] cArr2) {
            this.f85960b = str;
            this.f85961c = cArr;
            this.f85962d = cArr2;
            Preconditions.m79290d(cArr.length == cArr2.length);
            int i3 = 0;
            while (i3 < cArr.length) {
                Preconditions.m79290d(cArr[i3] <= cArr2[i3]);
                int i4 = i3 + 1;
                if (i4 < cArr.length) {
                    Preconditions.m79290d(cArr2[i3] < cArr[i4]);
                }
                i3 = i4;
            }
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.apply((Character) obj);
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            int iBinarySearch = Arrays.binarySearch(this.f85961c, c3);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i3 = (~iBinarySearch) - 1;
            return i3 >= 0 && c3 <= this.f85962d[i3];
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return this.f85960b;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class SingleWidth extends RangesMatcher {

        /* JADX INFO: renamed from: f */
        static final SingleWidth f85963f = new SingleWidth();

        private SingleWidth() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @VisibleForTesting
    static final class Whitespace extends NamedFastMatcher {

        /* JADX INFO: renamed from: c */
        static final int f85964c = Integer.numberOfLeadingZeros(31);

        /* JADX INFO: renamed from: d */
        static final Whitespace f85965d = new Whitespace();

        Whitespace() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.CharMatcher
        /* JADX INFO: renamed from: o */
        public boolean mo79202o(char c3) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c3) >>> f85964c) == c3;
        }
    }

    protected CharMatcher() {
    }

    /* JADX INFO: renamed from: c */
    public static CharMatcher m79185c() {
        return Any.f85935c;
    }

    /* JADX INFO: renamed from: d */
    public static CharMatcher m79186d(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return m79193s();
        }
        if (length != 1) {
            return length != 2 ? new AnyOf(charSequence) : m79190l(charSequence.charAt(0), charSequence.charAt(1));
        }
        return m79189k(charSequence.charAt(0));
    }

    /* JADX INFO: renamed from: f */
    public static CharMatcher m79187f() {
        return Ascii.f85937c;
    }

    /* JADX INFO: renamed from: h */
    public static CharMatcher m79188h(char c3, char c4) {
        return new InRange(c3, c4);
    }

    /* JADX INFO: renamed from: k */
    public static CharMatcher m79189k(char c3) {
        return new C11012Is(c3);
    }

    /* JADX INFO: renamed from: l */
    private static IsEither m79190l(char c3, char c4) {
        return new IsEither(c3, c4);
    }

    /* JADX INFO: renamed from: m */
    public static CharMatcher m79191m(char c3) {
        return new IsNot(c3);
    }

    /* JADX INFO: renamed from: n */
    public static CharMatcher m79192n() {
        return JavaIsoControl.f85950c;
    }

    /* JADX INFO: renamed from: s */
    public static CharMatcher m79193s() {
        return None.f85957c;
    }

    /* JADX INFO: renamed from: t */
    public static CharMatcher m79194t(CharSequence charSequence) {
        return m79186d(charSequence).mo79205r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static String m79195v(char c3) {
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

    /* JADX INFO: renamed from: w */
    public static CharMatcher m79196w() {
        return Whitespace.f85965d;
    }

    /* JADX INFO: renamed from: b */
    public CharMatcher mo79197b(CharMatcher charMatcher) {
        return new And(this, charMatcher);
    }

    @Override // com.google.common.base.Predicate
    /* JADX INFO: renamed from: e */
    public boolean apply(Character ch) {
        return mo79202o(ch.charValue());
    }

    /* JADX INFO: renamed from: g */
    public int mo79199g(CharSequence charSequence) {
        int i3 = 0;
        for (int i4 = 0; i4 < charSequence.length(); i4++) {
            if (mo79202o(charSequence.charAt(i4))) {
                i3++;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public int mo79200i(CharSequence charSequence) {
        return mo79201j(charSequence, 0);
    }

    /* JADX INFO: renamed from: j */
    public int mo79201j(CharSequence charSequence, int i3) {
        int length = charSequence.length();
        Preconditions.m79306t(i3, length);
        while (i3 < length) {
            if (mo79202o(charSequence.charAt(i3))) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo79202o(char c3);

    /* JADX INFO: renamed from: p */
    public boolean mo79203p(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!mo79202o(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo79204q(CharSequence charSequence) {
        return mo79200i(charSequence) == -1;
    }

    /* JADX INFO: renamed from: r */
    public CharMatcher mo79205r() {
        return new Negated(this);
    }

    public String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: u */
    public CharMatcher mo79206u(CharMatcher charMatcher) {
        return new C11013Or(this, charMatcher);
    }
}
