package androidx.constraintlayout.core.parser;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class CLKey extends CLContainer {

    /* JADX INFO: renamed from: i */
    private static ArrayList f32586i;

    static {
        ArrayList arrayList = new ArrayList();
        f32586i = arrayList;
        arrayList.add("ConstraintSets");
        f32586i.add("Variables");
        f32586i.add("Generate");
        f32586i.add("Transitions");
        f32586i.add("KeyFrames");
        f32586i.add("KeyAttributes");
        f32586i.add("KeyPositions");
        f32586i.add("KeyCycles");
    }

    public CLKey(char[] cArr) {
        super(cArr);
    }

    /* JADX INFO: renamed from: a0 */
    public static CLElement m24788a0(String str, CLElement cLElement) {
        CLKey cLKey = new CLKey(str.toCharArray());
        cLKey.m24787w(0L);
        cLKey.m24785u(str.length() - 1);
        cLKey.m24792f0(cLElement);
        return cLKey;
    }

    /* JADX INFO: renamed from: c0 */
    public static CLElement m24789c0(char[] cArr) {
        return new CLKey(cArr);
    }

    /* JADX INFO: renamed from: d0 */
    public String m24790d0() {
        return m24775d();
    }

    /* JADX INFO: renamed from: e0 */
    public CLElement m24791e0() {
        if (this.f32580h.size() > 0) {
            return (CLElement) this.f32580h.get(0);
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CLKey) || Objects.equals(m24790d0(), ((CLKey) obj).m24790d0())) {
            return super.equals(obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public void m24792f0(CLElement cLElement) {
        if (this.f32580h.size() > 0) {
            this.f32580h.set(0, cLElement);
        } else {
            this.f32580h.add(cLElement);
        }
    }

    @Override // androidx.constraintlayout.core.parser.CLContainer, androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: x */
    protected String mo24750x() {
        if (this.f32580h.size() <= 0) {
            return m24777f() + m24775d() + ": <> ";
        }
        return m24777f() + m24775d() + ": " + ((CLElement) this.f32580h.get(0)).mo24750x();
    }
}
