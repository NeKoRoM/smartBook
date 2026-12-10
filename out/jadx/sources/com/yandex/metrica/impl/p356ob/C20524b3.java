package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C13977r8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b3 */
/* JADX INFO: loaded from: classes6.dex */
public class C20524b3 {

    /* JADX INFO: renamed from: l */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20524b3 f147055l;

    /* JADX INFO: renamed from: m */
    private static final Object f147056m = new Object();

    /* JADX INFO: renamed from: a */
    private final Context f147057a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final WifiManager f147058b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C20645fe f147059c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private C20807le f147060d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private C20166Mm f147061e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC20340Tm<Context, Intent, Void> f147062f;

    /* JADX INFO: renamed from: g */
    private C20262Qi f147063g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC20672ge f147064h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20672ge f147065i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final C20552c3 f147066j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private final C20580d3 f147067k;

    private C20524b3(@NonNull Context context, @Nullable WifiManager wifiManager, @NonNull C20807le c20807le) {
        this(context, wifiManager, c20807le, new C20645fe(c20807le.m132575a()));
    }

    @VisibleForTesting
    C20524b3(Context context, @Nullable WifiManager wifiManager, @NonNull C20807le c20807le, @NonNull C20166Mm c20166Mm, @NonNull C20645fe c20645fe, @NonNull C20495a2 c20495a2, @NonNull C20552c3 c20552c3, @NonNull C20580d3 c20580d3) {
        this.f147057a = context;
        this.f147058b = wifiManager;
        this.f147060d = c20807le;
        this.f147059c = c20645fe;
        this.f147064h = c20495a2.m131772d(c20645fe);
        this.f147065i = c20495a2.m131773e(c20645fe);
        this.f147061e = c20166Mm;
        this.f147066j = c20552c3;
        this.f147067k = c20580d3;
    }

    private C20524b3(@NonNull Context context, @Nullable WifiManager wifiManager, @NonNull C20807le c20807le, @NonNull C20645fe c20645fe) {
        this(context, wifiManager, c20807le, new C20166Mm(), c20645fe, new C20495a2(), new C20552c3(), C20219P0.m130902i().m130913j().m132694d());
    }

    /* JADX INFO: renamed from: a */
    public static C20524b3 m131844a(Context context) {
        if (f147055l == null) {
            synchronized (f147056m) {
                try {
                    if (f147055l == null) {
                        Context applicationContext = context.getApplicationContext();
                        f147055l = new C20524b3(applicationContext, (WifiManager) applicationContext.getApplicationContext().getSystemService(C13977r8.f102826b), new C20807le());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f147055l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:120:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00a9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0033  */
    /* JADX WARN: Code duplicated, block: B:31:0x003a  */
    /* JADX WARN: Code duplicated, block: B:32:0x003c  */
    /* JADX WARN: Code duplicated, block: B:40:0x004d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0051  */
    /* JADX WARN: Code duplicated, block: B:57:0x0085  */
    /* JADX WARN: Code duplicated, block: B:59:0x0088  */
    /* JADX WARN: Code duplicated, block: B:60:0x008a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0092  */
    /* JADX WARN: Code duplicated, block: B:64:0x0094  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:69:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00af  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:93:0x0119  */
    /* JADX INFO: renamed from: c */
    public List<C20470Z2> m131847c() {
        C20262Qi c20262Qi;
        boolean z2;
        boolean z3;
        List<ScanResult> scanResults;
        C20262Qi c20262Qi2;
        boolean z4;
        boolean z5;
        WifiInfo connectionInfo;
        String bssid;
        ArrayList arrayList;
        int size;
        String strReplace;
        boolean zEquals;
        String strReplace2;
        boolean z6;
        WifiManager wifiManager;
        WifiManager wifiManager2;
        synchronized (this) {
            synchronized (this) {
                c20262Qi = this.f147063g;
                z2 = c20262Qi != null;
            }
            if (z3 || !this.f147064h.mo131607a(this.f147057a) || (wifiManager2 = this.f147058b) == null) {
                scanResults = null;
            } else {
                try {
                    scanResults = wifiManager2.getScanResults();
                } catch (Throwable unused) {
                    scanResults = null;
                }
            }
            synchronized (this) {
                synchronized (this) {
                    c20262Qi2 = this.f147063g;
                    if (c20262Qi2 != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                if (z5 || !this.f147059c.m132116c(this.f147057a) || (wifiManager = this.f147058b) == null) {
                    connectionInfo = null;
                } else {
                    try {
                        connectionInfo = wifiManager.getConnectionInfo();
                        if (connectionInfo != null && ("00:00:00:00:00:00".equals(connectionInfo.getBSSID()) || "02:00:00:00:00:00".equals(connectionInfo.getBSSID()) || connectionInfo.getIpAddress() == 0)) {
                            connectionInfo = null;
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (connectionInfo == null) {
                    bssid = null;
                } else {
                    bssid = connectionInfo.getBSSID();
                }
                if (scanResults == null) {
                    size = 0;
                } else {
                    size = scanResults.size();
                }
                arrayList = new ArrayList(size + (connectionInfo == null ? 0 : 1));
                if (!C20345U2.m131423b(scanResults)) {
                    for (ScanResult scanResult : scanResults) {
                        if (scanResult == null && !"02:00:00:00:00:00".equals(scanResult.BSSID)) {
                            try {
                                String str = scanResult.BSSID;
                                if (str != null) {
                                    zEquals = str.equals(bssid);
                                    try {
                                        strReplace2 = str.toUpperCase(Locale.US).replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "");
                                    } catch (NoSuchFieldError unused3) {
                                        strReplace2 = null;
                                    }
                                    z6 = zEquals;
                                } else {
                                    strReplace2 = null;
                                    z6 = false;
                                }
                            } catch (NoSuchFieldError unused4) {
                                zEquals = false;
                            }
                            arrayList.add(new C20470Z2(strReplace2, scanResult.SSID, z6, scanResult.level, Long.valueOf(this.f147061e.m130805a(scanResult.timestamp, TimeUnit.MICROSECONDS))));
                        }
                    }
                } else if (connectionInfo != null) {
                    if (bssid == null) {
                        strReplace = null;
                    } else {
                        strReplace = bssid.toUpperCase(Locale.US).replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "");
                    }
                    String ssid = connectionInfo.getSSID();
                    arrayList.add(new C20470Z2(strReplace, ssid != null ? ssid.replace("\"", "") : null, true, connectionInfo.getRssi(), 0L));
                }
                return Collections.unmodifiableList(arrayList);
            }
            if (z4 || !c20262Qi2.m131054f().f148683r) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                connectionInfo = null;
            } else {
                connectionInfo = null;
            }
            if (connectionInfo == null) {
                bssid = null;
            } else {
                bssid = connectionInfo.getBSSID();
            }
            if (scanResults == null) {
                size = 0;
            } else {
                size = scanResults.size();
            }
            arrayList = new ArrayList(size + (connectionInfo == null ? 0 : 1));
            if (!C20345U2.m131423b(scanResults)) {
                while (r0.hasNext()) {
                    if (scanResult == null) {
                    }
                }
            } else if (connectionInfo != null) {
                if (bssid == null) {
                    strReplace = null;
                } else {
                    strReplace = bssid.toUpperCase(Locale.US).replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "");
                }
                String ssid2 = connectionInfo.getSSID();
                arrayList.add(new C20470Z2(strReplace, ssid2 != null ? ssid2.replace("\"", "") : null, true, connectionInfo.getRssi(), 0L));
            }
            return Collections.unmodifiableList(arrayList);
        }
        z3 = z2 && c20262Qi.m131054f().f148682q;
        if (z3) {
            scanResults = null;
        } else {
            scanResults = null;
        }
        synchronized (this) {
            synchronized (this) {
                c20262Qi2 = this.f147063g;
                if (c20262Qi2 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z5) {
                    connectionInfo = null;
                } else {
                    connectionInfo = null;
                }
                if (connectionInfo == null) {
                    bssid = null;
                } else {
                    bssid = connectionInfo.getBSSID();
                }
                if (scanResults == null) {
                    size = 0;
                } else {
                    size = scanResults.size();
                }
                arrayList = new ArrayList(size + (connectionInfo == null ? 0 : 1));
                if (!C20345U2.m131423b(scanResults)) {
                    while (r0.hasNext()) {
                        if (scanResult == null) {
                        }
                    }
                } else if (connectionInfo != null) {
                    if (bssid == null) {
                        strReplace = null;
                    } else {
                        strReplace = bssid.toUpperCase(Locale.US).replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "");
                    }
                    String ssid3 = connectionInfo.getSSID();
                    arrayList.add(new C20470Z2(strReplace, ssid3 != null ? ssid3.replace("\"", "") : null, true, connectionInfo.getRssi(), 0L));
                }
                return Collections.unmodifiableList(arrayList);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20552c3 m131848a() {
        return this.f147066j;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public void m131849a(@NonNull C20262Qi c20262Qi) {
        this.f147063g = c20262Qi;
        this.f147060d.m132576a(c20262Qi);
        this.f147059c.m132113a(this.f147060d.m132575a());
        if (c20262Qi.m131052d() != null) {
            C20552c3 c20552c3 = this.f147066j;
            C20919pi c20919piM131052d = c20262Qi.m131052d();
            c20552c3.f145922a.m130854a(c20919piM131052d.f148469b, c20552c3.mo130976a(c20919piM131052d));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m131850a(boolean z2) {
        this.f147060d.m132577a(z2);
        this.f147059c.m132113a(this.f147060d.m132575a());
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public synchronized boolean m131851a(@NonNull CountDownLatch countDownLatch, @NonNull AbstractC20577d0 abstractC20577d0) {
        Boolean boolValueOf;
        try {
            if (!this.f147065i.mo131607a(this.f147057a)) {
                return false;
            }
            if (this.f147062f == null) {
                this.f147062f = new C20496a3(this, abstractC20577d0, countDownLatch);
            }
            this.f147067k.m131915a(this.f147062f);
            WifiManager wifiManager = this.f147058b;
            if (wifiManager != null) {
                try {
                    boolValueOf = Boolean.valueOf(wifiManager.startScan());
                } catch (Throwable unused) {
                    boolValueOf = null;
                }
            } else {
                boolValueOf = null;
            }
            return Boolean.TRUE.equals(boolValueOf);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized List<C20470Z2> m131852b() {
        Boolean boolValueOf;
        boolean zBooleanValue;
        if (this.f147059c.m132116c(this.f147057a)) {
            WifiManager wifiManager = this.f147058b;
            Boolean bool = Boolean.FALSE;
            if (wifiManager != null) {
                try {
                    boolValueOf = Boolean.valueOf(wifiManager.isWifiEnabled());
                } catch (Throwable unused) {
                    boolValueOf = null;
                }
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                bool = boolValueOf;
            }
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return m131847c();
        }
        return Collections.emptyList();
    }
}
