package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC20903p2<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final Context f148362a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f148363b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final String f148364c;

    public AbstractC20903p2(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        this.f148362a = context;
        this.f148363b = str;
        this.f148364c = str2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public T m132745a() {
        int identifier = this.f148362a.getResources().getIdentifier(this.f148363b, this.f148364c, this.f148362a.getPackageName());
        if (identifier == 0) {
            return null;
        }
        try {
            return mo130809a(identifier);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected abstract T mo130809a(int i3);
}
