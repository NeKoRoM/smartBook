package com.json;

import android.os.Handler;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.de */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&J6\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/de;", "", "Lcom/ironsource/zf;", C14170v8.h.f104164b, "", "url", "", "connectionTimeout", "readTimeout", "", "a", "Landroid/os/Handler;", "handler", "Lcom/ironsource/hn;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13395de {
    /* JADX INFO: renamed from: a */
    void mo94219a(@NotNull InterfaceC13559hn listener);

    /* JADX INFO: renamed from: a */
    void mo94220a(@Nullable C14325zf file, @Nullable String url);

    /* JADX INFO: renamed from: a */
    void mo94221a(@Nullable C14325zf file, @Nullable String url, int connectionTimeout, int readTimeout);

    /* JADX INFO: renamed from: a */
    void mo94222a(@Nullable C14325zf file, @Nullable String url, int connectionTimeout, int readTimeout, @Nullable Handler handler);
}
