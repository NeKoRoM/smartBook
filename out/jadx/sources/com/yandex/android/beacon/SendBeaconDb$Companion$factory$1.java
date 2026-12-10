package com.yandex.android.beacon;

import android.content.Context;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class SendBeaconDb$Companion$factory$1 implements SendBeaconDb.Factory, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    public static final SendBeaconDb$Companion$factory$1 f131558a = new SendBeaconDb$Companion$factory$1();

    SendBeaconDb$Companion$factory$1() {
    }

    @Override // com.yandex.android.beacon.SendBeaconDb.Factory
    /* JADX INFO: renamed from: a */
    public final SendBeaconDb mo119893a(Context p2, String p3) {
        Intrinsics.m151744j(p2, "p0");
        Intrinsics.m151744j(p3, "p1");
        return new SendBeaconDb(p2, p3);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof SendBeaconDb.Factory) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(2, SendBeaconDb.class, "<init>", "<init>(Landroid/content/Context;Ljava/lang/String;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
