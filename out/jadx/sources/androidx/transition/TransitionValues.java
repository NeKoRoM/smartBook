package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TransitionValues {

    /* JADX INFO: renamed from: b */
    public View f47881b;

    /* JADX INFO: renamed from: a */
    public final Map f47880a = new HashMap();

    /* JADX INFO: renamed from: c */
    final ArrayList f47882c = new ArrayList();

    public TransitionValues(View view) {
        this.f47881b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.f47881b == transitionValues.f47881b && this.f47880a.equals(transitionValues.f47880a);
    }

    public int hashCode() {
        return (this.f47881b.hashCode() * 31) + this.f47880a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f47881b + "\n") + "    values:";
        for (String str2 : this.f47880a.keySet()) {
            str = str + "    " + str2 + ": " + this.f47880a.get(str2) + "\n";
        }
        return str;
    }
}
