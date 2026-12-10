package com.applovin.impl;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.applovin.impl.b5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C4202b5 {
    /* JADX INFO: renamed from: a */
    public AbstractC4283db m46396a(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return AbstractC4818p2.m50628a(C4124a5.f52825t, (ArrayList) AbstractC4198b1.m46363a(bundle.getParcelableArrayList("c")));
    }
}
