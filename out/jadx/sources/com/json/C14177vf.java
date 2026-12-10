package com.json;

import android.content.Context;
import android.text.TextUtils;
import com.json.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.vf */
/* JADX INFO: loaded from: classes9.dex */
public class C14177vf implements InterfaceC14101td {

    /* JADX INFO: renamed from: a */
    private static Map<String, Object> f104306a = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.vf$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        String f104307a;

        /* JADX INFO: renamed from: b */
        String f104308b;

        /* JADX INFO: renamed from: c */
        String f104309c;

        /* JADX INFO: renamed from: d */
        Context f104310d;

        /* JADX INFO: renamed from: e */
        String f104311e;

        /* JADX INFO: renamed from: a */
        b m98669a(Context context) {
            this.f104310d = context;
            return this;
        }

        /* JADX INFO: renamed from: a */
        b m98670a(String str) {
            this.f104308b = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C14177vf m98671a() {
            return new C14177vf(this);
        }

        /* JADX INFO: renamed from: b */
        b m98672b(String str) {
            this.f104309c = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        b m98673c(String str) {
            this.f104307a = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        b m98674d(String str) {
            this.f104311e = str;
            return this;
        }
    }

    private C14177vf(b bVar) {
        m98666a(bVar);
        m98665a(bVar.f104310d);
    }

    /* JADX INFO: renamed from: a */
    private void m98665a(Context context) {
        f104306a.put(C13832nb.f102284e, C14014s8.m97836b(context));
        f104306a.put(C13832nb.f102285f, C14014s8.m97839d(context));
    }

    /* JADX INFO: renamed from: a */
    private void m98666a(b bVar) {
        Context context = bVar.f104310d;
        C13693la c13693laM95850b = C13693la.m95850b(context);
        f104306a.put(C13832nb.f102289j, SDKUtils.encodeString(c13693laM95850b.m95857e()));
        f104306a.put(C13832nb.f102290k, SDKUtils.encodeString(c13693laM95850b.m95858f()));
        f104306a.put(C13832nb.f102291l, Integer.valueOf(c13693laM95850b.m95853a()));
        f104306a.put(C13832nb.f102292m, SDKUtils.encodeString(c13693laM95850b.m95856d()));
        f104306a.put(C13832nb.f102293n, SDKUtils.encodeString(c13693laM95850b.m95855c()));
        f104306a.put(C13832nb.f102283d, SDKUtils.encodeString(context.getPackageName()));
        f104306a.put(C13832nb.f102286g, SDKUtils.encodeString(bVar.f104308b));
        f104306a.put("sessionid", SDKUtils.encodeString(bVar.f104307a));
        f104306a.put(C13832nb.f102281b, SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        f104306a.put(C13832nb.f102294o, C13832nb.f102299t);
        f104306a.put("origin", C13832nb.f102296q);
        if (TextUtils.isEmpty(bVar.f104311e)) {
            return;
        }
        f104306a.put(C13832nb.f102288i, SDKUtils.encodeString(bVar.f104311e));
    }

    /* JADX INFO: renamed from: a */
    public static void m98667a(String str) {
        f104306a.put(C13832nb.f102284e, SDKUtils.encodeString(str));
    }

    /* JADX INFO: renamed from: b */
    public static void m98668b(String str) {
        f104306a.put(C13832nb.f102285f, SDKUtils.encodeString(str));
    }

    @Override // com.json.InterfaceC14101td
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo98379a() {
        return f104306a;
    }
}
