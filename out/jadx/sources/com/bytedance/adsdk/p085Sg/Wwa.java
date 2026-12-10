package com.bytedance.adsdk.p085Sg;

import android.util.Pair;
import com.bytedance.adsdk.p085Sg.p091vc.AlY;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Wwa {
    private boolean YFl = false;

    /* JADX INFO: renamed from: Sg */
    private final Set<Object> f63030Sg = new YFl();

    /* JADX INFO: renamed from: tN */
    private final Map<String, AlY> f63031tN = new HashMap();
    private final Comparator<Pair<String, Float>> AlY = new Comparator<Pair<String, Float>>() { // from class: com.bytedance.adsdk.Sg.Wwa.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    public void YFl(String str, float f3) {
        if (this.YFl) {
            AlY alY = this.f63031tN.get(str);
            if (alY == null) {
                alY = new AlY();
                this.f63031tN.put(str, alY);
            }
            alY.YFl(f3);
            if (str.equals("__container")) {
                Iterator<Object> it = this.f63030Sg.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    void YFl(boolean z2) {
        this.YFl = z2;
    }
}
