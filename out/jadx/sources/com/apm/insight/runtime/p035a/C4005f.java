package com.apm.insight.runtime.p035a;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.Header;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.runtime.a.f */
/* JADX INFO: loaded from: classes5.dex */
public class C4005f {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C4005f f52360a;

    /* JADX INFO: renamed from: b */
    private Context f52361b;

    /* JADX INFO: renamed from: c */
    private Map<CrashType, AbstractC4002c> f52362c = new HashMap();

    /* JADX INFO: renamed from: d */
    private C4001b f52363d;

    /* JADX INFO: renamed from: e */
    private C4003d f52364e;

    /* JADX INFO: renamed from: com.apm.insight.runtime.a.f$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f52365a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f52365a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52365a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52365a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f52365a[CrashType.ANR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f52365a[CrashType.DART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f52365a[CrashType.CUSTOM_JAVA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f52365a[CrashType.BLOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f52365a[CrashType.ENSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private C4005f(@NonNull Context context) {
        this.f52361b = context;
        try {
            this.f52363d = C4001b.m45249d();
            this.f52364e = new C4003d(this.f52361b);
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private AbstractC4002c m45297a(CrashType crashType) {
        AbstractC4002c c4009j = this.f52362c.get(crashType);
        if (c4009j != null) {
            return c4009j;
        }
        switch (AnonymousClass1.f52365a[crashType.ordinal()]) {
            case 1:
                c4009j = new C4009j(this.f52361b, this.f52363d, this.f52364e);
                break;
            case 2:
                c4009j = new C4010k(this.f52361b, this.f52363d, this.f52364e);
                break;
            case 3:
                c4009j = new C4011l(this.f52361b, this.f52363d, this.f52364e);
                break;
            case 4:
                c4009j = new C4000a(this.f52361b, this.f52363d, this.f52364e);
                break;
            case 5:
                c4009j = new C4007h(this.f52361b, this.f52363d, this.f52364e);
                break;
            case 6:
                c4009j = new C4006g(this.f52361b, this.f52363d, this.f52364e);
                break;
            case 7:
                c4009j = new C4004e(this.f52361b, this.f52363d, this.f52364e);
                break;
            case 8:
                c4009j = new C4008i(this.f52361b, this.f52363d, this.f52364e);
                break;
        }
        if (c4009j != null) {
            this.f52362c.put(crashType, c4009j);
        }
        return c4009j;
    }

    /* JADX INFO: renamed from: a */
    public static C4005f m45298a() {
        if (f52360a == null) {
            Context contextM44756g = C3944i.m44756g();
            if (contextM44756g == null) {
                throw new IllegalArgumentException("NpthBus not init");
            }
            f52360a = new C4005f(contextM44756g);
        }
        return f52360a;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m45299a(CrashType crashType, C3926a c3926a) {
        AbstractC4002c abstractC4002cM45297a;
        return (crashType == null || (abstractC4002cM45297a = m45297a(crashType)) == null) ? c3926a : abstractC4002cM45297a.m45282a(c3926a, null, false);
    }

    /* JADX INFO: renamed from: a */
    public C3926a m45300a(CrashType crashType, C3926a c3926a, @Nullable AbstractC4002c.a aVar, boolean z2) {
        AbstractC4002c abstractC4002cM45297a;
        return (crashType == null || (abstractC4002cM45297a = m45297a(crashType)) == null) ? c3926a : abstractC4002cM45297a.m45282a(c3926a, aVar, z2);
    }

    /* JADX INFO: renamed from: a */
    public C3926a m45301a(List<C3926a> list, JSONArray jSONArray) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C3926a c3926a = new C3926a();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<C3926a> it = list.iterator();
        while (it.hasNext()) {
            jSONArray2.put(it.next().m44613h());
        }
        c3926a.m44599a("data", (Object) jSONArray2);
        c3926a.m44599a("all_data", (Object) jSONArray);
        Header headerM44555a = Header.m44555a(this.f52361b);
        Header.m44557a(headerM44555a);
        headerM44555a.m44575c();
        headerM44555a.m44576d();
        headerM44555a.m44577e();
        Header.m44560b(headerM44555a);
        c3926a.m44592a(headerM44555a);
        return c3926a;
    }
}
