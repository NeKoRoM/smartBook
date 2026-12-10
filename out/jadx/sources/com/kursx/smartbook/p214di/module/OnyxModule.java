package com.kursx.smartbook.p214di.module;

import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.onyx.EInkImpl;
import com.kursx.smartbook.onyx.OnyxApi;
import com.kursx.smartbook.onyx.OnyxBoox;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/OnyxModule;", "", "<init>", "()V", "Lcom/kursx/smartbook/onyx/OnyxApi;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/onyx/OnyxApi;", "onyxApi", "Lcom/kursx/smartbook/onyx/EInkApi;", "a", "(Lcom/kursx/smartbook/onyx/OnyxApi;)Lcom/kursx/smartbook/onyx/EInkApi;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class OnyxModule {

    /* JADX INFO: renamed from: a */
    public static final OnyxModule f108422a = new OnyxModule();

    private OnyxModule() {
    }

    /* JADX INFO: renamed from: a */
    public final EInkApi m101984a(OnyxApi onyxApi) {
        Intrinsics.m151744j(onyxApi, "onyxApi");
        return new EInkImpl(onyxApi);
    }

    /* JADX INFO: renamed from: b */
    public final OnyxApi m101985b() {
        return new OnyxBoox();
    }
}
