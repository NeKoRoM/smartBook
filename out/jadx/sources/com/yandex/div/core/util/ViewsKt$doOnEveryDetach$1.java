package com.yandex.div.core.util;

import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 176)
@SourceDebugExtension
public final class ViewsKt$doOnEveryDetach$1 implements Disposable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ View f132409b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ViewsKt$doOnEveryDetach$listener$1 f132410c;

    @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
    public final void close() {
        this.f132409b.removeOnAttachStateChangeListener(this.f132410c);
    }
}
