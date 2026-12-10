package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ua */
/* JADX INFO: loaded from: classes9.dex */
public final class C23823Ua implements Parcelable {
    public static final Parcelable.Creator<C23823Ua> CREATOR = new C23799Ta();

    /* JADX INFO: renamed from: a */
    public final ResultReceiver f163902a;

    /* JADX INFO: renamed from: b */
    public final List f163903b;

    /* JADX INFO: renamed from: c */
    public final HashMap f163904c;

    public C23823Ua(Parcel parcel) {
        Bundle bundle = parcel.readBundle(ResultReceiverC23361B6.class.getClassLoader());
        if (bundle == null) {
            this.f163904c = new HashMap();
            return;
        }
        this.f163902a = (ResultReceiver) bundle.getParcelable("io.appmetrica.analytics.internal.CounterConfiguration.receiver");
        this.f163903b = bundle.getStringArrayList("io.appmetrica.analytics.internal.CounterConfiguration.identifiersList");
        this.f163904c = AbstractC23523Hl.m144226a(bundle.getString("io.appmetrica.analytics.internal.CounterConfiguration.clidsForVerification"));
    }

    public C23823Ua(ResultReceiverC23361B6 resultReceiverC23361B6, List list, Map map) {
        this.f163903b = list;
        this.f163902a = resultReceiverC23361B6;
        this.f163904c = map == null ? new HashMap() : new HashMap(map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.internal.CounterConfiguration.receiver", this.f163902a);
        if (this.f163903b != null) {
            bundle.putStringArrayList("io.appmetrica.analytics.internal.CounterConfiguration.identifiersList", new ArrayList<>(this.f163903b));
        }
        HashMap map = this.f163904c;
        if (map != null) {
            bundle.putString("io.appmetrica.analytics.internal.CounterConfiguration.clidsForVerification", AbstractC23523Hl.m144225a((Map) map));
        }
        parcel.writeBundle(bundle);
    }
}
