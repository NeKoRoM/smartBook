package com.yandex.div.core.view2.divs;

import android.net.Uri;
import com.yandex.div.core.player.DivVideoResolution;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivVideo;
import com.yandex.div2.DivVideoSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div2/DivVideo;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "Lcom/yandex/div/core/player/DivVideoSource;", "a", "(Lcom/yandex/div2/DivVideo;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivVideoBinderKt {
    /* JADX INFO: renamed from: a */
    public static final List m122020a(DivVideo divVideo, ExpressionResolver resolver) {
        Intrinsics.m151744j(divVideo, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        List<DivVideoSource> list = divVideo.videoSources;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (DivVideoSource divVideoSource : list) {
            Uri uri = (Uri) divVideoSource.url.mo124184c(resolver);
            String str = (String) divVideoSource.mimeType.mo124184c(resolver);
            DivVideoSource.Resolution resolution = divVideoSource.resolution;
            Long l2 = null;
            DivVideoResolution divVideoResolution = resolution != null ? new DivVideoResolution((int) ((Number) resolution.width.mo124184c(resolver)).longValue(), (int) ((Number) resolution.height.mo124184c(resolver)).longValue()) : null;
            Expression expression = divVideoSource.bitrate;
            if (expression != null) {
                l2 = (Long) expression.mo124184c(resolver);
            }
            arrayList.add(new com.yandex.div.core.player.DivVideoSource(uri, str, divVideoResolution, l2));
        }
        return arrayList;
    }
}
