package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Vl */
/* JADX INFO: loaded from: classes10.dex */
public final class C23858Vl extends AbstractC23815U2 {
    public C23858Vl(int i3, @NonNull String str) {
        this(i3, str, PublicLogger.getAnonymousInstance());
    }

    public C23858Vl(int i3, @NonNull String str, @NonNull PublicLogger publicLogger) {
        super(i3, str, publicLogger);
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final String m144671a() {
        return this.f163900b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23524Hm
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String mo144229a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
            int length = bytes.length;
            int i3 = this.f163899a;
            if (length <= i3) {
                return str;
            }
            String str2 = new String(bytes, 0, i3, C16907C.UTF8_NAME);
            try {
                this.f163901c.warning("\"%s\" %s exceeded limit of %d bytes", this.f163900b, str, Integer.valueOf(this.f163899a));
            } catch (UnsupportedEncodingException unused) {
            }
            return str2;
        } catch (UnsupportedEncodingException unused2) {
            return str;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final int m144673b() {
        return this.f163899a;
    }
}
