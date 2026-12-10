package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.p346my.tracker.MyTracker;
import com.p346my.tracker.MyTrackerConfig;
import com.p346my.tracker.ads.AdEvent;
import com.p346my.tracker.miniapps.MiniAppEvent;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.internal.http2.Http2;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.k0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18202k0 {

    /* JADX INFO: renamed from: n */
    static final DecimalFormat f129921n;

    /* JADX INFO: renamed from: a */
    final Context f129922a;

    /* JADX INFO: renamed from: b */
    final C18192i0 f129923b;

    /* JADX INFO: renamed from: c */
    final C18153a1 f129924c;

    /* JADX INFO: renamed from: d */
    final C18231q f129925d;

    /* JADX INFO: renamed from: e */
    final int f129926e;

    /* JADX INFO: renamed from: f */
    final int f129927f;

    /* JADX INFO: renamed from: g */
    final int f129928g;

    /* JADX INFO: renamed from: h */
    final int f129929h;

    /* JADX INFO: renamed from: i */
    ByteArrayOutputStream f129930i = new ByteArrayOutputStream(65536);

    /* JADX INFO: renamed from: j */
    ByteArrayOutputStream f129931j = new ByteArrayOutputStream(Http2.INITIAL_MAX_FRAME_SIZE);

    /* JADX INFO: renamed from: k */
    ByteArrayOutputStream f129932k = new ByteArrayOutputStream(4096);

    /* JADX INFO: renamed from: l */
    long f129933l;

    /* JADX INFO: renamed from: m */
    long f129934m;

    static {
        DecimalFormat decimalFormat = new DecimalFormat("0.0#####");
        f129921n = decimalFormat;
        decimalFormat.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT));
    }

    private C18202k0(C18192i0 c18192i0, C18153a1 c18153a1, int i3, int i4, int i5, int i6, Context context) {
        this.f129922a = context.getApplicationContext();
        this.f129925d = C18231q.m118856a(c18153a1);
        this.f129923b = c18192i0;
        this.f129924c = c18153a1;
        this.f129926e = i3;
        this.f129927f = i4;
        this.f129928g = i5;
        this.f129929h = i6;
        Long lM118625b = c18192i0.m118625b("timestamp_base");
        this.f129933l = lM118625b == null ? 0L : lM118625b.longValue();
        this.f129934m = c18192i0.m118643k();
    }

    /* JADX INFO: renamed from: a */
    static int m118671a(C18192i0 c18192i0, ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2, OutputStream outputStream) {
        C18192i0.f fVarM118617a;
        C18192i0.g gVarM118639g;
        int i3 = 0;
        C18192i0.f fVar = null;
        try {
            fVarM118617a = c18192i0.m118617a("default_session");
            while (fVarM118617a.m118644a()) {
                try {
                    byteArrayOutputStream.reset();
                    long jM118660b = fVarM118617a.m118660b();
                    String strM118661c = fVarM118617a.m118661c();
                    try {
                        gVarM118639g = c18192i0.m118639g(jM118660b);
                        while (gVarM118639g.m118644a()) {
                            try {
                                byteArrayOutputStream2.reset();
                                C18252u0.m119046a(1, gVarM118639g.m118665c(), (OutputStream) byteArrayOutputStream2);
                                if (!gVarM118639g.m118666d()) {
                                    C18252u0.m119046a(2, gVarM118639g.m118664b(), (OutputStream) byteArrayOutputStream2);
                                }
                                C18252u0.m119047a(1, byteArrayOutputStream2, byteArrayOutputStream);
                            } catch (Throwable th) {
                                th = th;
                                if (gVarM118639g != null) {
                                    gVarM118639g.close();
                                }
                                throw th;
                            }
                        }
                        try {
                            gVarM118639g.close();
                            if (byteArrayOutputStream.size() != 0) {
                                long jM118663e = fVarM118617a.m118663e();
                                if (jM118663e > 0) {
                                    C18252u0.m119046a(2, jM118663e, (OutputStream) byteArrayOutputStream);
                                }
                                C18252u0.m119047a(42, byteArrayOutputStream, outputStream);
                                i3++;
                            }
                        } catch (Throwable th2) {
                            C18276z0.m119119b("MyTrackerRepository error: failed to read session " + strM118661c + ": ", th2);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        gVarM118639g = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fVar = fVarM118617a;
                    try {
                        C18276z0.m119119b("MyTrackerRepository error: failed to read sessions: ", th);
                        if (fVar != null) {
                            fVarM118617a = fVar;
                        }
                        C18276z0.m119114a("MyTrackerRepository: " + i3 + " sessions are prepared to sending");
                        return i3;
                    } catch (Throwable th5) {
                        if (fVar != null) {
                            fVar.close();
                        }
                        throw th5;
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
        fVarM118617a.close();
        C18276z0.m119114a("MyTrackerRepository: " + i3 + " sessions are prepared to sending");
        return i3;
    }

    /* JADX INFO: renamed from: a */
    static int m118672a(C18192i0 c18192i0, ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) {
        int i3;
        C18192i0.c cVarM118640h;
        C18192i0.d dVarM118631d;
        int i4;
        int i5 = 0;
        C18192i0.c cVar = null;
        try {
            cVarM118640h = c18192i0.m118640h();
            i3 = 0;
            while (cVarM118640h.m118644a()) {
                try {
                    byteArrayOutputStream.reset();
                    int iM118654e = (int) cVarM118640h.m118654e();
                    long jM118652c = cVarM118640h.m118652c();
                    byte[] bArrM118651b = cVarM118640h.m118651b();
                    try {
                        dVarM118631d = c18192i0.m118631d(jM118652c);
                        int i6 = 0;
                        while (dVarM118631d.m118644a()) {
                            try {
                                C18252u0.m119046a(2, dVarM118631d.m118655b(), (OutputStream) byteArrayOutputStream);
                                i6++;
                            } catch (Throwable th) {
                                th = th;
                                if (dVarM118631d != null) {
                                    dVarM118631d.close();
                                }
                                throw th;
                            }
                        }
                        if (i6 == 0) {
                            C18276z0.m119118b("MyTrackerRepository error: no timestamps for event " + iM118654e + ", event ignored");
                            try {
                                dVarM118631d.close();
                            } catch (Throwable th2) {
                                C18276z0.m119119b("MyTrackerRepository error: failed to read event " + iM118654e, th2);
                            }
                        } else {
                            dVarM118631d.close();
                            C18252u0.m119056b(1, iM118654e, byteArrayOutputStream);
                            long jM118653d = cVarM118640h.m118653d();
                            if (jM118653d > 0) {
                                C18252u0.m119046a(3, jM118653d, (OutputStream) byteArrayOutputStream);
                            }
                            if (bArrM118651b.length > 0) {
                                switch (iM118654e) {
                                    case 1:
                                        i4 = 12;
                                        break;
                                    case 2:
                                        i4 = 13;
                                        break;
                                    case 3:
                                        i4 = 11;
                                        break;
                                    case 4:
                                    case 11:
                                    case 12:
                                    case 16:
                                    case 30:
                                    default:
                                        C18276z0.m119118b("MyTrackerRepository error: unrecognized eventType " + iM118654e);
                                        continue;
                                    case 5:
                                        i4 = 17;
                                        break;
                                    case 6:
                                        i4 = 22;
                                        break;
                                    case 7:
                                        i4 = 18;
                                        break;
                                    case 8:
                                        i4 = 19;
                                        break;
                                    case 9:
                                        i4 = 20;
                                        break;
                                    case 10:
                                        i4 = 23;
                                        break;
                                    case 13:
                                        i4 = 21;
                                        break;
                                    case 14:
                                        i4 = 14;
                                        break;
                                    case 15:
                                        i4 = 16;
                                        break;
                                    case 17:
                                        i4 = 25;
                                        break;
                                    case 18:
                                        i4 = 26;
                                        break;
                                    case 19:
                                        i4 = 27;
                                        break;
                                    case 20:
                                        i4 = 28;
                                        break;
                                    case 21:
                                        i4 = 29;
                                        break;
                                    case 22:
                                        i4 = 30;
                                        break;
                                    case 23:
                                        i4 = 31;
                                        break;
                                    case 24:
                                        i4 = 32;
                                        break;
                                    case 25:
                                        i4 = 33;
                                        break;
                                    case 26:
                                        i4 = 34;
                                        break;
                                    case 27:
                                        i4 = 35;
                                        break;
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                        i4 = 36;
                                        break;
                                    case 29:
                                        i4 = 37;
                                        break;
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                        i4 = 39;
                                        break;
                                    case 32:
                                        i4 = 40;
                                        break;
                                    case 33:
                                        i4 = 41;
                                        break;
                                }
                                C18252u0.m119050a(i4, bArrM118651b, byteArrayOutputStream);
                            }
                            C18252u0.m119047a(41, byteArrayOutputStream, outputStream);
                            i3++;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        dVarM118631d = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cVar = cVarM118640h;
                    i5 = i3;
                    try {
                        C18276z0.m119119b("MyTrackerRepository error: failed to read events: ", th);
                        if (cVar != null) {
                            i3 = i5;
                            cVarM118640h = cVar;
                            cVarM118640h.close();
                            i5 = i3;
                        }
                        C18276z0.m119114a("MyTrackerRepository: " + i5 + " events are prepared to sending");
                        return i5;
                    } catch (Throwable th5) {
                        if (cVar != null) {
                            cVar.close();
                        }
                        throw th5;
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
        cVarM118640h.close();
        i5 = i3;
        C18276z0.m119114a("MyTrackerRepository: " + i5 + " events are prepared to sending");
        return i5;
    }

    /* JADX INFO: renamed from: a */
    static C18202k0 m118673a(C18153a1 c18153a1, int i3, int i4, int i5, int i6, Context context) {
        C18192i0 c18192i0M118610a = C18192i0.m118610a(c18153a1.m118470g(), context);
        if (c18192i0M118610a == null) {
            C18276z0.m119118b("MyTrackerRepository error: database is null");
            return null;
        }
        try {
            return new C18202k0(c18192i0M118610a, c18153a1, i3, i4, i5, i6, context);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: failed to create MyTrackerRepository instance", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18202k0 m118674a(C18153a1 c18153a1, Context context) {
        return m118673a(c18153a1, 1000, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 100, context);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0141  */
    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    /* JADX WARN: Code duplicated, block: B:50:0x0163  */
    /* JADX INFO: renamed from: a */
    public AbstractC18275z.b<String> m118677a(MyTracker.FlushListener flushListener) {
        AbstractC18275z.b<String> bVarMo118725a;
        List<PackageInfo> installedPackages;
        AbstractC18275z.b<String> bVar = null;
        C18192i0.f fVarM118617a = null;
        if (!AbstractC18275z.m119110a(this.f129922a)) {
            m118702b(flushListener, false);
            C18276z0.m119114a("MyTrackerRepository: no network connection");
            return null;
        }
        try {
            this.f129930i.reset();
            this.f129931j.reset();
            this.f129932k.reset();
            C18242s0 c18242s0M118923a = C18242s0.m118923a(this.f129930i, this.f129931j);
            if (m118672a(this.f129923b, this.f129931j, this.f129930i) + m118671a(this.f129923b, this.f129931j, this.f129932k, this.f129930i) <= 0) {
                C18276z0.m119114a("MyTrackerRepository: no events to send");
                m118702b(flushListener, true);
                return null;
            }
            c18242s0M118923a.m118942a(this.f129930i.toByteArray());
            MyTrackerConfig.InstalledPackagesProvider installedPackagesProviderM118471h = this.f129924c.m118471h();
            if (installedPackagesProviderM118471h != null) {
                try {
                    installedPackages = installedPackagesProviderM118471h.getInstalledPackages();
                } catch (Throwable unused) {
                    C18276z0.m119118b("MyTrackerRepository error: exception at InstalledPackagesProvider::getInstalledPackages()");
                    installedPackages = null;
                }
            } else {
                installedPackages = null;
            }
            this.f129925d.m118859a(installedPackages, this.f129924c.m118478o(), this.f129924c.m118480q());
            this.f129925d.m118857a(this.f129922a);
            this.f129925d.m118858a(c18242s0M118923a, this.f129922a);
            this.f129924c.m118451a(c18242s0M118923a);
            c18242s0M118923a.m118957c(this.f129933l);
            c18242s0M118923a.m118962d(C18272y0.m119104a());
            Long lM118625b = this.f129923b.m118625b("custom_events_skipped_count");
            if (lM118625b != null) {
                c18242s0M118923a.m118978h(lM118625b.intValue());
            }
            C18276z0.m119114a("MyTrackerRepository: send events");
            bVarMo118725a = AbstractC18275z.m119109a(c18242s0M118923a, this.f129924c.m118474k(), true).mo118725a(this.f129924c.m118475l());
            try {
                if (bVarMo118725a.m119113b()) {
                    C18276z0.m119114a("MyTrackerRepository: events were sent successfully");
                    this.f129925d.m118860b(this.f129922a);
                    this.f129923b.m118629c();
                    this.f129923b.m118626b();
                    this.f129923b.m118635e();
                    this.f129923b.m118632d();
                    this.f129923b.m118618a();
                    this.f129923b.m118622a("custom_events_skipped_count", (Long) null);
                    this.f129934m = 0L;
                    try {
                        fVarM118617a = this.f129923b.m118617a("default_session");
                        m118701b(fVarM118617a.m118644a() ? fVarM118617a.m118662d() : 0L);
                        fVarM118617a.close();
                        m118702b(flushListener, true);
                    } catch (Throwable th) {
                        if (fVarM118617a != null) {
                            fVarM118617a.close();
                        }
                        m118702b(flushListener, true);
                        throw th;
                    }
                } else {
                    m118702b(flushListener, false);
                    C18276z0.m119114a("MyTrackerRepository: failed to send events");
                }
            } catch (Throwable th2) {
                th = th2;
                bVar = bVarMo118725a;
                m118702b(flushListener, false);
                C18276z0.m119119b("MyTrackerRepository error: can't send events: ", th);
                bVarMo118725a = bVar;
            }
            if (this.f129930i.size() > 65536) {
                this.f129930i = new ByteArrayOutputStream(65536);
            }
            if (this.f129931j.size() > 16384) {
                this.f129931j = new ByteArrayOutputStream(Http2.INITIAL_MAX_FRAME_SIZE);
            }
            if (this.f129932k.size() > 4096) {
                this.f129932k = new ByteArrayOutputStream(4096);
            }
            return bVarMo118725a;
        } catch (Throwable th3) {
            th = th3;
        }
        m118702b(flushListener, false);
        C18276z0.m119119b("MyTrackerRepository error: can't send events: ", th);
        bVarMo118725a = bVar;
        if (this.f129930i.size() > 65536) {
            this.f129930i = new ByteArrayOutputStream(65536);
        }
        if (this.f129931j.size() > 16384) {
            this.f129931j = new ByteArrayOutputStream(Http2.INITIAL_MAX_FRAME_SIZE);
        }
        if (this.f129932k.size() > 4096) {
            this.f129932k = new ByteArrayOutputStream(4096);
        }
        return bVarMo118725a;
    }

    /* JADX INFO: renamed from: a */
    public List<C18166d> m118678a() {
        ArrayList arrayList = new ArrayList();
        C18192i0.b bVarM118638g = null;
        try {
            bVarM118638g = this.f129923b.m118638g();
            while (bVarM118638g.m118644a()) {
                C18166d c18166dM118534a = C18166d.m118534a(bVarM118638g.m118645b(), bVarM118638g.m118647d(), bVarM118638g.m118648e(), bVarM118638g.m118649f(), bVarM118638g.m118650g());
                if (c18166dM118534a != null) {
                    arrayList.add(c18166dM118534a.m118535a(bVarM118638g.m118646c()));
                }
            }
        } catch (Throwable th) {
            try {
                C18276z0.m119119b("MyTrackerRepository error: error while reading purchases", th);
                return arrayList;
            } finally {
                if (bVarM118638g != null) {
                    bVarM118638g.close();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m118679a(C18166d c18166d) {
        String string = c18166d.m118541e().toString();
        String strM118537a = c18166d.m118537a();
        String strM118542f = c18166d.m118542f();
        int iM118543g = c18166d.m118543g();
        try {
            if (this.f129923b.m118636f() >= this.f129929h) {
                C18276z0.m119114a("MyTrackerRepository: max count of raw purchases is reached");
                C18276z0.m119114a("MyTrackerRepository: appgalleery raw purchase with data: " + string + ", signature " + strM118537a + " isn't inserted");
                return;
            }
            long jM118616a = this.f129923b.m118616a(string, strM118537a, strM118542f, iM118543g, c18166d.m118544h());
            if (jM118616a >= 0) {
                C18276z0.m119114a("MyTrackerRepository: appgallery raw purchase was inserted; id: " + jM118616a + ", data: " + string + ", signature: " + strM118537a);
                c18166d.m118535a(jM118616a);
            }
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: can't insert appgallery raw purchase with data: " + string + ", signature " + strM118537a, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118680a(C18256v c18256v) {
        String string = c18256v.m119065d().toString();
        String strM119062a = c18256v.m119062a();
        try {
            if (this.f129923b.m118641i() >= this.f129929h) {
                C18276z0.m119114a("MyTrackerRepository: max count of raw purchases is reached");
                C18276z0.m119114a("MyTrackerRepository: raw purchase with data: " + string + ", signature " + strM119062a + " isn't inserted");
                return;
            }
            long jM118615a = this.f129923b.m118615a(string, strM119062a, c18256v.m119067f());
            if (jM118615a >= 0) {
                C18276z0.m119114a("MyTrackerRepository: raw purchase was inserted; id: " + jM118615a + ", data: " + string + ", signature: " + strM119062a);
                c18256v.m119060a(jM118615a);
            }
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: can't insert raw purchase with data: " + string + ", signature " + strM119062a, th);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m118681a(int i3, String str, String str2, Map<String, String> map, long j3) {
        try {
            this.f129930i.reset();
            for (int i4 : InterfaceC18247t0.f130251g) {
                if (i4 == 1) {
                    C18172e0.m118558a(i4, map, this.f129931j, this.f129930i);
                } else if (i4 == 2) {
                    C18252u0.m119049a(i4, str, this.f129930i);
                } else if (i4 == 3) {
                    C18252u0.m119049a(i4, str2, this.f129930i);
                }
            }
            return m118683a(i3, this.f129930i.toByteArray(), j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: " + i3, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118682a(int i3, Map<String, String> map, long j3) {
        try {
            this.f129930i.reset();
            for (int i4 : InterfaceC18247t0.f130246b) {
                if (i4 == 1) {
                    C18172e0.m118558a(i4, map, this.f129931j, this.f129930i);
                } else if (i4 == 2) {
                    C18252u0.m119056b(i4, i3, this.f129930i);
                }
            }
            return m118683a(13, this.f129930i.toByteArray(), j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 13", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m118683a(int i3, byte[] bArr, long j3) {
        try {
            return m118684a(i3, bArr, false, true, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: " + i3, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118684a(int i3, byte[] bArr, boolean z2, boolean z3, long j3) {
        long jM118653d;
        try {
            long jM118611a = C18192i0.f129880x;
            if (z3) {
                C18192i0.c cVarM118624b = null;
                try {
                    cVarM118624b = this.f129923b.m118624b(i3, bArr);
                    if (cVarM118624b.m118644a()) {
                        jM118611a = cVarM118624b.m118652c();
                        jM118653d = cVarM118624b.m118653d();
                    } else {
                        jM118653d = 0;
                    }
                    cVarM118624b.close();
                } catch (Throwable th) {
                    if (cVarM118624b != null) {
                        cVarM118624b.close();
                    }
                    throw th;
                }
            } else {
                jM118653d = 0;
            }
            if (jM118611a == C18192i0.f129880x) {
                C18276z0.m119114a("MyTrackerRepository: insert " + i3 + " event");
                jM118611a = this.f129923b.m118611a(i3, bArr, z2);
                if (jM118611a != C18192i0.f129880x && z2) {
                    this.f129934m++;
                }
            } else {
                C18276z0.m119114a("MyTrackerRepository: aggregate " + i3 + " event");
            }
            if (jM118611a == C18192i0.f129880x) {
                C18276z0.m119118b("MyTrackerRepository error: event insertion failed, type: " + i3);
                return false;
            }
            if (this.f129933l == 0) {
                m118701b(j3);
            }
            this.f129923b.m118630c(jM118611a, j3 - this.f129933l);
            long jM118628c = this.f129923b.m118628c(jM118611a);
            C18276z0.m119114a("MyTrackerRepository: event timestamps count: " + jM118628c);
            long j4 = (long) this.f129926e;
            if (jM118628c <= j4) {
                return true;
            }
            long jM118612a = this.f129923b.m118612a(jM118611a, jM118628c - j4);
            this.f129923b.m118633d(jM118611a, jM118653d + jM118612a);
            C18276z0.m119114a("MyTrackerRepository: maximum count of event timestamps is exceeded, remove oldest timestamps, count: " + jM118612a);
            return true;
        } catch (Throwable th2) {
            C18276z0.m119119b("MyTrackerRepository error: event insertion failed, type: " + i3, th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118685a(long j3) {
        return m118683a(3, new byte[0], j3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m118686a(long j3, long j4) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130263s) {
                if (i3 == 2) {
                    C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                }
            }
            return m118684a(25, this.f129930i.toByteArray(), false, true, j4);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 25", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118687a(long j3, long j4, long j5, long j6) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130265u) {
                if (i3 == 2) {
                    C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                } else if (i3 == 3) {
                    C18252u0.m119046a(i3, j4, (OutputStream) this.f129930i);
                } else if (i3 == 4) {
                    C18252u0.m119046a(i3, j5, (OutputStream) this.f129930i);
                }
            }
            return m118684a(27, this.f129930i.toByteArray(), false, true, j6);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 27", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118688a(long j3, String str, C18232q0.a aVar, long j4) {
        String str2;
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130247c) {
                if (i3 == 1) {
                    C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                } else if (i3 == 2) {
                    this.f129931j.reset();
                    for (int i4 : InterfaceC18247t0.f130248d) {
                        if (i4 == 1) {
                            if (!TextUtils.isEmpty(str)) {
                                C18252u0.m119049a(i4, str, this.f129931j);
                            }
                        } else if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4 && aVar != null) {
                                    str2 = aVar.f130052c;
                                    C18252u0.m119049a(i4, str2, this.f129931j);
                                }
                            } else if (aVar != null) {
                                str2 = aVar.f130051b;
                                C18252u0.m119049a(i4, str2, this.f129931j);
                            }
                        } else if (aVar != null) {
                            C18252u0.m119056b(i4, aVar.f130050a, this.f129931j);
                        }
                    }
                    if (this.f129931j.size() > 0) {
                        C18252u0.m119047a(i3, this.f129931j, this.f129930i);
                    }
                }
            }
            return m118684a(1, this.f129930i.toByteArray(), true, false, j4);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 1", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118689a(AdEvent adEvent, long j3) {
        String str;
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130257m) {
                switch (i3) {
                    case 1:
                        C18252u0.m119056b(i3, adEvent.network, this.f129930i);
                        continue;
                        break;
                    case 2:
                        if (adEvent.eventType == 19) {
                            str = f129921n.format(adEvent.revenue);
                            break;
                        }
                        break;
                    case 3:
                        if (adEvent.eventType == 19) {
                            str = adEvent.currency;
                            break;
                        }
                        break;
                    case 4:
                        str = adEvent.source;
                        break;
                    case 5:
                        str = adEvent.placementId;
                        break;
                    case 6:
                        str = adEvent.adId;
                        break;
                    case 7:
                        str = adEvent.adFormat;
                        break;
                    default:
                        continue;
                        break;
                }
                C18252u0.m119049a(i3, str, this.f129930i);
            }
            return m118684a(adEvent.eventType, this.f129930i.toByteArray(), true, true, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: " + adEvent.eventType, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118690a(MiniAppEvent miniAppEvent, long j3) {
        String str;
        int i3 = miniAppEvent.eventType;
        try {
            this.f129930i.reset();
            boolean z2 = i3 == 20 || i3 == 21;
            for (int i4 : InterfaceC18247t0.f130262r) {
                switch (i4) {
                    case 1:
                        if (i3 == 24) {
                            C18172e0.m118558a(i4, miniAppEvent.eventParams, this.f129931j, this.f129930i);
                            continue;
                        }
                        break;
                    case 2:
                        str = miniAppEvent.miniAppId;
                        break;
                    case 3:
                        str = miniAppEvent.platformUserId;
                        break;
                    case 4:
                        if (i3 == 20) {
                            str = miniAppEvent.query;
                            break;
                        }
                        break;
                    case 5:
                        if (i3 == 24 || i3 == 22 || i3 == 23) {
                            str = miniAppEvent.customUserId;
                            break;
                        }
                        break;
                    case 6:
                        if (i3 == 24) {
                            str = miniAppEvent.name;
                            break;
                        }
                        break;
                    default:
                        continue;
                        break;
                }
                C18252u0.m119049a(i4, str, this.f129930i);
            }
            byte[] byteArray = this.f129930i.toByteArray();
            if (i3 == 24) {
                long j4 = i3;
                if (this.f129923b.m118634e(j4) >= this.f129927f && this.f129923b.m118613a(j4, byteArray) == 0) {
                    C18276z0.m119114a("MyTrackerRepository: maximum count of mini-app custom events is exceeded, event has been skipped");
                    return false;
                }
            }
            return m118684a(i3, byteArray, z2, true, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: " + i3, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118691a(C18166d c18166d, Map<String, String> map) {
        String string;
        String strOptString;
        String strM118537a;
        try {
            this.f129930i.reset();
            JSONObject jSONObjectM118540d = c18166d.m118540d();
            String strValueOf = null;
            if (jSONObjectM118540d != null) {
                try {
                    string = jSONObjectM118540d.toString();
                } catch (Throwable th) {
                    C18276z0.m119115a("MyTrackerRepository error: can't convert productInfo json to string", th);
                    string = null;
                }
                try {
                    strValueOf = String.valueOf(jSONObjectM118540d.optDouble("microsPrice") / 1000000.0d);
                } catch (Throwable th2) {
                    C18276z0.m119115a("MyTrackerRepository error: wrong price in micros in sku details: ", th2);
                }
                strOptString = jSONObjectM118540d.optString("currency");
            } else {
                strOptString = null;
                string = null;
            }
            for (int i3 : InterfaceC18247t0.f130260p) {
                switch (i3) {
                    case 1:
                        C18172e0.m118558a(i3, map, this.f129931j, this.f129930i);
                        break;
                    case 2:
                        try {
                            C18252u0.m119049a(i3, c18166d.m118541e().toString(), this.f129930i);
                        } catch (Throwable th3) {
                            C18276z0.m119119b("MyTrackerRepository error: can't convert purchaseData json to string", th3);
                        }
                        break;
                    case 3:
                        C18252u0.m119049a(i3, string, this.f129930i);
                        break;
                    case 4:
                        strM118537a = c18166d.m118537a();
                        C18252u0.m119049a(i3, strM118537a, this.f129930i);
                        break;
                    case 5:
                        C18252u0.m119049a(i3, strValueOf, this.f129930i);
                        break;
                    case 6:
                        C18252u0.m119049a(i3, strOptString, this.f129930i);
                        break;
                    case 7:
                        strM118537a = c18166d.m118542f();
                        C18252u0.m119049a(i3, strM118537a, this.f129930i);
                        break;
                    case 8:
                        C18252u0.m119056b(i3, c18166d.m118543g(), this.f129930i);
                        break;
                    default:
                        break;
                }
            }
            return m118684a(32, this.f129930i.toByteArray(), true, false, c18166d.m118544h());
        } catch (Throwable th4) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 32", th4);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118692a(C18256v c18256v, Map<String, String> map) {
        String string;
        String strOptString;
        try {
            this.f129930i.reset();
            JSONObject jSONObjectM119066e = c18256v.m119066e();
            String str = null;
            if (jSONObjectM119066e != null) {
                try {
                    string = jSONObjectM119066e.toString();
                } catch (Throwable th) {
                    C18276z0.m119115a("MyTrackerRepository error: can't convert skuDetails json to string", th);
                    string = null;
                }
                try {
                    str = f129921n.format(Double.parseDouble(jSONObjectM119066e.optString("price_amount_micros")) / 1000000.0d);
                } catch (Throwable th2) {
                    C18276z0.m119115a("MyTrackerRepository error: wrong price in micros in sku details: ", th2);
                }
                strOptString = jSONObjectM119066e.optString("price_currency_code");
            } else {
                strOptString = null;
                string = null;
            }
            for (int i3 : InterfaceC18247t0.f130259o) {
                int i4 = 1;
                if (i3 == 1) {
                    C18172e0.m118558a(i3, map, this.f129931j, this.f129930i);
                } else if (i3 == 2) {
                    this.f129931j.reset();
                    int[] iArr = InterfaceC18247t0.f130261q;
                    int length = iArr.length;
                    int i5 = 0;
                    while (i5 < length) {
                        int i6 = iArr[i5];
                        if (i6 == i4) {
                            try {
                                C18252u0.m119049a(i6, c18256v.m119065d().toString(), this.f129931j);
                            } catch (Throwable th3) {
                                C18276z0.m119119b("MyTrackerRepository error: can't convert purchaseData json to string", th3);
                            }
                        } else if (i6 == 2) {
                            C18252u0.m119049a(i6, c18256v.m119062a(), this.f129931j);
                        } else if (i6 == 3) {
                            C18252u0.m119049a(i6, string, this.f129931j);
                        }
                        i5++;
                        i4 = 1;
                    }
                    if (this.f129931j.size() > 0) {
                        C18252u0.m119047a(i3, this.f129931j, this.f129930i);
                    }
                } else if (i3 == 4) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                } else if (i3 == 5) {
                    C18252u0.m119049a(i3, strOptString, this.f129930i);
                }
            }
            return m118684a(10, this.f129930i.toByteArray(), true, false, c18256v.m119067f());
        } catch (Throwable th4) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 10", th4);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118693a(String str, long j3) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130255k) {
                if (i3 == 1) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                }
            }
            return m118684a(33, this.f129930i.toByteArray(), true, false, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 33", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118694a(String str, String str2, long j3) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130258n) {
                if (i3 == 1) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                } else if (i3 == 2 && !TextUtils.isEmpty(str2)) {
                    C18252u0.m119049a(i3, str2, this.f129930i);
                }
            }
            return m118684a(15, this.f129930i.toByteArray(), true, true, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 15", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118695a(String str, String str2, long j3, long j4, long j5) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130253i) {
                if (i3 == 1) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                } else if (i3 != 2) {
                    if (i3 == 3) {
                        C18252u0.m119046a(i3, j4, (OutputStream) this.f129930i);
                    } else if (i3 == 4) {
                        C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                    }
                } else if (!TextUtils.isEmpty(str2)) {
                    C18252u0.m119049a(i3, str2, this.f129930i);
                }
            }
            return m118684a(14, this.f129930i.toByteArray(), true, false, j5);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 14", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118696a(String str, String str2, String str3, String str4, String str5, long j3) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130249e) {
                if (i3 == 1) {
                    C18252u0.m119049a(i3, str3, this.f129930i);
                } else if (i3 == 2) {
                    C18252u0.m119049a(i3, str4, this.f129930i);
                } else if (i3 == 3) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                } else if (i3 == 4) {
                    C18252u0.m119049a(i3, str2, this.f129930i);
                } else if (i3 == 5) {
                    this.f129931j.reset();
                    for (int i4 : InterfaceC18247t0.f130250f) {
                        if (i4 == 1 && !TextUtils.isEmpty(str5)) {
                            C18252u0.m119049a(i4, str5, this.f129931j);
                        }
                    }
                    if (this.f129931j.size() > 0) {
                        C18252u0.m119047a(i3, this.f129931j, this.f129930i);
                    }
                }
            }
            return m118684a(5, this.f129930i.toByteArray(), true, false, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 5", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118697a(String str, String str2, Map<String, String> map, long j3) {
        return m118681a(7, str, str2, map, j3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m118698a(String str, Map<String, String> map, long j3) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130256l) {
                if (i3 == 1) {
                    C18172e0.m118558a(i3, map, this.f129931j, this.f129930i);
                } else if (i3 == 2) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                }
            }
            byte[] byteArray = this.f129930i.toByteArray();
            if (this.f129923b.m118634e(6L) >= this.f129927f) {
                long jLongValue = 0;
                if (this.f129923b.m118613a(6L, byteArray) == 0) {
                    C18276z0.m119114a("MyTrackerRepository: maximum count of custom events is exceeded, event has been skipped");
                    Long lM118625b = this.f129923b.m118625b("custom_events_skipped_count");
                    if (lM118625b != null) {
                        jLongValue = lM118625b.longValue();
                    }
                    long j4 = jLongValue + 1;
                    C18276z0.m119114a("MyTrackerRepository: skipped custom events count: " + j4);
                    this.f129923b.m118622a("custom_events_skipped_count", Long.valueOf(j4));
                    return false;
                }
            }
            return m118684a(6, byteArray, false, true, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 6", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118699a(Map<String, String> map, long j3) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130245a) {
                if (i3 == 1) {
                    C18172e0.m118558a(i3, map, this.f129931j, this.f129930i);
                }
            }
            return m118683a(9, this.f129930i.toByteArray(), j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 9", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public List<C18256v> m118700b() {
        ArrayList arrayList = new ArrayList();
        C18192i0.e eVarM118642j = null;
        try {
            eVarM118642j = this.f129923b.m118642j();
            while (eVarM118642j.m118644a()) {
                C18256v c18256vM119058a = C18256v.m119058a(eVarM118642j.m118656b(), eVarM118642j.m118658d(), eVarM118642j.m118659e());
                if (c18256vM119058a != null) {
                    arrayList.add(c18256vM119058a.m119060a(eVarM118642j.m118657c()));
                }
            }
        } catch (Throwable th) {
            try {
                C18276z0.m119119b("MyTrackerRepository error: error while reading purchases", th);
                return arrayList;
            } finally {
                if (eVarM118642j != null) {
                    eVarM118642j.close();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    void m118701b(long j3) {
        try {
            this.f129923b.m118622a("timestamp_base", Long.valueOf(j3));
            this.f129933l = j3;
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: ", th);
        }
    }

    /* JADX INFO: renamed from: b */
    void m118702b(final MyTracker.FlushListener flushListener, final boolean z2) {
        if (flushListener == null) {
            return;
        }
        C18181g.m118571c(new Runnable() { // from class: com.my.tracker.obfuscated.x1
            @Override // java.lang.Runnable
            public final void run() {
                flushListener.onResult(z2);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m118703b(C18166d c18166d) {
        Long lM118538b = c18166d.m118538b();
        if (lM118538b != null) {
            try {
                this.f129923b.m118619a(lM118538b.longValue());
            } catch (Throwable th) {
                C18276z0.m119119b("MyTrackerRepository error: error while removing raw appgallery purchase with id " + lM118538b, th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118704b(C18256v c18256v) {
        Long lM119063b = c18256v.m119063b();
        if (lM119063b != null) {
            try {
                this.f129923b.m118627b(lM119063b.longValue());
            } catch (Throwable th) {
                C18276z0.m119119b("MyTrackerRepository error: error while removing raw purchase with id " + lM119063b, th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m118705b(long j3, long j4) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130266v) {
                if (i3 == 2) {
                    C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                }
            }
            return m118684a(28, this.f129930i.toByteArray(), false, true, j4);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 28", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m118706b(long j3, long j4, long j5, long j6) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130264t) {
                if (i3 == 2) {
                    C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                } else if (i3 == 3) {
                    C18252u0.m119046a(i3, j4, (OutputStream) this.f129930i);
                } else if (i3 == 4) {
                    C18252u0.m119046a(i3, j5, (OutputStream) this.f129930i);
                }
            }
            return m118684a(26, this.f129930i.toByteArray(), false, true, j6);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 26", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m118707b(String str, String str2, long j3) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130252h) {
                if (i3 == 1) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                } else if (i3 == 2 && !TextUtils.isEmpty(str2)) {
                    C18252u0.m119049a(i3, str2, this.f129930i);
                }
            }
            return m118684a(2, this.f129930i.toByteArray(), true, false, j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 2", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m118708b(String str, String str2, long j3, long j4, long j5) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130254j) {
                if (i3 == 1) {
                    C18252u0.m119049a(i3, str, this.f129930i);
                } else if (i3 != 2) {
                    if (i3 == 3) {
                        C18252u0.m119046a(i3, j4, (OutputStream) this.f129930i);
                    } else if (i3 == 4) {
                        C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                    }
                } else if (!TextUtils.isEmpty(str2)) {
                    C18252u0.m119049a(i3, str2, this.f129930i);
                }
            }
            return m118684a(31, this.f129930i.toByteArray(), true, false, j5);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 31", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m118709b(String str, String str2, Map<String, String> map, long j3) {
        return m118681a(8, str, str2, map, j3);
    }

    /* JADX INFO: renamed from: b */
    public boolean m118710b(Map<String, String> map, long j3) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130246b) {
                if (i3 == 1) {
                    C18172e0.m118558a(i3, map, this.f129931j, this.f129930i);
                }
            }
            return m118683a(13, this.f129930i.toByteArray(), j3);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 13", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public long m118711c() {
        return this.f129934m;
    }

    /* JADX INFO: renamed from: c */
    public boolean m118712c(long j3, long j4) {
        try {
            this.f129930i.reset();
            for (int i3 : InterfaceC18247t0.f130267w) {
                if (i3 == 2) {
                    C18252u0.m119046a(i3, j3, (OutputStream) this.f129930i);
                }
            }
            return m118684a(29, this.f129930i.toByteArray(), false, true, j4);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerRepository error: event serialization failed, type: 29", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m118713d(long j3, long j4) {
        long j5;
        AutoCloseable autoCloseable = null;
        try {
            C18192i0.f fVarM118617a = this.f129923b.m118617a("default_session");
            long jM118623b = 0;
            if (fVarM118617a.m118644a()) {
                long jM118660b = fVarM118617a.m118660b();
                long jM118662d = fVarM118617a.m118662d();
                long jM118663e = fVarM118617a.m118663e();
                if (this.f129933l == 0) {
                    m118701b(jM118662d);
                }
                C18276z0.m119114a("MyTrackerRepository: finish previous session");
                if (j4 == 0) {
                    j5 = jM118660b;
                    this.f129923b.m118621a(jM118660b, jM118662d - this.f129933l, true, 0L);
                } else {
                    j5 = jM118660b;
                    C18192i0 c18192i0 = this.f129923b;
                    long j6 = this.f129933l;
                    c18192i0.m118621a(j5, jM118662d - j6, false, j4 - j6);
                }
                long j7 = j5;
                long jM118637f = this.f129923b.m118637f(j7);
                C18276z0.m119114a("MyTrackerRepository: session timestamps count: " + jM118637f);
                long j8 = (long) this.f129928g;
                if (jM118637f > j8) {
                    jM118623b = this.f129923b.m118623b(j7, jM118637f - j8);
                    C18276z0.m119114a("MyTrackerRepository: maximum count of session timestamps is exceeded, remove oldest timestamps, count: " + jM118623b);
                }
                C18276z0.m119114a("MyTrackerRepository: start new session");
                this.f129923b.m118620a(j7, j3, jM118663e + jM118623b);
            } else {
                C18276z0.m119114a("MyTrackerRepository: insert session");
                if (this.f129923b.m118614a("default_session", j3) == C18192i0.f129880x) {
                    C18276z0.m119118b("MyTrackerRepository error: session insertion failed ");
                    fVarM118617a.close();
                    return false;
                }
                if (this.f129933l == 0) {
                    m118701b(j3);
                }
            }
            fVarM118617a.close();
            return true;
        } catch (Throwable th) {
            try {
                C18276z0.m119119b("MyTrackerRepository error: session insertion failed ", th);
                return false;
            } finally {
                if (0 != 0) {
                    autoCloseable.close();
                }
            }
        }
    }
}
