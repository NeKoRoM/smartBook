package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.perf.FirebasePerformanceAttributable;
import com.google.firebase.perf.application.AppStateMonitor;
import com.google.firebase.perf.application.AppStateUpdateHandler;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.validator.PerfMetricValidator;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionAwareObject;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes13.dex */
public class Trace extends AppStateUpdateHandler implements Parcelable, FirebasePerformanceAttributable, SessionAwareObject {

    /* JADX INFO: renamed from: b */
    private final WeakReference f91530b;

    /* JADX INFO: renamed from: c */
    private final Trace f91531c;

    /* JADX INFO: renamed from: d */
    private final GaugeManager f91532d;

    /* JADX INFO: renamed from: f */
    private final String f91533f;

    /* JADX INFO: renamed from: g */
    private final Map f91534g;

    /* JADX INFO: renamed from: h */
    private final Map f91535h;

    /* JADX INFO: renamed from: i */
    private final List f91536i;

    /* JADX INFO: renamed from: j */
    private final List f91537j;

    /* JADX INFO: renamed from: k */
    private final TransportManager f91538k;

    /* JADX INFO: renamed from: l */
    private final Clock f91539l;

    /* JADX INFO: renamed from: m */
    private Timer f91540m;

    /* JADX INFO: renamed from: n */
    private Timer f91541n;

    /* JADX INFO: renamed from: o */
    private static final AndroidLogger f91527o = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: p */
    private static final Map f91528p = new ConcurrentHashMap();

    @Keep
    public static final Parcelable.Creator<Trace> CREATOR = new Parcelable.Creator<Trace>() { // from class: com.google.firebase.perf.metrics.Trace.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i3) {
            return new Trace[i3];
        }
    };

    /* JADX INFO: renamed from: q */
    static final Parcelable.Creator f91529q = new Parcelable.Creator<Trace>() { // from class: com.google.firebase.perf.metrics.Trace.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i3) {
            return new Trace[i3];
        }
    };

    private Trace(Parcel parcel, boolean z2) {
        super(z2 ? null : AppStateMonitor.m85605b());
        this.f91530b = new WeakReference(this);
        this.f91531c = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.f91533f = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f91537j = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f91534g = concurrentHashMap;
        this.f91535h = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, Counter.class.getClassLoader());
        this.f91540m = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        this.f91541n = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.f91536i = listSynchronizedList;
        parcel.readList(listSynchronizedList, PerfSession.class.getClassLoader());
        if (z2) {
            this.f91538k = null;
            this.f91539l = null;
            this.f91532d = null;
        } else {
            this.f91538k = TransportManager.m86041k();
            this.f91539l = new Clock();
            this.f91532d = GaugeManager.getInstance();
        }
    }

    public Trace(String str, TransportManager transportManager, Clock clock, AppStateMonitor appStateMonitor) {
        this(str, transportManager, clock, appStateMonitor, GaugeManager.getInstance());
    }

    public Trace(String str, TransportManager transportManager, Clock clock, AppStateMonitor appStateMonitor, GaugeManager gaugeManager) {
        super(appStateMonitor);
        this.f91530b = new WeakReference(this);
        this.f91531c = null;
        this.f91533f = str.trim();
        this.f91537j = new ArrayList();
        this.f91534g = new ConcurrentHashMap();
        this.f91535h = new ConcurrentHashMap();
        this.f91539l = clock;
        this.f91538k = transportManager;
        this.f91536i = Collections.synchronizedList(new ArrayList());
        this.f91532d = gaugeManager;
    }

    /* JADX INFO: renamed from: b */
    private void m85843b(String str, String str2) {
        if (m85853j()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.f91533f));
        }
        if (!this.f91535h.containsKey(str) && this.f91535h.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        PerfMetricValidator.m85887d(str, str2);
    }

    /* JADX INFO: renamed from: k */
    private Counter m85844k(String str) {
        Counter counter = (Counter) this.f91534g.get(str);
        if (counter != null) {
            return counter;
        }
        Counter counter2 = new Counter(str);
        this.f91534g.put(str, counter2);
        return counter2;
    }

    /* JADX INFO: renamed from: l */
    private void m85845l(Timer timer) {
        if (this.f91537j.isEmpty()) {
            return;
        }
        Trace trace = (Trace) this.f91537j.get(this.f91537j.size() - 1);
        if (trace.f91541n == null) {
            trace.f91541n = timer;
        }
    }

    @Override // com.google.firebase.perf.session.SessionAwareObject
    /* JADX INFO: renamed from: a */
    public void mo85830a(PerfSession perfSession) {
        if (perfSession == null) {
            f91527o.m85779j("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!m85851h() || m85853j()) {
                return;
            }
            this.f91536i.add(perfSession);
        }
    }

    /* JADX INFO: renamed from: c */
    Map m85846c() {
        return this.f91534g;
    }

    /* JADX INFO: renamed from: d */
    Timer m85847d() {
        return this.f91541n;
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    List m85848e() {
        List listUnmodifiableList;
        synchronized (this.f91536i) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.f91536i) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: f */
    Timer m85849f() {
        return this.f91540m;
    }

    protected void finalize() throws Throwable {
        try {
            if (m85852i()) {
                f91527o.m85780k("Trace '%s' is started but not stopped when it is destructed!", this.f91533f);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: g */
    List m85850g() {
        return this.f91537j;
    }

    @Nullable
    @Keep
    public String getAttribute(@NonNull String str) {
        return (String) this.f91535h.get(str);
    }

    @NonNull
    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.f91535h);
    }

    @Keep
    public long getLongMetric(@NonNull String str) {
        Counter counter = str != null ? (Counter) this.f91534g.get(str.trim()) : null;
        if (counter == null) {
            return 0L;
        }
        return counter.m85812c();
    }

    public String getName() {
        return this.f91533f;
    }

    /* JADX INFO: renamed from: h */
    boolean m85851h() {
        return this.f91540m != null;
    }

    /* JADX INFO: renamed from: i */
    boolean m85852i() {
        return m85851h() && !m85853j();
    }

    @Keep
    public void incrementMetric(@NonNull String str, long j3) {
        String strM85888e = PerfMetricValidator.m85888e(str);
        if (strM85888e != null) {
            f91527o.m85774d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strM85888e);
            return;
        }
        if (!m85851h()) {
            f91527o.m85780k("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.f91533f);
        } else {
            if (m85853j()) {
                f91527o.m85780k("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.f91533f);
                return;
            }
            Counter counterM85844k = m85844k(str.trim());
            counterM85844k.m85813d(j3);
            f91527o.m85772b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(counterM85844k.m85812c()), this.f91533f);
        }
    }

    /* JADX INFO: renamed from: j */
    boolean m85853j() {
        return this.f91541n != null;
    }

    @Keep
    public void putAttribute(@NonNull String str, @NonNull String str2) {
        boolean z2 = true;
        try {
            str = str.trim();
            str2 = str2.trim();
            m85843b(str, str2);
            f91527o.m85772b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.f91533f);
        } catch (Exception e3) {
            f91527o.m85774d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e3.getMessage());
            z2 = false;
        }
        if (z2) {
            this.f91535h.put(str, str2);
        }
    }

    @Keep
    public void putMetric(@NonNull String str, long j3) {
        String strM85888e = PerfMetricValidator.m85888e(str);
        if (strM85888e != null) {
            f91527o.m85774d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strM85888e);
            return;
        }
        if (!m85851h()) {
            f91527o.m85780k("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.f91533f);
        } else if (m85853j()) {
            f91527o.m85780k("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.f91533f);
        } else {
            m85844k(str.trim()).m85814e(j3);
            f91527o.m85772b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j3), this.f91533f);
        }
    }

    @Keep
    public void removeAttribute(@NonNull String str) {
        if (m85853j()) {
            f91527o.m85773c("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.f91535h.remove(str);
        }
    }

    @Keep
    public void start() {
        if (!ConfigResolver.m85639g().m85656K()) {
            f91527o.m85771a("Trace feature is disabled.");
            return;
        }
        String strM85889f = PerfMetricValidator.m85889f(this.f91533f);
        if (strM85889f != null) {
            f91527o.m85774d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.f91533f, strM85889f);
            return;
        }
        if (this.f91540m != null) {
            f91527o.m85774d("Trace '%s' has already started, should not start again!", this.f91533f);
            return;
        }
        this.f91540m = this.f91539l.m86060a();
        registerForAppState();
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f91530b);
        mo85830a(perfSession);
        if (perfSession.m85967g()) {
            this.f91532d.collectGaugeMetricOnce(perfSession.m85966f());
        }
    }

    @Keep
    public void stop() {
        if (!m85851h()) {
            f91527o.m85774d("Trace '%s' has not been started so unable to stop!", this.f91533f);
            return;
        }
        if (m85853j()) {
            f91527o.m85774d("Trace '%s' has already stopped, should not stop again!", this.f91533f);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.f91530b);
        unregisterForAppState();
        Timer timerM86060a = this.f91539l.m86060a();
        this.f91541n = timerM86060a;
        if (this.f91531c == null) {
            m85845l(timerM86060a);
            if (this.f91533f.isEmpty()) {
                f91527o.m85773c("Trace name is empty, no log is sent to server");
                return;
            }
            this.f91538k.m86057C(new TraceMetricBuilder(this).m85858a(), getAppState());
            if (SessionManager.getInstance().perfSession().m85967g()) {
                this.f91532d.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().m85966f());
            }
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(@NonNull Parcel parcel, int i3) {
        parcel.writeParcelable(this.f91531c, 0);
        parcel.writeString(this.f91533f);
        parcel.writeList(this.f91537j);
        parcel.writeMap(this.f91534g);
        parcel.writeParcelable(this.f91540m, 0);
        parcel.writeParcelable(this.f91541n, 0);
        synchronized (this.f91536i) {
            parcel.writeList(this.f91536i);
        }
    }
}
