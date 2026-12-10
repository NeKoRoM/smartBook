package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xl */
/* JADX INFO: loaded from: classes2.dex */
public final class C23906Xl extends AbstractC23815U2 {
    public C23906Xl(int i3, @NonNull String str) {
        this(i3, str, PublicLogger.getAnonymousInstance());
    }

    public C23906Xl(int i3, @NonNull String str, @NonNull PublicLogger publicLogger) {
        super(i3, str, publicLogger);
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final String m144759a() {
        return this.f163900b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23524Hm
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String mo144229a(@Nullable String str) {
        if (str != null) {
            int length = str.length();
            int i3 = this.f163899a;
            if (length > i3) {
                String strSubstring = str.substring(0, i3);
                this.f163901c.warning("\"%s\" %s size exceeded limit of %d characters", this.f163900b, str, Integer.valueOf(this.f163899a));
                return strSubstring;
            }
        }
        return str;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final int m144761b() {
        return this.f163899a;
    }
}
