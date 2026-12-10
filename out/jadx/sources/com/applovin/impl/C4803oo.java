package com.applovin.impl;

import android.os.Bundle;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.applovin.impl.oo */
/* JADX INFO: loaded from: classes3.dex */
public final class C4803oo implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4781o2.a f57278d = new InterfaceC4781o2.a() { // from class: com.applovin.impl.w00
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4803oo.m50587a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f57279a;

    /* JADX INFO: renamed from: b */
    private final C4318e9[] f57280b;

    /* JADX INFO: renamed from: c */
    private int f57281c;

    public C4803oo(C4318e9... c4318e9Arr) {
        AbstractC4198b1.m46366a(c4318e9Arr.length > 0);
        this.f57280b = c4318e9Arr;
        this.f57279a = c4318e9Arr.length;
        m50589a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4803oo m50587a(Bundle bundle) {
        return new C4803oo((C4318e9[]) AbstractC4818p2.m50630a(C4318e9.f54127I, bundle.getParcelableArrayList(m50592b(0)), AbstractC4283db.m47271h()).toArray(new C4318e9[0]));
    }

    /* JADX INFO: renamed from: a */
    private static String m50588a(String str) {
        return (str == null || str.equals(C16907C.LANGUAGE_UNDETERMINED)) ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    private void m50589a() {
        String strM50588a = m50588a(this.f57280b[0].f54137c);
        int iM50593c = m50593c(this.f57280b[0].f54139f);
        int i3 = 1;
        while (true) {
            C4318e9[] c4318e9Arr = this.f57280b;
            if (i3 >= c4318e9Arr.length) {
                return;
            }
            if (!strM50588a.equals(m50588a(c4318e9Arr[i3].f54137c))) {
                C4318e9[] c4318e9Arr2 = this.f57280b;
                m50590a("languages", c4318e9Arr2[0].f54137c, c4318e9Arr2[i3].f54137c, i3);
                return;
            } else {
                if (iM50593c != m50593c(this.f57280b[i3].f54139f)) {
                    m50590a("role flags", Integer.toBinaryString(this.f57280b[0].f54139f), Integer.toBinaryString(this.f57280b[i3].f54139f), i3);
                    return;
                }
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m50590a(String str, String str2, String str3, int i3) {
        AbstractC4791oc.m50446a("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i3 + ")"));
    }

    /* JADX INFO: renamed from: b */
    private static String m50592b(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: c */
    private static int m50593c(int i3) {
        return i3 | Http2.INITIAL_MAX_FRAME_SIZE;
    }

    /* JADX INFO: renamed from: a */
    public int m50594a(C4318e9 c4318e9) {
        int i3 = 0;
        while (true) {
            C4318e9[] c4318e9Arr = this.f57280b;
            if (i3 >= c4318e9Arr.length) {
                return -1;
            }
            if (c4318e9 == c4318e9Arr[i3]) {
                return i3;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public C4318e9 m50595a(int i3) {
        return this.f57280b[i3];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4803oo.class != obj.getClass()) {
            return false;
        }
        C4803oo c4803oo = (C4803oo) obj;
        return this.f57279a == c4803oo.f57279a && Arrays.equals(this.f57280b, c4803oo.f57280b);
    }

    public int hashCode() {
        if (this.f57281c == 0) {
            this.f57281c = Arrays.hashCode(this.f57280b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        }
        return this.f57281c;
    }
}
