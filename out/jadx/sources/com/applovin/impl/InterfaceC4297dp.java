package com.applovin.impl;

import android.util.SparseArray;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.dp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4297dp {

    /* JADX INFO: renamed from: com.applovin.impl.dp$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f54025a;

        /* JADX INFO: renamed from: b */
        public final int f54026b;

        /* JADX INFO: renamed from: c */
        public final byte[] f54027c;

        public a(String str, int i3, byte[] bArr) {
            this.f54025a = str;
            this.f54026b = i3;
            this.f54027c = bArr;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dp$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f54028a;

        /* JADX INFO: renamed from: b */
        public final String f54029b;

        /* JADX INFO: renamed from: c */
        public final List f54030c;

        /* JADX INFO: renamed from: d */
        public final byte[] f54031d;

        public b(int i3, String str, List list, byte[] bArr) {
            this.f54028a = i3;
            this.f54029b = str;
            this.f54030c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f54031d = bArr;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.dp$c */
    /* JADX INFO: loaded from: classes13.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        SparseArray mo47380a();

        /* JADX INFO: renamed from: a */
        InterfaceC4297dp mo47381a(int i3, b bVar);
    }

    /* JADX INFO: renamed from: com.applovin.impl.dp$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final String f54032a;

        /* JADX INFO: renamed from: b */
        private final int f54033b;

        /* JADX INFO: renamed from: c */
        private final int f54034c;

        /* JADX INFO: renamed from: d */
        private int f54035d;

        /* JADX INFO: renamed from: e */
        private String f54036e;

        public d(int i3, int i4) {
            this(Integer.MIN_VALUE, i3, i4);
        }

        public d(int i3, int i4, int i5) {
            String str;
            if (i3 != Integer.MIN_VALUE) {
                str = i3 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            } else {
                str = "";
            }
            this.f54032a = str;
            this.f54033b = i4;
            this.f54034c = i5;
            this.f54035d = Integer.MIN_VALUE;
            this.f54036e = "";
        }

        /* JADX INFO: renamed from: d */
        private void m47382d() {
            if (this.f54035d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        /* JADX INFO: renamed from: a */
        public void m47383a() {
            int i3 = this.f54035d;
            this.f54035d = i3 == Integer.MIN_VALUE ? this.f54033b : i3 + this.f54034c;
            this.f54036e = this.f54032a + this.f54035d;
        }

        /* JADX INFO: renamed from: b */
        public String m47384b() {
            m47382d();
            return this.f54036e;
        }

        /* JADX INFO: renamed from: c */
        public int m47385c() {
            m47382d();
            return this.f54035d;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo47377a();

    /* JADX INFO: renamed from: a */
    void mo47378a(C4177ah c4177ah, int i3);

    /* JADX INFO: renamed from: a */
    void mo47379a(C4444ho c4444ho, InterfaceC4575l8 interfaceC4575l8, d dVar);
}
