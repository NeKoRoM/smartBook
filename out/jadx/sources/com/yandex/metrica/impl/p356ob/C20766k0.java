package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k0 */
/* JADX INFO: loaded from: classes12.dex */
public class C20766k0 implements Parcelable {
    public static final Parcelable.Creator<C20766k0> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    String f147785a;

    /* JADX INFO: renamed from: b */
    String f147786b;

    /* JADX INFO: renamed from: c */
    private String f147787c;

    /* JADX INFO: renamed from: d */
    private String f147788d;

    /* JADX INFO: renamed from: e */
    int f147789e;

    /* JADX INFO: renamed from: f */
    int f147790f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private Pair<String, String> f147791g;

    /* JADX INFO: renamed from: h */
    int f147792h;

    /* JADX INFO: renamed from: i */
    private String f147793i;

    /* JADX INFO: renamed from: j */
    private long f147794j;

    /* JADX INFO: renamed from: k */
    private long f147795k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private EnumC20169N0 f147796l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private EnumC20044I0 f147797m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private Bundle f147798n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private Boolean f147799o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private Integer f147800p;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k0$a */
    class a implements Parcelable.Creator<C20766k0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public C20766k0 createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle(ResultReceiverC20847n0.class.getClassLoader());
            EnumC20044I0 enumC20044I0M130448a = bundle.containsKey("CounterReport.Source") ? EnumC20044I0.m130448a(bundle.getInt("CounterReport.Source")) : null;
            C20766k0 c20766k0 = new C20766k0();
            c20766k0.f147789e = bundle.getInt("CounterReport.Type", EnumC20767k1.EVENT_TYPE_UNDEFINED.m132437b());
            c20766k0.f147790f = bundle.getInt("CounterReport.CustomType");
            String string = bundle.getString("CounterReport.Value");
            int i3 = C20196O2.f145794a;
            if (string == null) {
                string = "";
            }
            c20766k0.f147786b = string;
            C20766k0 c20766k0M132397a = C20766k0.m132397a(c20766k0.mo131276e(bundle.getString("CounterReport.UserInfo")).m132419c(bundle.getString("CounterReport.Environment")).mo131274b(bundle.getString("CounterReport.Event")), (bundle.containsKey("CounterReport.AppEnvironmentDiffKey") && bundle.containsKey("CounterReport.AppEnvironmentDiffValue")) ? new Pair(bundle.getString("CounterReport.AppEnvironmentDiffKey"), bundle.getString("CounterReport.AppEnvironmentDiffValue")) : null);
            c20766k0M132397a.f147792h = bundle.getInt("CounterReport.TRUNCATED");
            return c20766k0M132397a.mo131275d(bundle.getString("CounterReport.ProfileID")).m132409a(bundle.getLong("CounterReport.CreationElapsedRealtime")).m132417b(bundle.getLong("CounterReport.CreationTimestamp")).m132411a(EnumC20169N0.m130810a(Integer.valueOf(bundle.getInt("CounterReport.UniquenessStatus")))).m132410a(enumC20044I0M130448a).m132418c(bundle.getBundle("CounterReport.Payload")).m132412a(bundle.containsKey("CounterReport.AttributionIdChanged") ? Boolean.valueOf(bundle.getBoolean("CounterReport.AttributionIdChanged")) : null).m132413a(bundle.containsKey("CounterReport.OpenId") ? Integer.valueOf(bundle.getInt("CounterReport.OpenId")) : null);
        }

        @Override // android.os.Parcelable.Creator
        public C20766k0[] newArray(int i3) {
            return new C20766k0[i3];
        }
    }

    public C20766k0() {
        this("", 0);
    }

    public C20766k0(String str, int i3) {
        this("", str, i3);
    }

    public C20766k0(String str, String str2, int i3) {
        this(str, str2, i3, new C20191Nm());
    }

    @VisibleForTesting
    public C20766k0(String str, String str2, int i3, C20191Nm c20191Nm) {
        this.f147796l = EnumC20169N0.UNKNOWN;
        this.f147785a = str2;
        this.f147789e = i3;
        this.f147786b = str;
        this.f147794j = c20191Nm.mo130851c();
        this.f147795k = c20191Nm.mo130849a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20766k0 m132394a() {
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_SEND_REVENUE_EVENT.m132437b();
        return c20766k0;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20766k0 m132395a(Bundle bundle) {
        if (bundle != null) {
            try {
                C20766k0 c20766k0 = (C20766k0) bundle.getParcelable("CounterReport.Object");
                if (c20766k0 != null) {
                    return c20766k0;
                }
            } catch (Throwable unused) {
                return new C20766k0();
            }
        }
        return new C20766k0();
    }

    /* JADX INFO: renamed from: a */
    public static C20766k0 m132396a(C20766k0 c20766k0) {
        return m132400a(c20766k0, EnumC20767k1.EVENT_TYPE_ALIVE);
    }

    /* JADX INFO: renamed from: a */
    static C20766k0 m132397a(C20766k0 c20766k0, Pair pair) {
        c20766k0.f147791g = pair;
        return c20766k0;
    }

    /* JADX INFO: renamed from: a */
    public static C20766k0 m132398a(C20766k0 c20766k0, @NonNull C20094K0 c20094k0) {
        C20766k0 c20766k0M132400a = m132400a(c20766k0, EnumC20767k1.EVENT_TYPE_START);
        String strM130630a = c20094k0.m130630a();
        C20308Sf c20308Sf = new C20308Sf();
        if (strM130630a != null) {
            c20308Sf.f146265b = strM130630a.getBytes();
        }
        c20766k0M132400a.mo131273a(AbstractC20603e.m131990a(c20308Sf));
        c20766k0M132400a.f147795k = c20766k0.f147795k;
        c20766k0M132400a.f147794j = c20766k0.f147794j;
        return c20766k0M132400a;
    }

    /* JADX INFO: renamed from: a */
    public static C20766k0 m132399a(C20766k0 c20766k0, C20635f4 c20635f4) {
        Context contextM132090g = c20635f4.m132090g();
        C20713i1 c20713i1M132264c = new C20713i1(contextM132090g, new C19844A0(contextM132090g)).m132264c();
        try {
            c20713i1M132264c.m132263b();
        } catch (Throwable unused) {
        }
        C20766k0 c20766k0M132406d = m132406d(c20766k0);
        c20766k0M132406d.f147789e = EnumC20767k1.EVENT_TYPE_IDENTITY.m132437b();
        c20766k0M132406d.f147786b = c20713i1M132264c.m132262a();
        return c20766k0M132406d;
    }

    /* JADX INFO: renamed from: a */
    private static C20766k0 m132400a(C20766k0 c20766k0, EnumC20767k1 enumC20767k1) {
        C20766k0 c20766k0M132406d = m132406d(c20766k0);
        c20766k0M132406d.f147789e = enumC20767k1.m132437b();
        return c20766k0M132406d;
    }

    /* JADX INFO: renamed from: a */
    public static C20766k0 m132401a(C20766k0 c20766k0, String str) {
        C20766k0 c20766k0M132406d = m132406d(c20766k0);
        c20766k0M132406d.f147789e = EnumC20767k1.EVENT_TYPE_APP_FEATURES.m132437b();
        c20766k0M132406d.f147786b = str;
        return c20766k0M132406d;
    }

    /* JADX INFO: renamed from: a */
    public static C20766k0 m132402a(C20766k0 c20766k0, @NonNull Collection<C20726ie> collection, @Nullable C20018H c20018h, @NonNull C19918D c19918d, @NonNull List<String> list) {
        String string;
        String str;
        C20766k0 c20766k0M132406d = m132406d(c20766k0);
        try {
            JSONArray jSONArray = new JSONArray();
            for (C20726ie c20726ie : collection) {
                jSONArray.put(new JSONObject().put("name", c20726ie.f147605a).put("granted", c20726ie.f147606b));
            }
            JSONObject jSONObject = new JSONObject();
            if (c20018h != null) {
                jSONObject.put("background_restricted", c20018h.f145285b);
                C20018H.a aVar = c20018h.f145284a;
                c19918d.getClass();
                if (aVar != null) {
                    int iOrdinal = aVar.ordinal();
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
        c20766k0M132406d.f147789e = EnumC20767k1.EVENT_TYPE_PERMISSIONS.m132437b();
        c20766k0M132406d.f147786b = string;
        return c20766k0M132406d;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20766k0 m132403a(@NonNull String str) {
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_WEBVIEW_SYNC.m132437b();
        c20766k0.f147786b = str;
        c20766k0.f147797m = EnumC20044I0.JS;
        return c20766k0;
    }

    /* JADX INFO: renamed from: b */
    public static C20766k0 m132404b(C20766k0 c20766k0) {
        return m132400a(c20766k0, EnumC20767k1.EVENT_TYPE_FIRST_ACTIVATION);
    }

    /* JADX INFO: renamed from: c */
    public static C20766k0 m132405c(C20766k0 c20766k0) {
        return m132400a(c20766k0, EnumC20767k1.EVENT_TYPE_INIT);
    }

    /* JADX INFO: renamed from: d */
    private static C20766k0 m132406d(@NonNull C20766k0 c20766k0) {
        C20766k0 c20766k1 = new C20766k0();
        c20766k1.f147795k = c20766k0.f147795k;
        c20766k1.f147794j = c20766k0.f147794j;
        c20766k1.f147787c = c20766k0.f147787c;
        c20766k1.f147791g = c20766k0.f147791g;
        c20766k1.f147788d = c20766k0.f147788d;
        c20766k1.f147798n = c20766k0.f147798n;
        c20766k1.f147793i = c20766k0.f147793i;
        return c20766k1;
    }

    /* JADX INFO: renamed from: e */
    public static C20766k0 m132407e(C20766k0 c20766k0) {
        return m132400a(c20766k0, EnumC20767k1.EVENT_TYPE_APP_UPDATE);
    }

    /* JADX INFO: renamed from: a */
    public C20766k0 m132408a(int i3) {
        this.f147789e = i3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    protected C20766k0 m132409a(long j3) {
        this.f147794j = j3;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20766k0 m132410a(@Nullable EnumC20044I0 enumC20044I0) {
        this.f147797m = enumC20044I0;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20766k0 m132411a(@NonNull EnumC20169N0 enumC20169N0) {
        this.f147796l = enumC20169N0;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20766k0 m132412a(@Nullable Boolean bool) {
        this.f147799o = bool;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C20766k0 m132413a(@Nullable Integer num) {
        this.f147800p = num;
        return this;
    }

    /* JADX INFO: renamed from: a */
    C20766k0 m132414a(String str, String str2) {
        if (this.f147791g == null) {
            this.f147791g = new Pair<>(str, str2);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C20766k0 mo131273a(@Nullable byte[] bArr) {
        this.f147786b = new String(Base64.encode(bArr, 0));
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    Bundle m132415b(Bundle bundle) {
        bundle.putParcelable("CounterReport.Object", this);
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public Pair<String, String> m132416b() {
        return this.f147791g;
    }

    /* JADX INFO: renamed from: b */
    protected C20766k0 m132417b(long j3) {
        this.f147795k = j3;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C20766k0 mo131274b(String str) {
        this.f147785a = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    protected C20766k0 m132418c(@Nullable Bundle bundle) {
        this.f147798n = bundle;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C20766k0 m132419c(String str) {
        this.f147788d = str;
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public Boolean m132420c() {
        return this.f147799o;
    }

    /* JADX INFO: renamed from: d */
    public int m132421d() {
        return this.f147792h;
    }

    /* JADX INFO: renamed from: d */
    public C20766k0 mo131275d(@Nullable String str) {
        this.f147793i = str;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public long m132422e() {
        return this.f147794j;
    }

    /* JADX INFO: renamed from: e */
    public C20766k0 mo131276e(String str) {
        this.f147787c = str;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public long m132423f() {
        return this.f147795k;
    }

    /* JADX INFO: renamed from: f */
    public C20766k0 mo131277f(String str) {
        this.f147786b = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public String m132424g() {
        return this.f147785a;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public String m132425h() {
        return this.f147788d;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public EnumC20169N0 m132426i() {
        return this.f147796l;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public Integer m132427j() {
        return this.f147800p;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public Bundle m132428k() {
        return this.f147798n;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public String m132429l() {
        return this.f147793i;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public EnumC20044I0 m132430m() {
        return this.f147797m;
    }

    /* JADX INFO: renamed from: n */
    public int m132431n() {
        return this.f147789e;
    }

    /* JADX INFO: renamed from: o */
    public String m132432o() {
        return this.f147787c;
    }

    /* JADX INFO: renamed from: p */
    public String m132433p() {
        return this.f147786b;
    }

    /* JADX INFO: renamed from: q */
    public byte[] m132434q() {
        return Base64.decode(this.f147786b, 0);
    }

    public String toString() {
        return String.format(Locale.US, "[event: %s, type: %s, value: %s]", this.f147785a, EnumC20767k1.m132435a(this.f147789e).m132436a(), C20345U2.m131406a(this.f147786b, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putString("CounterReport.Event", this.f147785a);
        bundle.putString("CounterReport.Value", this.f147786b);
        bundle.putInt("CounterReport.Type", this.f147789e);
        bundle.putInt("CounterReport.CustomType", this.f147790f);
        bundle.putInt("CounterReport.TRUNCATED", this.f147792h);
        bundle.putString("CounterReport.ProfileID", this.f147793i);
        bundle.putInt("CounterReport.UniquenessStatus", this.f147796l.f145718a);
        Bundle bundle2 = this.f147798n;
        if (bundle2 != null) {
            bundle.putParcelable("CounterReport.Payload", bundle2);
        }
        String str = this.f147788d;
        if (str != null) {
            bundle.putString("CounterReport.Environment", str);
        }
        String str2 = this.f147787c;
        if (str2 != null) {
            bundle.putString("CounterReport.UserInfo", str2);
        }
        Pair<String, String> pair = this.f147791g;
        if (pair != null) {
            bundle.putString("CounterReport.AppEnvironmentDiffKey", (String) pair.first);
            bundle.putString("CounterReport.AppEnvironmentDiffValue", (String) pair.second);
        }
        bundle.putLong("CounterReport.CreationElapsedRealtime", this.f147794j);
        bundle.putLong("CounterReport.CreationTimestamp", this.f147795k);
        EnumC20044I0 enumC20044I0 = this.f147797m;
        if (enumC20044I0 != null) {
            bundle.putInt("CounterReport.Source", enumC20044I0.f145345a);
        }
        Boolean bool = this.f147799o;
        if (bool != null) {
            bundle.putBoolean("CounterReport.AttributionIdChanged", bool.booleanValue());
        }
        Integer num = this.f147800p;
        if (num != null) {
            bundle.putInt("CounterReport.OpenId", num.intValue());
        }
        parcel.writeBundle(bundle);
    }
}
