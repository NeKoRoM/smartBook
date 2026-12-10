package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.view.animation.Interpolator;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.DSW.C5675Sg;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class YFl<K, A> {

    /* JADX INFO: renamed from: tN */
    protected C5675Sg<A> f63042tN;

    /* JADX INFO: renamed from: wN */
    private final InterfaceC5702tN<K> f63044wN;
    final List<InterfaceC28255YFl> YFl = new ArrayList(1);
    private boolean AlY = false;

    /* JADX INFO: renamed from: Sg */
    protected float f63041Sg = 0.0f;

    /* JADX INFO: renamed from: vc */
    private A f63043vc = null;
    private float DSW = -1.0f;
    private float qsH = -1.0f;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class AlY<T> implements InterfaceC5702tN<T> {
        private final List<? extends com.bytedance.adsdk.p085Sg.DSW.YFl<T>> YFl;

        /* JADX INFO: renamed from: tN */
        private com.bytedance.adsdk.p085Sg.DSW.YFl<T> f63046tN = null;
        private float AlY = -1.0f;

        /* JADX INFO: renamed from: Sg */
        private com.bytedance.adsdk.p085Sg.DSW.YFl<T> f63045Sg = m56217tN(0.0f);

        AlY(List<? extends com.bytedance.adsdk.p085Sg.DSW.YFl<T>> list) {
            this.YFl = list;
        }

        /* JADX INFO: renamed from: tN */
        private com.bytedance.adsdk.p085Sg.DSW.YFl<T> m56217tN(float f3) {
            List<? extends com.bytedance.adsdk.p085Sg.DSW.YFl<T>> list = this.YFl;
            com.bytedance.adsdk.p085Sg.DSW.YFl<T> yFl = list.get(list.size() - 1);
            if (f3 >= yFl.m56154tN()) {
                return yFl;
            }
            for (int size = this.YFl.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.p085Sg.DSW.YFl<T> yFl2 = this.YFl.get(size);
                if (this.f63045Sg != yFl2 && yFl2.YFl(f3)) {
                    return yFl2;
                }
            }
            return this.YFl.get(0);
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public float AlY() {
            List<? extends com.bytedance.adsdk.p085Sg.DSW.YFl<T>> list = this.YFl;
            return list.get(list.size() - 1).AlY();
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: Sg */
        public com.bytedance.adsdk.p085Sg.DSW.YFl<T> mo56218Sg() {
            return this.f63045Sg;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: Sg */
        public boolean mo56219Sg(float f3) {
            com.bytedance.adsdk.p085Sg.DSW.YFl<T> yFl = this.f63046tN;
            com.bytedance.adsdk.p085Sg.DSW.YFl<T> yFl2 = this.f63045Sg;
            if (yFl == yFl2 && this.AlY == f3) {
                return true;
            }
            this.f63046tN = yFl2;
            this.AlY = f3;
            return false;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public boolean YFl() {
            return false;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public boolean YFl(float f3) {
            if (this.f63045Sg.YFl(f3)) {
                return !this.f63045Sg.m56156wN();
            }
            this.f63045Sg = m56217tN(f3);
            return true;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: tN */
        public float mo56220tN() {
            return this.YFl.get(0).m56154tN();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.YFl$Sg */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class C5701Sg<T> implements InterfaceC5702tN<T> {
        private C5701Sg() {
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public float AlY() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: Sg */
        public com.bytedance.adsdk.p085Sg.DSW.YFl<T> mo56218Sg() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: Sg */
        public boolean mo56219Sg(float f3) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public boolean YFl() {
            return true;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public boolean YFl(float f3) {
            return false;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: tN */
        public float mo56220tN() {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC28255YFl {
        void YFl();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.YFl$tN */
    /* JADX INFO: loaded from: classes14.dex */
    private interface InterfaceC5702tN<T> {
        @FloatRange(from = 0.0d, to = 1.0d)
        float AlY();

        /* JADX INFO: renamed from: Sg */
        com.bytedance.adsdk.p085Sg.DSW.YFl<T> mo56218Sg();

        /* JADX INFO: renamed from: Sg */
        boolean mo56219Sg(float f3);

        boolean YFl();

        boolean YFl(float f3);

        @FloatRange(from = 0.0d, to = 1.0d)
        /* JADX INFO: renamed from: tN */
        float mo56220tN();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.YFl$wN */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C5703wN<T> implements InterfaceC5702tN<T> {

        /* JADX INFO: renamed from: Sg */
        private float f63047Sg = -1.0f;
        private final com.bytedance.adsdk.p085Sg.DSW.YFl<T> YFl;

        C5703wN(List<? extends com.bytedance.adsdk.p085Sg.DSW.YFl<T>> list) {
            this.YFl = list.get(0);
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public float AlY() {
            return this.YFl.AlY();
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: Sg */
        public com.bytedance.adsdk.p085Sg.DSW.YFl<T> mo56218Sg() {
            return this.YFl;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: Sg */
        public boolean mo56219Sg(float f3) {
            if (this.f63047Sg == f3) {
                return true;
            }
            this.f63047Sg = f3;
            return false;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public boolean YFl() {
            return false;
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        public boolean YFl(float f3) {
            return !this.YFl.m56156wN();
        }

        @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC5702tN
        /* JADX INFO: renamed from: tN */
        public float mo56220tN() {
            return this.YFl.m56154tN();
        }
    }

    YFl(List<? extends com.bytedance.adsdk.p085Sg.DSW.YFl<K>> list) {
        this.f63044wN = YFl(list);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    private float NjR() {
        if (this.DSW == -1.0f) {
            this.DSW = this.f63044wN.mo56220tN();
        }
        return this.DSW;
    }

    private static <T> InterfaceC5702tN<T> YFl(List<? extends com.bytedance.adsdk.p085Sg.DSW.YFl<T>> list) {
        if (list.isEmpty()) {
            return new C5701Sg();
        }
        return list.size() == 1 ? new C5703wN(list) : new AlY(list);
    }

    float AlY() {
        if (this.AlY) {
            return 0.0f;
        }
        com.bytedance.adsdk.p085Sg.DSW.YFl<K> yFlM56214tN = m56214tN();
        if (yFlM56214tN.m56156wN()) {
            return 0.0f;
        }
        return (this.f63041Sg - yFlM56214tN.m56154tN()) / (yFlM56214tN.AlY() - yFlM56214tN.m56154tN());
    }

    public A DSW() {
        float fAlY = AlY();
        if (this.f63042tN == null && this.f63044wN.mo56219Sg(fAlY)) {
            return this.f63043vc;
        }
        com.bytedance.adsdk.p085Sg.DSW.YFl<K> yFlM56214tN = m56214tN();
        Interpolator interpolator = yFlM56214tN.AlY;
        A aYFl = (interpolator == null || yFlM56214tN.f62976wN == null) ? YFl(yFlM56214tN, m56216wN()) : YFl(yFlM56214tN, fAlY, interpolator.getInterpolation(fAlY), yFlM56214tN.f62976wN.getInterpolation(fAlY));
        this.f63043vc = aYFl;
        return aYFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void mo56213Sg() {
        for (int i3 = 0; i3 < this.YFl.size(); i3++) {
            this.YFl.get(i3).YFl();
        }
    }

    abstract A YFl(com.bytedance.adsdk.p085Sg.DSW.YFl<K> yFl, float f3);

    protected A YFl(com.bytedance.adsdk.p085Sg.DSW.YFl<K> yFl, float f3, float f4, float f5) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void YFl() {
        this.AlY = true;
    }

    public void YFl(@FloatRange(from = 0.0d, to = 1.0d) float f3) {
        if (this.f63044wN.YFl()) {
            return;
        }
        if (f3 < NjR()) {
            f3 = NjR();
        } else if (f3 > mo56215vc()) {
            f3 = mo56215vc();
        }
        if (f3 == this.f63041Sg) {
            return;
        }
        this.f63041Sg = f3;
        if (this.f63044wN.YFl(f3)) {
            mo56213Sg();
        }
    }

    public void YFl(InterfaceC28255YFl interfaceC28255YFl) {
        this.YFl.add(interfaceC28255YFl);
    }

    public float qsH() {
        return this.f63041Sg;
    }

    /* JADX INFO: renamed from: tN */
    protected com.bytedance.adsdk.p085Sg.DSW.YFl<K> m56214tN() {
        C5772wN.YFl("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.p085Sg.DSW.YFl<K> yFlMo56218Sg = this.f63044wN.mo56218Sg();
        C5772wN.m56424Sg("BaseKeyframeAnimation#getCurrentKeyframe");
        return yFlMo56218Sg;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    /* JADX INFO: renamed from: vc */
    float mo56215vc() {
        if (this.qsH == -1.0f) {
            this.qsH = this.f63044wN.AlY();
        }
        return this.qsH;
    }

    /* JADX INFO: renamed from: wN */
    protected float m56216wN() {
        com.bytedance.adsdk.p085Sg.DSW.YFl<K> yFlM56214tN = m56214tN();
        if (yFlM56214tN == null || yFlM56214tN.m56156wN()) {
            return 0.0f;
        }
        return yFlM56214tN.f62974tN.getInterpolation(AlY());
    }
}
