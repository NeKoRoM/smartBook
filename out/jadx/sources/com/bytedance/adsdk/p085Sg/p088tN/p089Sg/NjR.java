package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.YoT;

/* JADX INFO: loaded from: classes5.dex */
public class NjR implements InterfaceC5745tN {

    /* JADX INFO: renamed from: Sg */
    private final YFl f63193Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final boolean f63194tN;

    /* JADX INFO: loaded from: classes11.dex */
    public enum YFl {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static YFl YFl(int i3) {
            if (i3 == 1) {
                return MERGE;
            }
            if (i3 == 2) {
                return ADD;
            }
            if (i3 == 3) {
                return SUBTRACT;
            }
            if (i3 != 4) {
                return i3 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public NjR(String str, YFl yFl, boolean z2) {
        this.YFl = str;
        this.f63193Sg = yFl;
        this.f63194tN = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56286Sg() {
        return this.f63193Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(com.bytedance.adsdk.p085Sg.NjR njR, DSW dsw, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl) {
        return new YoT(this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m56287tN() {
        return this.f63194tN;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f63193Sg + '}';
    }
}
