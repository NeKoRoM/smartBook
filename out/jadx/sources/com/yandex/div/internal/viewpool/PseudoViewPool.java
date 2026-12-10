package com.yandex.div.internal.viewpool;

import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.util.UtilsKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/PseudoViewPool;", "Lcom/yandex/div/internal/viewpool/ViewPool;", "<init>", "()V", "Landroid/view/View;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "tag", "Lcom/yandex/div/internal/viewpool/ViewFactory;", "factory", "", "capacity", "", "a", "(Ljava/lang/String;Lcom/yandex/div/internal/viewpool/ViewFactory;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroid/view/View;", "newCapacity", "c", "(Ljava/lang/String;I)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "factoryMap", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class PseudoViewPool implements ViewPool {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ConcurrentHashMap factoryMap = new ConcurrentHashMap();

    @Override // com.yandex.div.internal.viewpool.ViewPool
    /* JADX INFO: renamed from: a */
    public void mo123569a(String tag, ViewFactory factory, int capacity) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(factory, "factory");
        this.factoryMap.put(tag, factory);
    }

    @Override // com.yandex.div.internal.viewpool.ViewPool
    /* JADX INFO: renamed from: b */
    public View mo123570b(String tag) {
        Intrinsics.m151744j(tag, "tag");
        View viewMo121310a = ((ViewFactory) UtilsKt.m123566b(this.factoryMap, tag, null, 2, null)).mo121310a();
        Intrinsics.m151742h(viewMo121310a, "null cannot be cast to non-null type T of com.yandex.div.internal.viewpool.PseudoViewPool.obtain");
        return viewMo121310a;
    }

    @Override // com.yandex.div.internal.viewpool.ViewPool
    /* JADX INFO: renamed from: c */
    public void mo123571c(String tag, int newCapacity) {
        Intrinsics.m151744j(tag, "tag");
    }
}
