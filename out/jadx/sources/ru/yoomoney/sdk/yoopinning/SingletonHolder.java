package ru.yoomoney.sdk.yoopinning;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\u0006\b\u0001\u0010\u0003 \u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/SingletonHolder;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "A", "Lkotlin/Function1;", "creator", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "arg", "getInstance", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", C13467f5.f100128o, "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class SingletonHolder<T, A> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Function1 creator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private volatile Object instance;

    public SingletonHolder(@NotNull Function1<? super A, ? extends T> creator) {
        Intrinsics.m151744j(creator, "creator");
        this.creator = creator;
    }

    @NotNull
    public final T getInstance(A arg) {
        T t2;
        T t3 = (T) this.instance;
        if (t3 != null) {
            return t3;
        }
        synchronized (this) {
            t2 = (T) this.instance;
            if (t2 == null) {
                Function1 function1 = this.creator;
                Intrinsics.m151741g(function1);
                t2 = (T) function1.invoke(arg);
                this.instance = t2;
                this.creator = null;
            }
        }
        return t2;
    }
}
