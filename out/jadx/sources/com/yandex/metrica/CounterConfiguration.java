package com.yandex.metrica;

import android.content.ContentValues;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.json.C14170v8;
import com.yandex.metrica.impl.p356ob.C20345U2;
import com.yandex.metrica.impl.p356ob.C20590dd;
import com.yandex.metrica.impl.p356ob.ResultReceiverC20847n0;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class CounterConfiguration implements Parcelable {
    public static final Parcelable.Creator<CounterConfiguration> CREATOR = new C19766a();

    /* JADX INFO: renamed from: b */
    private final ContentValues f144469b;

    /* JADX INFO: renamed from: com.yandex.metrica.CounterConfiguration$a */
    /* JADX INFO: loaded from: classes5.dex */
    class C19766a implements Parcelable.Creator<CounterConfiguration> {
        C19766a() {
        }

        @Override // android.os.Parcelable.Creator
        public CounterConfiguration createFromParcel(Parcel parcel) {
            return new CounterConfiguration((ContentValues) parcel.readBundle(ResultReceiverC20847n0.class.getClassLoader()).getParcelable("com.yandex.metrica.CounterConfiguration.data"));
        }

        @Override // android.os.Parcelable.Creator
        public CounterConfiguration[] newArray(int i3) {
            return new CounterConfiguration[i3];
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.CounterConfiguration$b */
    /* JADX INFO: loaded from: classes12.dex */
    public enum EnumC19767b {
        MAIN(C14170v8.h.f104162Z),
        MANUAL("manual"),
        APPMETRICA("appmetrica"),
        COMMUTATION("commutation"),
        SELF_DIAGNOSTIC_MAIN("self_diagnostic_main"),
        SELF_DIAGNOSTIC_MANUAL("self_diagnostic_manual"),
        CRASH(AppMeasurement.CRASH_ORIGIN);


        /* JADX INFO: renamed from: b */
        private final String f144478b;

        EnumC19767b(String str) {
            this.f144478b = str;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC19767b m129865a(String str) {
            EnumC19767b[] enumC19767bArrValues = values();
            for (int i3 = 0; i3 < 7; i3++) {
                EnumC19767b enumC19767b = enumC19767bArrValues[i3];
                if (enumC19767b.f144478b.equals(str)) {
                    return enumC19767b;
                }
            }
            return MAIN;
        }

        /* JADX INFO: renamed from: b */
        public String m129866b() {
            return this.f144478b;
        }
    }

    public CounterConfiguration() {
        this.f144469b = new ContentValues();
    }

    CounterConfiguration(ContentValues contentValues) {
        this.f144469b = contentValues;
        m129832a0();
    }

    public CounterConfiguration(CounterConfiguration counterConfiguration) {
        synchronized (counterConfiguration) {
            this.f144469b = new ContentValues(counterConfiguration.f144469b);
            m129832a0();
        }
    }

    public CounterConfiguration(C19817i c19817i) {
        this();
        synchronized (this) {
            m129836i(c19817i.apiKey);
            m129826G(c19817i.sessionTimeout);
            m129835h(c19817i.f144741a);
            m129839q(c19817i.f144742b);
            m129834g(c19817i.logs);
            m129822A(c19817i.statisticsSending);
            m129823B(c19817i.maxReportsInDatabaseCount);
            m129824C(c19817i.apiKey);
        }
    }

    public CounterConfiguration(C21199l c21199l, EnumC19767b enumC19767b) {
        this();
        synchronized (this) {
            m129836i(c21199l.apiKey);
            m129826G(c21199l.sessionTimeout);
            m129828L(c21199l);
            m129827J(c21199l);
            m129840z(c21199l);
            m129835h(c21199l.f149437f);
            m129839q(c21199l.f149438g);
            m129837l(c21199l);
            m129833f(c21199l);
            m129829N(c21199l);
            m129825F(c21199l);
            m129822A(c21199l.statisticsSending);
            m129823B(c21199l.maxReportsInDatabaseCount);
            m129838o(c21199l.nativeCrashReporting);
            m129830P(c21199l);
            m129859e(enumC19767b);
        }
    }

    /* JADX INFO: renamed from: A */
    private void m129822A(Boolean bool) {
        if (C20345U2.m131418a(bool)) {
            m129841D(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: B */
    private void m129823B(Integer num) {
        if (C20345U2.m131418a(num)) {
            this.f144469b.put("MAX_REPORTS_IN_DB_COUNT", num);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m129824C(String str) {
        if ("20799a27-fa80-4b36-b2db-0f8141f24180".equals(str)) {
            EnumC19767b enumC19767b = EnumC19767b.APPMETRICA;
            synchronized (this) {
                this.f144469b.put("CFG_REPORTER_TYPE", enumC19767b.m129866b());
            }
        } else {
            EnumC19767b enumC19767b2 = EnumC19767b.MANUAL;
            synchronized (this) {
                this.f144469b.put("CFG_REPORTER_TYPE", enumC19767b2.m129866b());
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private void m129825F(C21199l c21199l) {
        if (C20345U2.m131418a(c21199l.firstActivationAsUpdate)) {
            Boolean bool = c21199l.firstActivationAsUpdate;
            bool.booleanValue();
            synchronized (this) {
                this.f144469b.put("CFG_IS_FIRST_ACTIVATION_AS_UPDATE", bool);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m129826G(Integer num) {
        if (C20345U2.m131418a(num)) {
            num.intValue();
            synchronized (this) {
                this.f144469b.put("CFG_SESSION_TIMEOUT", num);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private void m129827J(C21199l c21199l) {
        if (C20345U2.m131418a(c21199l.locationTracking)) {
            m129863t(c21199l.locationTracking.booleanValue());
        }
    }

    /* JADX INFO: renamed from: L */
    private void m129828L(C21199l c21199l) {
        if (C20345U2.m131418a(c21199l.location)) {
            m129858d(c21199l.location);
        }
    }

    /* JADX INFO: renamed from: N */
    private void m129829N(C21199l c21199l) {
        if (C20345U2.m131418a(c21199l.f149441j)) {
            Boolean bool = c21199l.f149441j;
            bool.booleanValue();
            synchronized (this) {
                this.f144469b.put("CFG_PERMISSIONS_COLLECTING", bool);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    private void m129830P(C21199l c21199l) {
        if (C20345U2.m131418a(c21199l.revenueAutoTrackingEnabled)) {
            Boolean bool = c21199l.revenueAutoTrackingEnabled;
            bool.booleanValue();
            synchronized (this) {
                this.f144469b.put("CFG_REVENUE_AUTO_TRACKING_ENABLED", bool);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static CounterConfiguration m129831a(Bundle bundle) {
        CounterConfiguration counterConfiguration = null;
        if (bundle != null) {
            try {
                counterConfiguration = (CounterConfiguration) bundle.getParcelable("COUNTER_CFG_OBJ");
            } catch (Throwable unused) {
                return null;
            }
        }
        if (counterConfiguration == null) {
            counterConfiguration = new CounterConfiguration();
        }
        synchronized (counterConfiguration) {
            if (bundle != null) {
                try {
                    if (bundle.getInt("CFG_DISPATCH_PERIOD") != 0) {
                        int i3 = bundle.getInt("CFG_DISPATCH_PERIOD");
                        synchronized (counterConfiguration) {
                            counterConfiguration.f144469b.put("CFG_DISPATCH_PERIOD", Integer.valueOf(i3));
                        }
                    }
                    if (bundle.getInt("CFG_SESSION_TIMEOUT") != 0) {
                        int i4 = bundle.getInt("CFG_SESSION_TIMEOUT");
                        synchronized (counterConfiguration) {
                            counterConfiguration.f144469b.put("CFG_SESSION_TIMEOUT", Integer.valueOf(i4));
                        }
                    }
                    if (bundle.getInt("CFG_MAX_REPORTS_COUNT") != 0) {
                        int i5 = bundle.getInt("CFG_MAX_REPORTS_COUNT");
                        synchronized (counterConfiguration) {
                            ContentValues contentValues = counterConfiguration.f144469b;
                            if (i5 <= 0) {
                                i5 = Integer.MAX_VALUE;
                            }
                            contentValues.put("CFG_MAX_REPORTS_COUNT", Integer.valueOf(i5));
                        }
                    }
                    if (bundle.getString("CFG_API_KEY") != null && !"-1".equals(bundle.getString("CFG_API_KEY"))) {
                        counterConfiguration.m129862r(bundle.getString("CFG_API_KEY"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return counterConfiguration;
    }

    /* JADX INFO: renamed from: a0 */
    private void m129832a0() {
        if (this.f144469b.containsKey("CFG_REPORTER_TYPE")) {
            return;
        }
        if (this.f144469b.containsKey("CFG_MAIN_REPORTER")) {
            if (!this.f144469b.getAsBoolean("CFG_MAIN_REPORTER").booleanValue()) {
                m129824C(m129857c());
                return;
            }
            EnumC19767b enumC19767b = EnumC19767b.MAIN;
            synchronized (this) {
                this.f144469b.put("CFG_REPORTER_TYPE", enumC19767b.m129866b());
            }
        }
        if (!this.f144469b.containsKey("CFG_COMMUTATION_REPORTER") || !this.f144469b.getAsBoolean("CFG_COMMUTATION_REPORTER").booleanValue()) {
            return;
        }
        EnumC19767b enumC19767b2 = EnumC19767b.COMMUTATION;
        synchronized (this) {
            this.f144469b.put("CFG_REPORTER_TYPE", enumC19767b2.m129866b());
        }
    }

    /* JADX INFO: renamed from: f */
    private void m129833f(C21199l c21199l) {
        if (C20345U2.m131418a(c21199l.f149436e)) {
            int iIntValue = c21199l.f149436e.intValue();
            synchronized (this) {
                this.f144469b.put("CFG_APP_VERSION_CODE", String.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m129834g(Boolean bool) {
        if (C20345U2.m131418a(bool)) {
            bool.booleanValue();
            synchronized (this) {
                this.f144469b.put("CFG_IS_LOG_ENABLED", bool);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m129835h(Integer num) {
        if (C20345U2.m131418a(num)) {
            num.intValue();
            synchronized (this) {
                this.f144469b.put("CFG_DISPATCH_PERIOD", num);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m129836i(String str) {
        if (C20345U2.m131418a((Object) str)) {
            synchronized (this) {
                this.f144469b.put("CFG_API_KEY", str);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m129837l(C21199l c21199l) {
        if (TextUtils.isEmpty(c21199l.appVersion)) {
            return;
        }
        String str = c21199l.appVersion;
        synchronized (this) {
            this.f144469b.put("CFG_APP_VERSION", str);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m129838o(Boolean bool) {
        if (C20345U2.m131418a(bool)) {
            this.f144469b.put("CFG_NATIVE_CRASHES_ENABLED", bool);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m129839q(Integer num) {
        if (C20345U2.m131418a(num)) {
            int iIntValue = num.intValue();
            synchronized (this) {
                ContentValues contentValues = this.f144469b;
                if (iIntValue <= 0) {
                    iIntValue = Integer.MAX_VALUE;
                }
                contentValues.put("CFG_MAX_REPORTS_COUNT", Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m129840z(C21199l c21199l) {
        if (C20345U2.m131418a((Object) c21199l.f149432a)) {
            String str = c21199l.f149432a;
            synchronized (this) {
                ContentValues contentValues = this.f144469b;
                if (TextUtils.isEmpty(str)) {
                    str = null;
                }
                contentValues.put("CFG_DEVICE_SIZE_TYPE", str);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final synchronized void m129841D(boolean z2) {
        this.f144469b.put("CFG_STATISTICS_SENDING", Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: E */
    public String m129842E() {
        return this.f144469b.getAsString("CFG_DEVICE_SIZE_TYPE");
    }

    /* JADX INFO: renamed from: H */
    public synchronized void m129843H(String str) {
        this.f144469b.put("CFG_UUID", str);
    }

    /* JADX INFO: renamed from: I */
    public Integer m129844I() {
        return this.f144469b.getAsInteger("CFG_DISPATCH_PERIOD");
    }

    /* JADX INFO: renamed from: K */
    public Boolean m129845K() {
        return this.f144469b.getAsBoolean("CFG_LOCATION_ALLOWED_BY_BRIDGE");
    }

    /* JADX INFO: renamed from: M */
    public Location m129846M() {
        if (!this.f144469b.containsKey("CFG_MANUAL_LOCATION")) {
            return null;
        }
        byte[] asByteArray = this.f144469b.getAsByteArray("CFG_MANUAL_LOCATION");
        int i3 = C20590dd.f147189q;
        if (asByteArray == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(asByteArray, 0, asByteArray.length);
            parcelObtain.setDataPosition(0);
            Location location = (Location) parcelObtain.readValue(Location.class.getClassLoader());
            parcelObtain.recycle();
            return location;
        } catch (Throwable unused) {
            parcelObtain.recycle();
            return null;
        }
    }

    /* JADX INFO: renamed from: O */
    public Integer m129847O() {
        return this.f144469b.getAsInteger("CFG_MAX_REPORTS_COUNT");
    }

    /* JADX INFO: renamed from: Q */
    public Integer m129848Q() {
        return this.f144469b.getAsInteger("MAX_REPORTS_IN_DB_COUNT");
    }

    /* JADX INFO: renamed from: R */
    public Boolean m129849R() {
        return this.f144469b.getAsBoolean("CFG_NATIVE_CRASHES_ENABLED");
    }

    /* JADX INFO: renamed from: S */
    public EnumC19767b m129850S() {
        return EnumC19767b.m129865a(this.f144469b.getAsString("CFG_REPORTER_TYPE"));
    }

    /* JADX INFO: renamed from: T */
    public Integer m129851T() {
        return this.f144469b.getAsInteger("CFG_SESSION_TIMEOUT");
    }

    /* JADX INFO: renamed from: U */
    public Boolean m129852U() {
        return this.f144469b.getAsBoolean("CFG_STATISTICS_SENDING");
    }

    /* JADX INFO: renamed from: V */
    public Boolean m129853V() {
        return this.f144469b.getAsBoolean("CFG_IS_FIRST_ACTIVATION_AS_UPDATE");
    }

    /* JADX INFO: renamed from: W */
    public Boolean m129854W() {
        return this.f144469b.getAsBoolean("CFG_LOCATION_TRACKING");
    }

    /* JADX INFO: renamed from: X */
    public Boolean m129855X() {
        return this.f144469b.getAsBoolean("CFG_IS_LOG_ENABLED");
    }

    /* JADX INFO: renamed from: Y */
    public synchronized Boolean m129856Y() {
        return this.f144469b.getAsBoolean("CFG_REVENUE_AUTO_TRACKING_ENABLED");
    }

    /* JADX INFO: renamed from: c */
    public String m129857c() {
        return this.f144469b.getAsString("CFG_API_KEY");
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m129858d(Location location) {
        byte[] bArrMarshall;
        try {
            ContentValues contentValues = this.f144469b;
            int i3 = C20590dd.f147189q;
            if (location != null) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeValue(location);
                    bArrMarshall = parcelObtain.marshall();
                    parcelObtain.recycle();
                } catch (Throwable unused) {
                    parcelObtain.recycle();
                    bArrMarshall = null;
                }
            } else {
                bArrMarshall = null;
            }
            contentValues.put("CFG_MANUAL_LOCATION", bArrMarshall);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m129859e(EnumC19767b enumC19767b) {
        this.f144469b.put("CFG_REPORTER_TYPE", enumC19767b.m129866b());
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m129860j(boolean z2) {
        this.f144469b.put("CFG_LOCATION_ALLOWED_BY_BRIDGE", Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: k */
    public String m129861k() {
        return this.f144469b.getAsString("CFG_APP_VERSION_CODE");
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m129862r(String str) {
        this.f144469b.put("CFG_API_KEY", str);
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m129863t(boolean z2) {
        this.f144469b.put("CFG_LOCATION_TRACKING", Boolean.valueOf(z2));
    }

    public synchronized String toString() {
        return "CounterConfiguration{mParamsMapping=" + this.f144469b + '}';
    }

    @Override // android.os.Parcelable
    public synchronized void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.CounterConfiguration.data", this.f144469b);
        parcel.writeBundle(bundle);
    }

    /* JADX INFO: renamed from: y */
    public String m129864y() {
        return this.f144469b.getAsString("CFG_APP_VERSION");
    }
}
