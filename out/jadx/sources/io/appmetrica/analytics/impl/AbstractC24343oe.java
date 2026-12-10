package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oe */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC24343oe {

    /* JADX INFO: renamed from: c */
    public static final String f165476c = "oe";

    /* JADX INFO: renamed from: a */
    public final InterfaceC23440Ea f165477a;

    /* JADX INFO: renamed from: b */
    public final String f165478b;

    public AbstractC24343oe(InterfaceC23440Ea interfaceC23440Ea, String str) {
        this.f165477a = interfaceC23440Ea;
        this.f165478b = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m145618a(@NonNull String str, int i3) {
        return this.f165477a.getInt(str, i3);
    }

    /* JADX INFO: renamed from: a */
    public final long m145619a(String str, long j3) {
        return this.f165477a.getLong(str, j3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC24343oe> T m145620a(String str, float f3) {
        synchronized (this) {
            this.f165477a.mo144093a(str, f3);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC24343oe> T m145621a(String str, List<String> list) {
        return (T) m145622a(str, (String[]) list.toArray(new String[list.size()]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC24343oe> T m145622a(String str, String[] strArr) {
        String string;
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : strArr) {
                jSONArray.put(str2);
            }
            string = jSONArray.toString();
        } catch (Throwable unused) {
            string = null;
        }
        this.f165477a.mo144095a(str, string);
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m145623a(@NonNull String str, @Nullable String str2) {
        return this.f165477a.getString(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m145624a(String str, boolean z2) {
        return this.f165477a.getBoolean(str, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC24343oe> T m145625b(String str, int i3) {
        synchronized (this) {
            this.f165477a.mo144092a(i3, str);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC24343oe> T m145626b(String str, long j3) {
        synchronized (this) {
            this.f165477a.mo144094a(str, j3);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC24343oe> T m145627b(String str, String str2) {
        synchronized (this) {
            this.f165477a.mo144095a(str, str2);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC24343oe> T m145628b(String str, boolean z2) {
        synchronized (this) {
            this.f165477a.mo144096a(str, z2);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m145629b() {
        synchronized (this) {
            this.f165477a.mo144099b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m145630b(@NonNull String str) {
        return this.f165477a.mo144098a(str);
    }

    /* JADX INFO: renamed from: c */
    public final C24369pe m145631c(String str) {
        return new C24369pe(str, this.f165478b);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Set<String> mo145577c() {
        return this.f165477a.mo144097a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final <T extends AbstractC24343oe> T m145632d(String str) {
        synchronized (this) {
            this.f165477a.remove(str);
        }
        return this;
    }
}
