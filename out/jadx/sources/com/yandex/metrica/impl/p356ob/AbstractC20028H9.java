package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20028H9 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21179z8 f145309a;

    /* JADX INFO: renamed from: b */
    private final String f145310b;

    public AbstractC20028H9(InterfaceC21179z8 interfaceC21179z8) {
        this(interfaceC21179z8, null);
    }

    public AbstractC20028H9(InterfaceC21179z8 interfaceC21179z8, String str) {
        this.f145309a = interfaceC21179z8;
        this.f145310b = str;
    }

    /* JADX INFO: renamed from: a */
    public int m130421a(@NonNull String str, int i3) {
        return this.f145309a.mo131156a(str, i3);
    }

    /* JADX INFO: renamed from: a */
    public long m130422a(String str, long j3) {
        return this.f145309a.mo131157a(str, j3);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m130423a(@NonNull String str, @Nullable String str2) {
        return this.f145309a.mo131166b(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    List<String> m130424a(@NonNull String str, @Nullable List<String> list) {
        String[] strArr = list == null ? null : (String[]) list.toArray(new String[list.size()]);
        String strMo131166b = this.f145309a.mo131166b(str, (String) null);
        if (!TextUtils.isEmpty(strMo131166b)) {
            try {
                JSONArray jSONArray = new JSONArray(strMo131166b);
                strArr = new String[jSONArray.length()];
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    strArr[i3] = jSONArray.optString(i3);
                }
            } catch (Throwable unused) {
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    /* JADX INFO: renamed from: a */
    public boolean m130425a(String str, boolean z2) {
        return this.f145309a.mo131168b(str, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* JADX INFO: renamed from: b */
    protected <T extends AbstractC20028H9> T m130426b(String str, int i3) {
        synchronized (this) {
            this.f145309a.mo131164b(str, i3);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public <T extends AbstractC20028H9> T m130427b(String str, long j3) {
        synchronized (this) {
            this.f145309a.mo131165b(str, j3);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    protected <T extends AbstractC20028H9> T m130428b(String str, String str2) {
        synchronized (this) {
            this.f145309a.mo131158a(str, str2);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    protected <T extends AbstractC20028H9> T m130429b(String str, List<String> list) {
        String string;
        String[] strArr = (String[]) list.toArray(new String[list.size()]);
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : strArr) {
                jSONArray.put(str2);
            }
            string = jSONArray.toString();
        } catch (Throwable unused) {
            string = null;
        }
        this.f145309a.mo131158a(str, string);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public <T extends AbstractC20028H9> T m130430b(String str, boolean z2) {
        synchronized (this) {
            this.f145309a.mo131159a(str, z2);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public boolean m130431b(@NonNull String str) {
        return this.f145309a.mo131162a(str);
    }

    /* JADX INFO: renamed from: c */
    protected C21158ye m130432c(String str) {
        return new C21158ye(str, this.f145310b);
    }

    /* JADX INFO: renamed from: c */
    public void m130433c() {
        synchronized (this) {
            this.f145309a.mo131167b();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    String m130434d(@NonNull String str) {
        return this.f145309a.mo131166b(str, (String) null);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public Set<String> m130435d() {
        return this.f145309a.mo131160a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public <T extends AbstractC20028H9> T m130436e(String str) {
        synchronized (this) {
            this.f145309a.mo131163b(str);
        }
        return this;
    }
}
