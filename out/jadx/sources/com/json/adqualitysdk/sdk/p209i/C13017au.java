package com.json.adqualitysdk.sdk.p209i;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.au */
/* JADX INFO: loaded from: classes11.dex */
public final class C13017au {

    /* JADX INFO: renamed from: ﾒ */
    private Map<String, C13020ax> f96702 = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.au$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes7.dex */
    final class AnonymousClass3 extends AbstractRunnableC13227io {

        /* JADX INFO: renamed from: ﾇ */
        private /* synthetic */ C13020ax.a f96705;

        /* JADX INFO: renamed from: ﾒ */
        private /* synthetic */ String f96706;

        AnonymousClass3(String str, C13020ax.a aVar) {
            this.f96706 = str;
            this.f96705 = aVar;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
        /* JADX INFO: renamed from: ｋ */
        public final void mo90808() {
            C13020ax c13020axM91130 = C13017au.m91130(C13017au.this, this.f96706);
            if (c13020axM91130 != null) {
                c13020axM91130.m91155(this.f96705);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.au$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass4 extends AbstractRunnableC13227io {

        /* JADX INFO: renamed from: ﻛ */
        private /* synthetic */ C13020ax.e f96707;

        /* JADX INFO: renamed from: ﾒ */
        private /* synthetic */ String f96709;

        AnonymousClass4(String str, C13020ax.e eVar) {
            this.f96709 = str;
            this.f96707 = eVar;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
        /* JADX INFO: renamed from: ｋ */
        public final void mo90808() {
            C13020ax c13020axM91130 = C13017au.m91130(C13017au.this, this.f96709);
            if (c13020axM91130 != null) {
                c13020axM91130.m91156(this.f96707);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.au$c */
    public interface c extends InterfaceC13275q {
    }

    public C13017au() {
        new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ C13020ax m91130(C13017au c13017au, String str) {
        Map<String, C13020ax> map = c13017au.f96702;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ */
    final String m91131(String str) {
        Map<String, C13020ax> map = this.f96702;
        C13020ax c13020ax = map != null ? map.get(str) : null;
        if (c13020ax != null) {
            return c13020ax.m91157();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ */
    final void m91132(String str) {
        this.f96702.put(str, new C13020ax(str));
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized boolean m91133() {
        Iterator it = new ArrayList(this.f96702.values()).iterator();
        while (it.hasNext()) {
            if (((C13020ax) it.next()).m91159()) {
                return false;
            }
        }
        return true;
    }
}
