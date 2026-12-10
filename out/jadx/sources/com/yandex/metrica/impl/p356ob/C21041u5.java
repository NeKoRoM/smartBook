package com.yandex.metrica.impl.p356ob;

import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.internal.http2.Http2;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u5 */
/* JADX INFO: loaded from: classes8.dex */
public class C21041u5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20416Wn f148854b;

    public C21041u5(C20635f4 c20635f4) {
        this(c20635f4, new C20416Wn());
    }

    @VisibleForTesting
    public C21041u5(C20635f4 c20635f4, @NonNull C20416Wn c20416Wn) {
        super(c20635f4);
        this.f148854b = c20416Wn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        C20635f4 c20635f4M132911a = m132911a();
        if (c20635f4M132911a.m132105w().m130476m() && c20635f4M132911a.m132077B()) {
            C20003G9 c20003g9M132089f = c20635f4M132911a.m132089f();
            String strM130347f = m132911a().m132089f().m130347f();
            HashSet hashSet = null;
            if (!TextUtils.isEmpty(strM130347f)) {
                try {
                    HashSet hashSet2 = new HashSet();
                    JSONArray jSONArray = new JSONArray(strM130347f);
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        hashSet2.add(new C20479Zb(jSONArray.getJSONObject(i3)));
                    }
                    hashSet = hashSet2;
                } catch (Throwable unused) {
                }
            }
            try {
                ArrayList<C20479Zb> arrayListM133095b = m133095b();
                if (C20711i.m132254a(hashSet, arrayListM133095b)) {
                    c20635f4M132911a.m132106x();
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<C20479Zb> it = arrayListM133095b.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next().m131713a());
                    }
                    c20635f4M132911a.m132101r().m133089c(C20766k0.m132401a(c20766k0, new JSONObject().put("features", jSONArray2).toString()));
                    c20003g9M132089f.m130349g(jSONArray2.toString());
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    @Nullable
    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    ArrayList<C20479Zb> m133095b() {
        FeatureInfo[] featureInfoArr;
        try {
            C20635f4 c20635f4M132911a = m132911a();
            PackageInfo packageInfoM131579b = this.f148854b.m131579b(c20635f4M132911a.m132090g(), c20635f4M132911a.m132090g().getPackageName(), Http2.INITIAL_MAX_FRAME_SIZE);
            ArrayList<C20479Zb> arrayList = new ArrayList<>();
            AbstractC20454Yb aVar = C20345U2.m131417a(24) ? new AbstractC20454Yb.a() : new AbstractC20454Yb.b();
            if (packageInfoM131579b != null && (featureInfoArr = packageInfoM131579b.reqFeatures) != null) {
                for (FeatureInfo featureInfo : featureInfoArr) {
                    arrayList.add(aVar.m131651a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }
}
