package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.gpllibrary.C19814a;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hc */
/* JADX INFO: loaded from: classes14.dex */
public class C20031Hc {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C19814a.b f145317a;

    /* JADX INFO: renamed from: b */
    public final long f145318b;

    /* JADX INFO: renamed from: c */
    public final long f145319c;

    public C20031Hc(@NonNull C19814a.b bVar, long j3, long j4) {
        this.f145317a = bVar;
        this.f145318b = j3;
        this.f145319c = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20031Hc.class != obj.getClass()) {
            return false;
        }
        C20031Hc c20031Hc = (C20031Hc) obj;
        return this.f145318b == c20031Hc.f145318b && this.f145319c == c20031Hc.f145319c && this.f145317a == c20031Hc.f145317a;
    }

    public int hashCode() {
        int iHashCode = this.f145317a.hashCode() * 31;
        long j3 = this.f145318b;
        int i3 = (iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f145319c;
        return i3 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public String toString() {
        return "GplArguments{priority=" + this.f145317a + ", durationSeconds=" + this.f145318b + ", intervalSeconds=" + this.f145319c + '}';
    }
}
