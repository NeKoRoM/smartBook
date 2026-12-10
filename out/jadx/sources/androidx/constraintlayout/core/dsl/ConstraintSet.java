package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class ConstraintSet {

    /* JADX INFO: renamed from: a */
    private final String f32002a;

    /* JADX INFO: renamed from: b */
    ArrayList f32003b;

    /* JADX INFO: renamed from: c */
    ArrayList f32004c;

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f32002a + ":{\n");
        if (!this.f32003b.isEmpty()) {
            Iterator it = this.f32003b.iterator();
            while (it.hasNext()) {
                sb.append(((Constraint) it.next()).toString());
            }
        }
        if (!this.f32004c.isEmpty()) {
            Iterator it2 = this.f32004c.iterator();
            while (it2.hasNext()) {
                sb.append(((Helper) it2.next()).toString());
            }
        }
        sb.append("},\n");
        return sb.toString();
    }
}
