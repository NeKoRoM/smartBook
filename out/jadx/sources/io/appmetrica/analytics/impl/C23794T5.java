package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.billinginterface.internal.Period;
import io.appmetrica.analytics.billinginterface.internal.ProductInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.Http2;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.T5 */
/* JADX INFO: loaded from: classes.dex */
public class C23794T5 implements CounterReportApi, Parcelable {
    public static final Parcelable.Creator<C23794T5> CREATOR = new C23770S5();

    /* JADX INFO: renamed from: a */
    @Nullable
    protected String f163858a;

    /* JADX INFO: renamed from: b */
    @Nullable
    protected String f163859b;

    /* JADX INFO: renamed from: c */
    public String f163860c;

    /* JADX INFO: renamed from: d */
    public int f163861d;

    /* JADX INFO: renamed from: e */
    public int f163862e;

    /* JADX INFO: renamed from: f */
    public Pair f163863f;

    /* JADX INFO: renamed from: g */
    public int f163864g;

    /* JADX INFO: renamed from: h */
    public String f163865h;

    /* JADX INFO: renamed from: i */
    public long f163866i;

    /* JADX INFO: renamed from: j */
    public long f163867j;

    /* JADX INFO: renamed from: k */
    public EnumC23967aa f163868k;

    /* JADX INFO: renamed from: l */
    public EnumC24234k9 f163869l;

    /* JADX INFO: renamed from: m */
    public Bundle f163870m;

    /* JADX INFO: renamed from: n */
    public Boolean f163871n;

    /* JADX INFO: renamed from: o */
    public Integer f163872o;

    /* JADX INFO: renamed from: p */
    public Map f163873p;

    public C23794T5() {
        this("", 0);
    }

    public C23794T5(@Nullable String str, int i3) {
        this("", str, i3);
    }

    public C23794T5(@Nullable String str, @Nullable String str2, int i3) {
        this(str, str2, i3, new SystemTimeProvider());
    }

    @VisibleForTesting
    public C23794T5(@Nullable String str, @Nullable String str2, int i3, @NonNull SystemTimeProvider systemTimeProvider) {
        this.f163868k = EnumC23967aa.UNKNOWN;
        this.f163873p = new HashMap();
        this.f163858a = str2;
        this.f163861d = i3;
        this.f163859b = str;
        this.f163866i = systemTimeProvider.elapsedRealtime();
        this.f163867j = systemTimeProvider.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public static Pair m144583a(Bundle bundle) {
        if (bundle.containsKey("CounterReport.AppEnvironmentDiffKey") && bundle.containsKey("CounterReport.AppEnvironmentDiffValue")) {
            return new Pair(bundle.getString("CounterReport.AppEnvironmentDiffKey"), bundle.getString("CounterReport.AppEnvironmentDiffValue"));
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23794T5 m144584a() {
        C23794T5 c23794t5 = new C23794T5("", 0);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = Http2.INITIAL_MAX_FRAME_SIZE;
        return c23794t5;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23794T5 m144585a(@NonNull C23794T5 c23794t5) {
        return m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_ALIVE);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23794T5 m144586a(@NonNull C23794T5 c23794t5, @NonNull C23559J9 c23559j9) {
        C23794T5 c23794t5M144587a = m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_START);
        c23794t5M144587a.setValueBytes(MessageNano.toByteArray(new C24312n9().fromModel(new C24286m9((String) c23559j9.f163454a.m144567a()))));
        c23794t5M144587a.f163867j = c23794t5.f163867j;
        c23794t5M144587a.f163866i = c23794t5.f163866i;
        return c23794t5M144587a;
    }

    /* JADX INFO: renamed from: a */
    public static C23794T5 m144587a(C23794T5 c23794t5, EnumC23871Wa enumC23871Wa) {
        C23794T5 c23794t5M144595d = m144595d(c23794t5);
        c23794t5M144595d.f163861d = enumC23871Wa.f164071a;
        return c23794t5M144595d;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23794T5 m144588a(@NonNull C23794T5 c23794t5, @Nullable String str) {
        C23794T5 c23794t5M144595d = m144595d(c23794t5);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5M144595d.f163861d = 12289;
        c23794t5M144595d.setValue(str);
        return c23794t5M144595d;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23794T5 m144589a(@NonNull C23794T5 c23794t5, @NonNull Collection<PermissionState> collection, @Nullable C23432E2 c23432e2, @NonNull C24040d2 c24040d2, @NonNull List<String> list) {
        String string;
        String str;
        C23794T5 c23794t5M144595d = m144595d(c23794t5);
        try {
            JSONArray jSONArray = new JSONArray();
            for (PermissionState permissionState : collection) {
                jSONArray.put(new JSONObject().put("name", permissionState.name).put("granted", permissionState.granted));
            }
            JSONObject jSONObject = new JSONObject();
            if (c23432e2 != null) {
                jSONObject.put("background_restricted", c23432e2.f163146b);
                EnumC23407D2 enumC23407D2 = c23432e2.f163145a;
                c24040d2.getClass();
                if (enumC23407D2 != null) {
                    int iOrdinal = enumC23407D2.ordinal();
                    if (iOrdinal == 0) {
                        str = "ACTIVE";
                    } else if (iOrdinal == 1) {
                        str = "WORKING_SET";
                    } else if (iOrdinal == 2) {
                        str = "FREQUENT";
                    } else if (iOrdinal == 3) {
                        str = "RARE";
                    } else if (iOrdinal == 4) {
                        str = "RESTRICTED";
                    }
                    jSONObject.put("app_standby_bucket", str);
                }
                str = null;
                jSONObject.put("app_standby_bucket", str);
            }
            string = new JSONObject().put("permissions", jSONArray).put("background_restrictions", jSONObject).put("available_providers", new JSONArray((Collection) list)).toString();
        } catch (Throwable unused) {
            string = "";
        }
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5M144595d.f163861d = 12288;
        c23794t5M144595d.setValue(string);
        return c23794t5M144595d;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23794T5 m144590a(@NonNull C23851Ve c23851Ve) {
        int i3;
        String currencyCode = "";
        int i4 = 0;
        C23794T5 c23794t5 = new C23794T5("", "", 0);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = 40976;
        ProductInfo productInfo = c23851Ve.f163955a;
        C24029ci c24029ci = new C24029ci();
        c24029ci.f164530a = productInfo.quantity;
        c24029ci.f164535f = productInfo.priceMicros;
        try {
            currencyCode = Currency.getInstance(productInfo.priceCurrency).getCurrencyCode();
        } catch (Throwable unused) {
        }
        c24029ci.f164531b = currencyCode.getBytes();
        c24029ci.f164532c = productInfo.sku.getBytes();
        C23902Xh c23902Xh = new C23902Xh();
        c23902Xh.f164148a = productInfo.purchaseOriginalJson.getBytes();
        c23902Xh.f164149b = productInfo.signature.getBytes();
        c24029ci.f164534e = c23902Xh;
        c24029ci.f164536g = true;
        c24029ci.f164537h = 1;
        c24029ci.f164538i = AbstractC23827Ue.f163907a[productInfo.type.ordinal()] != 2 ? 1 : 2;
        C24002bi c24002bi = new C24002bi();
        c24002bi.f164434a = productInfo.purchaseToken.getBytes();
        c24002bi.f164435b = TimeUnit.MILLISECONDS.toSeconds(productInfo.purchaseTime);
        c24029ci.f164539j = c24002bi;
        if (productInfo.type == ProductType.SUBS) {
            C23975ai c23975ai = new C23975ai();
            c23975ai.f164361a = productInfo.autoRenewing;
            Period period = productInfo.subscriptionPeriod;
            if (period != null) {
                C23950Zh c23950Zh = new C23950Zh();
                c23950Zh.f164305a = period.number;
                int i5 = AbstractC23827Ue.f163908b[period.timeUnit.ordinal()];
                if (i5 == 1) {
                    i3 = 1;
                } else if (i5 == 2) {
                    i3 = 2;
                } else if (i5 != 3) {
                    i3 = i5 != 4 ? 0 : 4;
                } else {
                    i3 = 3;
                }
                c23950Zh.f164306b = i3;
                c23975ai.f164362b = c23950Zh;
            }
            C23926Yh c23926Yh = new C23926Yh();
            c23926Yh.f164218a = productInfo.introductoryPriceMicros;
            Period period2 = productInfo.introductoryPricePeriod;
            if (period2 != null) {
                C23950Zh c23950Zh2 = new C23950Zh();
                c23950Zh2.f164305a = period2.number;
                int i6 = AbstractC23827Ue.f163908b[period2.timeUnit.ordinal()];
                if (i6 == 1) {
                    i4 = 1;
                } else if (i6 == 2) {
                    i4 = 2;
                } else if (i6 == 3) {
                    i4 = 3;
                } else if (i6 == 4) {
                    i4 = 4;
                }
                c23950Zh2.f164306b = i4;
                c23926Yh.f164219b = c23950Zh2;
            }
            c23926Yh.f164220c = productInfo.introductoryPriceCycles;
            c23975ai.f164363c = c23926Yh;
            c24029ci.f164540k = c23975ai;
        }
        c23794t5.setValueBytes(MessageNano.toByteArray(c24029ci));
        return c23794t5;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C23794T5 m144591a(@NonNull String str) {
        C23794T5 c23794t5 = new C23794T5("", 0);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = 12320;
        c23794t5.f163859b = str;
        c23794t5.f163869l = EnumC24234k9.JS;
        return c23794t5;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C23794T5 m144592b(@Nullable Bundle bundle) {
        if (bundle != null) {
            try {
                C23794T5 c23794t5 = (C23794T5) bundle.getParcelable("CounterReport.Object");
                if (c23794t5 != null) {
                    return c23794t5;
                }
            } catch (Throwable unused) {
                return new C23794T5("", 0);
            }
        }
        return new C23794T5("", 0);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C23794T5 m144593b(@NonNull C23794T5 c23794t5) {
        return m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_FIRST_ACTIVATION);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C23794T5 m144594c(@NonNull C23794T5 c23794t5) {
        return m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_INIT);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C23794T5 m144595d(@NonNull C23794T5 c23794t5) {
        C23794T5 c23794t6 = new C23794T5("", 0);
        c23794t6.f163867j = c23794t5.f163867j;
        c23794t6.f163866i = c23794t5.f163866i;
        c23794t6.f163863f = c23794t5.f163863f;
        c23794t6.f163860c = c23794t5.f163860c;
        c23794t6.f163870m = c23794t5.f163870m;
        c23794t6.f163873p = c23794t5.f163873p;
        c23794t6.f163865h = c23794t5.f163865h;
        return c23794t6;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static C23794T5 m144596e(@NonNull C23794T5 c23794t5) {
        return m144587a(c23794t5, EnumC23871Wa.EVENT_TYPE_APP_UPDATE);
    }

    /* JADX INFO: renamed from: a */
    public final void m144597a(long j3) {
        this.f163866i = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m144598a(@NonNull EnumC23967aa enumC23967aa) {
        this.f163868k = enumC23967aa;
    }

    /* JADX INFO: renamed from: a */
    public final void m144599a(@Nullable EnumC24234k9 enumC24234k9) {
        this.f163869l = enumC24234k9;
    }

    /* JADX INFO: renamed from: a */
    public final void m144600a(@Nullable Boolean bool) {
        this.f163871n = bool;
    }

    /* JADX INFO: renamed from: a */
    public final void m144601a(@Nullable Integer num) {
        this.f163872o = num;
    }

    /* JADX INFO: renamed from: a */
    public final void m144602a(String str, String str2) {
        if (this.f163863f == null) {
            this.f163863f = new Pair(str, str2);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Pair<String, String> m144603b() {
        return this.f163863f;
    }

    /* JADX INFO: renamed from: b */
    public final void m144604b(long j3) {
        this.f163867j = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m144605b(@Nullable String str) {
        this.f163860c = str;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Boolean m144606c() {
        return this.f163871n;
    }

    /* JADX INFO: renamed from: c */
    public final void m144607c(@Nullable Bundle bundle) {
        this.f163870m = bundle;
    }

    /* JADX INFO: renamed from: c */
    public void mo144608c(@Nullable String str) {
        this.f163865h = str;
    }

    /* JADX INFO: renamed from: d */
    public final long m144609d() {
        return this.f163866i;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final Bundle m144610d(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelable("CounterReport.Object", this);
        return bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final long m144611e() {
        return this.f163867j;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m144612f() {
        return this.f163860c;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public final EnumC23967aa m144613g() {
        return this.f163868k;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getBytesTruncated() {
        return this.f163864g;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getCustomType() {
        return this.f163862e;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @NonNull
    public final Map<String, byte[]> getExtras() {
        return this.f163873p;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final String getName() {
        return this.f163858a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final int getType() {
        return this.f163861d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final String getValue() {
        return this.f163859b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final byte[] getValueBytes() {
        String str = this.f163859b;
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final Integer m144614h() {
        return this.f163872o;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final Bundle m144615i() {
        return this.f163870m;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final String m144616j() {
        return this.f163865h;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final EnumC24234k9 m144617k() {
        return this.f163869l;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m144618l() {
        return this.f163858a == null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m144619m() {
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        return -1 == this.f163861d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setBytesTruncated(int i3) {
        this.f163864g = i3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setCustomType(int i3) {
        this.f163862e = i3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setExtras(@NonNull Map<String, byte[]> map) {
        this.f163873p = map;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setName(@Nullable String str) {
        this.f163858a = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setType(int i3) {
        this.f163861d = i3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setValue(@Nullable String str) {
        this.f163859b = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public void setValueBytes(@Nullable byte[] bArr) {
        this.f163859b = bArr == null ? null : new String(Base64.encode(bArr, 0));
    }

    @NonNull
    public final String toString() {
        Locale locale = Locale.US;
        String str = this.f163858a;
        String str2 = EnumC23871Wa.m144697a(this.f163861d).f164072b;
        String strSubstring = this.f163859b;
        if (strSubstring == null) {
            strSubstring = null;
        } else if (strSubstring.length() > 500) {
            strSubstring = strSubstring.substring(0, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        }
        return String.format(locale, "[event: %s, type: %s, value: %s]", str, str2, strSubstring);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putString("CounterReport.Event", this.f163858a);
        bundle.putString("CounterReport.Value", this.f163859b);
        bundle.putInt("CounterReport.Type", this.f163861d);
        bundle.putInt("CounterReport.CustomType", this.f163862e);
        bundle.putInt("CounterReport.TRUNCATED", this.f163864g);
        bundle.putString("CounterReport.ProfileID", this.f163865h);
        bundle.putInt("CounterReport.UniquenessStatus", this.f163868k.f164355a);
        Bundle bundle2 = this.f163870m;
        if (bundle2 != null) {
            bundle.putParcelable("CounterReport.Payload", bundle2);
        }
        String str = this.f163860c;
        if (str != null) {
            bundle.putString("CounterReport.Environment", str);
        }
        Pair pair = this.f163863f;
        if (pair != null) {
            bundle.putString("CounterReport.AppEnvironmentDiffKey", (String) pair.first);
            bundle.putString("CounterReport.AppEnvironmentDiffValue", (String) pair.second);
        }
        bundle.putLong("CounterReport.CreationElapsedRealtime", this.f163866i);
        bundle.putLong("CounterReport.CreationTimestamp", this.f163867j);
        EnumC24234k9 enumC24234k9 = this.f163869l;
        if (enumC24234k9 != null) {
            bundle.putInt("CounterReport.Source", enumC24234k9.f165163a);
        }
        Boolean bool = this.f163871n;
        if (bool != null) {
            bundle.putBoolean("CounterReport.AttributionIdChanged", bool.booleanValue());
        }
        Integer num = this.f163872o;
        if (num != null) {
            bundle.putInt("CounterReport.OpenId", num.intValue());
        }
        bundle.putBundle("CounterReport.Extras", CollectionUtils.mapToBundle(this.f163873p));
        parcel.writeBundle(bundle);
    }
}
