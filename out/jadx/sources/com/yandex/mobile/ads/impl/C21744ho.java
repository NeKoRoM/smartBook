package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ho */
/* JADX INFO: loaded from: classes14.dex */
public final class C21744ho implements InterfaceC21614fk {

    /* JADX INFO: renamed from: g */
    public static final InterfaceC21614fk.a<C21744ho> f153268g = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.fl2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return C21744ho.m137070a(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f153269b;

    /* JADX INFO: renamed from: c */
    public final int f153270c;

    /* JADX INFO: renamed from: d */
    public final int f153271d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final byte[] f153272e;

    /* JADX INFO: renamed from: f */
    private int f153273f;

    public C21744ho(int i3, int i4, int i5, @Nullable byte[] bArr) {
        this.f153269b = i3;
        this.f153270c = i4;
        this.f153271d = i5;
        this.f153272e = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C21744ho m137070a(Bundle bundle) {
        return new C21744ho(bundle.getInt(Integer.toString(0, 36), -1), bundle.getInt(Integer.toString(1, 36), -1), bundle.getInt(Integer.toString(2, 36), -1), bundle.getByteArray(Integer.toString(3, 36)));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21744ho.class != obj.getClass()) {
            return false;
        }
        C21744ho c21744ho = (C21744ho) obj;
        return this.f153269b == c21744ho.f153269b && this.f153270c == c21744ho.f153270c && this.f153271d == c21744ho.f153271d && Arrays.equals(this.f153272e, c21744ho.f153272e);
    }

    public final int hashCode() {
        if (this.f153273f == 0) {
            this.f153273f = Arrays.hashCode(this.f153272e) + ((((((this.f153269b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f153270c) * 31) + this.f153271d) * 31);
        }
        return this.f153273f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(this.f153269b);
        sb.append(", ");
        sb.append(this.f153270c);
        sb.append(", ");
        sb.append(this.f153271d);
        sb.append(", ");
        sb.append(this.f153272e != null);
        sb.append(")");
        return sb.toString();
    }
}
