package com.json;

import android.os.Handler;
import com.json.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ra */
/* JADX INFO: loaded from: classes14.dex */
public class C13979ra implements InterfaceC13395de {

    /* JADX INFO: renamed from: e */
    private static final int f102836e = 5;

    /* JADX INFO: renamed from: f */
    private static C13979ra f102837f;

    /* JADX INFO: renamed from: a */
    private HandlerC13942qa f102838a;

    /* JADX INFO: renamed from: b */
    private final JSONObject f102839b;

    /* JADX INFO: renamed from: c */
    private Thread f102840c;

    /* JADX INFO: renamed from: d */
    private final String f102841d;

    private C13979ra(String str, C14176ve c14176ve, JSONObject jSONObject) {
        this.f102841d = str;
        this.f102838a = new HandlerC13942qa(c14176ve.m98653a());
        this.f102839b = jSONObject;
        IronSourceStorageUtils.deleteFolder(m97706b());
        IronSourceStorageUtils.makeDir(m97706b());
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13979ra m97704a(String str, C14176ve c14176ve, JSONObject jSONObject) {
        try {
            if (f102837f == null) {
                f102837f = new C13979ra(str, c14176ve, jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f102837f;
    }

    /* JADX INFO: renamed from: a */
    private Thread m97705a(C13868oa c13868oa, Handler handler) {
        return new Thread(new RunnableC13490fs(c13868oa, handler));
    }

    /* JADX INFO: renamed from: b */
    private String m97706b() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.f102841d, C14244x8.f104551D);
    }

    /* JADX INFO: renamed from: b */
    private Thread m97707b(C14325zf c14325zf, String str, int i3, int i4, Handler handler) {
        if (i3 <= 0) {
            i3 = this.f102839b.optInt("connectionTimeout", 5);
        }
        if (i4 <= 0) {
            i4 = this.f102839b.optInt("readTimeout", 5);
        }
        boolean zOptBoolean = this.f102839b.optBoolean(C14244x8.f104555H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return m97705a(new C13868oa(c14325zf, str, (int) timeUnit.toMillis(i3), (int) timeUnit.toMillis(i4), zOptBoolean, m97706b()), handler);
    }

    /* JADX INFO: renamed from: a */
    public String m97708a() {
        return this.f102841d;
    }

    @Override // com.json.InterfaceC13395de
    /* JADX INFO: renamed from: a */
    public void mo94219a(InterfaceC13559hn interfaceC13559hn) {
        this.f102838a.m97595a(interfaceC13559hn);
    }

    @Override // com.json.InterfaceC13395de
    /* JADX INFO: renamed from: a */
    public void mo94220a(C14325zf c14325zf, String str) {
        int iOptInt = this.f102839b.optInt("connectionTimeout", 5);
        int iOptInt2 = this.f102839b.optInt("readTimeout", 5);
        boolean zOptBoolean = this.f102839b.optBoolean(C14244x8.f104555H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Thread threadM97705a = m97705a(new C13868oa(c14325zf, str, (int) timeUnit.toMillis(iOptInt), (int) timeUnit.toMillis(iOptInt2), zOptBoolean, m97706b()), this.f102838a);
        this.f102840c = threadM97705a;
        threadM97705a.start();
    }

    @Override // com.json.InterfaceC13395de
    /* JADX INFO: renamed from: a */
    public void mo94221a(C14325zf c14325zf, String str, int i3, int i4) {
        m97707b(c14325zf, str, i3, i4, this.f102838a).start();
    }

    @Override // com.json.InterfaceC13395de
    /* JADX INFO: renamed from: a */
    public void mo94222a(C14325zf c14325zf, String str, int i3, int i4, Handler handler) {
        m97707b(c14325zf, str, i3, i4, handler).start();
    }

    /* JADX INFO: renamed from: c */
    public boolean m97709c() {
        Thread thread = this.f102840c;
        return thread != null && thread.isAlive();
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m97710d() {
        f102837f = null;
        HandlerC13942qa handlerC13942qa = this.f102838a;
        if (handlerC13942qa != null) {
            handlerC13942qa.m97594a();
            this.f102838a = null;
        }
    }
}
