package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class CrashlyticsReportDataCapture {

    /* JADX INFO: renamed from: g */
    private static final Map f89229g;

    /* JADX INFO: renamed from: h */
    static final String f89230h;

    /* JADX INFO: renamed from: a */
    private final Context f89231a;

    /* JADX INFO: renamed from: b */
    private final IdManager f89232b;

    /* JADX INFO: renamed from: c */
    private final AppData f89233c;

    /* JADX INFO: renamed from: d */
    private final StackTraceTrimmingStrategy f89234d;

    /* JADX INFO: renamed from: e */
    private final SettingsProvider f89235e;

    /* JADX INFO: renamed from: f */
    private final ProcessDetailsProvider f89236f = ProcessDetailsProvider.f89115a;

    static {
        HashMap map = new HashMap();
        f89229g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f89230h = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.2.1");
    }

    public CrashlyticsReportDataCapture(Context context, IdManager idManager, AppData appData, StackTraceTrimmingStrategy stackTraceTrimmingStrategy, SettingsProvider settingsProvider) {
        this.f89231a = context;
        this.f89232b = idManager;
        this.f89233c = appData;
        this.f89234d = stackTraceTrimmingStrategy;
        this.f89235e = settingsProvider;
    }

    /* JADX INFO: renamed from: A */
    private CrashlyticsReport.Session.Event.Application.ProcessDetails m82885A(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        return this.f89236f.m82714a(applicationExitInfo.mo83194e(), applicationExitInfo.mo83193d(), applicationExitInfo.mo83192c());
    }

    /* JADX INFO: renamed from: a */
    private CrashlyticsReport.ApplicationExitInfo m82886a(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        List listUnmodifiableList;
        if (!this.f89235e.mo83654a().f89879b.f89888c || this.f89233c.f89132c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (BuildIdInfo buildIdInfo : this.f89233c.f89132c) {
                arrayList.add(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.m83463a().mo83216d(buildIdInfo.m82740c()).mo83214b(buildIdInfo.m82738a()).mo83215c(buildIdInfo.m82739b()).mo83213a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return CrashlyticsReport.ApplicationExitInfo.m83462a().mo83202c(applicationExitInfo.mo83192c()).mo83204e(applicationExitInfo.mo83194e()).mo83206g(applicationExitInfo.mo83196g()).mo83208i(applicationExitInfo.mo83198i()).mo83203d(applicationExitInfo.mo83193d()).mo83205f(applicationExitInfo.mo83195f()).mo83207h(applicationExitInfo.mo83197h()).mo83209j(applicationExitInfo.mo83199j()).mo83201b(listUnmodifiableList).mo83200a();
    }

    /* JADX INFO: renamed from: b */
    private CrashlyticsReport.Builder m82887b() {
        return CrashlyticsReport.m83454b().mo83189l("19.2.1").mo83185h(this.f89233c.f89130a).mo83186i(this.f89232b.mo82944a().mo82729c()).mo83184g(this.f89232b.mo82944a().mo82731e()).mo83183f(this.f89232b.mo82944a().mo82730d()).mo83181d(this.f89233c.f89135f).mo83182e(this.f89233c.f89136g).mo83188k(4);
    }

    /* JADX INFO: renamed from: f */
    private static long m82888f(long j3) {
        if (j3 > 0) {
            return j3;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: g */
    private static int m82889g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f89229g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: h */
    private CrashlyticsReport.Session.Event.Application.Execution.BinaryImage m82890h() {
        return CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.m83478a().mo83338b(0L).mo83340d(0L).mo83339c(this.f89233c.f89134e).mo83341e(this.f89233c.f89131b).mo83337a();
    }

    /* JADX INFO: renamed from: i */
    private List m82891i() {
        return Collections.singletonList(m82890h());
    }

    /* JADX INFO: renamed from: j */
    private CrashlyticsReport.Session.Event.Application m82892j(int i3, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        return CrashlyticsReport.Session.Event.Application.m83476a().mo83316c(Boolean.valueOf(applicationExitInfo.mo83192c() != 100)).mo83317d(m82885A(applicationExitInfo)).mo83321h(i3).mo83319f(m82897o(applicationExitInfo)).mo83314a();
    }

    /* JADX INFO: renamed from: k */
    private CrashlyticsReport.Session.Event.Application m82893k(int i3, TrimmedThrowableData trimmedThrowableData, Thread thread, int i4, int i5, boolean z2) {
        Boolean boolValueOf;
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetailsM82717e = this.f89236f.m82717e(this.f89231a);
        if (processDetailsM82717e.mo83378b() > 0) {
            boolValueOf = Boolean.valueOf(processDetailsM82717e.mo83378b() != 100);
        } else {
            boolValueOf = null;
        }
        return CrashlyticsReport.Session.Event.Application.m83476a().mo83316c(boolValueOf).mo83317d(processDetailsM82717e).mo83315b(this.f89236f.m82716d(this.f89231a)).mo83321h(i3).mo83319f(m82898p(trimmedThrowableData, thread, i4, i5, z2)).mo83314a();
    }

    /* JADX INFO: renamed from: l */
    private CrashlyticsReport.Session.Event.Device m82894l(int i3) {
        BatteryState batteryStateM82733a = BatteryState.m82733a(this.f89231a);
        Float fM82736b = batteryStateM82733a.m82736b();
        Double dValueOf = fM82736b != null ? Double.valueOf(fM82736b.doubleValue()) : null;
        int iM82737c = batteryStateM82733a.m82737c();
        boolean zM82765n = CommonUtils.m82765n(this.f89231a);
        return CrashlyticsReport.Session.Event.Device.m83486a().mo83394b(dValueOf).mo83395c(iM82737c).mo83398f(zM82765n).mo83397e(i3).mo83399g(m82888f(CommonUtils.m82753b(this.f89231a) - CommonUtils.m82752a(this.f89231a))).mo83396d(CommonUtils.m82754c(Environment.getDataDirectory().getPath())).mo83393a();
    }

    /* JADX INFO: renamed from: m */
    private CrashlyticsReport.Session.Event.Application.Execution.Exception m82895m(TrimmedThrowableData trimmedThrowableData, int i3, int i4) {
        return m82896n(trimmedThrowableData, i3, i4, 0);
    }

    /* JADX INFO: renamed from: n */
    private CrashlyticsReport.Session.Event.Application.Execution.Exception m82896n(TrimmedThrowableData trimmedThrowableData, int i3, int i4, int i5) {
        String str = trimmedThrowableData.f89923b;
        String str2 = trimmedThrowableData.f89922a;
        StackTraceElement[] stackTraceElementArr = trimmedThrowableData.f89924c;
        int i6 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        TrimmedThrowableData trimmedThrowableData2 = trimmedThrowableData.f89925d;
        if (i5 >= i4) {
            TrimmedThrowableData trimmedThrowableData3 = trimmedThrowableData2;
            while (trimmedThrowableData3 != null) {
                trimmedThrowableData3 = trimmedThrowableData3.f89925d;
                i6++;
            }
        }
        CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder builderMo83350d = CrashlyticsReport.Session.Event.Application.Execution.Exception.m83481a().mo83352f(str).mo83351e(str2).mo83349c(m82900r(stackTraceElementArr, i3)).mo83350d(i6);
        if (trimmedThrowableData2 != null && i6 == 0) {
            builderMo83350d.mo83348b(m82896n(trimmedThrowableData2, i3, i4, i5 + 1));
        }
        return builderMo83350d.mo83347a();
    }

    /* JADX INFO: renamed from: o */
    private CrashlyticsReport.Session.Event.Application.Execution m82897o(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        return CrashlyticsReport.Session.Event.Application.Execution.m83477a().mo83328b(applicationExitInfo).mo83331e(m82905w()).mo83329c(m82891i()).mo83327a();
    }

    /* JADX INFO: renamed from: p */
    private CrashlyticsReport.Session.Event.Application.Execution m82898p(TrimmedThrowableData trimmedThrowableData, Thread thread, int i3, int i4, boolean z2) {
        return CrashlyticsReport.Session.Event.Application.Execution.m83477a().mo83332f(m82908z(trimmedThrowableData, thread, i3, z2)).mo83330d(m82895m(trimmedThrowableData, i3, i4)).mo83331e(m82905w()).mo83329c(m82891i()).mo83327a();
    }

    /* JADX INFO: renamed from: q */
    private CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame m82899q(StackTraceElement stackTraceElement, CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder builder) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return builder.mo83376e(jMax).mo83377f(str).mo83373b(fileName).mo83375d(lineNumber).mo83372a();
    }

    /* JADX INFO: renamed from: r */
    private List m82900r(StackTraceElement[] stackTraceElementArr, int i3) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(m82899q(stackTraceElement, CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.m83484a().mo83374c(i3)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: s */
    private CrashlyticsReport.Session.Application m82901s() {
        return CrashlyticsReport.Session.Application.m83472a().mo83269e(this.f89232b.m82946f()).mo83271g(this.f89233c.f89135f).mo83268d(this.f89233c.f89136g).mo83270f(this.f89232b.mo82944a().mo82729c()).mo83266b(this.f89233c.f89137h.m82696d()).mo83267c(this.f89233c.f89137h.m82697e()).mo83265a();
    }

    /* JADX INFO: renamed from: t */
    private CrashlyticsReport.Session m82902t(String str, long j3) {
        return CrashlyticsReport.Session.m83467a().mo83256m(j3).mo83254j(str).mo83252h(f89230h).mo83246b(m82901s()).mo83255l(m82904v()).mo83249e(m82903u()).mo83253i(3).mo83245a();
    }

    /* JADX INFO: renamed from: u */
    private CrashlyticsReport.Session.Device m82903u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iM82889g = m82889g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jM82753b = CommonUtils.m82753b(this.f89231a);
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zM82774w = CommonUtils.m82774w();
        int iM82763l = CommonUtils.m82763l();
        String str = Build.MANUFACTURER;
        return CrashlyticsReport.Session.Device.m83474a().mo83283b(iM82889g).mo83287f(Build.MODEL).mo83284c(iAvailableProcessors).mo83289h(jM82753b).mo83285d(blockCount).mo83290i(zM82774w).mo83291j(iM82763l).mo83286e(str).mo83288g(Build.PRODUCT).mo83282a();
    }

    /* JADX INFO: renamed from: v */
    private CrashlyticsReport.Session.OperatingSystem m82904v() {
        return CrashlyticsReport.Session.OperatingSystem.m83491a().mo83427d(3).mo83428e(Build.VERSION.RELEASE).mo83425b(Build.VERSION.CODENAME).mo83426c(CommonUtils.m82775x()).mo83424a();
    }

    /* JADX INFO: renamed from: w */
    private CrashlyticsReport.Session.Event.Application.Execution.Signal m82905w() {
        return CrashlyticsReport.Session.Event.Application.Execution.Signal.m83482a().mo83359d("0").mo83358c("0").mo83357b(0L).mo83356a();
    }

    /* JADX INFO: renamed from: x */
    private CrashlyticsReport.Session.Event.Application.Execution.Thread m82906x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return m82907y(thread, stackTraceElementArr, 0);
    }

    /* JADX INFO: renamed from: y */
    private CrashlyticsReport.Session.Event.Application.Execution.Thread m82907y(Thread thread, StackTraceElement[] stackTraceElementArr, int i3) {
        return CrashlyticsReport.Session.Event.Application.Execution.Thread.m83483a().mo83366d(thread.getName()).mo83365c(i3).mo83364b(m82900r(stackTraceElementArr, i3)).mo83363a();
    }

    /* JADX INFO: renamed from: z */
    private List m82908z(TrimmedThrowableData trimmedThrowableData, Thread thread, int i3, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m82907y(thread, trimmedThrowableData.f89924c, i3));
        if (z2) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(m82906x(key, this.f89234d.mo83667a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public CrashlyticsReport.Session.Event m82909c(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        int i3 = this.f89231a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.Session.Event.m83475a().mo83305g("anr").mo83304f(applicationExitInfo.mo83198i()).mo83300b(m82892j(i3, m82886a(applicationExitInfo))).mo83301c(m82894l(i3)).mo83299a();
    }

    /* JADX INFO: renamed from: d */
    public CrashlyticsReport.Session.Event m82910d(Throwable th, Thread thread, String str, long j3, int i3, int i4, boolean z2) {
        int i5 = this.f89231a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.Session.Event.m83475a().mo83305g(str).mo83304f(j3).mo83300b(m82893k(i5, TrimmedThrowableData.m83670a(th, this.f89234d), thread, i3, i4, z2)).mo83301c(m82894l(i5)).mo83299a();
    }

    /* JADX INFO: renamed from: e */
    public CrashlyticsReport m82911e(String str, long j3) {
        return m82887b().mo83190m(m82902t(str, j3)).mo83178a();
    }
}
