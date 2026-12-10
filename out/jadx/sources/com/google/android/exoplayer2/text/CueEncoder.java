package com.google.android.exoplayer2.text;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.BundleableUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class CueEncoder {
    /* JADX INFO: renamed from: a */
    public byte[] m72229a(List list) {
        ArrayList<? extends Parcelable> arrayListM73610i = BundleableUtil.m73610i(list);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListM73610i);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
