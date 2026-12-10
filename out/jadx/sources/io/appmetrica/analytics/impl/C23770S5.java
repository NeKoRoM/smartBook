package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.S5 */
/* JADX INFO: loaded from: classes.dex */
public final class C23770S5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        EnumC24234k9 enumC24234k9;
        Bundle bundle = parcel.readBundle(ResultReceiverC23361B6.class.getClassLoader());
        if (bundle.containsKey("CounterReport.Source")) {
            int i3 = bundle.getInt("CounterReport.Source");
            EnumC24234k9[] enumC24234k9ArrValues = EnumC24234k9.values();
            int length = enumC24234k9ArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    enumC24234k9 = EnumC24234k9.NATIVE;
                    break;
                }
                enumC24234k9 = enumC24234k9ArrValues[i4];
                if (enumC24234k9.f165163a == i3) {
                    break;
                }
                i4++;
            }
        } else {
            enumC24234k9 = null;
        }
        C23794T5 c23794t5 = new C23794T5("", "", 0);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = bundle.getInt("CounterReport.Type", -1);
        c23794t5.f163862e = bundle.getInt("CounterReport.CustomType");
        c23794t5.f163859b = StringUtils.ifIsNullToDef(bundle.getString("CounterReport.Value"), "");
        c23794t5.f163860c = bundle.getString("CounterReport.Environment");
        c23794t5.f163858a = bundle.getString("CounterReport.Event");
        c23794t5.f163863f = C23794T5.m144583a(bundle);
        c23794t5.f163864g = bundle.getInt("CounterReport.TRUNCATED");
        c23794t5.f163865h = bundle.getString("CounterReport.ProfileID");
        c23794t5.f163866i = bundle.getLong("CounterReport.CreationElapsedRealtime");
        c23794t5.f163867j = bundle.getLong("CounterReport.CreationTimestamp");
        c23794t5.f163868k = EnumC23967aa.m144869a(Integer.valueOf(bundle.getInt("CounterReport.UniquenessStatus")));
        c23794t5.f163869l = enumC24234k9;
        c23794t5.f163870m = bundle.getBundle("CounterReport.Payload");
        c23794t5.f163871n = bundle.containsKey("CounterReport.AttributionIdChanged") ? Boolean.valueOf(bundle.getBoolean("CounterReport.AttributionIdChanged")) : null;
        c23794t5.f163872o = bundle.containsKey("CounterReport.OpenId") ? Integer.valueOf(bundle.getInt("CounterReport.OpenId")) : null;
        c23794t5.f163873p = CollectionUtils.bundleToMap(bundle.getBundle("CounterReport.Extras"));
        return c23794t5;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new C23794T5[i3];
    }
}
