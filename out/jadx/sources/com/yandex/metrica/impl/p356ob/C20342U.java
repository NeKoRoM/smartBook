package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.U */
/* JADX INFO: loaded from: classes5.dex */
public class C20342U {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20659g1 f146373a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20659g1 f146374b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20659g1 f146375c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20659g1 f146376d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20659g1 f146377e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20659g1 f146378f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20659g1 f146379g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20659g1 f146380h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20659g1 f146381i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C20659g1 f146382j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20659g1 f146383k;

    /* JADX INFO: renamed from: l */
    private final long f146384l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private final C20065Il f146385m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private final C20428Xa f146386n;

    /* JADX INFO: renamed from: o */
    private final long f146387o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private final C21135xi f146388p;

    public C20342U(@NonNull Bundle bundle) {
        this(m131382b(bundle, "Uuid"), m131382b(bundle, "DeviceId"), m131382b(bundle, "DeviceIdHash"), m131382b(bundle, "AdUrlReport"), m131382b(bundle, "AdUrlGet"), m131382b(bundle, "Clids"), m131382b(bundle, "RequestClids"), m131382b(bundle, IronSourceConstants.TYPE_GAID), m131382b(bundle, "HOAID"), m131382b(bundle, "YANDEX_ADV_ID"), m131382b(bundle, "CUSTOM_SDK_HOSTS"), m131381b(bundle), m131377a(bundle), bundle.getLong("ServerTimeOffset"), bundle.getLong("NextStartupTime"), m131379a(bundle, "features"));
    }

    C20342U(@NonNull C20262Qi c20262Qi, @NonNull C20670gc c20670gc, @Nullable Map<String, String> map) {
        this(m131378a(c20262Qi.m131047V()), m131378a(c20262Qi.m131057i()), m131378a(c20262Qi.m131059k()), m131378a(c20262Qi.m131032G()), m131378a(c20262Qi.m131065q()), m131378a(C21166ym.m133471a(C21166ym.m133473a(c20262Qi.m131063o()))), m131378a(C21166ym.m133471a(map)), new C20659g1(c20670gc.m132173a().f147087a == null ? null : c20670gc.m132173a().f147087a.f146999b, c20670gc.m132173a().f147088b, c20670gc.m132173a().f147089c), new C20659g1(c20670gc.m132174b().f147087a == null ? null : c20670gc.m132174b().f147087a.f146999b, c20670gc.m132174b().f147088b, c20670gc.m132174b().f147089c), new C20659g1(c20670gc.m132175c().f147087a != null ? c20670gc.m132175c().f147087a.f146999b : null, c20670gc.m132175c().f147088b, c20670gc.m132175c().f147089c), m131378a(C21166ym.m133485b(c20262Qi.m131056h())), new C20065Il(c20262Qi), c20262Qi.m131061m(), C20711i.m132244a(), c20262Qi.m131028C() + ((long) c20262Qi.m131040O().m131372a()), m131380a(c20262Qi.m131054f().f148690y));
    }

    public C20342U(@NonNull C20659g1 c20659g1, @NonNull C20659g1 c20659g2, @NonNull C20659g1 c20659g3, @NonNull C20659g1 c20659g4, @NonNull C20659g1 c20659g5, @NonNull C20659g1 c20659g6, @NonNull C20659g1 c20659g7, @NonNull C20659g1 c20659g8, @NonNull C20659g1 c20659g9, @NonNull C20659g1 c20659g10, @NonNull C20659g1 c20659g11, @Nullable C20065Il c20065Il, @NonNull C20428Xa c20428Xa, long j3, long j4, @NonNull C21135xi c21135xi) {
        this.f146373a = c20659g1;
        this.f146374b = c20659g2;
        this.f146375c = c20659g3;
        this.f146376d = c20659g4;
        this.f146377e = c20659g5;
        this.f146378f = c20659g6;
        this.f146379g = c20659g7;
        this.f146380h = c20659g8;
        this.f146381i = c20659g9;
        this.f146382j = c20659g10;
        this.f146383k = c20659g11;
        this.f146385m = c20065Il;
        this.f146386n = c20428Xa;
        this.f146384l = j3;
        this.f146387o = j4;
        this.f146388p = c21135xi;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static Bundle m131375a(@NonNull Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("value", parcelable);
        return bundle;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Parcelable m131376a(@Nullable Bundle bundle, @Nullable ClassLoader classLoader) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return bundle.getParcelable("value");
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static C20428Xa m131377a(@NonNull Bundle bundle) {
        C20428Xa c20428Xa = (C20428Xa) m131376a(bundle.getBundle("DiagnosticsConfigsHolder"), C20428Xa.class.getClassLoader());
        return c20428Xa == null ? new C20428Xa() : c20428Xa;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static C20659g1 m131378a(@Nullable String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        return new C20659g1(str, zIsEmpty ? EnumC20605e1.UNKNOWN : EnumC20605e1.OK, zIsEmpty ? "no identifier in startup state" : null);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static C21135xi m131379a(@NonNull Bundle bundle, @NonNull String str) {
        C21135xi c21135xi = (C21135xi) m131376a(bundle.getBundle(str), C21135xi.class.getClassLoader());
        return c21135xi == null ? new C21135xi(null, EnumC20605e1.UNKNOWN, "bundle serialization error") : c21135xi;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static C21135xi m131380a(@Nullable Boolean bool) {
        boolean z2 = bool != null;
        return new C21135xi(bool, z2 ? EnumC20605e1.OK : EnumC20605e1.UNKNOWN, z2 ? null : "no identifier in startup state");
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private static C20065Il m131381b(@NonNull Bundle bundle) {
        return (C20065Il) m131376a(bundle.getBundle("UiAccessConfig"), C20065Il.class.getClassLoader());
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    private static C20659g1 m131382b(@NonNull Bundle bundle, @NonNull String str) {
        C20659g1 c20659g1 = (C20659g1) m131376a(bundle.getBundle(str), C20659g1.class.getClassLoader());
        return c20659g1 == null ? new C20659g1(null, EnumC20605e1.UNKNOWN, "bundle serialization error") : c20659g1;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20659g1 m131383a() {
        return this.f146379g;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20659g1 m131384b() {
        return this.f146383k;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20659g1 m131385c() {
        return this.f146374b;
    }

    /* JADX INFO: renamed from: c */
    public void m131386c(@NonNull Bundle bundle) {
        bundle.putBundle("Uuid", m131375a(this.f146373a));
        bundle.putBundle("DeviceId", m131375a(this.f146374b));
        bundle.putBundle("DeviceIdHash", m131375a(this.f146375c));
        bundle.putBundle("AdUrlReport", m131375a(this.f146376d));
        bundle.putBundle("AdUrlGet", m131375a(this.f146377e));
        bundle.putBundle("Clids", m131375a(this.f146378f));
        bundle.putBundle("RequestClids", m131375a(this.f146379g));
        bundle.putBundle(IronSourceConstants.TYPE_GAID, m131375a(this.f146380h));
        bundle.putBundle("HOAID", m131375a(this.f146381i));
        bundle.putBundle("YANDEX_ADV_ID", m131375a(this.f146382j));
        bundle.putBundle("CUSTOM_SDK_HOSTS", m131375a(this.f146383k));
        bundle.putBundle("UiAccessConfig", m131375a(this.f146385m));
        bundle.putBundle("DiagnosticsConfigsHolder", m131375a(this.f146386n));
        bundle.putLong("ServerTimeOffset", this.f146384l);
        bundle.putLong("NextStartupTime", this.f146387o);
        bundle.putBundle("features", m131375a(this.f146388p));
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C20659g1 m131387d() {
        return this.f146375c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C20428Xa m131388e() {
        return this.f146386n;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C21135xi m131389f() {
        return this.f146388p;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C20659g1 m131390g() {
        return this.f146380h;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public C20659g1 m131391h() {
        return this.f146377e;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C20659g1 m131392i() {
        return this.f146381i;
    }

    /* JADX INFO: renamed from: j */
    public long m131393j() {
        return this.f146387o;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public C20659g1 m131394k() {
        return this.f146376d;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public C20659g1 m131395l() {
        return this.f146378f;
    }

    /* JADX INFO: renamed from: m */
    public long m131396m() {
        return this.f146384l;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public C20065Il m131397n() {
        return this.f146385m;
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public C20659g1 m131398o() {
        return this.f146373a;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public C20659g1 m131399p() {
        return this.f146382j;
    }

    public String toString() {
        return "ClientIdentifiersHolder{mUuidData=" + this.f146373a + ", mDeviceIdData=" + this.f146374b + ", mDeviceIdHashData=" + this.f146375c + ", mReportAdUrlData=" + this.f146376d + ", mGetAdUrlData=" + this.f146377e + ", mResponseClidsData=" + this.f146378f + ", mClientClidsForRequestData=" + this.f146379g + ", mGaidData=" + this.f146380h + ", mHoaidData=" + this.f146381i + ", yandexAdvIdData=" + this.f146382j + ", customSdkHostsData=" + this.f146383k + ", customSdkHosts=" + this.f146383k + ", mServerTimeOffset=" + this.f146384l + ", mUiAccessConfig=" + this.f146385m + ", diagnosticsConfigsHolder=" + this.f146386n + ", nextStartupTime=" + this.f146387o + ", features=" + this.f146388p + '}';
    }
}
