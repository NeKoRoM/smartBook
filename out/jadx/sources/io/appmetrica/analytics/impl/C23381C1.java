package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.json.C14128u3;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashServiceConfig;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashServiceModule;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.C1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23381C1 implements InterfaceC24330o1, InterfaceC24199j0 {

    /* JADX INFO: renamed from: a */
    public boolean f163020a;

    /* JADX INFO: renamed from: b */
    public final Context f163021b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC24304n1 f163022c;

    /* JADX INFO: renamed from: d */
    public final C24359p4 f163023d;

    /* JADX INFO: renamed from: e */
    public final C23623M1 f163024e;

    /* JADX INFO: renamed from: f */
    public C24319ng f163025f;

    /* JADX INFO: renamed from: g */
    public final C23994ba f163026g;

    /* JADX INFO: renamed from: h */
    public final C24290md f163027h;

    /* JADX INFO: renamed from: i */
    public final C24147h2 f163028i;

    /* JADX INFO: renamed from: j */
    public final ICommonExecutor f163029j;

    /* JADX INFO: renamed from: k */
    public final C23406D1 f163030k;

    /* JADX INFO: renamed from: l */
    public final C23331A1 f163031l;

    /* JADX INFO: renamed from: m */
    public final C24579xg f163032m;

    /* JADX INFO: renamed from: n */
    public C24151h6 f163033n;

    @MainThread
    public C23381C1(@NonNull Context context, @NonNull InterfaceC24304n1 interfaceC24304n1) {
        this(context, interfaceC24304n1, new C24282m5(context));
    }

    public C23381C1(Context context, InterfaceC24304n1 interfaceC24304n1, C24282m5 c24282m5) {
        this(context, interfaceC24304n1, new C24359p4(context, c24282m5), new C23623M1(), C23994ba.f164417d, C24235ka.m145367h().m145372c(), C24235ka.m145367h().m145389u().m145897e(), new C23406D1());
    }

    public C23381C1(Context context, InterfaceC24304n1 interfaceC24304n1, C24359p4 c24359p4, C23623M1 c23623m1, C23994ba c23994ba, C24147h2 c24147h2, IHandlerExecutor iHandlerExecutor, C23406D1 c23406d1) {
        this.f163020a = false;
        this.f163031l = new C23331A1(this);
        this.f163021b = context;
        this.f163022c = interfaceC24304n1;
        this.f163023d = c24359p4;
        this.f163024e = c23623m1;
        this.f163026g = c23994ba;
        this.f163028i = c24147h2;
        this.f163029j = iHandlerExecutor;
        this.f163030k = c23406d1;
        this.f163027h = C24235ka.m145367h().m145383o();
        this.f163032m = new C24579xg();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo143999a(Intent intent) {
        C23623M1 c23623m1 = this.f163024e;
        if (intent == null) {
            c23623m1.getClass();
            return;
        }
        c23623m1.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            c23623m1.f163552a.m145459a(action, Integer.valueOf(C23623M1.m144357a(intent)));
        }
        for (Map.Entry entry : c23623m1.f163553b.entrySet()) {
            if (((InterfaceC23575K1) entry.getValue()).mo144205a(intent)) {
                ((InterfaceC23599L1) entry.getKey()).mo143969a(intent);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo144000a(Intent intent, int i3) {
        m144006b(intent, i3);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo144001a(Intent intent, int i3, int i4) {
        m144006b(intent, i4);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m144002a(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        C23794T5.m144592b(bundle);
        C24319ng c24319ng = this.f163025f;
        C23794T5 c23794t5M144592b = C23794T5.m144592b(bundle);
        c24319ng.getClass();
        if (c23794t5M144592b.m144619m()) {
            return;
        }
        c24319ng.f165423b.execute(new RunnableC23470Fg(c24319ng.f165422a, c23794t5M144592b, bundle, c24319ng.f165424c));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    /* JADX INFO: renamed from: a */
    public final void mo144003a(@NonNull InterfaceC24304n1 interfaceC24304n1) {
        this.f163022c = interfaceC24304n1;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m144004a(@NonNull File file) {
        C24319ng c24319ng = this.f163025f;
        c24319ng.getClass();
        C24156hb c24156hb = new C24156hb();
        c24319ng.f165423b.execute(new RunnableC24187if(file, c24156hb, c24156hb, new C24215jg(c24319ng)));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public final void mo144005b(Intent intent) {
        this.f163024e.m144370e(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if ("io.appmetrica.analytics.IAppMetricaService".equals(action) && data != null && data.getPath().equals("/client")) {
                int i3 = Integer.parseInt(data.getQueryParameter("pid"));
                this.f163023d.m145656a(i3, encodedAuthority, data.getQueryParameter("psid"));
                this.f163028i.m145231a(i3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144006b(Intent intent, int i3) {
        Bundle extras;
        C23912Y3 c23912y3M144769a;
        if (intent != null) {
            intent.getExtras().setClassLoader(CounterConfiguration.class.getClassLoader());
            if (intent.getData() != null && (c23912y3M144769a = C23912Y3.m144769a(this.f163021b, (extras = intent.getExtras()))) != null) {
                C23794T5 c23794t5M144592b = C23794T5.m144592b(extras);
                if (!(c23794t5M144592b.m144618l() | c23794t5M144592b.m144619m())) {
                    try {
                        C24319ng c24319ng = this.f163025f;
                        C24068e4 c24068e4M145054a = C24068e4.m145054a(c23912y3M144769a);
                        C23409D4 c23409d4 = new C23409D4(c23912y3M144769a);
                        c24319ng.f165424c.m145655a(c24068e4M145054a, c23409d4).mo144237a(c23794t5M144592b, c23409d4);
                        c24319ng.f165424c.m145656a(c24068e4M145054a.f164639c.intValue(), c24068e4M145054a.f164638b, c24068e4M145054a.f164640d);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        ((C24252l1) this.f163022c).f165244a.stopSelfResult(i3);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    /* JADX INFO: renamed from: c */
    public final void mo144007c(Intent intent) {
        C23623M1 c23623m1 = this.f163024e;
        if (intent == null) {
            c23623m1.getClass();
            return;
        }
        c23623m1.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            c23623m1.f163552a.m145459a(action, Integer.valueOf(C23623M1.m144357a(intent)));
        }
        for (Map.Entry entry : c23623m1.f163553b.entrySet()) {
            if (((InterfaceC23575K1) entry.getValue()).mo144205a(intent)) {
                ((InterfaceC23599L1) entry.getKey()).mo143969a(intent);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        C24235ka.f165164C.m145387s().m145887a(configuration);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    public final void onCreate() {
        if (this.f163020a) {
            C24235ka.f165164C.m145387s().m145887a(this.f163021b.getResources().getConfiguration());
        } else {
            this.f163026g.m144919b(this.f163021b);
            C24235ka c24235ka = C24235ka.f165164C;
            synchronized (c24235ka) {
                c24235ka.f165166B.initAsync();
                c24235ka.f165187u.m145333b(c24235ka.f165167a);
                c24235ka.f165187u.m145332a(new C24114fn(c24235ka.f165166B));
                NetworkServiceLocator.init();
                c24235ka.m145377i().m145991a(c24235ka.f165183q);
                c24235ka.m145369B();
            }
            AbstractC24218jj.f165113a.m145411e();
            C24193il c24193il = C24235ka.f165164C.f165187u;
            C24139gl c24139glM145331a = c24193il.m145331a();
            C24139gl c24139glM145331a2 = c24193il.m145331a();
            C23349Aj c23349AjM145381m = C24235ka.f165164C.m145381m();
            c23349AjM145381m.m143957a(new C24322nj(new C23586Kc(this.f163024e)), c24139glM145331a2);
            c24193il.m145332a(c23349AjM145381m);
            ((C23375Bk) C24235ka.f165164C.m145392x()).getClass();
            C23623M1 c23623m1 = this.f163024e;
            c23623m1.f163553b.put(new C23356B1(this), new C23527I1(c23623m1));
            C24235ka.f165164C.m145378j().init();
            C23764S c23764sM145390v = C24235ka.f165164C.m145390v();
            Context context = this.f163021b;
            c23764sM145390v.f163805c = c24139glM145331a;
            c23764sM145390v.mo144545b(context);
            C23406D1 c23406d1 = this.f163030k;
            Context context2 = this.f163021b;
            C24359p4 c24359p4 = this.f163023d;
            c23406d1.getClass();
            this.f163025f = new C24319ng(context2, c24359p4, C24235ka.f165164C.f165170d.m145897e(), new C23894X9());
            AppMetrica.getReporter(this.f163021b, "20799a27-fa80-4b36-b2db-0f8141f24180");
            File crashesDirectory = FileUtils.getCrashesDirectory(this.f163021b);
            if (crashesDirectory != null) {
                C23406D1 c23406d2 = this.f163030k;
                C23331A1 c23331a1 = this.f163031l;
                c23406d2.getClass();
                this.f163033n = new C24151h6(new FileObserverC24178i6(crashesDirectory, c23331a1, new C23894X9()), crashesDirectory, new C24205j6());
                this.f163029j.execute(new RunnableC24214jf(crashesDirectory, this.f163031l, C23870W9.m144695a(this.f163021b)));
                C24151h6 c24151h6 = this.f163033n;
                C24205j6 c24205j6 = c24151h6.f164959c;
                File file = c24151h6.f164958b;
                c24205j6.getClass();
                if (file != null) {
                    if (!file.exists()) {
                        file.mkdir();
                    } else if (!file.isDirectory() && file.delete()) {
                        file.mkdir();
                    }
                }
                c24151h6.f164957a.startWatching();
            }
            C24290md c24290md = this.f163027h;
            Context context3 = this.f163021b;
            C24319ng c24319ng = this.f163025f;
            c24290md.getClass();
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context3);
            C24238kd c24238kd = null;
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                c24290md.f165328a.init(context3, new NativeCrashServiceConfig(absolutePath));
                C24238kd c24238kd2 = new C24238kd(c24319ng, new C24264ld(c24290md));
                c24290md.f165329b = c24238kd2;
                c24238kd2.m145399a(c24290md.f165328a.getAllCrashes());
                NativeCrashServiceModule nativeCrashServiceModule = c24290md.f165328a;
                C24238kd c24238kd3 = c24290md.f165329b;
                if (c24238kd3 == null) {
                    Intrinsics.m151734B(C14128u3.f103865h);
                } else {
                    c24238kd = c24238kd3;
                }
                nativeCrashServiceModule.setDefaultCrashHandler(c24238kd);
            }
            new RunnableC23627M5(CollectionsKt.m151033e(new RunnableC24449sg())).run();
            this.f163020a = true;
        }
        C24235ka.f165164C.m145377i().m145990a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @MainThread
    public final void onDestroy() {
        C24626zb c24626zbM145377i = C24235ka.f165164C.m145377i();
        synchronized (c24626zbM145377i) {
            Iterator it = c24626zbM145377i.f166062c.iterator();
            while (it.hasNext()) {
                ((InterfaceC24530vj) it.next()).onDestroy();
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    public final void pauseUserSession(@NonNull Bundle bundle) {
        C23755Re c23755Re;
        bundle.setClassLoader(C23755Re.class.getClassLoader());
        String str = C23755Re.f163792c;
        try {
            c23755Re = (C23755Re) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            c23755Re = null;
        }
        Integer asInteger = c23755Re != null ? c23755Re.f163793a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.f163028i.m145232b(asInteger.intValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    public final void reportData(int i3, Bundle bundle) {
        this.f163032m.getClass();
        List listN = (List) C24235ka.f165164C.f165188v.f165534a.get(Integer.valueOf(i3));
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        if (listN.isEmpty()) {
            return;
        }
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            ((InterfaceC24348oj) it.next()).reportData(i3, bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24330o1
    @WorkerThread
    public final void resumeUserSession(@NonNull Bundle bundle) {
        C23755Re c23755Re;
        bundle.setClassLoader(C23755Re.class.getClassLoader());
        String str = C23755Re.f163792c;
        try {
            c23755Re = (C23755Re) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            c23755Re = null;
        }
        Integer asInteger = c23755Re != null ? c23755Re.f163793a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.f163028i.m145233c(asInteger.intValue());
        }
    }
}
