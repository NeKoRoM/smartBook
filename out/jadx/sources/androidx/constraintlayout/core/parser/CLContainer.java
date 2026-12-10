package androidx.constraintlayout.core.parser;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class CLContainer extends CLElement {

    /* JADX INFO: renamed from: h */
    ArrayList f32580h;

    public CLContainer(char[] cArr) {
        super(cArr);
        this.f32580h = new ArrayList();
    }

    /* JADX INFO: renamed from: A */
    public CLElement m24751A(int i3) throws CLParsingException {
        if (i3 >= 0 && i3 < this.f32580h.size()) {
            return (CLElement) this.f32580h.get(i3);
        }
        throw new CLParsingException("no element at index " + i3, this);
    }

    /* JADX INFO: renamed from: B */
    public CLElement m24752B(String str) throws CLParsingException {
        Iterator it = this.f32580h.iterator();
        while (it.hasNext()) {
            CLKey cLKey = (CLKey) ((CLElement) it.next());
            if (cLKey.m24775d().equals(str)) {
                return cLKey.m24791e0();
            }
        }
        throw new CLParsingException("no element for key <" + str + ">", this);
    }

    /* JADX INFO: renamed from: C */
    public CLArray m24753C(String str) throws CLParsingException {
        CLElement cLElementM24752B = m24752B(str);
        if (cLElementM24752B instanceof CLArray) {
            return (CLArray) cLElementM24752B;
        }
        throw new CLParsingException("no array found for key <" + str + ">, found [" + cLElementM24752B.m24781n() + "] : " + cLElementM24752B, this);
    }

    /* JADX INFO: renamed from: D */
    public CLArray m24754D(String str) {
        CLElement cLElementM24761M = m24761M(str);
        if (cLElementM24761M instanceof CLArray) {
            return (CLArray) cLElementM24761M;
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public float m24755E(String str) throws CLParsingException {
        CLElement cLElementM24752B = m24752B(str);
        if (cLElementM24752B != null) {
            return cLElementM24752B.mo24778h();
        }
        throw new CLParsingException("no float found for key <" + str + ">, found [" + cLElementM24752B.m24781n() + "] : " + cLElementM24752B, this);
    }

    /* JADX INFO: renamed from: F */
    public float m24756F(String str) {
        CLElement cLElementM24761M = m24761M(str);
        if (cLElementM24761M instanceof CLNumber) {
            return cLElementM24761M.mo24778h();
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: G */
    public int m24757G(String str) throws CLParsingException {
        CLElement cLElementM24752B = m24752B(str);
        if (cLElementM24752B != null) {
            return cLElementM24752B.mo24779l();
        }
        throw new CLParsingException("no int found for key <" + str + ">, found [" + cLElementM24752B.m24781n() + "] : " + cLElementM24752B, this);
    }

    /* JADX INFO: renamed from: H */
    public CLObject m24758H(String str) throws CLParsingException {
        CLElement cLElementM24752B = m24752B(str);
        if (cLElementM24752B instanceof CLObject) {
            return (CLObject) cLElementM24752B;
        }
        throw new CLParsingException("no object found for key <" + str + ">, found [" + cLElementM24752B.m24781n() + "] : " + cLElementM24752B, this);
    }

    /* JADX INFO: renamed from: I */
    public CLObject m24759I(String str) {
        CLElement cLElementM24761M = m24761M(str);
        if (cLElementM24761M instanceof CLObject) {
            return (CLObject) cLElementM24761M;
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public CLElement m24760L(int i3) {
        if (i3 < 0 || i3 >= this.f32580h.size()) {
            return null;
        }
        return (CLElement) this.f32580h.get(i3);
    }

    /* JADX INFO: renamed from: M */
    public CLElement m24761M(String str) {
        Iterator it = this.f32580h.iterator();
        while (it.hasNext()) {
            CLKey cLKey = (CLKey) ((CLElement) it.next());
            if (cLKey.m24775d().equals(str)) {
                return cLKey.m24791e0();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public String m24762N(int i3) throws CLParsingException {
        CLElement cLElementM24751A = m24751A(i3);
        if (cLElementM24751A instanceof CLString) {
            return cLElementM24751A.m24775d();
        }
        throw new CLParsingException("no string at index " + i3, this);
    }

    /* JADX INFO: renamed from: O */
    public String m24763O(String str) throws CLParsingException {
        CLElement cLElementM24752B = m24752B(str);
        if (cLElementM24752B instanceof CLString) {
            return cLElementM24752B.m24775d();
        }
        throw new CLParsingException("no string found for key <" + str + ">, found [" + (cLElementM24752B != null ? cLElementM24752B.m24781n() : null) + "] : " + cLElementM24752B, this);
    }

    /* JADX INFO: renamed from: P */
    public String m24764P(int i3) {
        CLElement cLElementM24760L = m24760L(i3);
        if (cLElementM24760L instanceof CLString) {
            return cLElementM24760L.m24775d();
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public String m24765R(String str) {
        CLElement cLElementM24761M = m24761M(str);
        if (cLElementM24761M instanceof CLString) {
            return cLElementM24761M.m24775d();
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public boolean m24766S(String str) {
        for (CLElement cLElement : this.f32580h) {
            if ((cLElement instanceof CLKey) && ((CLKey) cLElement).m24775d().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: T */
    public ArrayList m24767T() {
        ArrayList arrayList = new ArrayList();
        for (CLElement cLElement : this.f32580h) {
            if (cLElement instanceof CLKey) {
                arrayList.add(((CLKey) cLElement).m24775d());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: U */
    public void m24768U(String str, CLElement cLElement) {
        Iterator it = this.f32580h.iterator();
        while (it.hasNext()) {
            CLKey cLKey = (CLKey) ((CLElement) it.next());
            if (cLKey.m24775d().equals(str)) {
                cLKey.m24792f0(cLElement);
                return;
            }
        }
        this.f32580h.add((CLKey) CLKey.m24788a0(str, cLElement));
    }

    /* JADX INFO: renamed from: V */
    public void m24769V(String str, float f3) {
        m24768U(str, new CLNumber(f3));
    }

    /* JADX INFO: renamed from: X */
    public void m24770X(String str, String str2) {
        CLString cLString = new CLString(str2.toCharArray());
        cLString.m24787w(0L);
        cLString.m24785u(str2.length() - 1);
        m24768U(str, cLString);
    }

    /* JADX INFO: renamed from: Z */
    public void m24771Z(String str) {
        ArrayList arrayList = new ArrayList();
        for (CLElement cLElement : this.f32580h) {
            if (((CLKey) cLElement).m24775d().equals(str)) {
                arrayList.add(cLElement);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f32580h.remove((CLElement) it.next());
        }
    }

    public void clear() {
        this.f32580h.clear();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CLContainer) {
            return this.f32580h.equals(((CLContainer) obj).f32580h);
        }
        return false;
    }

    public float getFloat(int i3) throws CLParsingException {
        CLElement cLElementM24751A = m24751A(i3);
        if (cLElementM24751A != null) {
            return cLElementM24751A.mo24778h();
        }
        throw new CLParsingException("no float at index " + i3, this);
    }

    public int getInt(int i3) throws CLParsingException {
        CLElement cLElementM24751A = m24751A(i3);
        if (cLElementM24751A != null) {
            return cLElementM24751A.mo24779l();
        }
        throw new CLParsingException("no int at index " + i3, this);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        return Objects.hash(this.f32580h, Integer.valueOf(super.hashCode()));
    }

    public int size() {
        return this.f32580h.size();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (CLElement cLElement : this.f32580h) {
            if (sb.length() > 0) {
                sb.append("; ");
            }
            sb.append(cLElement);
        }
        return super.toString() + " = <" + ((Object) sb) + " >";
    }

    /* JADX INFO: renamed from: y */
    public void m24773y(CLElement cLElement) {
        this.f32580h.add(cLElement);
        if (CLParser.f32590d) {
            System.out.println("added element " + cLElement + " to " + this);
        }
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public CLContainer mo24772b() {
        CLContainer cLContainer = (CLContainer) super.mo24772b();
        ArrayList arrayList = new ArrayList(this.f32580h.size());
        Iterator it = this.f32580h.iterator();
        while (it.hasNext()) {
            CLElement cLElementClone = ((CLElement) it.next()).mo24772b();
            cLElementClone.m24784s(cLContainer);
            arrayList.add(cLElementClone);
        }
        cLContainer.f32580h = arrayList;
        return cLContainer;
    }
}
