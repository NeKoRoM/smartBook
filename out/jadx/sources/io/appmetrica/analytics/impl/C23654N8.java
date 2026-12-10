package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.N8 */
/* JADX INFO: loaded from: classes.dex */
public final class C23654N8 {

    /* JADX INFO: renamed from: a */
    public final C23606L8 f163601a;

    /* JADX INFO: renamed from: b */
    public final C23630M8 f163602b;

    /* JADX INFO: renamed from: c */
    public final IBinaryDataHelper f163603c;

    public C23654N8(Context context, C23937Z4 c23937z4) {
        this(new C23630M8(), new C23606L8(), C23939Z6.m144815a(context).m144816a(c23937z4));
    }

    public C23654N8(C23630M8 c23630m8, C23606L8 c23606l8, IBinaryDataHelper iBinaryDataHelper) {
        this.f163602b = c23630m8;
        this.f163601a = c23606l8;
        this.f163603c = iBinaryDataHelper;
    }
}
