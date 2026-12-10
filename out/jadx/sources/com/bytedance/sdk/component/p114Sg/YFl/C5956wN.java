package com.bytedance.sdk.component.p114Sg.YFl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.wN */
/* JADX INFO: loaded from: classes3.dex */
public final class C5956wN extends pDU {

    /* JADX INFO: renamed from: Sg */
    List<String> f64022Sg;
    List<String> YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.wN$YFl */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class YFl {
        private final List<String> YFl = new ArrayList();

        /* JADX INFO: renamed from: Sg */
        private final List<String> f64023Sg = new ArrayList();

        public YFl YFl(String str, String str2) {
            this.YFl.add(str);
            this.f64023Sg.add(str2);
            return this;
        }

        public C5956wN YFl() {
            return new C5956wN(this.YFl, this.f64023Sg);
        }
    }

    C5956wN(List<String> list, List<String> list2) {
        this.YFl = list;
        this.f64022Sg = list2;
    }
}
