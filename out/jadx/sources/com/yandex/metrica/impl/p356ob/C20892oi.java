package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oi */
/* JADX INFO: loaded from: classes5.dex */
public class C20892oi {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final List<Pair<String, a>> f148351a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oi$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final String f148352a;

        public a(@NonNull String str) {
            this.f148352a = str;
        }

        public String toString() {
            return this.f148352a;
        }
    }

    public C20892oi(@NonNull List<Pair<String, a>> list) {
        this.f148351a = list;
    }

    public String toString() {
        return "AttributionConfig{deeplinkConditions=" + this.f148351a + '}';
    }
}
