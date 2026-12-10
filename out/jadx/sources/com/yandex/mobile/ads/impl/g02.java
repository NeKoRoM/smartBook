package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public interface g02 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g02$a */
    public static final class C21635a {

        /* JADX INFO: renamed from: a */
        public final String f152585a;

        /* JADX INFO: renamed from: b */
        public final byte[] f152586b;

        public C21635a(String str, byte[] bArr) {
            this.f152585a = str;
            this.f152586b = bArr;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g02$b */
    public static final class C21636b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final String f152587a;

        /* JADX INFO: renamed from: b */
        public final List<C21635a> f152588b;

        /* JADX INFO: renamed from: c */
        public final byte[] f152589c;

        public C21636b(int i3, @Nullable String str, @Nullable ArrayList arrayList, byte[] bArr) {
            this.f152587a = str;
            this.f152588b = arrayList == null ? Collections.emptyList() : Collections.unmodifiableList(arrayList);
            this.f152589c = bArr;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g02$c */
    public interface InterfaceC21637c {
        /* JADX INFO: renamed from: a */
        SparseArray<g02> mo136510a();

        @Nullable
        /* JADX INFO: renamed from: a */
        g02 mo136511a(int i3, C21636b c21636b);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g02$d */
    public static final class C21638d {

        /* JADX INFO: renamed from: a */
        private final String f152590a;

        /* JADX INFO: renamed from: b */
        private final int f152591b;

        /* JADX INFO: renamed from: c */
        private final int f152592c;

        /* JADX INFO: renamed from: d */
        private int f152593d;

        /* JADX INFO: renamed from: e */
        private String f152594e;

        public C21638d(int i3, int i4, int i5) {
            String str;
            if (i3 != Integer.MIN_VALUE) {
                str = i3 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            } else {
                str = "";
            }
            this.f152590a = str;
            this.f152591b = i4;
            this.f152592c = i5;
            this.f152593d = Integer.MIN_VALUE;
            this.f152594e = "";
        }

        /* JADX INFO: renamed from: a */
        public final void m136512a() {
            int i3 = this.f152593d;
            this.f152593d = i3 == Integer.MIN_VALUE ? this.f152591b : i3 + this.f152592c;
            this.f152594e = this.f152590a + this.f152593d;
        }

        /* JADX INFO: renamed from: b */
        public final String m136513b() {
            if (this.f152593d != Integer.MIN_VALUE) {
                return this.f152594e;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        /* JADX INFO: renamed from: c */
        public final int m136514c() {
            int i3 = this.f152593d;
            if (i3 != Integer.MIN_VALUE) {
                return i3;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo136507a();

    /* JADX INFO: renamed from: a */
    void mo136508a(int i3, ca1 ca1Var) throws ga1;

    /* JADX INFO: renamed from: a */
    void mo136509a(jy1 jy1Var, i40 i40Var, C21638d c21638d);
}
