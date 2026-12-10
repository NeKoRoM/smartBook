package androidx.constraintlayout.core.parser;

import com.json.C14170v8;

/* JADX INFO: loaded from: classes11.dex */
public class CLArray extends CLContainer {
    public CLArray(char[] cArr) {
        super(cArr);
    }

    /* JADX INFO: renamed from: a0 */
    public static CLElement m24749a0(char[] cArr) {
        return new CLArray(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: x */
    protected String mo24750x() {
        StringBuilder sb = new StringBuilder(m24777f() + C14170v8.i.f104246d);
        boolean z2 = true;
        for (int i3 = 0; i3 < this.f32580h.size(); i3++) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append(((CLElement) this.f32580h.get(i3)).mo24750x());
        }
        return ((Object) sb) + C14170v8.i.f104248e;
    }
}
