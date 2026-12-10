package com.airbnb.lottie;

import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import com.airbnb.lottie.utils.MeanCalculator;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public class PerformanceTracker {

    /* JADX INFO: renamed from: a */
    private boolean f51030a = false;

    /* JADX INFO: renamed from: b */
    private final Set f51031b = new ArraySet();

    /* JADX INFO: renamed from: c */
    private final Map f51032c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Comparator f51033d = new Comparator<Pair<String, Float>>() { // from class: com.airbnb.lottie.PerformanceTracker.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair pair, Pair pair2) {
            float fFloatValue = ((Float) pair.f35870b).floatValue();
            float fFloatValue2 = ((Float) pair2.f35870b).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    public interface FrameListener {
        /* JADX INFO: renamed from: a */
        void m43789a(float f3);
    }

    /* JADX INFO: renamed from: a */
    public void m43786a(String str, float f3) {
        if (this.f51030a) {
            MeanCalculator meanCalculator = (MeanCalculator) this.f51032c.get(str);
            if (meanCalculator == null) {
                meanCalculator = new MeanCalculator();
                this.f51032c.put(str, meanCalculator);
            }
            meanCalculator.m44334a(f3);
            if (str.equals("__container")) {
                Iterator it = this.f51031b.iterator();
                while (it.hasNext()) {
                    ((FrameListener) it.next()).m43789a(f3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m43787b(boolean z2) {
        this.f51030a = z2;
    }
}
