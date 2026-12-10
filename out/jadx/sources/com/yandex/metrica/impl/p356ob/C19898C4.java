package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C4 */
/* JADX INFO: loaded from: classes14.dex */
public class C19898C4 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f144921a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f144922b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Integer f144923c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f144924d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final CounterConfiguration.EnumC19767b f144925e;

    public C19898C4(@Nullable String str, @NonNull String str2, @Nullable Integer num, @Nullable String str3, @NonNull CounterConfiguration.EnumC19767b enumC19767b) {
        this.f144921a = str;
        this.f144922b = str2;
        this.f144923c = num;
        this.f144924d = str3;
        this.f144925e = enumC19767b;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C19898C4 m130124a(@NonNull C20321T3 c20321t3) {
        return new C19898C4(c20321t3.m131342b().m129857c(), c20321t3.m131341a().m131438f(), c20321t3.m131341a().m131439g(), c20321t3.m131341a().m131440h(), c20321t3.m131342b().m129850S());
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m130125a() {
        return this.f144921a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public String m130126b() {
        return this.f144922b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public Integer m130127c() {
        return this.f144923c;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public String m130128d() {
        return this.f144924d;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public CounterConfiguration.EnumC19767b m130129e() {
        return this.f144925e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19898C4.class != obj.getClass()) {
            return false;
        }
        C19898C4 c19898c4 = (C19898C4) obj;
        String str = this.f144921a;
        if (str == null ? c19898c4.f144921a != null : !str.equals(c19898c4.f144921a)) {
            return false;
        }
        if (!this.f144922b.equals(c19898c4.f144922b)) {
            return false;
        }
        Integer num = this.f144923c;
        if (num == null ? c19898c4.f144923c != null : !num.equals(c19898c4.f144923c)) {
            return false;
        }
        String str2 = this.f144924d;
        if (str2 == null ? c19898c4.f144924d == null : str2.equals(c19898c4.f144924d)) {
            return this.f144925e == c19898c4.f144925e;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f144921a;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f144922b.hashCode()) * 31;
        Integer num = this.f144923c;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f144924d;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f144925e.hashCode();
    }

    public String toString() {
        return "ClientDescription{mApiKey='" + this.f144921a + "', mPackageName='" + this.f144922b + "', mProcessID=" + this.f144923c + ", mProcessSessionID='" + this.f144924d + "', mReporterType=" + this.f144925e + '}';
    }
}
