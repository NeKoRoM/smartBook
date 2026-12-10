package com.caverock.androidsvg;

import android.util.Log;
import com.json.C13832nb;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
class CSSParser {

    /* JADX INFO: renamed from: a */
    private MediaType f67622a;

    /* JADX INFO: renamed from: b */
    private Source f67623b;

    /* JADX INFO: renamed from: c */
    private boolean f67624c;

    /* JADX INFO: renamed from: com.caverock.androidsvg.CSSParser$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C69981 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f67625a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f67626b;

        static {
            int[] iArr = new int[PseudoClassIdents.values().length];
            f67626b = iArr;
            try {
                iArr[PseudoClassIdents.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67626b[PseudoClassIdents.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67626b[PseudoClassIdents.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67626b[PseudoClassIdents.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67626b[PseudoClassIdents.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f67626b[PseudoClassIdents.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f67626b[PseudoClassIdents.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f67626b[PseudoClassIdents.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f67626b[PseudoClassIdents.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f67626b[PseudoClassIdents.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f67626b[PseudoClassIdents.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f67626b[PseudoClassIdents.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f67626b[PseudoClassIdents.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f67626b[PseudoClassIdents.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f67626b[PseudoClassIdents.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f67626b[PseudoClassIdents.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f67626b[PseudoClassIdents.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f67626b[PseudoClassIdents.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f67626b[PseudoClassIdents.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f67626b[PseudoClassIdents.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f67626b[PseudoClassIdents.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f67626b[PseudoClassIdents.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f67626b[PseudoClassIdents.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f67626b[PseudoClassIdents.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[AttribOp.values().length];
            f67625a = iArr2;
            try {
                iArr2[AttribOp.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f67625a[AttribOp.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f67625a[AttribOp.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    private static class Attrib {

        /* JADX INFO: renamed from: a */
        public final String f67627a;

        /* JADX INFO: renamed from: b */
        final AttribOp f67628b;

        /* JADX INFO: renamed from: c */
        public final String f67629c;

        Attrib(String str, AttribOp attribOp, String str2) {
            this.f67627a = str;
            this.f67628b = attribOp;
            this.f67629c = str2;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private enum AttribOp {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class CSSTextScanner extends SVGParser.TextScanner {

        /* JADX INFO: loaded from: classes.dex */
        private static class AnPlusB {

            /* JADX INFO: renamed from: a */
            public int f67635a;

            /* JADX INFO: renamed from: b */
            public int f67636b;

            AnPlusB(int i3, int i4) {
                this.f67635a = i3;
                this.f67636b = i4;
            }
        }

        CSSTextScanner(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        /* JADX INFO: renamed from: C */
        private int m60247C(int i3) {
            if (i3 >= 48 && i3 <= 57) {
                return i3 - 48;
            }
            if (i3 >= 65 && i3 <= 70) {
                return i3 - 55;
            }
            if (i3 < 97 || i3 > 102) {
                return -1;
            }
            return i3 - 87;
        }

        /* JADX INFO: renamed from: D */
        private AnPlusB m60248D() {
            IntegerParser integerParserM60282c;
            AnPlusB anPlusB;
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            if (!m60618f('(')) {
                return null;
            }
            m60612A();
            int i4 = 1;
            if (m60619g("odd")) {
                anPlusB = new AnPlusB(2, 1);
            } else {
                if (m60619g("even")) {
                    anPlusB = new AnPlusB(2, 0);
                } else {
                    int i5 = (!m60618f('+') && m60618f('-')) ? -1 : 1;
                    IntegerParser integerParserM60282c2 = IntegerParser.m60282c(this.f68174a, this.f68175b, this.f68176c, false);
                    if (integerParserM60282c2 != null) {
                        this.f68175b = integerParserM60282c2.m60283a();
                    }
                    if (m60618f('n') || m60618f('N')) {
                        if (integerParserM60282c2 == null) {
                            integerParserM60282c2 = new IntegerParser(1L, this.f68175b);
                        }
                        m60612A();
                        boolean zM60618f = m60618f('+');
                        if (!zM60618f && (zM60618f = m60618f('-'))) {
                            i4 = -1;
                        }
                        if (zM60618f) {
                            m60612A();
                            integerParserM60282c = IntegerParser.m60282c(this.f68174a, this.f68175b, this.f68176c, false);
                            if (integerParserM60282c == null) {
                                this.f68175b = i3;
                                return null;
                            }
                            this.f68175b = integerParserM60282c.m60283a();
                        } else {
                            integerParserM60282c = null;
                        }
                        int i6 = i4;
                        i4 = i5;
                        i5 = i6;
                    } else {
                        integerParserM60282c = integerParserM60282c2;
                        integerParserM60282c2 = null;
                    }
                    anPlusB = new AnPlusB(integerParserM60282c2 == null ? 0 : i4 * integerParserM60282c2.m60284d(), integerParserM60282c != null ? i5 * integerParserM60282c.m60284d() : 0);
                }
            }
            m60612A();
            if (m60618f(')')) {
                return anPlusB;
            }
            this.f68175b = i3;
            return null;
        }

        /* JADX INFO: renamed from: E */
        private String m60249E() {
            if (m60620h()) {
                return null;
            }
            String strM60629q = m60629q();
            return strM60629q != null ? strM60629q : m60256H();
        }

        /* JADX INFO: renamed from: G */
        private List m60250G() {
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            if (!m60618f('(')) {
                return null;
            }
            m60612A();
            ArrayList arrayList = null;
            do {
                String strM60256H = m60256H();
                if (strM60256H == null) {
                    this.f68175b = i3;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM60256H);
                m60612A();
            } while (m60638z());
            if (m60618f(')')) {
                return arrayList;
            }
            this.f68175b = i3;
            return null;
        }

        /* JADX INFO: renamed from: K */
        private List m60251K() {
            List list;
            List list2;
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            if (!m60618f('(')) {
                return null;
            }
            m60612A();
            List listM60252L = m60252L();
            if (listM60252L == null) {
                this.f68175b = i3;
                return null;
            }
            if (!m60618f(')')) {
                this.f68175b = i3;
                return null;
            }
            Iterator it = listM60252L.iterator();
            while (it.hasNext() && (list = ((Selector) it.next()).f67694a) != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext() && (list2 = ((SimpleSelector) it2.next()).f67699d) != null) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (((PseudoClass) it3.next()) instanceof PseudoClassNot) {
                            return null;
                        }
                    }
                }
            }
            return listM60252L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: L */
        public List m60252L() {
            C69981 c69981 = null;
            if (m60620h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            Selector selector = new Selector(c69981);
            while (!m60620h() && m60259M(selector)) {
                if (m60638z()) {
                    arrayList.add(selector);
                    selector = new Selector(c69981);
                }
            }
            if (!selector.m60275f()) {
                arrayList.add(selector);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: O */
        private void m60253O(Selector selector, SimpleSelector simpleSelector) throws CSSParseException {
            PseudoClass pseudoClass;
            PseudoClass pseudoClass2;
            String strM60256H = m60256H();
            if (strM60256H == null) {
                throw new CSSParseException("Invalid pseudo class");
            }
            PseudoClassIdents pseudoClassIdentsM60262a = PseudoClassIdents.m60262a(strM60256H);
            C69981 c69981 = null;
            switch (C69981.f67626b[pseudoClassIdentsM60262a.ordinal()]) {
                case 1:
                    PseudoClass pseudoClassAnPlusB = new PseudoClassAnPlusB(0, 1, true, false, null);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassAnPlusB;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 2:
                    PseudoClass pseudoClassAnPlusB2 = new PseudoClassAnPlusB(0, 1, false, false, null);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassAnPlusB2;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 3:
                    PseudoClass pseudoClassOnlyChild = new PseudoClassOnlyChild(false, null);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassOnlyChild;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 4:
                    PseudoClass pseudoClassAnPlusB3 = new PseudoClassAnPlusB(0, 1, true, true, simpleSelector.f67697b);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassAnPlusB3;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 5:
                    PseudoClass pseudoClassAnPlusB4 = new PseudoClassAnPlusB(0, 1, false, true, simpleSelector.f67697b);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassAnPlusB4;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 6:
                    PseudoClass pseudoClassOnlyChild2 = new PseudoClassOnlyChild(true, simpleSelector.f67697b);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassOnlyChild2;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 7:
                    PseudoClass pseudoClassRoot = new PseudoClassRoot(c69981);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassRoot;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 8:
                    PseudoClass pseudoClassEmpty = new PseudoClassEmpty(c69981);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassEmpty;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z2 = pseudoClassIdentsM60262a == PseudoClassIdents.nth_child || pseudoClassIdentsM60262a == PseudoClassIdents.nth_of_type;
                    boolean z3 = pseudoClassIdentsM60262a == PseudoClassIdents.nth_of_type || pseudoClassIdentsM60262a == PseudoClassIdents.nth_last_of_type;
                    AnPlusB anPlusBM60248D = m60248D();
                    if (anPlusBM60248D == null) {
                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: " + strM60256H);
                    }
                    PseudoClass pseudoClassAnPlusB5 = new PseudoClassAnPlusB(anPlusBM60248D.f67635a, anPlusBM60248D.f67636b, z2, z3, simpleSelector.f67697b);
                    selector.m60271b();
                    pseudoClass = pseudoClassAnPlusB5;
                    pseudoClass2 = pseudoClass;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 13:
                    List listM60251K = m60251K();
                    if (listM60251K == null) {
                        throw new CSSParseException("Invalid or missing parameter section for pseudo class: " + strM60256H);
                    }
                    PseudoClassNot pseudoClassNot = new PseudoClassNot(listM60251K);
                    selector.f67695b = pseudoClassNot.m60263b();
                    pseudoClass = pseudoClassNot;
                    pseudoClass2 = pseudoClass;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 14:
                    PseudoClass pseudoClassTarget = new PseudoClassTarget(c69981);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassTarget;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 15:
                    m60250G();
                    PseudoClass pseudoClassNotSupported = new PseudoClassNotSupported(strM60256H);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassNotSupported;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    PseudoClass pseudoClassNotSupported2 = new PseudoClassNotSupported(strM60256H);
                    selector.m60271b();
                    pseudoClass2 = pseudoClassNotSupported2;
                    simpleSelector.m60278b(pseudoClass2);
                    return;
                default:
                    throw new CSSParseException("Unsupported pseudo class: " + strM60256H);
            }
        }

        /* JADX INFO: renamed from: P */
        private int m60254P() {
            int i3;
            if (m60620h()) {
                return this.f68175b;
            }
            int i4 = this.f68175b;
            int iCharAt = this.f68174a.charAt(i4);
            if (iCharAt == 45) {
                iCharAt = m60613a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i3 = i4;
            } else {
                int iM60613a = m60613a();
                while (true) {
                    if ((iM60613a < 65 || iM60613a > 90) && ((iM60613a < 97 || iM60613a > 122) && !((iM60613a >= 48 && iM60613a <= 57) || iM60613a == 45 || iM60613a == 95))) {
                        break;
                    }
                    iM60613a = m60613a();
                }
                i3 = this.f68175b;
            }
            this.f68175b = i4;
            return i3;
        }

        /* JADX INFO: renamed from: F */
        String m60255F() {
            int iM60247C;
            if (m60620h()) {
                return null;
            }
            char cCharAt = this.f68174a.charAt(this.f68175b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            this.f68175b++;
            int iIntValue = m60624l().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = m60624l().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = m60624l().intValue();
                        } else {
                            int iM60247C2 = m60247C(iIntValue);
                            if (iM60247C2 != -1) {
                                for (int i3 = 1; i3 <= 5 && (iM60247C = m60247C((iIntValue = m60624l().intValue()))) != -1; i3++) {
                                    iM60247C2 = (iM60247C2 * 16) + iM60247C;
                                }
                                sb.append((char) iM60247C2);
                            }
                        }
                    }
                }
                sb.append((char) iIntValue);
                iIntValue = m60624l().intValue();
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: H */
        String m60256H() {
            int iM60254P = m60254P();
            int i3 = this.f68175b;
            if (iM60254P == i3) {
                return null;
            }
            String strSubstring = this.f68174a.substring(i3, iM60254P);
            this.f68175b = iM60254P;
            return strSubstring;
        }

        /* JADX INFO: renamed from: I */
        String m60257I() {
            char cCharAt;
            int iM60247C;
            StringBuilder sb = new StringBuilder();
            while (!m60620h() && (cCharAt = this.f68174a.charAt(this.f68175b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !m60623k(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.f68175b++;
                if (cCharAt == '\\') {
                    if (!m60620h()) {
                        String str = this.f68174a;
                        int i3 = this.f68175b;
                        this.f68175b = i3 + 1;
                        cCharAt = str.charAt(i3);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iM60247C2 = m60247C(cCharAt);
                            if (iM60247C2 != -1) {
                                for (int i4 = 1; i4 <= 5 && !m60620h() && (iM60247C = m60247C(this.f68174a.charAt(this.f68175b))) != -1; i4++) {
                                    this.f68175b++;
                                    iM60247C2 = (iM60247C2 * 16) + iM60247C;
                                }
                                sb.append((char) iM60247C2);
                            }
                        }
                    }
                }
                sb.append(cCharAt);
            }
            if (sb.length() == 0) {
                return null;
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: J */
        String m60258J() {
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            int iCharAt = this.f68174a.charAt(i3);
            int i4 = i3;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !m60622j(iCharAt)) {
                if (!m60623k(iCharAt)) {
                    i4 = this.f68175b + 1;
                }
                iCharAt = m60613a();
            }
            if (this.f68175b > i3) {
                return this.f68174a.substring(i3, i4);
            }
            this.f68175b = i3;
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        /* JADX INFO: renamed from: M */
        boolean m60259M(Selector selector) throws CSSParseException {
            Combinator combinator;
            SimpleSelector simpleSelector;
            AttribOp attribOp;
            String strM60249E;
            if (m60620h()) {
                return false;
            }
            int i3 = this.f68175b;
            if (selector.m60275f()) {
                combinator = null;
            } else if (m60618f('>')) {
                combinator = Combinator.CHILD;
                m60612A();
            } else if (m60618f('+')) {
                combinator = Combinator.FOLLOWS;
                m60612A();
            } else {
                combinator = null;
            }
            if (m60618f('*')) {
                simpleSelector = new SimpleSelector(combinator, null);
            } else {
                String strM60256H = m60256H();
                if (strM60256H != null) {
                    SimpleSelector simpleSelector2 = new SimpleSelector(combinator, strM60256H);
                    selector.m60272c();
                    simpleSelector = simpleSelector2;
                } else {
                    simpleSelector = null;
                }
            }
            while (!m60620h()) {
                if (!m60618f('.')) {
                    if (!m60618f('#')) {
                        if (!m60618f('[')) {
                            if (!m60618f(':')) {
                                break;
                            }
                            if (simpleSelector == null) {
                                simpleSelector = new SimpleSelector(combinator, null);
                            }
                            m60253O(selector, simpleSelector);
                        } else {
                            if (simpleSelector == null) {
                                simpleSelector = new SimpleSelector(combinator, null);
                            }
                            m60612A();
                            String strM60256H2 = m60256H();
                            if (strM60256H2 == null) {
                                throw new CSSParseException("Invalid attribute simpleSelectors");
                            }
                            m60612A();
                            if (m60618f(C13832nb.f102278T)) {
                                attribOp = AttribOp.EQUALS;
                            } else if (m60619g("~=")) {
                                attribOp = AttribOp.INCLUDES;
                            } else {
                                attribOp = m60619g("|=") ? AttribOp.DASHMATCH : null;
                            }
                            if (attribOp != null) {
                                m60612A();
                                strM60249E = m60249E();
                                if (strM60249E == null) {
                                    throw new CSSParseException("Invalid attribute simpleSelectors");
                                }
                                m60612A();
                            } else {
                                strM60249E = null;
                            }
                            if (!m60618f(']')) {
                                throw new CSSParseException("Invalid attribute simpleSelectors");
                            }
                            if (attribOp == null) {
                                attribOp = AttribOp.EXISTS;
                            }
                            simpleSelector.m60277a(strM60256H2, attribOp, strM60249E);
                            selector.m60271b();
                        }
                    } else {
                        if (simpleSelector == null) {
                            simpleSelector = new SimpleSelector(combinator, null);
                        }
                        String strM60256H3 = m60256H();
                        if (strM60256H3 == null) {
                            throw new CSSParseException("Invalid \"#id\" simpleSelectors");
                        }
                        simpleSelector.m60277a("id", AttribOp.EQUALS, strM60256H3);
                        selector.m60273d();
                    }
                } else {
                    if (simpleSelector == null) {
                        simpleSelector = new SimpleSelector(combinator, null);
                    }
                    String strM60256H4 = m60256H();
                    if (strM60256H4 == null) {
                        throw new CSSParseException("Invalid \".class\" simpleSelectors");
                    }
                    simpleSelector.m60277a("class", AttribOp.EQUALS, strM60256H4);
                    selector.m60271b();
                }
            }
            if (simpleSelector != null) {
                selector.m60270a(simpleSelector);
                return true;
            }
            this.f68175b = i3;
            return false;
        }

        /* JADX INFO: renamed from: N */
        String m60260N() {
            if (m60620h()) {
                return null;
            }
            int i3 = this.f68175b;
            if (!m60619g("url(")) {
                return null;
            }
            m60612A();
            String strM60255F = m60255F();
            if (strM60255F == null) {
                strM60255F = m60257I();
            }
            if (strM60255F == null) {
                this.f68175b = i3;
                return null;
            }
            m60612A();
            if (m60620h() || m60619g(")")) {
                return strM60255F;
            }
            this.f68175b = i3;
            return null;
        }
    }

    private enum Combinator {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    /* JADX INFO: loaded from: classes.dex */
    enum MediaType {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    /* JADX INFO: loaded from: classes13.dex */
    private interface PseudoClass {
        /* JADX INFO: renamed from: a */
        boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase);
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class PseudoClassAnPlusB implements PseudoClass {

        /* JADX INFO: renamed from: a */
        private int f67653a;

        /* JADX INFO: renamed from: b */
        private int f67654b;

        /* JADX INFO: renamed from: c */
        private boolean f67655c;

        /* JADX INFO: renamed from: d */
        private boolean f67656d;

        /* JADX INFO: renamed from: e */
        private String f67657e;

        PseudoClassAnPlusB(int i3, int i4, boolean z2, boolean z3, String str) {
            this.f67653a = i3;
            this.f67654b = i4;
            this.f67655c = z2;
            this.f67656d = z3;
            this.f67657e = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        /* JADX INFO: renamed from: a */
        public boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            int i3;
            int i4;
            String strMo60330n = (this.f67656d && this.f67657e == null) ? svgElementBase.mo60330n() : this.f67657e;
            SVG.SvgContainer svgContainer = svgElementBase.f67931b;
            if (svgContainer != null) {
                Iterator it = svgContainer.mo60332a().iterator();
                i3 = 0;
                i4 = 0;
                while (it.hasNext()) {
                    SVG.SvgElementBase svgElementBase2 = (SVG.SvgElementBase) ((SVG.SvgObject) it.next());
                    if (svgElementBase2 == svgElementBase) {
                        i3 = i4;
                    }
                    if (strMo60330n == null || svgElementBase2.mo60330n().equals(strMo60330n)) {
                        i4++;
                    }
                }
            } else {
                i3 = 0;
                i4 = 1;
            }
            int i5 = this.f67655c ? i3 + 1 : i4 - i3;
            int i6 = this.f67653a;
            if (i6 == 0) {
                return i5 == this.f67654b;
            }
            int i7 = this.f67654b;
            if ((i5 - i7) % i6 == 0) {
                return Integer.signum(i5 - i7) == 0 || Integer.signum(i5 - this.f67654b) == Integer.signum(this.f67653a);
            }
            return false;
        }

        public String toString() {
            String str = this.f67655c ? "" : "last-";
            return this.f67656d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f67653a), Integer.valueOf(this.f67654b), this.f67657e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f67653a), Integer.valueOf(this.f67654b));
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class PseudoClassEmpty implements PseudoClass {
        private PseudoClassEmpty() {
        }

        /* synthetic */ PseudoClassEmpty(C69981 c69981) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        /* JADX INFO: renamed from: a */
        public boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return !(svgElementBase instanceof SVG.SvgContainer) || ((SVG.SvgContainer) svgElementBase).mo60332a().size() == 0;
        }

        public String toString() {
            return "empty";
        }
    }

    private enum PseudoClassIdents {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;


        /* JADX INFO: renamed from: B */
        private static final Map f67659B = new HashMap();

        static {
            for (PseudoClassIdents pseudoClassIdents : values()) {
                if (pseudoClassIdents != UNSUPPORTED) {
                    f67659B.put(pseudoClassIdents.name().replace('_', '-'), pseudoClassIdents);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static PseudoClassIdents m60262a(String str) {
            PseudoClassIdents pseudoClassIdents = (PseudoClassIdents) f67659B.get(str);
            return pseudoClassIdents != null ? pseudoClassIdents : UNSUPPORTED;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class PseudoClassNot implements PseudoClass {

        /* JADX INFO: renamed from: a */
        private List f67685a;

        PseudoClassNot(List list) {
            this.f67685a = list;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        /* JADX INFO: renamed from: a */
        public boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            Iterator it = this.f67685a.iterator();
            while (it.hasNext()) {
                if (CSSParser.m60240l(ruleMatchContext, (Selector) it.next(), svgElementBase)) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        int m60263b() {
            Iterator it = this.f67685a.iterator();
            int i3 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i4 = ((Selector) it.next()).f67695b;
                if (i4 > i3) {
                    i3 = i4;
                }
            }
            return i3;
        }

        public String toString() {
            return "not(" + this.f67685a + ")";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class PseudoClassNotSupported implements PseudoClass {

        /* JADX INFO: renamed from: a */
        private String f67686a;

        PseudoClassNotSupported(String str) {
            this.f67686a = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        /* JADX INFO: renamed from: a */
        public boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return false;
        }

        public String toString() {
            return this.f67686a;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class PseudoClassOnlyChild implements PseudoClass {

        /* JADX INFO: renamed from: a */
        private boolean f67687a;

        /* JADX INFO: renamed from: b */
        private String f67688b;

        public PseudoClassOnlyChild(boolean z2, String str) {
            this.f67687a = z2;
            this.f67688b = str;
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        /* JADX INFO: renamed from: a */
        public boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            int i3;
            String strMo60330n = (this.f67687a && this.f67688b == null) ? svgElementBase.mo60330n() : this.f67688b;
            SVG.SvgContainer svgContainer = svgElementBase.f67931b;
            if (svgContainer != null) {
                Iterator it = svgContainer.mo60332a().iterator();
                i3 = 0;
                while (it.hasNext()) {
                    SVG.SvgElementBase svgElementBase2 = (SVG.SvgElementBase) ((SVG.SvgObject) it.next());
                    if (strMo60330n == null || svgElementBase2.mo60330n().equals(strMo60330n)) {
                        i3++;
                    }
                }
            } else {
                i3 = 1;
            }
            return i3 == 1;
        }

        public String toString() {
            return this.f67687a ? String.format("only-of-type <%s>", this.f67688b) : String.format("only-child", new Object[0]);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class PseudoClassRoot implements PseudoClass {
        private PseudoClassRoot() {
        }

        /* synthetic */ PseudoClassRoot(C69981 c69981) {
            this();
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        /* JADX INFO: renamed from: a */
        public boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return svgElementBase.f67931b == null;
        }

        public String toString() {
            return "root";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class PseudoClassTarget implements PseudoClass {
        private PseudoClassTarget() {
        }

        /* synthetic */ PseudoClassTarget(C69981 c69981) {
            this();
        }

        @Override // com.caverock.androidsvg.CSSParser.PseudoClass
        /* JADX INFO: renamed from: a */
        public boolean mo60261a(RuleMatchContext ruleMatchContext, SVG.SvgElementBase svgElementBase) {
            return ruleMatchContext != null && svgElementBase == ruleMatchContext.f67692a;
        }

        public String toString() {
            return "target";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class Rule {

        /* JADX INFO: renamed from: a */
        Selector f67689a;

        /* JADX INFO: renamed from: b */
        SVG.Style f67690b;

        /* JADX INFO: renamed from: c */
        Source f67691c;

        Rule(Selector selector, SVG.Style style, Source source) {
            this.f67689a = selector;
            this.f67690b = style;
            this.f67691c = source;
        }

        public String toString() {
            return String.valueOf(this.f67689a) + " {...} (src=" + this.f67691c + ")";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class RuleMatchContext {

        /* JADX INFO: renamed from: a */
        SVG.SvgElementBase f67692a;

        RuleMatchContext() {
        }

        public String toString() {
            SVG.SvgElementBase svgElementBase = this.f67692a;
            return svgElementBase != null ? String.format("<%s id=\"%s\">", svgElementBase.mo60330n(), this.f67692a.f67921c) : "";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class Ruleset {

        /* JADX INFO: renamed from: a */
        private List f67693a = null;

        Ruleset() {
        }

        /* JADX INFO: renamed from: a */
        void m60264a(Rule rule) {
            if (this.f67693a == null) {
                this.f67693a = new ArrayList();
            }
            for (int i3 = 0; i3 < this.f67693a.size(); i3++) {
                if (((Rule) this.f67693a.get(i3)).f67689a.f67695b > rule.f67689a.f67695b) {
                    this.f67693a.add(i3, rule);
                    return;
                }
            }
            this.f67693a.add(rule);
        }

        /* JADX INFO: renamed from: b */
        void m60265b(Ruleset ruleset) {
            if (ruleset.f67693a == null) {
                return;
            }
            if (this.f67693a == null) {
                this.f67693a = new ArrayList(ruleset.f67693a.size());
            }
            Iterator it = ruleset.f67693a.iterator();
            while (it.hasNext()) {
                m60264a((Rule) it.next());
            }
        }

        /* JADX INFO: renamed from: c */
        List m60266c() {
            return this.f67693a;
        }

        /* JADX INFO: renamed from: d */
        boolean m60267d() {
            List list = this.f67693a;
            return list == null || list.isEmpty();
        }

        /* JADX INFO: renamed from: e */
        void m60268e(Source source) {
            List list = this.f67693a;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Rule) it.next()).f67691c == source) {
                    it.remove();
                }
            }
        }

        /* JADX INFO: renamed from: f */
        int m60269f() {
            List list = this.f67693a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f67693a == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = this.f67693a.iterator();
            while (it.hasNext()) {
                sb.append(((Rule) it.next()).toString());
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static class Selector {

        /* JADX INFO: renamed from: a */
        List f67694a;

        /* JADX INFO: renamed from: b */
        int f67695b;

        private Selector() {
            this.f67694a = null;
            this.f67695b = 0;
        }

        /* synthetic */ Selector(C69981 c69981) {
            this();
        }

        /* JADX INFO: renamed from: a */
        void m60270a(SimpleSelector simpleSelector) {
            if (this.f67694a == null) {
                this.f67694a = new ArrayList();
            }
            this.f67694a.add(simpleSelector);
        }

        /* JADX INFO: renamed from: b */
        void m60271b() {
            this.f67695b += 1000;
        }

        /* JADX INFO: renamed from: c */
        void m60272c() {
            this.f67695b++;
        }

        /* JADX INFO: renamed from: d */
        void m60273d() {
            this.f67695b += 1000000;
        }

        /* JADX INFO: renamed from: e */
        SimpleSelector m60274e(int i3) {
            return (SimpleSelector) this.f67694a.get(i3);
        }

        /* JADX INFO: renamed from: f */
        boolean m60275f() {
            List list = this.f67694a;
            return list == null || list.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        int m60276g() {
            List list = this.f67694a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator it = this.f67694a.iterator();
            while (it.hasNext()) {
                sb.append((SimpleSelector) it.next());
                sb.append(' ');
            }
            sb.append('[');
            sb.append(this.f67695b);
            sb.append(']');
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class SimpleSelector {

        /* JADX INFO: renamed from: a */
        Combinator f67696a;

        /* JADX INFO: renamed from: b */
        String f67697b;

        /* JADX INFO: renamed from: c */
        List f67698c = null;

        /* JADX INFO: renamed from: d */
        List f67699d = null;

        SimpleSelector(Combinator combinator, String str) {
            this.f67696a = null;
            this.f67697b = null;
            this.f67696a = combinator == null ? Combinator.DESCENDANT : combinator;
            this.f67697b = str;
        }

        /* JADX INFO: renamed from: a */
        void m60277a(String str, AttribOp attribOp, String str2) {
            if (this.f67698c == null) {
                this.f67698c = new ArrayList();
            }
            this.f67698c.add(new Attrib(str, attribOp, str2));
        }

        /* JADX INFO: renamed from: b */
        void m60278b(PseudoClass pseudoClass) {
            if (this.f67699d == null) {
                this.f67699d = new ArrayList();
            }
            this.f67699d.add(pseudoClass);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            Combinator combinator = this.f67696a;
            if (combinator == Combinator.CHILD) {
                sb.append("> ");
            } else if (combinator == Combinator.FOLLOWS) {
                sb.append("+ ");
            }
            String str = this.f67697b;
            if (str == null) {
                str = "*";
            }
            sb.append(str);
            List<Attrib> list = this.f67698c;
            if (list != null) {
                for (Attrib attrib : list) {
                    sb.append('[');
                    sb.append(attrib.f67627a);
                    int i3 = C69981.f67625a[attrib.f67628b.ordinal()];
                    if (i3 == 1) {
                        sb.append(C13832nb.f102278T);
                        sb.append(attrib.f67629c);
                    } else if (i3 == 2) {
                        sb.append("~=");
                        sb.append(attrib.f67629c);
                    } else if (i3 == 3) {
                        sb.append("|=");
                        sb.append(attrib.f67629c);
                    }
                    sb.append(']');
                }
            }
            List<PseudoClass> list2 = this.f67699d;
            if (list2 != null) {
                for (PseudoClass pseudoClass : list2) {
                    sb.append(':');
                    sb.append(pseudoClass);
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    enum Source {
        Document,
        RenderOptions
    }

    CSSParser(MediaType mediaType, Source source) {
        this.f67624c = false;
        this.f67622a = mediaType;
        this.f67623b = source;
    }

    CSSParser(Source source) {
        this(MediaType.screen, source);
    }

    /* JADX INFO: renamed from: a */
    private static int m60230a(List list, int i3, SVG.SvgElementBase svgElementBase) {
        int i4 = 0;
        if (i3 < 0) {
            return 0;
        }
        Object obj = list.get(i3);
        SVG.SvgContainer svgContainer = svgElementBase.f67931b;
        if (obj != svgContainer) {
            return -1;
        }
        Iterator it = svgContainer.mo60332a().iterator();
        while (it.hasNext()) {
            if (((SVG.SvgObject) it.next()) == svgElementBase) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    static boolean m60231b(String str, MediaType mediaType) {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        cSSTextScanner.m60612A();
        return m60232c(m60236h(cSSTextScanner), mediaType);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m60232c(List list, MediaType mediaType) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaType mediaType2 = (MediaType) it.next();
            if (mediaType2 == MediaType.all || mediaType2 == mediaType) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private void m60233e(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws CSSParseException {
        String strM60256H = cSSTextScanner.m60256H();
        cSSTextScanner.m60612A();
        if (strM60256H == null) {
            throw new CSSParseException("Invalid '@' rule");
        }
        if (!this.f67624c && strM60256H.equals(C14170v8.h.f104142I0)) {
            List listM60236h = m60236h(cSSTextScanner);
            if (!cSSTextScanner.m60618f('{')) {
                throw new CSSParseException("Invalid @media rule: missing rule set");
            }
            cSSTextScanner.m60612A();
            if (m60232c(listM60236h, this.f67622a)) {
                this.f67624c = true;
                ruleset.m60265b(m60238j(cSSTextScanner));
                this.f67624c = false;
            } else {
                m60238j(cSSTextScanner);
            }
            if (!cSSTextScanner.m60620h() && !cSSTextScanner.m60618f('}')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f67624c || !strM60256H.equals("import")) {
            m60244p("Ignoring @%s rule", strM60256H);
            m60243o(cSSTextScanner);
        } else {
            String strM60260N = cSSTextScanner.m60260N();
            if (strM60260N == null) {
                strM60260N = cSSTextScanner.m60255F();
            }
            if (strM60260N == null) {
                throw new CSSParseException("Invalid @import rule: expected string or url()");
            }
            cSSTextScanner.m60612A();
            List listM60236h2 = m60236h(cSSTextScanner);
            if (!cSSTextScanner.m60620h() && !cSSTextScanner.m60618f(';')) {
                throw new CSSParseException("Invalid @media rule: expected '}' at end of rule set");
            }
            if (SVG.m60300k() != null && m60232c(listM60236h2, this.f67622a)) {
                String strMo60478b = SVG.m60300k().mo60478b(strM60260N);
                if (strMo60478b == null) {
                    return;
                } else {
                    ruleset.m60265b(m60245d(strMo60478b));
                }
            }
        }
        cSSTextScanner.m60612A();
    }

    /* JADX INFO: renamed from: f */
    public static List m60234f(String str) {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        ArrayList arrayList = null;
        while (!cSSTextScanner.m60620h()) {
            String strM60630r = cSSTextScanner.m60630r();
            if (strM60630r != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM60630r);
                cSSTextScanner.m60612A();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private SVG.Style m60235g(CSSTextScanner cSSTextScanner) throws CSSParseException {
        SVG.Style style = new SVG.Style();
        do {
            String strM60256H = cSSTextScanner.m60256H();
            cSSTextScanner.m60612A();
            if (!cSSTextScanner.m60618f(':')) {
                throw new CSSParseException("Expected ':'");
            }
            cSSTextScanner.m60612A();
            String strM60258J = cSSTextScanner.m60258J();
            if (strM60258J == null) {
                throw new CSSParseException("Expected property value");
            }
            cSSTextScanner.m60612A();
            if (cSSTextScanner.m60618f('!')) {
                cSSTextScanner.m60612A();
                if (!cSSTextScanner.m60619g("important")) {
                    throw new CSSParseException("Malformed rule set: found unexpected '!'");
                }
                cSSTextScanner.m60612A();
            }
            cSSTextScanner.m60618f(';');
            SVGParser.m60528S0(style, strM60256H, strM60258J);
            cSSTextScanner.m60612A();
            if (cSSTextScanner.m60620h()) {
                break;
            }
        } while (!cSSTextScanner.m60618f('}'));
        return style;
    }

    /* JADX INFO: renamed from: h */
    private static List m60236h(CSSTextScanner cSSTextScanner) {
        String strM60635w;
        ArrayList arrayList = new ArrayList();
        while (!cSSTextScanner.m60620h() && (strM60635w = cSSTextScanner.m60635w()) != null) {
            try {
                arrayList.add(MediaType.valueOf(strM60635w));
            } catch (IllegalArgumentException unused) {
            }
            if (!cSSTextScanner.m60638z()) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private boolean m60237i(Ruleset ruleset, CSSTextScanner cSSTextScanner) throws CSSParseException {
        List listM60252L = cSSTextScanner.m60252L();
        if (listM60252L == null || listM60252L.isEmpty()) {
            return false;
        }
        if (!cSSTextScanner.m60618f('{')) {
            throw new CSSParseException("Malformed rule block: expected '{'");
        }
        cSSTextScanner.m60612A();
        SVG.Style styleM60235g = m60235g(cSSTextScanner);
        cSSTextScanner.m60612A();
        Iterator it = listM60252L.iterator();
        while (it.hasNext()) {
            ruleset.m60264a(new Rule((Selector) it.next(), styleM60235g, this.f67623b));
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    private Ruleset m60238j(CSSTextScanner cSSTextScanner) {
        Ruleset ruleset = new Ruleset();
        while (!cSSTextScanner.m60620h()) {
            try {
                if (!cSSTextScanner.m60619g("<!--") && !cSSTextScanner.m60619g("-->")) {
                    if (!cSSTextScanner.m60618f('@')) {
                        if (!m60237i(ruleset, cSSTextScanner)) {
                            break;
                        }
                    } else {
                        m60233e(ruleset, cSSTextScanner);
                    }
                }
            } catch (CSSParseException e3) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e3.getMessage());
            }
        }
        return ruleset;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m60239k(RuleMatchContext ruleMatchContext, Selector selector, int i3, List list, int i4, SVG.SvgElementBase svgElementBase) {
        SimpleSelector simpleSelectorM60274e = selector.m60274e(i3);
        if (!m60242n(ruleMatchContext, simpleSelectorM60274e, list, i4, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelectorM60274e.f67696a;
        if (combinator == Combinator.DESCENDANT) {
            if (i3 == 0) {
                return true;
            }
            while (i4 >= 0) {
                if (m60241m(ruleMatchContext, selector, i3 - 1, list, i4)) {
                    return true;
                }
                i4--;
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return m60241m(ruleMatchContext, selector, i3 - 1, list, i4);
        }
        int iM60230a = m60230a(list, i4, svgElementBase);
        if (iM60230a <= 0) {
            return false;
        }
        return m60239k(ruleMatchContext, selector, i3 - 1, list, i4, (SVG.SvgElementBase) svgElementBase.f67931b.mo60332a().get(iM60230a - 1));
    }

    /* JADX INFO: renamed from: l */
    static boolean m60240l(RuleMatchContext ruleMatchContext, Selector selector, SVG.SvgElementBase svgElementBase) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = svgElementBase.f67931b; obj != null; obj = ((SVG.SvgObject) obj).f67931b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return selector.m60276g() == 1 ? m60242n(ruleMatchContext, selector.m60274e(0), arrayList, size, svgElementBase) : m60239k(ruleMatchContext, selector, selector.m60276g() - 1, arrayList, size, svgElementBase);
    }

    /* JADX INFO: renamed from: m */
    private static boolean m60241m(RuleMatchContext ruleMatchContext, Selector selector, int i3, List list, int i4) {
        SimpleSelector simpleSelectorM60274e = selector.m60274e(i3);
        SVG.SvgElementBase svgElementBase = (SVG.SvgElementBase) list.get(i4);
        if (!m60242n(ruleMatchContext, simpleSelectorM60274e, list, i4, svgElementBase)) {
            return false;
        }
        Combinator combinator = simpleSelectorM60274e.f67696a;
        if (combinator == Combinator.DESCENDANT) {
            if (i3 == 0) {
                return true;
            }
            while (i4 > 0) {
                i4--;
                if (m60241m(ruleMatchContext, selector, i3 - 1, list, i4)) {
                    return true;
                }
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return m60241m(ruleMatchContext, selector, i3 - 1, list, i4 - 1);
        }
        int iM60230a = m60230a(list, i4, svgElementBase);
        if (iM60230a <= 0) {
            return false;
        }
        return m60239k(ruleMatchContext, selector, i3 - 1, list, i4, (SVG.SvgElementBase) svgElementBase.f67931b.mo60332a().get(iM60230a - 1));
    }

    /* JADX INFO: renamed from: n */
    private static boolean m60242n(RuleMatchContext ruleMatchContext, SimpleSelector simpleSelector, List list, int i3, SVG.SvgElementBase svgElementBase) {
        List list2;
        String str = simpleSelector.f67697b;
        if (str != null && !str.equals(svgElementBase.mo60330n().toLowerCase(Locale.US))) {
            return false;
        }
        List<Attrib> list3 = simpleSelector.f67698c;
        if (list3 != null) {
            for (Attrib attrib : list3) {
                String str2 = attrib.f67627a;
                str2.hashCode();
                if (str2.equals("id")) {
                    if (!attrib.f67629c.equals(svgElementBase.f67921c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = svgElementBase.f67925g) == null || !list2.contains(attrib.f67629c)) {
                    return false;
                }
            }
        }
        List list4 = simpleSelector.f67699d;
        if (list4 == null) {
            return true;
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            if (!((PseudoClass) it.next()).mo60261a(ruleMatchContext, svgElementBase)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private void m60243o(CSSTextScanner cSSTextScanner) {
        int i3 = 0;
        while (!cSSTextScanner.m60620h()) {
            int iIntValue = cSSTextScanner.m60624l().intValue();
            if (iIntValue == 59 && i3 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i3++;
            } else if (iIntValue == 125 && i3 > 0 && (i3 = i3 - 1) == 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m60244p(String str, Object... objArr) {
        Log.w("CSSParser", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: d */
    Ruleset m60245d(String str) {
        CSSTextScanner cSSTextScanner = new CSSTextScanner(str);
        cSSTextScanner.m60612A();
        return m60238j(cSSTextScanner);
    }
}
