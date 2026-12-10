package androidx.constraintlayout.core.dsl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class KeyFrames {

    /* JADX INFO: renamed from: a */
    ArrayList f32089a;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f32089a.isEmpty()) {
            sb.append("keyFrames:{\n");
            Iterator it = this.f32089a.iterator();
            while (it.hasNext()) {
                sb.append(((Keys) it.next()).toString());
            }
            sb.append("},\n");
        }
        return sb.toString();
    }
}
