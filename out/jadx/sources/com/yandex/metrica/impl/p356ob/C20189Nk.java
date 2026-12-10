package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nk */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"UseSparseArrays"})
class C20189Nk implements InterfaceC20571cm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20393W0 f145785a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19865Al f145786b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20216Om f145787c;

    /* JADX INFO: renamed from: d */
    private Map<Long, Long> f145788d;

    C20189Nk() {
        this(C20211Oh.m130885a(), new C19865Al(), new C20191Nm());
    }

    @VisibleForTesting
    C20189Nk(@NonNull InterfaceC20393W0 interfaceC20393W0, @NonNull C19865Al c19865Al, @NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f145788d = new HashMap();
        this.f145785a = interfaceC20393W0;
        this.f145786b = c19865Al;
        this.f145787c = interfaceC20216Om;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public synchronized void mo130443a(long j3, @NonNull Activity activity, @NonNull C20015Gl c20015Gl, @NonNull List<C20414Wl> list, @NonNull C20065Il c20065Il, @NonNull C20570cl c20570cl) {
        try {
            long jMo130849a = this.f145787c.mo130849a();
            Long l2 = this.f145788d.get(Long.valueOf(j3));
            if (l2 != null) {
                this.f145788d.remove(Long.valueOf(j3));
                InterfaceC20393W0 interfaceC20393W0 = this.f145785a;
                C19865Al c19865Al = this.f145786b;
                long jLongValue = jMo130849a - l2.longValue();
                c19865Al.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time_millis", jLongValue);
                } catch (Throwable unused) {
                }
                interfaceC20393W0.reportEvent("ui_parsing_time", jSONObject.toString());
            } else {
                this.f145785a.reportError("ui_parsing_diagnostics", new IllegalStateException("Unexpected situation: no start time"));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20571cm
    /* JADX INFO: renamed from: a */
    public synchronized void mo130846a(@NonNull Activity activity, long j3) {
        this.f145788d.put(Long.valueOf(j3), Long.valueOf(this.f145787c.mo130849a()));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20571cm
    /* JADX INFO: renamed from: a */
    public void mo130847a(@NonNull Activity activity, boolean z2) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public void mo130444a(@NonNull Throwable th, @NonNull C20543bm c20543bm) {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20515am
    /* JADX INFO: renamed from: a */
    public boolean mo130445a(@NonNull C20065Il c20065Il) {
        return false;
    }
}
