package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i7 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24179i7 {

    /* JADX INFO: renamed from: a */
    public final Context f165027a;

    /* JADX INFO: renamed from: b */
    public final int f165028b;

    /* JADX INFO: renamed from: c */
    public final C23702P8 f165029c;

    /* JADX INFO: renamed from: d */
    public final C24545w8 f165030d;

    /* JADX INFO: renamed from: e */
    public final C23957a0 f165031e;

    /* JADX INFO: renamed from: f */
    public final C23462F8 f165032f;

    /* JADX INFO: renamed from: g */
    public final C24258l7 f165033g;

    /* JADX INFO: renamed from: h */
    public final C23794T5 f165034h;

    public /* synthetic */ C24179i7(Context context, C23880Wj c23880Wj, int i3, C23702P8 c23702p8, C24545w8 c24545w8, C23446Eg c23446Eg, C23957a0 c23957a0) {
        this(context, c23880Wj, i3, c23702p8, c24545w8, c23957a0, new C23462F8(), new C24258l7(c23446Eg));
    }

    public C24179i7(Context context, C23880Wj c23880Wj, int i3, C23702P8 c23702p8, C24545w8 c24545w8, C23957a0 c23957a0, C23462F8 c23462f8, C24258l7 c24258l7) {
        this.f165027a = context;
        this.f165028b = i3;
        this.f165029c = c23702p8;
        this.f165030d = c24545w8;
        this.f165031e = c23957a0;
        this.f165032f = c23462f8;
        this.f165033g = c24258l7;
        this.f165034h = c24545w8.f165897a;
    }

    /* JADX INFO: renamed from: b */
    public static String m145318b() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C24247km c24247kmM145394z = C24235ka.f165164C.m145394z();
        C24152h7 c24152h7 = new C24152h7(objectRef);
        synchronized (c24247kmM145394z) {
            c24247kmM145394z.f165239b.mo144580a(c24152h7);
        }
        return (String) objectRef.f175969b;
    }

    /* JADX INFO: renamed from: a */
    public final C24071e7 m145319a() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        C23428Dn c23428Dn;
        Location location;
        Integer numValueOf = Integer.valueOf(this.f165034h.f163862e);
        String name = this.f165034h.getName();
        String value = this.f165034h.getValue();
        C23702P8 c23702p8 = this.f165029c;
        int i3 = this.f165028b;
        C24482tn c24482tn = c23702p8.f163707a.f163754a;
        synchronized (c24482tn) {
            jSONObjectOptJSONObject = c24482tn.f165794a.m145906a().optJSONObject("numbers_of_type");
        }
        long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong(String.valueOf(i3)) : 0L;
        c23702p8.f163707a.m144491a(i3, 1 + jOptLong);
        Long lValueOf = Long.valueOf(jOptLong);
        C24258l7 c24258l7 = this.f165033g;
        C23446Eg c23446Eg = c24258l7.f165260a;
        Location location2 = c23446Eg.f163178e;
        if (location2 != null) {
            int i4 = C23428Dn.f163139b;
            Location location3 = new Location(location2);
            String provider = location3.getProvider();
            location3.setProvider("");
            c23428Dn = new C23428Dn(location3, provider);
        } else {
            c23428Dn = (!c23446Eg.f163177d || (location = C24235ka.f165164C.m145378j().getLocation()) == null) ? null : new C23428Dn(new Location(location), "");
        }
        boolean z2 = c24258l7.f165260a.f163177d;
        Double dValueOf = c23428Dn != null ? Double.valueOf(c23428Dn.getLatitude()) : null;
        Double dValueOf2 = c23428Dn != null ? Double.valueOf(c23428Dn.getLongitude()) : null;
        Long lValueOf2 = c23428Dn != null ? Long.valueOf(c23428Dn.getTime()) : null;
        Integer numValueOf2 = c23428Dn != null ? Integer.valueOf((int) c23428Dn.getAccuracy()) : null;
        C24206j7 c24206j7 = new C24206j7(Boolean.valueOf(z2), dValueOf2, dValueOf, c23428Dn != null ? Integer.valueOf((int) c23428Dn.getAltitude()) : null, c23428Dn != null ? Integer.valueOf((int) c23428Dn.getBearing()) : null, numValueOf2, c23428Dn != null ? Integer.valueOf((int) c23428Dn.getSpeed()) : null, lValueOf2, c23428Dn != null ? c23428Dn.getProvider() : null, c23428Dn != null ? c23428Dn.f163140a : null);
        String str = this.f165034h.f163860c;
        C23957a0 c23957a0 = this.f165031e;
        String str2 = c23957a0.f164330a;
        Long lValueOf3 = Long.valueOf(c23957a0.f164331b);
        Integer numValueOf3 = Integer.valueOf(this.f165034h.f163864g);
        Context context = this.f165027a;
        SafePackageManager safePackageManager = AbstractC23922Yd.f164209a;
        Integer num = (Integer) AbstractC23922Yd.f164212d.m145616a((EnumC23898Xd) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", EnumC23898Xd.UNDEFINED, new C23874Wd()));
        num.intValue();
        String strM145318b = m145318b();
        EnumC23438E8 enumC23438E8 = this.f165030d.f165898b;
        C23794T5 c23794t5 = this.f165034h;
        return new C24071e7(numValueOf, name, value, lValueOf, c24206j7, str, str2, lValueOf3, numValueOf3, num, strM145318b, enumC23438E8, c23794t5.f163865h, c23794t5.f163868k, c23794t5.f163869l, c23794t5.f163871n, c23794t5.f163872o, this.f165032f.fromModel(c23794t5.f163873p));
    }
}
