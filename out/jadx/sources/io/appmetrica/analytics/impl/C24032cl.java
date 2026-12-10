package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cl */
/* JADX INFO: loaded from: classes.dex */
public final class C24032cl extends C23746R5 {

    /* JADX INFO: renamed from: d */
    public List f164546d;

    /* JADX INFO: renamed from: e */
    public List f164547e;

    /* JADX INFO: renamed from: f */
    public String f164548f;

    /* JADX INFO: renamed from: g */
    public String f164549g;

    /* JADX INFO: renamed from: h */
    public Map f164550h;

    /* JADX INFO: renamed from: i */
    public C23529I3 f164551i;

    /* JADX INFO: renamed from: j */
    public List f164552j;

    /* JADX INFO: renamed from: k */
    public boolean f164553k;

    /* JADX INFO: renamed from: l */
    public boolean f164554l;

    /* JADX INFO: renamed from: m */
    public String f164555m;

    /* JADX INFO: renamed from: n */
    public long f164556n;

    /* JADX INFO: renamed from: o */
    public final C23395Cf f164557o;

    /* JADX INFO: renamed from: p */
    public final C23461F7 f164558p;

    public C24032cl() {
        this(C24235ka.m145367h().m145386r(), new C23461F7());
    }

    public C24032cl(C23395Cf c23395Cf, C23461F7 c23461f7) {
        this.f164551i = new C23529I3(null, EnumC23701P7.f163702c);
        this.f164556n = 0L;
        this.f164557o = c23395Cf;
        this.f164558p = c23461f7;
    }

    /* JADX INFO: renamed from: a */
    public final long m144993a(long j3) {
        if (this.f164556n == 0) {
            this.f164556n = j3;
        }
        return this.f164556n;
    }

    /* JADX INFO: renamed from: a */
    public final void m144994a(String str) {
        this.f164555m = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m144995a(@Nullable List<String> list) {
        this.f164552j = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m144996a(boolean z2) {
        this.f164553k = z2;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final C23529I3 m144997c() {
        return this.f164551i;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Map<String, String> m144998d() {
        return this.f164550h;
    }

    /* JADX INFO: renamed from: e */
    public final String m144999e() {
        return this.f164555m;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m145000f() {
        return this.f164548f;
    }

    /* JADX INFO: renamed from: g */
    public final long m145001g() {
        return this.f164556n;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final String m145002h() {
        return this.f164549g;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final List<String> m145003i() {
        return this.f164552j;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final C23395Cf m145004j() {
        return this.f164557o;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0055, please report this as an issue */
    /* JADX INFO: renamed from: k */
    public final List<String> m145005k() {
        String[] strArr;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!AbstractC24168hn.m145266a((Collection) this.f164546d)) {
            linkedHashSet.addAll(this.f164546d);
        }
        if (!AbstractC24168hn.m145266a((Collection) this.f164547e)) {
            linkedHashSet.addAll(this.f164547e);
        }
        String[] strArr2 = (String[]) this.f164558p.f163222a.m144567a();
        if (strArr2 != null) {
            arrayList = new ArrayList();
            for (String str : strArr2) {
                if (str == null || StringsKt.m158041n0(str)) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList == null) {
                strArr = BuildConfig.DEFAULT_HOSTS;
                arrayList = new ArrayList();
                for (String str2 : strArr) {
                    if (str2 != null || StringsKt.m158041n0(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
            }
        } else {
            strArr = BuildConfig.DEFAULT_HOSTS;
            arrayList = new ArrayList();
            while (i < r5) {
                if (str2 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
        }
        linkedHashSet.addAll(arrayList);
        return new ArrayList(linkedHashSet);
    }

    /* JADX INFO: renamed from: l */
    public final List<String> m145006l() {
        return this.f164547e;
    }

    /* JADX INFO: renamed from: m */
    public final List<String> m145007m() {
        return this.f164546d;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final boolean m145008n() {
        return this.f164553k;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m145009o() {
        return this.f164554l;
    }

    @Override // io.appmetrica.analytics.impl.C23746R5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public final String toString() {
        return "StartupRequestConfig{mStartupHostsFromStartup=" + this.f164546d + ", mStartupHostsFromClient=" + this.f164547e + ", mDistributionReferrer='" + this.f164548f + "', mInstallReferrerSource='" + this.f164549g + "', mClidsFromClient=" + this.f164550h + ", mNewCustomHosts=" + this.f164552j + ", mHasNewCustomHosts=" + this.f164553k + ", mSuccessfulStartup=" + this.f164554l + ", mCountryInit='" + this.f164555m + "', mFirstStartupTime=" + this.f164556n + "} " + super.toString();
    }
}
