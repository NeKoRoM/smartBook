package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class LottieComposition {

    /* JADX INFO: renamed from: c */
    private Map f50913c;

    /* JADX INFO: renamed from: d */
    private Map f50914d;

    /* JADX INFO: renamed from: e */
    private Map f50915e;

    /* JADX INFO: renamed from: f */
    private List f50916f;

    /* JADX INFO: renamed from: g */
    private SparseArrayCompat f50917g;

    /* JADX INFO: renamed from: h */
    private LongSparseArray f50918h;

    /* JADX INFO: renamed from: i */
    private List f50919i;

    /* JADX INFO: renamed from: j */
    private Rect f50920j;

    /* JADX INFO: renamed from: k */
    private float f50921k;

    /* JADX INFO: renamed from: l */
    private float f50922l;

    /* JADX INFO: renamed from: m */
    private float f50923m;

    /* JADX INFO: renamed from: n */
    private boolean f50924n;

    /* JADX INFO: renamed from: a */
    private final PerformanceTracker f50911a = new PerformanceTracker();

    /* JADX INFO: renamed from: b */
    private final HashSet f50912b = new HashSet();

    /* JADX INFO: renamed from: o */
    private int f50925o = 0;

    @Deprecated
    public static class Factory {

        /* JADX INFO: loaded from: classes8.dex */
        private static final class ListenerAdapter implements LottieListener<LottieComposition>, Cancellable {

            /* JADX INFO: renamed from: a */
            private final OnCompositionLoadedListener f50926a;

            /* JADX INFO: renamed from: b */
            private boolean f50927b;

            @Override // com.airbnb.lottie.LottieListener
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(LottieComposition lottieComposition) {
                if (this.f50927b) {
                    return;
                }
                this.f50926a.m43785a(lottieComposition);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43601a(String str) {
        Logger.m44309c(str);
        this.f50912b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public Rect m43602b() {
        return this.f50920j;
    }

    /* JADX INFO: renamed from: c */
    public SparseArrayCompat m43603c() {
        return this.f50917g;
    }

    /* JADX INFO: renamed from: d */
    public float m43604d() {
        return (long) ((m43605e() / this.f50923m) * 1000.0f);
    }

    /* JADX INFO: renamed from: e */
    public float m43605e() {
        return this.f50922l - this.f50921k;
    }

    /* JADX INFO: renamed from: f */
    public float m43606f() {
        return this.f50922l;
    }

    /* JADX INFO: renamed from: g */
    public Map m43607g() {
        return this.f50915e;
    }

    /* JADX INFO: renamed from: h */
    public float m43608h(float f3) {
        return MiscUtils.m44343i(this.f50921k, this.f50922l, f3);
    }

    /* JADX INFO: renamed from: i */
    public float m43609i() {
        return this.f50923m;
    }

    /* JADX INFO: renamed from: j */
    public Map m43610j() {
        return this.f50914d;
    }

    /* JADX INFO: renamed from: k */
    public List m43611k() {
        return this.f50919i;
    }

    /* JADX INFO: renamed from: l */
    public Marker m43612l(String str) {
        int size = this.f50916f.size();
        for (int i3 = 0; i3 < size; i3++) {
            Marker marker = (Marker) this.f50916f.get(i3);
            if (marker.m43940a(str)) {
                return marker;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public int m43613m() {
        return this.f50925o;
    }

    /* JADX INFO: renamed from: n */
    public PerformanceTracker m43614n() {
        return this.f50911a;
    }

    /* JADX INFO: renamed from: o */
    public List m43615o(String str) {
        return (List) this.f50913c.get(str);
    }

    /* JADX INFO: renamed from: p */
    public float m43616p() {
        return this.f50921k;
    }

    /* JADX INFO: renamed from: q */
    public boolean m43617q() {
        return this.f50924n;
    }

    /* JADX INFO: renamed from: r */
    public void m43618r(int i3) {
        this.f50925o += i3;
    }

    /* JADX INFO: renamed from: s */
    public void m43619s(Rect rect, float f3, float f4, float f5, List list, LongSparseArray longSparseArray, Map map, Map map2, SparseArrayCompat sparseArrayCompat, Map map3, List list2) {
        this.f50920j = rect;
        this.f50921k = f3;
        this.f50922l = f4;
        this.f50923m = f5;
        this.f50919i = list;
        this.f50918h = longSparseArray;
        this.f50913c = map;
        this.f50914d = map2;
        this.f50917g = sparseArrayCompat;
        this.f50915e = map3;
        this.f50916f = list2;
    }

    /* JADX INFO: renamed from: t */
    public Layer m43620t(long j3) {
        return (Layer) this.f50918h.m2331e(j3);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f50919i.iterator();
        while (it.hasNext()) {
            sb.append(((Layer) it.next()).m44117y("\t"));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m43621u(boolean z2) {
        this.f50924n = z2;
    }

    /* JADX INFO: renamed from: v */
    public void m43622v(boolean z2) {
        this.f50911a.m43787b(z2);
    }
}
