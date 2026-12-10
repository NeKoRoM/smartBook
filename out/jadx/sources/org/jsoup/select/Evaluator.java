package org.jsoup.select;

import java.util.Iterator;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.PseudoTextElement;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.ParseSettings;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Evaluator {

    public static final class AllElements extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 10;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Attribute extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186939a;

        public Attribute(String str) {
            this.f186939a = str;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 2;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164358u(this.f186939a);
        }

        public String toString() {
            return String.format("[%s]", this.f186939a);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class AttributeKeyPair extends Evaluator {

        /* JADX INFO: renamed from: a */
        final String f186940a;

        /* JADX INFO: renamed from: b */
        final String f186941b;

        public AttributeKeyPair(String str, String str2) {
            this(str, str2, true);
        }

        public AttributeKeyPair(String str, String str2, boolean z2) {
            Validate.m164099g(str);
            Validate.m164099g(str2);
            this.f186940a = Normalizer.m164113b(str);
            boolean z3 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z3 ? str2.substring(1, str2.length() - 1) : str2;
            this.f186941b = z2 ? Normalizer.m164113b(str2) : Normalizer.m164114c(str2, z3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class AttributeStarting extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186942a;

        public AttributeStarting(String str) {
            Validate.m164101i(str);
            this.f186942a = Normalizer.m164112a(str);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 6;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Iterator it = element2.mo164269e().m164169l().iterator();
            while (it.hasNext()) {
                if (Normalizer.m164112a(((org.jsoup.nodes.Attribute) it.next()).getKey()).startsWith(this.f186942a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.f186942a);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class AttributeWithValue extends AttributeKeyPair {
        public AttributeWithValue(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 3;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164358u(this.f186940a) && this.f186941b.equalsIgnoreCase(element2.mo164329c(this.f186940a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.f186940a, this.f186941b);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class AttributeWithValueContaining extends AttributeKeyPair {
        public AttributeWithValueContaining(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 6;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164358u(this.f186940a) && Normalizer.m164112a(element2.mo164329c(this.f186940a)).contains(this.f186941b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.f186940a, this.f186941b);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class AttributeWithValueEnding extends AttributeKeyPair {
        public AttributeWithValueEnding(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 4;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164358u(this.f186940a) && Normalizer.m164112a(element2.mo164329c(this.f186940a)).endsWith(this.f186941b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.f186940a, this.f186941b);
        }
    }

    public static final class AttributeWithValueMatching extends Evaluator {

        /* JADX INFO: renamed from: a */
        final String f186943a;

        /* JADX INFO: renamed from: b */
        final Pattern f186944b;

        public AttributeWithValueMatching(String str, Pattern pattern) {
            this.f186943a = Normalizer.m164113b(str);
            this.f186944b = pattern;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 8;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164358u(this.f186943a) && this.f186944b.matcher(element2.mo164329c(this.f186943a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.f186943a, this.f186944b.toString());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class AttributeWithValueNot extends AttributeKeyPair {
        public AttributeWithValueNot(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 3;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return !this.f186941b.equalsIgnoreCase(element2.mo164329c(this.f186940a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.f186940a, this.f186941b);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class AttributeWithValueStarting extends AttributeKeyPair {
        public AttributeWithValueStarting(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 4;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164358u(this.f186940a) && Normalizer.m164112a(element2.mo164329c(this.f186940a)).startsWith(this.f186941b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.f186940a, this.f186941b);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Class extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186945a;

        public Class(String str) {
            this.f186945a = str;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 6;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164249E0(this.f186945a);
        }

        public String toString() {
            return String.format(".%s", this.f186945a);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class ContainsData extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186946a;

        public ContainsData(String str) {
            this.f186946a = Normalizer.m164112a(str);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return Normalizer.m164112a(element2.m164295s0()).contains(this.f186946a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.f186946a);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class ContainsOwnText extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186947a;

        public ContainsOwnText(String str) {
            this.f186947a = Normalizer.m164112a(StringUtil.m164126l(str));
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return Normalizer.m164112a(element2.m164259R0()).contains(this.f186947a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.f186947a);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class ContainsText extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186948a;

        public ContainsText(String str) {
            this.f186948a = Normalizer.m164112a(StringUtil.m164126l(str));
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 10;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return Normalizer.m164112a(element2.m164280j1()).contains(this.f186948a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f186948a);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class ContainsWholeOwnText extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186949a;

        public ContainsWholeOwnText(String str) {
            this.f186949a = str;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164285m1().contains(this.f186949a);
        }

        public String toString() {
            return String.format(":containsWholeOwnText(%s)", this.f186949a);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class ContainsWholeText extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186950a;

        public ContainsWholeText(String str) {
            this.f186950a = str;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 10;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164287n1().contains(this.f186950a);
        }

        public String toString() {
            return String.format(":containsWholeText(%s)", this.f186950a);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static abstract class CssNthEvaluator extends Evaluator {

        /* JADX INFO: renamed from: a */
        protected final int f186951a;

        /* JADX INFO: renamed from: b */
        protected final int f186952b;

        public CssNthEvaluator(int i3, int i4) {
            this.f186951a = i3;
            this.f186952b = i4;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Element elementMo164256L = element2.mo164256L();
            if (elementMo164256L == null || (elementMo164256L instanceof Document)) {
                return false;
            }
            int iMo164766g = mo164766g(element, element2);
            int i3 = this.f186951a;
            if (i3 == 0) {
                return iMo164766g == this.f186952b;
            }
            int i4 = this.f186952b;
            return (iMo164766g - i4) * i3 >= 0 && (iMo164766g - i4) % i3 == 0;
        }

        /* JADX INFO: renamed from: g */
        protected abstract int mo164766g(Element element, Element element2);

        /* JADX INFO: renamed from: h */
        protected abstract String mo164767h();

        public String toString() {
            if (this.f186951a == 0) {
                return String.format(":%s(%d)", mo164767h(), Integer.valueOf(this.f186952b));
            }
            return this.f186952b == 0 ? String.format(":%s(%dn)", mo164767h(), Integer.valueOf(this.f186951a)) : String.format(":%s(%dn%+d)", mo164767h(), Integer.valueOf(this.f186951a), Integer.valueOf(this.f186952b));
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.Evaluator$Id */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C25918Id extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186953a;

        public C25918Id(String str) {
            this.f186953a = str;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 2;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return this.f186953a.equals(element2.m164253H0());
        }

        public String toString() {
            return String.format("#%s", this.f186953a);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class IndexEquals extends IndexEvaluator {
        public IndexEquals(int i3) {
            super(i3);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164299v0() == this.f186954a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.f186954a));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class IndexEvaluator extends Evaluator {

        /* JADX INFO: renamed from: a */
        final int f186954a;

        public IndexEvaluator(int i3) {
            this.f186954a = i3;
        }
    }

    public static final class IndexGreaterThan extends IndexEvaluator {
        public IndexGreaterThan(int i3) {
            super(i3);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164299v0() > this.f186954a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.f186954a));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class IndexLessThan extends IndexEvaluator {
        public IndexLessThan(int i3) {
            super(i3);
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element != element2 && element2.m164299v0() < this.f186954a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.f186954a));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class IsEmpty extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            for (Node node : element2.m164355m()) {
                if (node instanceof TextNode) {
                    return ((TextNode) node).m164377h0();
                }
                if (!(node instanceof Comment) && !(node instanceof XmlDeclaration) && !(node instanceof DocumentType)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class IsFirstChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Element elementMo164256L = element2.mo164256L();
            return (elementMo164256L == null || (elementMo164256L instanceof Document) || element2 != elementMo164256L.m164302z0()) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class IsFirstOfType extends IsNthOfType {
        public IsFirstOfType() {
            super(0, 1);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        public String toString() {
            return ":first-of-type";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class IsLastChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Element elementMo164256L = element2.mo164256L();
            return (elementMo164256L == null || (elementMo164256L instanceof Document) || element2 != elementMo164256L.m164257P0()) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class IsLastOfType extends IsNthLastOfType {
        public IsLastOfType() {
            super(0, 1);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        public String toString() {
            return ":last-of-type";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class IsNthChild extends CssNthEvaluator {
        public IsNthChild(int i3, int i4) {
            super(i3, i4);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: g */
        protected int mo164766g(Element element, Element element2) {
            return element2.m164299v0() + 1;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: h */
        protected String mo164767h() {
            return "nth-child";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class IsNthLastChild extends CssNthEvaluator {
        public IsNthLastChild(int i3, int i4) {
            super(i3, i4);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: g */
        protected int mo164766g(Element element, Element element2) {
            if (element2.mo164256L() == null) {
                return 0;
            }
            return element2.mo164256L().m164290p0() - element2.m164299v0();
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: h */
        protected String mo164767h() {
            return "nth-last-child";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class IsNthLastOfType extends CssNthEvaluator {
        public IsNthLastOfType(int i3, int i4) {
            super(i3, i4);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: g */
        protected int mo164766g(Element element, Element element2) {
            int i3 = 0;
            if (element2.mo164256L() == null) {
                return 0;
            }
            for (Element elementM164258Q0 = element2; elementM164258Q0 != null; elementM164258Q0 = elementM164258Q0.m164258Q0()) {
                if (elementM164258Q0.mo164250F().equals(element2.mo164250F())) {
                    i3++;
                }
            }
            return i3;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: h */
        protected String mo164767h() {
            return "nth-last-of-type";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class IsNthOfType extends CssNthEvaluator {
        public IsNthOfType(int i3, int i4) {
            super(i3, i4);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: g */
        protected int mo164766g(Element element, Element element2) {
            Element elementMo164256L = element2.mo164256L();
            if (elementMo164256L == null) {
                return 0;
            }
            int iMo164282l = elementMo164256L.mo164282l();
            int i3 = 0;
            for (int i4 = 0; i4 < iMo164282l; i4++) {
                Node nodeM164354i = elementMo164256L.m164354i(i4);
                if (nodeM164354i.mo164250F().equals(element2.mo164250F())) {
                    i3++;
                }
                if (nodeM164354i == element2) {
                    break;
                }
            }
            return i3;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* JADX INFO: renamed from: h */
        protected String mo164767h() {
            return "nth-of-type";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class IsOnlyChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Element elementMo164256L = element2.mo164256L();
            return (elementMo164256L == null || (elementMo164256L instanceof Document) || !element2.m164272f1().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class IsOnlyOfType extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            Element elementMo164256L = element2.mo164256L();
            if (elementMo164256L == null || (elementMo164256L instanceof Document)) {
                return false;
            }
            int i3 = 0;
            for (Element elementM164302z0 = elementMo164256L.m164302z0(); elementM164302z0 != null; elementM164302z0 = elementM164302z0.m164258Q0()) {
                if (elementM164302z0.mo164250F().equals(element2.mo164250F())) {
                    i3++;
                }
                if (i3 > 1) {
                    break;
                }
            }
            return i3 == 1;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    public static final class IsRoot extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 1;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            if (element instanceof Document) {
                element = element.m164302z0();
            }
            return element2 == element;
        }

        public String toString() {
            return ":root";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class MatchText extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return -1;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            if (element2 instanceof PseudoTextElement) {
                return true;
            }
            for (Node node : element2.m164281k1()) {
                PseudoTextElement pseudoTextElement = new PseudoTextElement(org.jsoup.parser.Tag.m164571I(element2.m164278i1(), element2.m164276h1().m164586D(), ParseSettings.f186747d), element2.mo164271f(), element2.mo164269e());
                node.m164345U(pseudoTextElement);
                pseudoTextElement.m164273g0(node);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Matches extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final Pattern f186955a;

        public Matches(Pattern pattern) {
            this.f186955a = pattern;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 8;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return this.f186955a.matcher(element2.m164280j1()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f186955a);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class MatchesOwn extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final Pattern f186956a;

        public MatchesOwn(Pattern pattern) {
            this.f186956a = pattern;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 7;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return this.f186956a.matcher(element2.m164259R0()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.f186956a);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class MatchesWholeOwnText extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final Pattern f186957a;

        public MatchesWholeOwnText(Pattern pattern) {
            this.f186957a = pattern;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 7;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return this.f186957a.matcher(element2.m164285m1()).find();
        }

        public String toString() {
            return String.format(":matchesWholeOwnText(%s)", this.f186957a);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class MatchesWholeText extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final Pattern f186958a;

        public MatchesWholeText(Pattern pattern) {
            this.f186958a = pattern;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 8;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return this.f186958a.matcher(element2.m164287n1()).find();
        }

        public String toString() {
            return String.format(":matchesWholeText(%s)", this.f186958a);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Tag extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186959a;

        public Tag(String str) {
            this.f186959a = str;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: c */
        protected int mo164748c() {
            return 1;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.m164334A(this.f186959a);
        }

        public String toString() {
            return String.format("%s", this.f186959a);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class TagEndsWith extends Evaluator {

        /* JADX INFO: renamed from: a */
        private final String f186960a;

        public TagEndsWith(String str) {
            this.f186960a = str;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: e */
        public boolean m164764d(Element element, Element element2) {
            return element2.mo164250F().endsWith(this.f186960a);
        }

        public String toString() {
            return String.format("%s", this.f186960a);
        }
    }

    protected Evaluator() {
    }

    /* JADX INFO: renamed from: b */
    public Predicate m164765b(final Element element) {
        return new Predicate() { // from class: org.jsoup.select.f
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f186979a.m164764d(element, (Element) obj);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    protected int mo164748c() {
        return 5;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public abstract boolean m164764d(Element element, Element element2);

    /* JADX INFO: renamed from: f */
    protected void mo164749f() {
    }
}
