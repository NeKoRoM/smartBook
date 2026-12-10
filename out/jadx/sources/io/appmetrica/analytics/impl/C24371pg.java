package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import java.util.HashSet;
import okhttp3.internal.http2.Http2;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pg */
/* JADX INFO: loaded from: classes5.dex */
public final class C24371pg extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final SafePackageManager f165530b;

    public C24371pg(C24123g5 c24123g5) {
        this(c24123g5, new SafePackageManager());
    }

    @VisibleForTesting
    public C24371pg(C24123g5 c24123g5, @NonNull SafePackageManager safePackageManager) {
        super(c24123g5);
        this.f165530b = safePackageManager;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        HashSet hashSet;
        C24123g5 c24123g5 = this.f165063a;
        if (c24123g5.f164858v.m145859c() && c24123g5.m145187y()) {
            C24317ne c24317ne = c24123g5.f164839c;
            String strM145580e = this.f165063a.f164839c.m145580e();
            if (TextUtils.isEmpty(strM145580e)) {
                hashSet = null;
            } else {
                try {
                    hashSet = new HashSet();
                    JSONArray jSONArray = new JSONArray(strM145580e);
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        hashSet.add(new C23679O9(jSONArray.getJSONObject(i3)));
                    }
                } catch (Throwable unused) {
                    hashSet = null;
                }
            }
            try {
                ArrayList<C23679O9> arrayListM145670b = m145670b();
                if (CollectionUtils.areCollectionsEqual(hashSet, arrayListM145670b)) {
                    C24181i9 c24181i9 = c24123g5.f164851o;
                    int i4 = c24181i9.f165048k;
                    c24181i9.f165050m = i4;
                    c24181i9.f165038a.m145572a(i4).m145629b();
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    for (C23679O9 c23679o9 : arrayListM145670b) {
                        c23679o9.getClass();
                        JSONObject jSONObjectPut = new JSONObject().put("name", c23679o9.f163648a).put("required", c23679o9.f163650c);
                        int i5 = c23679o9.f163649b;
                        if (i5 != -1) {
                            jSONObjectPut.put("version", i5);
                        }
                        jSONArray2.put(jSONObjectPut);
                    }
                    C23794T5 c23794t5M144588a = C23794T5.m144588a(c23794t5, new JSONObject().put("features", jSONArray2).toString());
                    C24181i9 c24181i10 = c24123g5.f164851o;
                    c24181i10.m145325a(c23794t5M144588a, C23832Uj.m144639a(c24181i10.f165040c.m144643b(c23794t5M144588a), c23794t5M144588a.f163866i));
                    int i6 = c24181i10.f165048k;
                    c24181i10.f165050m = i6;
                    c24181i10.f165038a.m145572a(i6).m145629b();
                    c24317ne.m145585i(jSONArray2.toString());
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m145670b() {
        FeatureInfo[] featureInfoArr;
        try {
            C24123g5 c24123g5 = this.f165063a;
            SafePackageManager safePackageManager = this.f165530b;
            Context context = c24123g5.f164837a;
            PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), Http2.INITIAL_MAX_FRAME_SIZE);
            ArrayList arrayList = new ArrayList();
            AbstractC23655N9 c23607l9 = AndroidUtils.isApiAchieved(24) ? new C23607L9() : new C23631M9();
            if (packageInfo != null && (featureInfoArr = packageInfo.reqFeatures) != null) {
                for (FeatureInfo featureInfo : featureInfoArr) {
                    arrayList.add(c23607l9.m144404a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }
}
