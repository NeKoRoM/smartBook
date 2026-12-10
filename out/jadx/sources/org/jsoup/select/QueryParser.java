package org.jsoup.select;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.TokenQueue;

/* JADX INFO: loaded from: classes14.dex */
public class QueryParser {

    /* JADX INFO: renamed from: d */
    private static final char[] f186967d = {',', '>', '+', '~', ' '};

    /* JADX INFO: renamed from: e */
    private static final String[] f186968e = {C14170v8.i.f104242b, "!=", "^=", "$=", "*=", "~="};

    /* JADX INFO: renamed from: f */
    private static final Pattern f186969f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* JADX INFO: renamed from: g */
    private static final Pattern f186970g = Pattern.compile("([+-])?(\\d+)");

    /* JADX INFO: renamed from: a */
    private final TokenQueue f186971a;

    /* JADX INFO: renamed from: b */
    private final String f186972b;

    /* JADX INFO: renamed from: c */
    private final List f186973c = new ArrayList();

    private QueryParser(String str) {
        Validate.m164099g(str);
        String strTrim = str.trim();
        this.f186972b = strTrim;
        this.f186971a = new TokenQueue(strTrim);
    }

    /* JADX INFO: renamed from: a */
    private Evaluator m164770a() {
        Evaluator attributeWithValueMatching;
        TokenQueue tokenQueue = new TokenQueue(this.f186971a.m164659a('[', ']'));
        String strM164663f = tokenQueue.m164663f(f186968e);
        Validate.m164099g(strM164663f);
        tokenQueue.m164664g();
        if (tokenQueue.m164665h()) {
            if (strM164663f.startsWith("^")) {
                return new Evaluator.AttributeStarting(strM164663f.substring(1));
            }
            return strM164663f.equals("*") ? new Evaluator.AttributeStarting("") : new Evaluator.Attribute(strM164663f);
        }
        if (tokenQueue.m164666i(C14170v8.i.f104242b)) {
            attributeWithValueMatching = new Evaluator.AttributeWithValue(strM164663f, tokenQueue.m164672p());
        } else if (tokenQueue.m164666i("!=")) {
            attributeWithValueMatching = new Evaluator.AttributeWithValueNot(strM164663f, tokenQueue.m164672p());
        } else if (tokenQueue.m164666i("^=")) {
            attributeWithValueMatching = new Evaluator.AttributeWithValueStarting(strM164663f, tokenQueue.m164672p());
        } else if (tokenQueue.m164666i("$=")) {
            attributeWithValueMatching = new Evaluator.AttributeWithValueEnding(strM164663f, tokenQueue.m164672p());
        } else if (tokenQueue.m164666i("*=")) {
            attributeWithValueMatching = new Evaluator.AttributeWithValueContaining(strM164663f, tokenQueue.m164672p());
        } else {
            if (!tokenQueue.m164666i("~=")) {
                throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.f186972b, tokenQueue.m164672p());
            }
            attributeWithValueMatching = new Evaluator.AttributeWithValueMatching(strM164663f, Pattern.compile(tokenQueue.m164672p()));
        }
        return attributeWithValueMatching;
    }

    /* JADX INFO: renamed from: b */
    private Evaluator m164771b() {
        String strM164661c = this.f186971a.m164661c();
        Validate.m164099g(strM164661c);
        return new Evaluator.Class(strM164661c.trim());
    }

    /* JADX INFO: renamed from: c */
    private Evaluator m164772c() {
        String strM164661c = this.f186971a.m164661c();
        Validate.m164099g(strM164661c);
        return new Evaluator.C25918Id(strM164661c);
    }

    /* JADX INFO: renamed from: d */
    private Evaluator m164773d() {
        String strM164113b = Normalizer.m164113b(this.f186971a.m164662d());
        Validate.m164099g(strM164113b);
        if (strM164113b.startsWith("*|")) {
            return new CombiningEvaluator.C25917Or(new Evaluator.Tag(strM164113b.substring(2)), new Evaluator.TagEndsWith(strM164113b.replace("*|", StringUtils.PROCESS_POSTFIX_DELIMITER)));
        }
        if (strM164113b.contains("|")) {
            strM164113b = strM164113b.replace("|", StringUtils.PROCESS_POSTFIX_DELIMITER);
        }
        return new Evaluator.Tag(strM164113b);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX INFO: renamed from: e */
    private void m164774e(char c3) {
        Evaluator and;
        Evaluator evaluator;
        boolean z2;
        CombiningEvaluator.And and2;
        Evaluator evaluator2;
        Evaluator evaluator3;
        StructuralEvaluator.ImmediateParentRun immediateParentRun;
        CombiningEvaluator.C25917Or c25917Or;
        this.f186971a.m164664g();
        Evaluator evaluatorM164788t = m164788t(m164778i());
        if (this.f186973c.size() == 1) {
            and = (Evaluator) this.f186973c.get(0);
            if ((and instanceof CombiningEvaluator.C25917Or) && c3 != ',') {
                z2 = true;
                evaluator = and;
                and = ((CombiningEvaluator.C25917Or) and).m164751j();
            }
            this.f186973c.clear();
            if (c3 != ' ') {
                if (c3 != '>') {
                    if (and instanceof StructuralEvaluator.ImmediateParentRun) {
                        immediateParentRun = (StructuralEvaluator.ImmediateParentRun) and;
                    } else {
                        immediateParentRun = new StructuralEvaluator.ImmediateParentRun(and);
                    }
                    immediateParentRun.m164797g(evaluatorM164788t);
                    evaluator2 = immediateParentRun;
                } else if (c3 != '~') {
                    and2 = new CombiningEvaluator.And(new StructuralEvaluator.PreviousSibling(and), evaluatorM164788t);
                } else if (c3 != '+') {
                    and2 = new CombiningEvaluator.And(new StructuralEvaluator.ImmediatePreviousSibling(and), evaluatorM164788t);
                } else {
                    if (c3 == ',') {
                        throw new Selector.SelectorParseException("Unknown combinator '%s'", Character.valueOf(c3));
                    }
                    if (and instanceof CombiningEvaluator.C25917Or) {
                        c25917Or = (CombiningEvaluator.C25917Or) and;
                    } else {
                        CombiningEvaluator.C25917Or c25917Or2 = new CombiningEvaluator.C25917Or();
                        c25917Or2.m164754l(and);
                        c25917Or = c25917Or2;
                    }
                    c25917Or.m164754l(evaluatorM164788t);
                    evaluator2 = c25917Or;
                }
                if (z2) {
                    ((CombiningEvaluator.C25917Or) evaluator).m164750i(evaluator2);
                    evaluator3 = evaluator;
                } else {
                    evaluator3 = evaluator2;
                }
                this.f186973c.add(evaluator3);
            }
            and2 = new CombiningEvaluator.And(new StructuralEvaluator.Parent(and), evaluatorM164788t);
            evaluator2 = and2;
            if (z2) {
                ((CombiningEvaluator.C25917Or) evaluator).m164750i(evaluator2);
                evaluator3 = evaluator;
            } else {
                evaluator3 = evaluator2;
            }
            this.f186973c.add(evaluator3);
        }
        and = new CombiningEvaluator.And(this.f186973c);
        evaluator = and;
        z2 = false;
        this.f186973c.clear();
        if (c3 != ' ') {
            if (c3 != '>') {
                if (and instanceof StructuralEvaluator.ImmediateParentRun) {
                    immediateParentRun = (StructuralEvaluator.ImmediateParentRun) and;
                } else {
                    immediateParentRun = new StructuralEvaluator.ImmediateParentRun(and);
                }
                immediateParentRun.m164797g(evaluatorM164788t);
                evaluator2 = immediateParentRun;
            } else if (c3 != '~') {
                and2 = new CombiningEvaluator.And(new StructuralEvaluator.PreviousSibling(and), evaluatorM164788t);
            } else if (c3 != '+') {
                and2 = new CombiningEvaluator.And(new StructuralEvaluator.ImmediatePreviousSibling(and), evaluatorM164788t);
            } else {
                if (c3 == ',') {
                    throw new Selector.SelectorParseException("Unknown combinator '%s'", Character.valueOf(c3));
                }
                if (and instanceof CombiningEvaluator.C25917Or) {
                    c25917Or = (CombiningEvaluator.C25917Or) and;
                } else {
                    CombiningEvaluator.C25917Or c25917Or3 = new CombiningEvaluator.C25917Or();
                    c25917Or3.m164754l(and);
                    c25917Or = c25917Or3;
                }
                c25917Or.m164754l(evaluatorM164788t);
                evaluator2 = c25917Or;
            }
            if (z2) {
                ((CombiningEvaluator.C25917Or) evaluator).m164750i(evaluator2);
                evaluator3 = evaluator;
            } else {
                evaluator3 = evaluator2;
            }
            this.f186973c.add(evaluator3);
        }
        and2 = new CombiningEvaluator.And(new StructuralEvaluator.Parent(and), evaluatorM164788t);
        evaluator2 = and2;
        if (z2) {
            ((CombiningEvaluator.C25917Or) evaluator).m164750i(evaluator2);
            evaluator3 = evaluator;
        } else {
            evaluator3 = evaluator2;
        }
        this.f186973c.add(evaluator3);
    }

    /* JADX INFO: renamed from: f */
    private Evaluator m164775f() {
        if (this.f186971a.m164666i("#")) {
            return m164772c();
        }
        if (this.f186971a.m164666i(".")) {
            return m164771b();
        }
        if (this.f186971a.m164671o() || this.f186971a.m164667j("*|")) {
            return m164773d();
        }
        if (this.f186971a.m164667j(C14170v8.i.f104246d)) {
            return m164770a();
        }
        if (this.f186971a.m164666i("*")) {
            return new Evaluator.AllElements();
        }
        if (this.f186971a.m164666i(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            return m164789u();
        }
        throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f186972b, this.f186971a.m164672p());
    }

    /* JADX INFO: renamed from: g */
    private int m164776g() {
        String strTrim = m164777h().trim();
        Validate.m164096d(StringUtil.m164122h(strTrim), "Index must be numeric");
        return Integer.parseInt(strTrim);
    }

    /* JADX INFO: renamed from: h */
    private String m164777h() {
        return this.f186971a.m164659a('(', ')');
    }

    /* JADX INFO: renamed from: i */
    private String m164778i() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        boolean z2 = false;
        while (!this.f186971a.m164665h()) {
            if (!this.f186971a.m164668k(f186967d)) {
                if (this.f186971a.m164667j("(")) {
                    sbM164116b.append("(");
                    sbM164116b.append(this.f186971a.m164659a('(', ')'));
                    sbM164116b.append(")");
                } else if (this.f186971a.m164667j(C14170v8.i.f104246d)) {
                    sbM164116b.append(C14170v8.i.f104246d);
                    sbM164116b.append(this.f186971a.m164659a('[', ']'));
                    sbM164116b.append(C14170v8.i.f104248e);
                } else {
                    sbM164116b.append(this.f186971a.m164660b());
                }
                z2 = true;
            } else {
                if (z2) {
                    break;
                }
                sbM164116b.append(this.f186971a.m164660b());
            }
        }
        return StringUtil.m164128n(sbM164116b);
    }

    /* JADX INFO: renamed from: j */
    private Evaluator m164779j(boolean z2) {
        String str = z2 ? ":containsOwn" : ":contains";
        String strM164658r = TokenQueue.m164658r(m164777h());
        Validate.m164100h(strM164658r, str + "(text) query must not be empty");
        return z2 ? new Evaluator.ContainsOwnText(strM164658r) : new Evaluator.ContainsText(strM164658r);
    }

    /* JADX INFO: renamed from: k */
    private Evaluator m164780k() {
        String strM164658r = TokenQueue.m164658r(m164777h());
        Validate.m164100h(strM164658r, ":containsData(text) query must not be empty");
        return new Evaluator.ContainsData(strM164658r);
    }

    /* JADX INFO: renamed from: l */
    private Evaluator m164781l(boolean z2) {
        String str = z2 ? ":containsWholeOwnText" : ":containsWholeText";
        String strM164658r = TokenQueue.m164658r(m164777h());
        Validate.m164100h(strM164658r, str + "(text) query must not be empty");
        return z2 ? new Evaluator.ContainsWholeOwnText(strM164658r) : new Evaluator.ContainsWholeText(strM164658r);
    }

    /* JADX INFO: renamed from: m */
    private Evaluator m164782m(boolean z2, boolean z3) {
        int i3;
        int i4 = 0;
        String strM164113b = Normalizer.m164113b(m164777h());
        Matcher matcher = f186969f.matcher(strM164113b);
        Matcher matcher2 = f186970g.matcher(strM164113b);
        if ("odd".equals(strM164113b)) {
            i4 = 2;
            i3 = 1;
        } else if ("even".equals(strM164113b)) {
            i4 = 2;
            i3 = 0;
        } else if (matcher.matches()) {
            int i5 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
            i3 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
            i4 = i5;
        } else {
            if (!matcher2.matches()) {
                throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", strM164113b);
            }
            i3 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
        }
        if (z3) {
            return z2 ? new Evaluator.IsNthLastOfType(i4, i3) : new Evaluator.IsNthOfType(i4, i3);
        }
        return z2 ? new Evaluator.IsNthLastChild(i4, i3) : new Evaluator.IsNthChild(i4, i3);
    }

    /* JADX INFO: renamed from: n */
    private Evaluator m164783n() {
        String strM164777h = m164777h();
        Validate.m164100h(strM164777h, ":has(selector) sub-select must not be empty");
        return new StructuralEvaluator.Has(m164788t(strM164777h));
    }

    /* JADX INFO: renamed from: o */
    private Evaluator m164784o() {
        String strM164777h = m164777h();
        Validate.m164100h(strM164777h, ":is(selector) sub-select must not be empty");
        return new StructuralEvaluator.C25919Is(m164788t(strM164777h));
    }

    /* JADX INFO: renamed from: p */
    private Evaluator m164785p(boolean z2) {
        String str = z2 ? ":matchesOwn" : ":matches";
        String strM164777h = m164777h();
        Validate.m164100h(strM164777h, str + "(regex) query must not be empty");
        return z2 ? new Evaluator.MatchesOwn(Pattern.compile(strM164777h)) : new Evaluator.Matches(Pattern.compile(strM164777h));
    }

    /* JADX INFO: renamed from: q */
    private Evaluator m164786q(boolean z2) {
        String str = z2 ? ":matchesWholeOwnText" : ":matchesWholeText";
        String strM164777h = m164777h();
        Validate.m164100h(strM164777h, str + "(regex) query must not be empty");
        return z2 ? new Evaluator.MatchesWholeOwnText(Pattern.compile(strM164777h)) : new Evaluator.MatchesWholeText(Pattern.compile(strM164777h));
    }

    /* JADX INFO: renamed from: r */
    private Evaluator m164787r() {
        String strM164777h = m164777h();
        Validate.m164100h(strM164777h, ":not(selector) subselect must not be empty");
        return new StructuralEvaluator.Not(m164788t(strM164777h));
    }

    /* JADX INFO: renamed from: t */
    public static Evaluator m164788t(String str) {
        try {
            return new QueryParser(str).m164790s();
        } catch (IllegalArgumentException e3) {
            throw new Selector.SelectorParseException(e3.getMessage());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: u */
    private Evaluator m164789u() {
        String strM164661c = this.f186971a.m164661c();
        strM164661c.hashCode();
        byte b3 = -1;
        switch (strM164661c.hashCode()) {
            case -2141736343:
                if (strM164661c.equals("containsData")) {
                    b3 = 0;
                }
                break;
            case -2136991809:
                if (strM164661c.equals("first-child")) {
                    b3 = 1;
                }
                break;
            case -1939921007:
                if (strM164661c.equals("matchesWholeText")) {
                    b3 = 2;
                }
                break;
            case -1754914063:
                if (strM164661c.equals("nth-child")) {
                    b3 = 3;
                }
                break;
            case -1629748624:
                if (strM164661c.equals("nth-last-child")) {
                    b3 = 4;
                }
                break;
            case -947996741:
                if (strM164661c.equals("only-child")) {
                    b3 = 5;
                }
                break;
            case -897532411:
                if (strM164661c.equals("nth-of-type")) {
                    b3 = 6;
                }
                break;
            case -872629820:
                if (strM164661c.equals("nth-last-of-type")) {
                    b3 = 7;
                }
                break;
            case -567445985:
                if (strM164661c.equals("contains")) {
                    b3 = 8;
                }
                break;
            case -55413797:
                if (strM164661c.equals("containsWholeOwnText")) {
                    b3 = 9;
                }
                break;
            case 3244:
                if (strM164661c.equals("eq")) {
                    b3 = 10;
                }
                break;
            case 3309:
                if (strM164661c.equals("gt")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 3370:
                if (strM164661c.equals("is")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 3464:
                if (strM164661c.equals("lt")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 103066:
                if (strM164661c.equals("has")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 109267:
                if (strM164661c.equals("not")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 3506402:
                if (strM164661c.equals("root")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 96634189:
                if (strM164661c.equals("empty")) {
                    b3 = 17;
                }
                break;
            case 208017639:
                if (strM164661c.equals("containsOwn")) {
                    b3 = Ascii.DC2;
                }
                break;
            case 614017170:
                if (strM164661c.equals("matchText")) {
                    b3 = 19;
                }
                break;
            case 835834661:
                if (strM164661c.equals("last-child")) {
                    b3 = Ascii.DC4;
                }
                break;
            case 840862003:
                if (strM164661c.equals("matches")) {
                    b3 = Ascii.NAK;
                }
                break;
            case 1255901423:
                if (strM164661c.equals("matchesWholeOwnText")) {
                    b3 = Ascii.SYN;
                }
                break;
            case 1292941139:
                if (strM164661c.equals("first-of-type")) {
                    b3 = Ascii.ETB;
                }
                break;
            case 1455900751:
                if (strM164661c.equals("only-of-type")) {
                    b3 = Ascii.CAN;
                }
                break;
            case 1870740819:
                if (strM164661c.equals("matchesOwn")) {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 2014184485:
                if (strM164661c.equals("containsWholeText")) {
                    b3 = Ascii.SUB;
                }
                break;
            case 2025926969:
                if (strM164661c.equals("last-of-type")) {
                    b3 = Ascii.ESC;
                }
                break;
        }
        switch (b3) {
            case 0:
                return m164780k();
            case 1:
                return new Evaluator.IsFirstChild();
            case 2:
                return m164786q(false);
            case 3:
                return m164782m(false, false);
            case 4:
                return m164782m(true, false);
            case 5:
                return new Evaluator.IsOnlyChild();
            case 6:
                return m164782m(false, true);
            case 7:
                return m164782m(true, true);
            case 8:
                return m164779j(false);
            case 9:
                return m164781l(true);
            case 10:
                return new Evaluator.IndexEquals(m164776g());
            case 11:
                return new Evaluator.IndexGreaterThan(m164776g());
            case 12:
                return m164784o();
            case 13:
                return new Evaluator.IndexLessThan(m164776g());
            case 14:
                return m164783n();
            case 15:
                return m164787r();
            case 16:
                return new Evaluator.IsRoot();
            case 17:
                return new Evaluator.IsEmpty();
            case 18:
                return m164779j(true);
            case 19:
                return new Evaluator.MatchText();
            case 20:
                return new Evaluator.IsLastChild();
            case 21:
                return m164785p(false);
            case 22:
                return m164786q(true);
            case 23:
                return new Evaluator.IsFirstOfType();
            case 24:
                return new Evaluator.IsOnlyOfType();
            case 25:
                return m164785p(true);
            case 26:
                return m164781l(false);
            case 27:
                return new Evaluator.IsLastOfType();
            default:
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f186972b, this.f186971a.m164672p());
        }
    }

    /* JADX INFO: renamed from: s */
    Evaluator m164790s() {
        this.f186971a.m164664g();
        if (this.f186971a.m164668k(f186967d)) {
            this.f186973c.add(new StructuralEvaluator.Root());
            m164774e(this.f186971a.m164660b());
        } else {
            this.f186973c.add(m164775f());
        }
        while (!this.f186971a.m164665h()) {
            boolean zM164664g = this.f186971a.m164664g();
            if (this.f186971a.m164668k(f186967d)) {
                m164774e(this.f186971a.m164660b());
            } else if (zM164664g) {
                m164774e(' ');
            } else {
                this.f186973c.add(m164775f());
            }
        }
        return this.f186973c.size() == 1 ? (Evaluator) this.f186973c.get(0) : new CombiningEvaluator.And(this.f186973c);
    }

    public String toString() {
        return this.f186972b;
    }
}
