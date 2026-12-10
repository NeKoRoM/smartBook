package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.p201v1.SessionVerbosity;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Timer;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new Parcelable.Creator<PerfSession>() { // from class: com.google.firebase.perf.session.PerfSession.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PerfSession createFromParcel(Parcel parcel) {
            return new PerfSession(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PerfSession[] newArray(int i3) {
            return new PerfSession[i3];
        }
    };

    /* JADX INFO: renamed from: b */
    private final String f91584b;

    /* JADX INFO: renamed from: c */
    private final Timer f91585c;

    /* JADX INFO: renamed from: d */
    private boolean f91586d;

    private PerfSession(Parcel parcel) {
        this.f91586d = false;
        this.f91584b = parcel.readString();
        this.f91586d = parcel.readByte() != 0;
        this.f91585c = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }

    public PerfSession(String str, Clock clock) {
        this.f91586d = false;
        this.f91584b = str;
        this.f91585c = clock.m86060a();
    }

    /* JADX INFO: renamed from: d */
    public static com.google.firebase.perf.p201v1.PerfSession[] m85962d(List list) {
        if (list.isEmpty()) {
            return null;
        }
        com.google.firebase.perf.p201v1.PerfSession[] perfSessionArr = new com.google.firebase.perf.p201v1.PerfSession[list.size()];
        com.google.firebase.perf.p201v1.PerfSession perfSessionM85965c = ((PerfSession) list.get(0)).m85965c();
        boolean z2 = false;
        for (int i3 = 1; i3 < list.size(); i3++) {
            com.google.firebase.perf.p201v1.PerfSession perfSessionM85965c2 = ((PerfSession) list.get(i3)).m85965c();
            if (z2 || !((PerfSession) list.get(i3)).m85969i()) {
                perfSessionArr[i3] = perfSessionM85965c2;
            } else {
                perfSessionArr[0] = perfSessionM85965c2;
                perfSessionArr[i3] = perfSessionM85965c;
                z2 = true;
            }
        }
        if (!z2) {
            perfSessionArr[0] = perfSessionM85965c;
        }
        return perfSessionArr;
    }

    /* JADX INFO: renamed from: e */
    public static PerfSession m85963e(String str) {
        PerfSession perfSession = new PerfSession(str.replace("-", ""), new Clock());
        perfSession.m85971k(m85964l());
        return perfSession;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m85964l() {
        ConfigResolver configResolverM85639g = ConfigResolver.m85639g();
        return configResolverM85639g.m85656K() && Math.random() < configResolverM85639g.m85652D();
    }

    /* JADX INFO: renamed from: c */
    public com.google.firebase.perf.p201v1.PerfSession m85965c() {
        com.google.firebase.perf.v1.PerfSession.Builder builderM86312i = com.google.firebase.perf.p201v1.PerfSession.m86306n().m86312i(this.f91584b);
        if (this.f91586d) {
            builderM86312i.m86311h(SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS);
        }
        return builderM86312i.build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public Timer m85966f() {
        return this.f91585c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85967g() {
        return this.f91586d;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85968h() {
        return TimeUnit.MICROSECONDS.toMinutes(this.f91585c.m86087e()) > ConfigResolver.m85639g().m85649A();
    }

    /* JADX INFO: renamed from: i */
    public boolean m85969i() {
        return this.f91586d;
    }

    /* JADX INFO: renamed from: j */
    public String m85970j() {
        return this.f91584b;
    }

    /* JADX INFO: renamed from: k */
    public void m85971k(boolean z2) {
        this.f91586d = z2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f91584b);
        parcel.writeByte(this.f91586d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f91585c, 0);
    }
}
