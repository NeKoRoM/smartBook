package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class MotionScene {

    /* JADX INFO: renamed from: a */
    ArrayList f32114a;

    /* JADX INFO: renamed from: b */
    ArrayList f32115b;

    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        if (!this.f32114a.isEmpty()) {
            sb.append("Transitions:{\n");
            Iterator it = this.f32114a.iterator();
            while (it.hasNext()) {
                sb.append(((Transition) it.next()).toString());
            }
            sb.append("},\n");
        }
        if (!this.f32115b.isEmpty()) {
            sb.append("ConstraintSets:{\n");
            Iterator it2 = this.f32115b.iterator();
            while (it2.hasNext()) {
                sb.append(((ConstraintSet) it2.next()).toString());
            }
            sb.append("},\n");
        }
        sb.append("}\n");
        return sb.toString();
    }
}
