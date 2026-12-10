package com.yandex.div.core.widget;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/core/widget/Resettable;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/Function0;", "initializer", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "a", "()Ljava/lang/Object;", "", "c", "()V", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "value", "", "()Z", "initialized", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class Resettable<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 initializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object value;

    public Resettable(Function0 initializer) {
        Intrinsics.m151744j(initializer, "initializer");
        this.initializer = initializer;
    }

    /* JADX INFO: renamed from: a */
    public final Object m122718a() {
        if (this.value == null) {
            this.value = this.initializer.invoke();
        }
        Object obj = this.value;
        if (obj != null) {
            return obj;
        }
        throw new ConcurrentModificationException("Set to null by another thread");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m122719b() {
        return this.value != null;
    }

    /* JADX INFO: renamed from: c */
    public final void m122720c() {
        this.value = null;
    }
}
