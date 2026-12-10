package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Sh */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC23782Sh {

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final Context f163839a;

    /* JADX INFO: renamed from: b */
    public final String f163840b;

    /* JADX INFO: renamed from: c */
    public final String f163841c;

    public AbstractC23782Sh(Context context, String str, String str2) {
        this.f163839a = context;
        this.f163840b = str;
        this.f163841c = str2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m144567a() {
        int identifier = this.f163839a.getResources().getIdentifier(this.f163840b, this.f163841c, this.f163839a.getPackageName());
        if (identifier == 0) {
            return null;
        }
        try {
            return mo144568a(identifier);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo144568a(int i3);
}
