package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes6.dex */
public final class ry1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: g */
    public static final InterfaceC21614fk.a<ry1> f158133g = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ss2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return ry1.m140581a(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f158134b;

    /* JADX INFO: renamed from: c */
    public final String f158135c;

    /* JADX INFO: renamed from: d */
    public final int f158136d;

    /* JADX INFO: renamed from: e */
    private final k80[] f158137e;

    /* JADX INFO: renamed from: f */
    private int f158138f;

    public ry1(String str, k80... k80VarArr) {
        C21988le.m138531a(k80VarArr.length > 0);
        this.f158135c = str;
        this.f158137e = k80VarArr;
        this.f158134b = k80VarArr.length;
        int iM142843c = xv0.m142843c(k80VarArr[0].f154455m);
        this.f158136d = iM142843c == -1 ? xv0.m142843c(k80VarArr[0].f154454l) : iM142843c;
        m140582a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static ry1 m140581a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
        return new ry1(bundle.getString(Integer.toString(1, 36), ""), (k80[]) (parcelableArrayList == null ? yf0.m143224h() : C21677gk.m136727a(k80.f154436I, parcelableArrayList)).toArray(new k80[0]));
    }

    /* JADX INFO: renamed from: a */
    private void m140582a() {
        String str = this.f158137e[0].f154446d;
        if (str == null || str.equals(C16907C.LANGUAGE_UNDETERMINED)) {
            str = "";
        }
        int i3 = this.f158137e[0].f154448f | Http2.INITIAL_MAX_FRAME_SIZE;
        int i4 = 1;
        while (true) {
            k80[] k80VarArr = this.f158137e;
            if (i4 >= k80VarArr.length) {
                return;
            }
            String str2 = k80VarArr[i4].f154446d;
            if (str2 == null || str2.equals(C16907C.LANGUAGE_UNDETERMINED)) {
                str2 = "";
            }
            if (!str.equals(str2)) {
                k80[] k80VarArr2 = this.f158137e;
                oo0.m139502a("TrackGroup", "", new IllegalStateException("Different languages combined in one TrackGroup: '" + k80VarArr2[0].f154446d + "' (track 0) and '" + k80VarArr2[i4].f154446d + "' (track " + i4 + ")"));
                return;
            }
            k80[] k80VarArr3 = this.f158137e;
            if (i3 != (k80VarArr3[i4].f154448f | Http2.INITIAL_MAX_FRAME_SIZE)) {
                oo0.m139502a("TrackGroup", "", new IllegalStateException("Different role flags combined in one TrackGroup: '" + Integer.toBinaryString(k80VarArr3[0].f154448f) + "' (track 0) and '" + Integer.toBinaryString(this.f158137e[i4].f154448f) + "' (track " + i4 + ")"));
                return;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m140584a(k80 k80Var) {
        int i3 = 0;
        while (true) {
            k80[] k80VarArr = this.f158137e;
            if (i3 >= k80VarArr.length) {
                return -1;
            }
            if (k80Var == k80VarArr[i3]) {
                return i3;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final k80 m140585a(int i3) {
        return this.f158137e[i3];
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ry1.class != obj.getClass()) {
            return false;
        }
        ry1 ry1Var = (ry1) obj;
        return this.f158135c.equals(ry1Var.f158135c) && Arrays.equals(this.f158137e, ry1Var.f158137e);
    }

    public final int hashCode() {
        if (this.f158138f == 0) {
            this.f158138f = C22159o3.m139341a(this.f158135c, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31) + Arrays.hashCode(this.f158137e);
        }
        return this.f158138f;
    }
}
