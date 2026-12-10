package com.kursx.smartbook.translation;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R0\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;", "", "<init>", "()V", "Lkotlin/Function1;", "", "", "a", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SharedTranslationTextReceiver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Function1 listener;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Function1 getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: b */
    public final void m110049b(Function1 function1) {
        this.listener = function1;
    }
}
