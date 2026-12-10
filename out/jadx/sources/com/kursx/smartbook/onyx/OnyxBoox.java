package com.kursx.smartbook.onyx;

import android.os.Build;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/onyx/OnyxBoox;", "Lcom/kursx/smartbook/onyx/OnyxApi;", "<init>", "()V", "", "a", "()Z", "isOnyxBoox", "onyx_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OnyxBoox implements OnyxApi {
    @Override // com.kursx.smartbook.onyx.OnyxApi
    /* JADX INFO: renamed from: a */
    public boolean mo104685a() {
        return StringsKt.m157954A(Build.MANUFACTURER, "onyx", true) || StringsKt.m157954A(Build.BRAND, "onyx", true);
    }
}
